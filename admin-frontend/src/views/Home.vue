<template>
  <div class="home-container">
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card shadow="hover" class="stat-card blue">
          <div class="stat-title">总用户数</div>
          <div class="stat-value">{{ stats.totalUsers }}</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover" class="stat-card green">
          <div class="stat-title">美食帖子总数</div>
          <div class="stat-value">{{ stats.totalPosts }}</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover" class="stat-card orange">
          <div class="stat-title">待审核帖子</div>
          <div class="stat-value">{{ stats.pendingPosts }}</div>
        </el-card>
      </el-col>
    </el-row>
    
    <div style="margin-top: 20px;">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-card>
                <template #header>
                  <div class="card-header">
                    <span>快速看板说明</span>
                  </div>
                </template>
                <p>欢迎来到校园美食交流后台管理系统。在这里您可以进行：</p>
                <ul>
                    <li>用户账号管理，封禁违规账号</li>
                    <li>美食帖子内容的审核以及上下架管理</li>
                    <li>全局美食分类参数配置与主页轮播公告管理</li>
                </ul>
            </el-card>
          </el-col>
          <el-col :span="12">
             <el-card>
                <template #header>
                  <div class="card-header">
                    <span>热门美食排行 (Top 10)</span>
                  </div>
                </template>
                <el-table :data="stats.hotPosts" size="small" border>
                   <el-table-column prop="title" label="美食名称" show-overflow-tooltip />
                   <el-table-column prop="viewCount" label="浏览量" width="80" />
                   <el-table-column prop="likeCount" label="点赞数" width="80" />
                </el-table>
             </el-card>
          </el-col>
        </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../utils/request'

const stats = ref({
    totalUsers: 0,
    totalPosts: 0,
    pendingPosts: 0,
    hotPosts: []
})

const getStats = async () => {
    try {
        const res = await request.get('/dashboard/stats')
        if(res.code === 200) {
            stats.value = res.data
        }
    }catch(e){}
}

onMounted(() => {
    getStats()
})
</script>

<style scoped>
.stat-card {
  color: #fff;
  border: none;
}
.stat-card.blue { background-color: #aeb5d6; } /* Morandi Blue */
.stat-card.green { background-color: #b0c4b1; } /* Morandi Green */
.stat-card.orange { background-color: #e5d0b1; color: #5c5c5c; } /* Morandi Orange */

.stat-title {
  font-size: 14px;
  margin-bottom: 10px;
  opacity: 0.9;
}
.stat-value {
  font-size: 30px;
  font-weight: bold;
}
</style>
