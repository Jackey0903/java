<template>
  <div class="publish-container">
    <van-nav-bar title="发布美食" />
    
    <van-form @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          v-model="form.title"
          name="title"
          label="标题"
          placeholder="给你的发现起个响亮的名字"
          :rules="[{ required: true, message: '请填写标题' }]"
        />
        <van-field
          v-model="form.content"
          type="textarea"
          name="content"
          label="内容"
          placeholder="分享你的用餐体验..."
          rows="3"
          autosize
          :rules="[{ required: true, message: '请填写内容' }]"
        />
        
        <van-field name="uploader" label="图片上传">
          <template #input>
            <van-uploader v-model="fileList" multiple :max-count="3" />
          </template>
        </van-field>

        <van-field
          v-model="form.price"
          type="number"
          name="price"
          label="人均价格"
          placeholder="¥"
        />
        
        <van-field name="rate" label="评分">
          <template #input>
            <van-rate v-model="form.score" allow-half />
          </template>
        </van-field>

        <van-field
          v-model="form.location"
          name="location"
          label="具体位置"
          placeholder="例如: 一食堂二楼档口"
        />
      </van-cell-group>
      
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit">
          发布
        </van-button>
      </div>
    </van-form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { showToast } from 'vant'
import request from '../utils/request'

const router = useRouter()
const route = useRoute()
const fileList = ref([])
const form = ref({
    title: '',
    content: '',
    price: null,
    score: 5,
    location: '',
})

const isEdit = ref(false)

const loadPostData = async (id) => {
  try {
    const res = await request.get(`/post/${id}`)
    if (res.code === 200 && res.data) {
      const data = res.data
      form.value = {
        id: data.id,
        title: data.title || '',
        content: data.content || '',
        price: data.price,
        score: data.score || 5,
        location: data.location || '',
        images: data.images ? data.images.split(',') : []
      }
      if (form.value.images.length > 0) {
        fileList.value = form.value.images.map(url => ({ url }))
      }
    }
  } catch (e) {}
}

const onSubmit = async () => {
    // 简单模拟图片上传逻辑，真实项目应该先上传 fileList 中的文件并获取 URL
    if (fileList.value.length > 0) {
        // 这里只是为了演示走通流程，默认使用假图片或者占位图
        form.value.images = ['https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg'];
    }

    try {
        let res
        if (isEdit.value) {
            res = await request.put('/post/update', form.value)
        } else {
            res = await request.post('/post/create', form.value)
        }
        
        if (res.code === 200) {
            showToast(isEdit.value ? '修改成功！' : '发布成功！')
            router.back()
        } else {
            showToast(res.msg || '操作失败')
        }
    } catch(e) {}
}

onMounted(() => {
  if (route.query.id) {
    isEdit.value = true
    loadPostData(route.query.id)
  }
})
</script>

<style scoped>
.publish-container {
  background-color: #f7f8fa;
  min-height: 100vh;
}
</style>
