import axios from 'axios';
import { showToast } from 'vant';

const request = axios.create({
    baseURL: '/api',
    timeout: 5000
});

// 请求拦截器
request.interceptors.request.use(
    config => {
        const token = localStorage.getItem('token');
        if (token) {
            config.headers['Authorization'] = 'Bearer ' + token;
        }
        return config;
    },
    error => {
        return Promise.reject(error);
    }
);

// 响应拦截器
request.interceptors.response.use(
    response => {
        let res = response.data;
        if (typeof res === 'string') {
            res = res ? JSON.parse(res) : res;
        }
        if (res.code === 200) {
            return res;
        } else {
            showToast(res.msg || 'Error');
            if (res.code === 401) {
                localStorage.removeItem('token');
                window.location.href = '/login';
            }
            return Promise.reject(new Error(res.msg || 'Error'));
        }
    },
    error => {
        showToast('网络异常');
        return Promise.reject(error);
    }
);

export default request;
