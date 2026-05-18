<template>
  <div class="find-password-container">
    <van-nav-bar
      title="找回密码"
      left-arrow
      @click-left="onClickLeft"
    />
    
    <div style="padding: 20px 16px; color: #666; font-size: 14px;">
      请输入您的账号名和注册时填写的真实姓名来重置密码。
    </div>

    <van-form @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          v-model="form.username"
          name="username"
          label="用户名"
          placeholder="请输入用户名"
          :rules="[{ required: true, message: '请填写用户名' }]"
        />
        <van-field
          v-model="form.realname"
          name="realname"
          label="真实姓名"
          placeholder="请输入真实姓名"
          :rules="[{ required: true, message: '请填写真实姓名' }]"
        />
        <van-field
          v-model="form.newPassword"
          type="password"
          name="newPassword"
          label="新密码"
          placeholder="请输入新密码"
          :rules="[{ required: true, message: '请填写新密码' }]"
        />
      </van-cell-group>
      
      <div style="margin: 30px 16px;">
        <van-button round block type="primary" native-type="submit">
          确认重置
        </van-button>
      </div>
    </van-form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import axios from 'axios'

const router = useRouter()
const form = ref({
  username: '',
  realname: '',
  newPassword: ''
})

const onClickLeft = () => router.back()

const onSubmit = async () => {
  try {
    const res = await axios.post('/api/auth/reset-password', form.value)
    if (res.data.code === 200) {
      showToast('密码重置成功，请重新登录')
      setTimeout(() => {
        router.replace('/login')
      }, 1500)
    } else {
      showToast(res.data.msg || '重置失败')
    }
  } catch (error) {
    showToast('服务器错误')
  }
}
</script>

<style scoped>
.find-password-container {
  min-height: 100vh;
  background-color: #f7f8fa;
}
</style>
