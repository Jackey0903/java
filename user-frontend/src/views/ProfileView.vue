<template>
  <div class="profile-container">
    <div class="inner-wrap">
      <div class="header">
        <van-image
          round
          width="5rem"
          height="5rem"
          src="https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg"
        />
        <div class="user-info">
          <h3>{{ username }}</h3>
          <p>校园美食探索者</p>
        </div>
      </div>
      
      <van-cell-group inset style="margin-top: 20px;">
        <van-cell title="我的发布" is-link icon="records" to="/profile/posts" />
        <van-cell title="我的收藏" is-link icon="star-o" to="/profile/collects" />
        <van-cell title="我的评论" is-link icon="comment-o" to="/profile/comments" />
      </van-cell-group>
      
      <van-cell-group inset style="margin-top: 20px;">
        <van-cell title="个人设置" is-link icon="setting-o" to="/profile/edit" />
        <van-cell title="退出登录" is-link icon="close" @click="logout" />
      </van-cell-group>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import request from '../utils/request'

const router = useRouter()
const userStore = useUserStore()
const username = ref('加载中...')

const logout = () => {
    userStore.logout()
    router.replace('/login')
}

onMounted(async () => {
    try {
        const res = await request.get('/user/info')
        if (res.code === 200) {
            username.value = res.data.username || '同学'
        }
    } catch {
        username.value = '同学'
    }
})
</script>

<style scoped>
.profile-container {
  min-height: 100vh;
  background-color: transparent;
}
.inner-wrap {
  width: 100%;
}
.header {
  background-color: transparent;
  padding: 10px 36px 20px;
  display: flex;
  align-items: center;
}
.user-info {
  margin-left: 20px;
}
.user-info h3 {
  margin: 0;
  font-size: 20px;
}
.user-info p {
  margin: 5px 0 0;
  color: #999;
  font-size: 14px;
}
</style>
