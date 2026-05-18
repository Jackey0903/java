<template>
  <div class="my-collects-container">
    <van-nav-bar
      title="我的收藏"
      left-arrow
      @click-left="onClickLeft"
    />
    <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
      <van-list
        v-model:loading="loading"
        :finished="finished"
        finished-text="没有更多了"
        @load="onLoad"
      >
        <div v-for="post in list" :key="post.id" class="post-card" @click="goToDetail(post.id)">
          <div class="post-header">
            <h3>{{ post.title }}</h3>
          </div>
          <p class="post-content">{{ post.content }}</p>
          <div class="post-footer">
            <span class="price">¥{{ post.price }}</span>
            <span class="time">{{ formatDate(post.createTime) }}</span>
          </div>
        </div>
      </van-list>
    </van-pull-refresh>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import request from '../utils/request'

const router = useRouter()
const list = ref([])
const loading = ref(false)
const finished = ref(false)
const refreshing = ref(false)

const onClickLeft = () => router.back()

const formatDate = (dateString) => {
    if (!dateString) return ''
    const date = new Date(dateString)
    return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`
}

const onLoad = async () => {
  try {
    if (refreshing.value) {
      list.value = []
      refreshing.value = false
    }
    const res = await request.get('/interaction/my/collects')

    if (res.code === 200) {
      list.value = res.data || []
    } else {
      showToast(res.msg || '加载失败')
    }
  } catch (error) {
    showToast('加载失败')
  } finally {
    loading.value = false
    finished.value = true // 因为是不分页的接口
  }
}

const onRefresh = () => {
  finished.value = false
  loading.value = true
  onLoad()
}

const goToDetail = (id) => {
  router.push(`/post/${id}`)
}
</script>

<style scoped>
.my-collects-container {
  min-height: 100vh;
  background-color: #f7f8fa;
}
.post-card {
  background: white;
  margin: 10px;
  padding: 15px;
  border-radius: 8px;
}
.post-header h3 {
  margin: 0;
  font-size: 16px;
}
.post-content {
  color: #666;
  font-size: 14px;
  margin: 10px 0;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
  line-clamp: 2;
  overflow: hidden;
}
.post-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.price {
  color: #ee0a24;
  font-weight: bold;
}
.time {
  color: #999;
  font-size: 12px;
}
</style>
