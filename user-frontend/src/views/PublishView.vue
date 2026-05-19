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
            <van-uploader
              v-model="fileList"
              multiple
              :max-count="3"
              accept="image/*"
              :after-read="uploadImages"
            />
          </template>
        </van-field>

        <van-field
          v-model="canteenText"
          is-link
          readonly
          name="canteenId"
          label="所属食堂"
          placeholder="请选择食堂"
          :rules="[{ required: true, message: '请选择食堂' }]"
          @click="showCanteenPicker = true"
        />
        <van-field
          v-model="dishText"
          is-link
          readonly
          name="dishId"
          label="菜系分类"
          placeholder="请选择菜系"
          :rules="[{ required: true, message: '请选择菜系' }]"
          @click="showDishPicker = true"
        />
        <van-field
          v-model="flavorText"
          is-link
          readonly
          name="flavorId"
          label="口味标签"
          placeholder="请选择口味"
          @click="showFlavorPicker = true"
        />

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

    <van-popup v-model:show="showCanteenPicker" position="bottom">
      <van-picker
        :columns="canteenOptions"
        @confirm="onCanteenConfirm"
        @cancel="showCanteenPicker = false"
      />
    </van-popup>
    <van-popup v-model:show="showDishPicker" position="bottom">
      <van-picker
        :columns="dishOptions"
        @confirm="onDishConfirm"
        @cancel="showDishPicker = false"
      />
    </van-popup>
    <van-popup v-model:show="showFlavorPicker" position="bottom">
      <van-picker
        :columns="flavorOptions"
        @confirm="onFlavorConfirm"
        @cancel="showFlavorPicker = false"
      />
    </van-popup>
  </div>
</template>

<script setup>
import { computed, ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { showToast } from 'vant'
import request from '../utils/request'

const router = useRouter()
const route = useRoute()
const fileList = ref([])
const form = ref({
    title: '',
    content: '',
    images: [],
    canteenId: null,
    dishId: null,
    flavorId: null,
    price: null,
    score: 5,
    location: '',
})

const isEdit = ref(false)
const canteenOptions = ref([])
const dishOptions = ref([])
const flavorOptions = ref([])
const showCanteenPicker = ref(false)
const showDishPicker = ref(false)
const showFlavorPicker = ref(false)

const findOptionText = (options, value) => options.find(item => item.value === value)?.text || ''
const canteenText = computed(() => findOptionText(canteenOptions.value, form.value.canteenId))
const dishText = computed(() => findOptionText(dishOptions.value, form.value.dishId))
const flavorText = computed(() => findOptionText(flavorOptions.value, form.value.flavorId))

const loadCategories = async () => {
  try {
    const res = await request.get('/category/list')
    if (res.code === 200) {
      const allCats = res.data || []
      canteenOptions.value = allCats.filter(cat => cat.type === 0).map(cat => ({ text: cat.name, value: cat.id }))
      dishOptions.value = allCats.filter(cat => cat.type === 1).map(cat => ({ text: cat.name, value: cat.id }))
      flavorOptions.value = allCats.filter(cat => cat.type === 2).map(cat => ({ text: cat.name, value: cat.id }))
    }
  } catch (e) {}
}

const onCanteenConfirm = ({ selectedOptions }) => {
  form.value.canteenId = selectedOptions[0].value
  showCanteenPicker.value = false
}

const onDishConfirm = ({ selectedOptions }) => {
  form.value.dishId = selectedOptions[0].value
  showDishPicker.value = false
}

const onFlavorConfirm = ({ selectedOptions }) => {
  form.value.flavorId = selectedOptions[0].value
  showFlavorPicker.value = false
}

const loadPostData = async (id) => {
  try {
    const res = await request.get(`/post/${id}`)
    if (res.code === 200 && res.data) {
      const data = res.data
      form.value = {
        id: data.id,
        title: data.title || '',
        content: data.content || '',
        images: data.images ? data.images.split(',').filter(Boolean) : [],
        canteenId: data.canteenId || null,
        dishId: data.dishId || null,
        flavorId: data.flavorId || null,
        price: data.price,
        score: data.score || 5,
        location: data.location || ''
      }
      if (form.value.images.length > 0) {
        fileList.value = form.value.images.map(url => ({ url, status: 'done' }))
      }
    }
  } catch (e) {}
}

const uploadImages = async (items) => {
    const pendingItems = Array.isArray(items) ? items : [items]
    for (const item of pendingItems) {
        if (!item.file) continue
        item.status = 'uploading'
        item.message = '上传中...'
        const formData = new FormData()
        formData.append('file', item.file)
        try {
            const res = await request.post('/post/upload-image', formData, {
                headers: { 'Content-Type': 'multipart/form-data' }
            })
            item.url = res.data.url
            item.status = 'done'
            item.message = ''
        } catch (e) {
            item.status = 'failed'
            item.message = '上传失败'
        }
    }
}

const onSubmit = async () => {
    if (fileList.value.some(item => item.status === 'uploading')) {
        showToast('图片还在上传，请稍后')
        return
    }
    if (fileList.value.some(item => item.status === 'failed')) {
        showToast('有图片上传失败，请删除后重试')
        return
    }

    form.value.images = fileList.value.map(item => item.url).filter(Boolean)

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
  loadCategories()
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
