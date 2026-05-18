<template>
  <div class="category-manage">
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>分类管理</span>
              <el-button type="primary" size="small" @click="openCatDialog">新增分类</el-button>
            </div>
          </template>
          <el-table :data="categories" v-loading="catLoading" border>
            <el-table-column prop="id" label="ID" width="80" />
            <el-table-column prop="name" label="名称" />
            <el-table-column prop="type" label="类型">
                <template #default="scope">
                    {{ scope.row.type === 0 ? '食堂' : (scope.row.type === 1 ? '菜系' : '口味') }}
                </template>
            </el-table-column>
            <el-table-column prop="sort" label="排序" width="80" />
            <el-table-column label="操作" width="100">
              <template #default="scope">
                <el-button type="danger" size="small" @click="handleCatDelete(scope.row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>

      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>公告与轮播图管理</span>
              <el-button type="primary" size="small" @click="openNoticeDialog()">发布公告</el-button>
            </div>
          </template>
          <el-table :data="notices" v-loading="noticeLoading" border>
            <el-table-column prop="id" label="ID" width="60" />
            <el-table-column prop="title" label="标题" show-overflow-tooltip />
            <el-table-column prop="type" label="类型" width="100">
                <template #default="scope">
                    {{ scope.row.type === 0 ? '普通通知' : (scope.row.type === 1 ? '美食活动' : '首页轮播') }}
                </template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="90">
              <template #default="scope">
                <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
                  {{ scope.row.status === 1 ? '显示' : '隐藏' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="sort" label="排序" width="70" />
            <el-table-column label="操作" width="170">
              <template #default="scope">
                <el-button type="primary" size="small" @click="openNoticeDialog(scope.row)">编辑</el-button>
                <el-button type="danger" size="small" @click="handleNoticeDelete(scope.row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>

    <!-- 分类对话框 -->
    <el-dialog v-model="catDialogVisible" title="新增分类">
      <el-form :model="catForm">
        <el-form-item label="分类名称" label-width="80px">
          <el-input v-model="catForm.name" />
        </el-form-item>
        <el-form-item label="分类类型" label-width="80px">
          <el-select v-model="catForm.type" placeholder="请选择">
            <el-option label="食堂" :value="0" />
            <el-option label="菜系" :value="1" />
            <el-option label="口味" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item label="排序" label-width="80px">
          <el-input-number v-model="catForm.sort" :min="1" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="catDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitCat">确定</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 公告对话框 -->
    <el-dialog v-model="noticeDialogVisible" :title="noticeForm.id ? '编辑公告' : '发布公告'">
      <el-form :model="noticeForm">
        <el-form-item label="标题" label-width="80px">
          <el-input v-model="noticeForm.title" />
        </el-form-item>
        <el-form-item label="类型" label-width="80px">
          <el-select v-model="noticeForm.type" placeholder="请选择">
            <el-option label="普通通知" :value="0" />
            <el-option label="美食活动" :value="1" />
            <el-option label="首页轮播" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item label="内容" label-width="80px">
          <el-input v-model="noticeForm.content" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="图片链接" label-width="80px" v-if="noticeForm.type === 2">
          <el-input v-model="noticeForm.image" placeholder="轮播图请填入图片地址" />
        </el-form-item>
        <el-form-item label="排序" label-width="80px">
          <el-input-number v-model="noticeForm.sort" :min="0" />
        </el-form-item>
        <el-form-item label="状态" label-width="80px">
          <el-switch v-model="noticeForm.status" :active-value="1" :inactive-value="0" active-text="显示" inactive-text="隐藏" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="noticeDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitNotice">确定</el-button>
        </span>
      </template>
    </el-dialog>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

// Categories
const categories = ref([])
const catLoading = ref(false)
const catDialogVisible = ref(false)
const catForm = ref({ name: '', type: 0, sort: 1 })

const loadCategories = async () => {
    catLoading.value = true
    try {
        const res = await request.get('/category/list')
        categories.value = res.data || []
    } finally {
        catLoading.value = false
    }
}

const openCatDialog = () => {
    catForm.value = { name: '', type: 0, sort: 1 }
    catDialogVisible.value = true
}

const submitCat = async () => {
    try {
        const res = await request.post('/admin/category/add', catForm.value)
        if(res.code === 200) {
            ElMessage.success('添加成功')
            catDialogVisible.value = false
            loadCategories()
        }
    }catch(e){}
}

const handleCatDelete = (row) => {
    ElMessageBox.confirm('确定删除该分类?', '提示').then(async () => {
        const res = await request.delete(`/admin/category/${row.id}`)
        if(res.code === 200) {
            ElMessage.success('删除成功')
            loadCategories()
        }
    }).catch(()=>{})
}

// Notices
const notices = ref([])
const noticeLoading = ref(false)
const noticeDialogVisible = ref(false)
const noticeForm = ref({ id: null, title: '', content: '', type: 0, image: '', status: 1, sort: 1 })

const loadNotices = async () => {
     noticeLoading.value = true
    try {
        const res = await request.get('/notice/admin/list')
        notices.value = res.data || []
    } finally {
        noticeLoading.value = false
    }
}

const openNoticeDialog = (row) => {
    noticeForm.value = row
        ? { ...row }
        : { id: null, title: '', content: '', type: 0, image: '', status: 1, sort: 1 }
    noticeDialogVisible.value = true
}

const submitNotice = async () => {
    try {
        const payload = { ...noticeForm.value }
        if (payload.type !== 2) {
            payload.image = ''
        }
        const res = payload.id
            ? await request.put('/notice/update', payload)
            : await request.post('/notice/add', payload)
        if(res.code === 200) {
            ElMessage.success(payload.id ? '修改成功' : '发布成功')
            noticeDialogVisible.value = false
            loadNotices()
        }
    }catch(e){}
}

const handleNoticeDelete = (row) => {
     ElMessageBox.confirm('确定删除该公告?', '提示').then(async () => {
        const res = await request.delete(`/notice/${row.id}`)
        if(res.code === 200) {
            ElMessage.success('删除成功')
            loadNotices()
        }
    }).catch(()=>{})
}

onMounted(() => {
    loadCategories()
    loadNotices()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
