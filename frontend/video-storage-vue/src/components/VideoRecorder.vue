<template>
  <div class="video-recorder">
    <div class="header">
      <img class="banner" src="/js/static/image/综合数据.png" alt="banner" />
      <div id="selfName" class="title">视频录制</div>
      <div id="statusInfo" class="status">{{ statusInfo }}</div>
    </div>
    <div id="progressBar" class="progress-bar">
      <div id="progressFill" class="progress-fill" :style="{ width: progress + '%' }"></div>
    </div>

    <video ref="video" class="video" autoplay playsinline></video>

    <div class="controls">
      <select v-model="recordingMode" class="select">
        <option value="automaticRecording">自动录制</option>
        <option value="manualRecording">手动录制</option>
      </select>
      <button v-if="recordingMode==='manualRecording'" class="btn" :disabled="!canStart" @click="startRecording">开始录制</button>
      <button class="btn" @click="takeSnapshot">拍照</button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, onBeforeUnmount, ref, watch } from 'vue'

const emit = defineEmits<{ (e: 'snapshot', blob: Blob): void }>()

const video = ref<HTMLVideoElement | null>(null)
const stream = ref<MediaStream | null>(null)
const mediaRecorder = ref<MediaRecorder | null>(null)
const chunks: BlobPart[] = []

const recordingMode = ref<'automaticRecording' | 'manualRecording'>('automaticRecording')
const canStart = ref(false)
const statusInfo = ref('')
const progress = ref(0)

async function setupCamera() {
  try {
    stream.value = await navigator.mediaDevices.getUserMedia({ video: true, audio: false })
    if (video.value && stream.value) {
      video.value.srcObject = stream.value
    }
  } catch (e) {
    console.error('获取摄像头失败', e)
    statusInfo.value = '无法获取摄像头权限'
  }
}

function startRecording() {
  if (!stream.value) return
  chunks.length = 0
  mediaRecorder.value = new MediaRecorder(stream.value, { mimeType: 'video/webm;codecs=vp8' })
  mediaRecorder.value.ondataavailable = (ev) => {
    if (ev.data && ev.data.size > 0) chunks.push(ev.data)
  }
  mediaRecorder.value.onstop = () => {
    const blob = new Blob(chunks, { type: 'video/webm' })
    console.log('recorded', blob)
  }
  mediaRecorder.value.start()
  statusInfo.value = '录制中...'
}

function takeSnapshot() {
  const videoEl = video.value
  if (!videoEl) return
  const canvas = document.createElement('canvas')
  canvas.width = videoEl.videoWidth
  canvas.height = videoEl.videoHeight
  const ctx = canvas.getContext('2d')!
  // 水平镜像
  ctx.save()
  ctx.scale(-1, 1)
  ctx.drawImage(videoEl, -canvas.width, 0, canvas.width, canvas.height)
  ctx.restore()
  canvas.toBlob((blob) => {
    if (blob) emit('snapshot', blob)
  }, 'image/png')
}

watch(recordingMode, (val) => {
  canStart.value = val === 'manualRecording'
  statusInfo.value = ''
  progress.value = 0
})

onMounted(() => {
  setupCamera()
})

onBeforeUnmount(() => {
  mediaRecorder.value?.stop()
  if (stream.value) stream.value.getTracks().forEach((t) => t.stop())
})
</script>

<style scoped>
.video-recorder { color: #91f2f4; height: 100%; }
.header { position: relative; display: flex; align-items: center; }
.banner { max-width: 100%; }
.title { position: absolute; left: 5%; transform: translate(-50%, -50%); top: 50%; }
.status { position: absolute; left: 50%; top: 50%; transform: translate(-50%, -50%); }
.progress-bar { border: 2px solid #49A3F525; height: 20px; margin: 2px 5px 1px 3px; background: #102155; position: relative; }
.progress-fill { background: rgb(5,148,183); height: 100%; }
.video { border: 2px solid #49A3F525; width: calc(100% - 5px); height: calc(100% - 180px); position: absolute; transform: scaleX(-1); }
.controls { position: absolute; bottom: 10px; left: 10px; display: flex; gap: 10px; }
.select { height: 32px; background: #092046; color: #91f2f4; border: solid 1px #494640; box-shadow: 0 0 10px #3c8dbc; }
.btn { border: 0; border-radius: 22px; background-color: rgb(5, 148, 183); box-shadow: 0 0 15px #97bdd4; color: #fff; font-size: 14px; padding: 6px 16px; }
</style>
