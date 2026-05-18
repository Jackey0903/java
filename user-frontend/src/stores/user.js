import { defineStore } from 'pinia'
import request from '../utils/request'

export const useUserStore = defineStore('user', {
    state: () => ({
        userInfo: null,
        token: localStorage.getItem('token') || ''
    }),
    actions: {
        async fetchUserInfo() {
            if (!this.token) return;
            try {
                // Need a backend endpoint for this ideally, but can mock or decode JWT
                // Assuming we have `/api/user/info`
                // const res = await request.get('/user/info')
                // if(res.code === 200) { this.userInfo = res.data }

                // 简单处理，或者通过获取自己的资料详情
            } catch (e) {
                console.error(e)
            }
        },
        logout() {
            this.userInfo = null
            this.token = ''
            localStorage.removeItem('token')
        }
    }
})
