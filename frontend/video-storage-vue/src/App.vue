<template>
  <div id="parent">
    <div class="child left">
      <TaskStatus @refresh="onRefreshStatus" />
    </div>
    <div class="child middle">
      <VideoRecorder @snapshot="onSnapshot" />
    </div>
    <div class="child right">
      <InfoForm @save="onSaveInfo" @clear="onClearInfo" />
    </div>
  </div>
</template>

<script setup lang="ts">
import TaskStatus from './components/TaskStatus.vue'
import VideoRecorder from './components/VideoRecorder.vue'
import InfoForm from './components/InfoForm.vue'

function onRefreshStatus() {}
function onSnapshot(blob: Blob) {}
function onSaveInfo(payload: any) {}
function onClearInfo() {}
</script>

<style scoped>
#parent {
  display: flex;
  width: 100vw;
  height: 100vh;
  background-image: url('/js/static/image/win2.jpg');
  background-size: cover;
  background-position: center;
}
.child {
  height: 99%;
  border: 2px solid #49A3F525;
  background-color: rgba(9, 31, 67, 0);
}
.left { width: 15%; margin-right: 5px; }
.middle { width: 60%; position: relative; }
.right { width: 25%; margin-left: 5px; }
</style>
