<template>
  <div class="comment-manage">
    <el-card>
      <div class="header" style="margin-bottom: 20px;">
        <el-input 
          v-model="postIdQuery" 
          placeholder="按帖子ID搜索" 
          style="width: 250px; margin-right: 15px;" 
          clearable 
        />
        <el-button type="primary" @click="fetchComments">查询</el-button>
      </div>

      <el-table :data="tableData" border style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="评论ID" width="100" />
        <el-table-column prop="postId" label="关联帖子ID" width="120" />
        <el-table-column prop="userId" label="评论用户ID" width="120" />
        <el-table-column prop="content" label="评论内容" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'info' : 'success'">
              {{ scope.row.status === 1 ? '已删除' : '正常' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="发布时间" width="180">
          <template #default="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="scope">
            <el-popconfirm v-if="scope.row.status !== 1" title="确定要删除这条违规或垃圾评论吗？" @confirm="handleDelete(scope.row.id)">
              <template #reference>
                <el-button size="small" type="danger">删除</el-button>
              </template>
            </el-popconfirm>
            <span v-else class="disabled-action">已处理</span>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-container" style="margin-top: 20px; display: flex; justify-content: flex-end;">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../utils/request'

const tableData = ref([])
const loading = ref(false)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const postIdQuery = ref('')

const fetchComments = async () => {
  loading.value = true
  try {
    const params = {
      page: currentPage.value,
      size: pageSize.value
    }
    if (postIdQuery.value) {
      params.postId = postIdQuery.value
    }
    
    const res = await request.get('/admin/comments', { params })
    tableData.value = res.data.records || []
    total.value = res.data.total || 0
  } catch (error) {
    ElMessage.error('服务器错误')
  } finally {
    loading.value = false
  }
}

const handleDelete = async (id) => {
  try {
    await request.delete(`/admin/comment/${id}`)
    ElMessage.success('操作成功')
    fetchComments()
  } catch (error) {
    ElMessage.error('服务器错误')
  }
}

const handleSizeChange = (val) => {
  pageSize.value = val
  fetchComments()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  fetchComments()
}

const formatTime = (timeStr) => {
  if (!timeStr) return ''
  return new Date(timeStr).toLocaleString()
}

onMounted(() => {
  fetchComments()
})
</script>

<style scoped>
.comment-manage {
  width: 100%;
}
.disabled-action {
  color: #909399;
  font-size: 12px;
}
</style>
