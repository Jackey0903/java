<template>
  <div class="home-container">
    <!-- 头部搜索与定位 -->
    <van-search v-model="keyword" placeholder="搜食堂、菜系、具体美食..." @search="onSearch" @clear="onSearch" />
    
    <!-- 轮播公告区域 -->
    <van-swipe class="my-swipe" :autoplay="3000" indicator-color="white" v-if="notices.length > 0">
      <van-swipe-item v-for="(item, index) in notices" :key="index">
        <van-image width="100%" height="150" :src="item.image || 'https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg'" fit="cover" />
      </van-swipe-item>
    </van-swipe>

    <!-- 顶部下拉筛选 -->
    <van-dropdown-menu sticky>
      <van-dropdown-item v-model="filterForm.canteenId" :options="canteenOptions" @change="onFilterChange" />
      <van-dropdown-item v-model="filterForm.dishId" :options="dishOptions" @change="onFilterChange" />
      <van-dropdown-item v-model="filterForm.flavorId" :options="flavorOptions" @change="onFilterChange" />
      <van-dropdown-item v-model="filterForm.sortBy" :options="sortOptions" @change="onFilterChange" />
    </van-dropdown-menu>

    <!-- 美食信息流列表 -->
    <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
      <van-list
        v-model:loading="loading"
        :finished="finished"
        finished-text="没有更多了"
        @load="onLoad"
      >
        <div class="posts-grid">
          <van-cell-group inset class="post-item" v-for="post in posts" :key="post.id" @click="$router.push(`/post/${post.id}`)">
            <van-card
              :price="post.price"
              :desc="post.location || '校园美食分享'"
              :title="post.title"
              :thumb="getFirstImage(post.images)"
            >
              <template #footer>
                 <div class="card-footer-stats">
                   <span><van-icon name="eye-o" /> {{ post.viewCount || 0 }}</span>
                   <span><van-icon name="good-job-o" /> {{ post.likeCount || 0 }}</span>
                   <span><van-icon name="chat-o" /> {{ post.commentCount || 0 }}</span>
                 </div>
              </template>
            </van-card>
          </van-cell-group>
        </div>
      </van-list>
    </van-pull-refresh>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../utils/request'

const keyword = ref('')
const filterForm = ref({
    canteenId: 0,
    dishId: 0,
    flavorId: 0,
    sortBy: 0
})

const canteenOptions = ref([{ text: '全部食堂', value: 0 }])
const dishOptions = ref([{ text: '全部菜系', value: 0 }])
const flavorOptions = ref([{ text: '口味不限', value: 0 }])
const sortOptions = ref([
    { text: '最新发布', value: 0 },
    { text: '价格最低', value: 1 },
    { text: '价格最高', value: 2 }
])
const notices = ref([])

const posts = ref([])
const loading = ref(false)
const finished = ref(false)
const refreshing = ref(false)

const page = ref(1)

const getFirstImage = (imagesStr) => {
    if(!imagesStr) return 'https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg';
    return imagesStr.split(',')[0]
}

const loadCategories = async () => {
    try {
        const res = await request.get('/category/list')
        if(res.code === 200) {
            const allCats = res.data || []
            canteenOptions.value = [{ text: '全部食堂', value: 0 }]
            dishOptions.value = [{ text: '全部菜系', value: 0 }]
            flavorOptions.value = [{ text: '口味不限', value: 0 }]
            allCats.forEach(cat => {
                if (cat.type === 0) canteenOptions.value.push({ text: cat.name, value: cat.id })
                else if (cat.type === 1) dishOptions.value.push({ text: cat.name, value: cat.id })
                else if (cat.type === 2) flavorOptions.value.push({ text: cat.name, value: cat.id })
            })
        }
    }catch(e){}
}

const loadNotices = async () => {
    try {
        const res = await request.get('/notice/list?type=2') // 只取轮播图类型
        if(res.code === 200) {
            notices.value = res.data
        }
    }catch(e){}
}

const loadPostsData = async () => {
    try {
        const res = await request.get('/post/page', {
            params: {
                page: page.value,
                size: 10,
                keyword: keyword.value.trim(),
                canteenId: filterForm.value.canteenId === 0 ? null : filterForm.value.canteenId,
                dishId: filterForm.value.dishId === 0 ? null : filterForm.value.dishId,
                flavorId: filterForm.value.flavorId === 0 ? null : filterForm.value.flavorId,
                sortBy: filterForm.value.sortBy
            }
        })
        if (res.code === 200) {
            const data = res.data.records
            if (refreshing.value) {
                posts.value = data
                refreshing.value = false
            } else {
                posts.value.push(...data)
            }
            
            loading.value = false
            if (data.length < 10) {
                finished.value = true
            } else {
                page.value++
            }
        }
    } catch(e) {
        loading.value = false
        refreshing.value = false
        finished.value = true
    }
}

const onSearch = () => {
    onRefresh()
}

const onFilterChange = () => {
    onRefresh()
}

const onLoad = () => {
   loadPostsData()
}

const onRefresh = () => {
  finished.value = false
  loading.value = true
  refreshing.value = true
  page.value = 1
  onLoad()
}

onMounted(() => {
    loadCategories()
    loadNotices()
})
</script>

<style scoped>
.my-swipe .van-swipe-item {
  color: #fff;
  font-size: 20px;
  text-align: center;
  background-color: #39a9ed;
}
.card-footer-stats {
    display: flex;
    gap: 15px;
    color: #999;
}
.posts-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
    gap: 15px;
    padding: 15px;
}
.post-item {
    margin: 0 !important;
    cursor: pointer;
    transition: all 0.3s ease;
}
.post-item:hover {
    transform: translateY(-3px);
    box-shadow: 0 6px 16px rgba(0,0,0,0.1);
}
</style>
