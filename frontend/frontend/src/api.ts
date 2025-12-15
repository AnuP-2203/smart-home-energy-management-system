import axios from 'axios'

const api = axios.create({ baseURL: '/' })

api.interceptors.response.use(
  response => response,
  error => {
    // Basic error normalization
    return Promise.reject(error?.response?.data || { message: error.message });
  }
)

export default api
