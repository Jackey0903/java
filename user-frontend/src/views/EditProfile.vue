<template>
  <div class="edit-profile-container">
    <van-nav-bar
      title="个人设置"
      left-arrow
      @click-left="onClickLeft"
    />
    
    <van-form @submit="onSubmit" style="margin-top: 20px;">
      <van-cell-group inset>
        <van-field
          v-model="form.username"
          name="username"
          label="用户名"
          readonly
        />
        <van-field
          v-model="form.realname"
          name="realname"
          label="真实姓名"
          placeholder="请输入真实姓名"
          :rules="[{ required: true, message: '请填写真实姓名' }]"
        />
        <van-field
          v-model="form.phone"
          name="phone"
          label="手机号码"
          placeholder="请输入手机号"
        />
        <van-field
          v-model="form.email"
          name="email"
          label="电子邮箱"
          placeholder="请输入电子邮箱"
        />
      </van-cell-group>
      <div style="margin: 30px 16px;">
        <van-button round block type="primary" native-type="submit">
          保存修改
        </van-button>
      </div>
    </van-form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import request from '../utils/request'

const router = useRouter()
const form = ref({
  username: '',
  realname: '',
  phone: '',
  email: ''
})

const onClickLeft = () => router.back()

const fetchUserInfo = async () => {
  try {
    const res = await request.get('/user/info')
    if (res.code === 200) {
      form.value = {
        username: res.data.username || '',
        realname: res.data.realname || '',
        phone: res.data.phone || '',
        email: res.data.email || ''
      }
    }
  } catch (error) {
    showToast('获取信息失败')
  }
}

const onSubmit = async () => {
  try {
    const res = await request.put('/user/update', form.value)
    if (res.code === 200) {
      showToast('修改成功')
      router.back()
    } else {
      showToast(res.msg || '修改失败')
    }
  } catch (error) {
    showToast('修改失败')
  }
}

onMounted(() => {
  fetchUserInfo()
})
</script>

<style scoped>
.edit-profile-container {
  min-height: 100vh;
  background-color: #f7f8fa;
}
</style>
