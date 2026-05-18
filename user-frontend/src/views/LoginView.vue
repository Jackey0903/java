<template>
  <div class="login-container">
    <div class="logo">校园美食交流平台</div>
    <van-form @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          v-model="username"
          name="username"
          label="用户名"
          placeholder="用户名"
          :rules="[{ required: true, message: '请填写用户名' }]"
        />
        <van-field
          v-model="password"
          type="password"
          name="password"
          label="密码"
          placeholder="密码"
          :rules="[{ required: true, message: '请填写密码' }]"
        />
      </van-cell-group>
      
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit">
          登录
        </van-button>
      </div>
      <div class="extra-actions">
        <span @click="$router.push('/register')">去注册</span>
        <span @click="$router.push('/find-password')" style="margin-left: 20px;">忘记密码？</span>
      </div>
    </van-form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import request from '../utils/request'

const router = useRouter()
const username = ref('')
const password = ref('')

const onSubmit = async (values) => {
  try {
    const res = await request.post('/auth/login', values)
    if(res.code === 200) {
        localStorage.setItem('token', res.data.token)
        showToast('登录成功')
        router.push('/home')
    }
  } catch (error) {
    console.error(error)
  }
};
</script>

<style scoped>
.login-container {
  padding-top: 100px;
  background-color: #f7f8fa;
  min-height: 100vh;
}
.logo {
  text-align: center;
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 40px;
  color: #1989fa;
}
.extra-actions {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #888;
}
</style>
