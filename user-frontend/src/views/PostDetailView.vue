<template>
  <div class="detail-container">
    <van-nav-bar
      title="美食详情"
      left-text="返回"
      left-arrow
      @click-left="onClickLeft"
    />
    
    <div v-if="post" class="content inner-container">
      <van-swipe class="my-swipe" :autoplay="3000" indicator-color="white" v-if="images.length > 0" style="border-radius: 8px;">
        <van-swipe-item v-for="(img, index) in images" :key="index">
          <van-image width="100%" height="400" :src="img" fit="cover" />
        </van-swipe-item>
      </van-swipe>

      <div class="info-section">
        <h2>{{ post.title }}</h2>
        <div class="meta">
          <span class="price" v-if="post.price">¥{{ post.price }}</span>
          <van-rate v-model="post.score" readonly allow-half size="14" />
        </div>
        <div class="location">
          <van-icon name="location-o" /> {{ post.location || '食堂待定' }}
        </div>
        <van-divider />
        <div class="desc">{{ post.content }}</div>
      </div>
      
      <!-- 评论区伪代码，简化实现 -->
      <div class="comments-section">
          <h3>评论区 ({{ comments.length }})</h3>
          <div v-if="comments.length > 0">
              <div class="comment-item" v-for="c in comments" :key="c.id">
                  <div class="comment-main">
                    <span class="user">用户 {{ c.userId }}:</span>
                    <span class="text">{{ c.content }}</span>
                  </div>
                  <van-button
                    v-if="currentUserId === c.userId"
                    size="mini"
                    type="danger"
                    plain
                    @click="deleteComment(c.id)"
                  >
                    删除
                  </van-button>
              </div>
          </div>
          <div v-else class="empty-comment">暂无评论，快来抢沙发吧~</div>
      </div>
    </div>
    
    <div v-else class="loading">
        <van-loading type="spinner" /> 加载中...
    </div>

    <!-- 底部操作栏 -->
    <van-action-bar v-if="post">
      <van-action-bar-icon icon="chat-o" text="评论" @click="showCommentPopup = true" />
      <van-action-bar-icon 
        :icon="isLiked ? 'good-job' : 'good-job-o'" 
        :text="isLiked ? '已赞' : '点赞'" 
        :color="isLiked ? '#ee0a24' : ''" 
        @click="toggleLike" 
      />
      <van-action-bar-icon 
        :icon="isCollected ? 'star' : 'star-o'" 
        :text="isCollected ? '已收藏' : '收藏'" 
        :color="isCollected ? '#ff5000' : ''" 
        @click="toggleCollect" 
      />
    </van-action-bar>

    <van-popup v-model:show="showCommentPopup" position="bottom" :style="{ padding: '16px', maxWidth: '800px', margin: '0 auto', left: 0, right: 0 }">
        <van-field
            v-model="newComment"
            rows="2"
            autosize
            type="textarea"
            placeholder="写下你的评论..."
        />
        <van-button type="primary" block style="margin-top: 10px;" @click="submitComment">发送评论</van-button>
    </van-popup>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { showConfirmDialog, showToast } from 'vant'
import request from '../utils/request'

const route = useRoute()
const router = useRouter()
const post = ref(null)
const comments = ref([])

const isLiked = ref(false)
const isCollected = ref(false)
const showCommentPopup = ref(false)
const newComment = ref('')

const currentUserId = computed(() => {
    const token = localStorage.getItem('token')
    if (!token) return null
    try {
        const base64 = token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/')
        const payload = JSON.parse(window.atob(base64))
        return Number(payload.userId)
    } catch (e) {
        return null
    }
})

const images = computed(() => {
    if(!post.value || !post.value.images) return ['https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg']
    return post.value.images.split(',')
})

const onClickLeft = () => {
    router.back()
}

const loadPostData = async () => {
    try {
        const id = route.params.id
        const res = await request.get(`/post/${id}`)
        if(res.code === 200) {
            post.value = res.data
        }
    }catch(e){}
}

const loadComments = async () => {
     try {
        const id = route.params.id
        const res = await request.get(`/interaction/comments/${id}`)
        if(res.code === 200) {
            comments.value = res.data
        }
    }catch(e){}
}

const toggleLike = async () => {
    try {
        const id = route.params.id
        const res = await request.post(`/interaction/like/${id}`)
        if(res.code === 200) {
            isLiked.value = !isLiked.value
            post.value.likeCount = isLiked.value ? post.value.likeCount + 1 : post.value.likeCount - 1
        }
    }catch(e){}
}

const toggleCollect = async () => {
    try {
        const id = route.params.id
        const res = await request.post(`/interaction/collect/${id}`)
        if(res.code === 200) {
            isCollected.value = !isCollected.value
            post.value.collectCount = isCollected.value ? post.value.collectCount + 1 : post.value.collectCount - 1
            showToast(isCollected.value ? '已收藏' : '已取消收藏')
        }
    }catch(e){}
}

const submitComment = async () => {
    if(!newComment.value.trim()){
        showToast('评论不能为空')
        return
    }
    try {
        const id = route.params.id
        const res = await request.post(`/interaction/comment/add`, {
            postId: id,
            content: newComment.value
        })
        if(res.code === 200) {
            showToast('评论成功')
            showCommentPopup.value = false
            newComment.value = ''
            loadComments() // 重新加载评论
            post.value.commentCount++
        }
    }catch(e){}
}

const deleteComment = async (commentId) => {
    try {
        await showConfirmDialog({
            title: '删除评论',
            message: '确认删除这条评论吗？'
        })
        const res = await request.delete(`/interaction/comment/${commentId}`)
        if (res.code === 200) {
            showToast('删除成功')
            comments.value = comments.value.filter(item => item.id !== commentId)
            post.value.commentCount = Math.max(0, (post.value.commentCount || 0) - 1)
        }
    } catch (e) {}
}

onMounted(() => {
    loadPostData()
    loadComments()
})
</script>

<style scoped>
.detail-container {
    padding-bottom: 50px;
    background-color: transparent;
    min-height: 100vh;
}
.inner-container {
    width: 100%;
    background: transparent;
    min-height: calc(100vh - 46px - 50px);
}
.info-section {
    padding: 20px;
    background: #fff;
    border-radius: 8px;
    margin-top: 20px;
}
.info-section h2 {
    margin: 0 0 10px 0;
    font-size: 20px;
}
.meta {
    display: flex;
    align-items: center;
    gap: 10px;
    margin-bottom: 10px;
}
.price {
    color: #ee0a24;
    font-size: 18px;
    font-weight: bold;
}
.location {
    color: #666;
    font-size: 14px;
}
.desc {
    color: #333;
    line-height: 1.6;
    margin-top: 10px;
}
.comments-section {
    margin-top: 20px;
    background: #fff;
    padding: 16px;
    border-radius: 8px;
}
.comment-item {
    padding: 10px 0;
    border-bottom: 1px solid #eee;
    display: flex;
    align-items: center;
    justify-content: space-between;
    gap: 12px;
}
.comment-main {
    min-width: 0;
    flex: 1;
}
.comment-item .user {
    font-weight: bold;
    color: #1989fa;
    margin-right: 8px;
}
.empty-comment {
    text-align: center;
    color: #999;
    padding: 20px 0;
}
.loading {
    display: flex;
    justify-content: center;
    align-items: center;
    height: 300px;
}
</style>
