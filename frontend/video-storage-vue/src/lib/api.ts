import axios from 'axios'

export const api = axios.create({
  baseURL: '/api', // proxied to backend by vite.config.ts
  timeout: 20000,
})

export async function uploadSnapshot(blob: Blob) {
  const formData = new FormData()
  formData.append('multipartFile', blob, 'snapshot.png')
  // NOTE: adjust to your real endpoint path
  return api.post('/face/faceWeb/faceRecognitionTest', formData, {
    headers: { 'Content-Type': 'multipart/form-data' },
  })
}

export async function fetchCompanyTree() {
  // NOTE: original tag uses: ${ctx}/sys/company/treeData?ctrlPermi=2
  return api.get('/sys/company/treeData', { params: { ctrlPermi: 2 } })
}

export async function fetchTasks() {
  // TODO: set real endpoint for tasks selection
  return api.get('/emotion/tasks')
}

export async function fetchVideoStatusByDate(params: { date?: string }) {
  // TODO: set real endpoint for status tree
  return api.get('/emotion/videoStatusByDate', { params })
}
