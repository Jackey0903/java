<template>
  <div class="register-container">
    <div class="logo">注册新账号</div>
    <van-form @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          v-model="form.username"
          name="username"
          label="用户名"
          placeholder="用户名(唯一)"
          :rules="[{ required: true, message: '请填写用户名' }]"
        />
        <van-field
          v-model="form.password"
          type="password"
          name="password"
          label="密码"
          placeholder="密码"
          :rules="[{ required: true, message: '请填写密码' }]"
        />
        <van-field
          v-model="form.realname"
          name="realname"
          label="真实姓名"
          placeholder="真实姓名"
          :rules="[{ required: true, message: '请填写真实姓名' }]"
        />
      </van-cell-group>
      
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit">
          注册
        </van-button>
      </div>
      <div class="extra-actions">
        <span @click="$router.push('/login')">已有账号？去登录</span>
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
const form = ref({
    username: '',
    password: '',
    realname: '',
})

const onSubmit = async () => {
    if(form.value.password.length < 6) {
        showToast("密码长度不能少于6位")
        return;
    }
    
  try {
    const res = await request.post('/auth/register', form.value)
    if(res.code === 200) {
        showToast('注册成功，请登录')
        router.push('/login')
    }
  } catch (error) {
    console.error(error)
  }
};
</script>

<style scoped>
.register-container {
  padding-top: 80px;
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
