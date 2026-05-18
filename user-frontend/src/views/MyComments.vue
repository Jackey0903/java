<template>
  <div class="my-comments-container">
    <van-nav-bar
      title="我的评论"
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
        <div v-for="comment in list" :key="comment.id" class="comment-card" @click="goToDetail(comment.postId)">
          <p class="comment-content">{{ comment.content }}</p>
          <div class="comment-footer">
            <span class="time">{{ formatDate(comment.createTime) }}</span>
            <span class="action">查看原文 ></span>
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
    return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}`
}

const onLoad = async () => {
  try {
    if (refreshing.value) {
      list.value = []
      refreshing.value = false
    }
    const res = await request.get('/interaction/my/comments')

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

const goToDetail = (postId) => {
  router.push(`/post/${postId}`)
}
</script>

<style scoped>
.my-comments-container {
  min-height: 100vh;
  background-color: #f7f8fa;
}
.comment-card {
  background: white;
  margin: 10px;
  padding: 15px;
  border-radius: 8px;
}
.comment-content {
  color: #333;
  font-size: 15px;
  margin: 0 0 10px 0;
  line-height: 1.5;
}
.comment-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.time {
  color: #999;
  font-size: 12px;
}
.action {
  color: #1989fa;
  font-size: 12px;
}
</style>
