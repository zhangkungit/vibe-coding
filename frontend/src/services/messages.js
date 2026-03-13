import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
  timeout: 5000
})

export function getMessages() {
  return api.get('/messages')
}

export function createMessage(payload) {
  return api.post('/messages', payload)
}
