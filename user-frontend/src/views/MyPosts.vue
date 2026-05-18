<template>
  <div class="my-posts-container">
    <van-nav-bar
      title="我的发布"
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
        <div class="posts-grid">
          <div v-for="post in list" :key="post.id" class="post-card">
            <div class="post-header">
              <h3>{{ post.title }}</h3>
              <span class="status-tag" :class="statusClass(post.status)">
                {{ statusText(post.status) }}
              </span>
            </div>
            <p class="post-content">{{ post.content }}</p>
            <div class="post-footer">
              <span class="time">{{ formatDate(post.createTime) }}</span>
              <div class="actions">
                <van-button size="small" type="primary" style="margin-right: 10px;" @click="editPost(post.id)">编辑</van-button>
                <van-button size="small" type="danger" @click="deletePost(post.id)">删除</van-button>
              </div>
            </div>
          </div>
        </div>
      </van-list>
    </van-pull-refresh>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { showToast, showConfirmDialog } from 'vant'
import request from '../utils/request'

const router = useRouter()
const list = ref([])
const loading = ref(false)
const finished = ref(false)
const refreshing = ref(false)
const page = ref(1)

const onClickLeft = () => router.back()

const statusText = (status) => {
  if (status === 0) return '待审核'
  if (status === 1) return '已发布'
  if (status === 2) return '已违规下架'
  return '未知'
}

const statusClass = (status) => {
  if (status === 0) return 'warning'
  if (status === 1) return 'success'
  if (status === 2) return 'danger'
  return ''
}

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
    const res = await request.get('/post/my', {
      params: { page: page.value, size: 10 }
    })

    if (res.code === 200) {
      const records = res.data.records || []
      list.value.push(...records)

      if (list.value.length >= res.data.total || records.length === 0) {
        finished.value = true
      } else {
        page.value++
      }
    } else {
      showToast(res.msg || '加载失败')
      finished.value = true
    }
  } catch (error) {
    showToast('加载失败')
    finished.value = true
  } finally {
    loading.value = false
  }
}

const onRefresh = () => {
  finished.value = false
  loading.value = true
  page.value = 1
  onLoad()
}

const editPost = (id) => {
  router.push(`/publish?id=${id}`)
}

const deletePost = (ids) => {
  showConfirmDialog({
    title: '提示',
    message: '确认删除这条发布吗？',
  }).then(async () => {
    try {
      const res = await request.delete(`/post/${ids}`)
      if (res.code === 200) {
        showToast('删除成功')
        onRefresh()
      } else {
        showToast(res.msg || '删除失败')
      }
    } catch {
      showToast('删除失败')
    }
  }).catch(() => {})
}
</script>

<style scoped>
.my-posts-container {
  min-height: 100vh;
  background-color: #f7f8fa;
}
.posts-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 15px;
  padding: 15px;
}
.post-card {
  background: white;
  margin: 0;
  padding: 15px;
  border-radius: 8px;
  transition: all 0.3s ease;
}
.post-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 6px 16px rgba(0,0,0,0.1);
}
.post-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.post-header h3 {
  margin: 0;
  font-size: 16px;
}
.status-tag {
  font-size: 12px;
  padding: 2px 6px;
  border-radius: 4px;
}
.status-tag.warning { color: #ed6a0c; background: #fffbe8; }
.status-tag.success { color: #07c160; background: #e8f9f0; }
.status-tag.danger { color: #ee0a24; background: #fdebee; }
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
  border-top: 1px solid #eee;
  padding-top: 10px;
}
.post-footer .time {
  color: #999;
  font-size: 12px;
}
</style>
