import axios from 'axios'
import {Message} from 'element-ui'
import router from '@/router'
// 带上cookie
axios.defaults.withCredentials = false
// 创建axios实例
const service = axios.create({
    baseURL: 'http://127.0.0.1:8080', // api的base_url
    // baseURL:'www.51mi.top',
    timeout: 15000                  // 请求超时时间2
})

// 请求拦截器
service.interceptors.request.use(config => {
    const token = sessionStorage.getItem('token'); // 从 sessionStorage 中获取 Token
    if (token) {
        config.headers['_ulToken'] = `${token}`;
    }
    return config;
}, error => {
    return Promise.reject(error);
});

// response 拦截器
service.interceptors.response.use(
    response => {
        const res = response.data;
        if (res.code === 200) {
            return res;
        }
        // 登录
        else if(res.code === 401) {
            console.log("to login page");
            router.push('/login');
        } else {
            Message({
                message: res.desc,
                type: 'error',
                duration: 3 * 1000
            })

        }
    },
    error => {
        console.error('err' + error)// for debug
        Message({
            message: error.message,
            type: 'error',
            duration: 3 * 1000
        })
        return Promise.reject(error)
    }
)

export default service
