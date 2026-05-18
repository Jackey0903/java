<template>
  <div class="desktop-layout">
    <div class="sidebar">
      <div class="logo">校园美食前台</div>
      <div class="menu">
        <div class="menu-item" :class="{active: route.path === '/home' || route.path === '/'}" @click="router.push('/home')">
          <van-icon name="home-o" /> <span>首页发现</span>
        </div>
        <div class="menu-item" :class="{active: route.path === '/publish'}" @click="router.push('/publish')">
          <van-icon name="plus" /> <span>发布美食</span>
        </div>
        <div class="menu-item" :class="{active: route.path === '/profile' || route.path.startsWith('/profile/')}" @click="router.push('/profile')">
          <van-icon name="user-o" /> <span>个人中心</span>
        </div>
      </div>
    </div>
    
    <div class="main-wrapper">
      <div class="header">
        <div class="header-breadcrumb">
           <span style="font-weight:bold; color: #5c5c5c; font-size: 16px;">校园美食交流平台</span>
        </div>
        <div class="header-right">
          <span style="margin-right: 15px; font-size: 14px; color: #666;">同学，欢迎回来！</span>
          <van-image round width="32" height="32" src="https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg" @click="router.push('/profile')" style="cursor:pointer;" />
        </div>
      </div>
      
      <div class="content">
        <router-view class="page-content" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
</script>

<style scoped>
.desktop-layout {
  display: flex;
  height: 100vh;
  width: 100vw;
  overflow: hidden;
}
.sidebar {
  width: 200px;
  background-color: #838b9e; /* Morandi Theme from Admin */
  color: #fff;
  display: flex;
  flex-direction: column;
}
.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  font-size: 18px;
  font-weight: bold;
  background-color: #6a7187;
  letter-spacing: 1px;
}
.menu {
  flex: 1;
  padding-top: 10px;
}
.menu-item {
  padding: 15px 20px;
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s;
  font-size: 14px;
}
.menu-item .van-icon {
  margin-right: 10px;
  font-size: 18px;
}
.menu-item:hover {
  background-color: rgba(255,255,255,0.1);
}
.menu-item.active {
  background-color: #e5d0b1;
  color: #5c5c5c;
  border-left: 4px solid #fff;
}
.main-wrapper {
  flex: 1;
  display: flex;
  flex-direction: column;
  background-color: var(--van-background-2);
  overflow: hidden;
}
.header {
  height: 60px;
  background-color: #fff;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0,0,0,0.05);
  z-index: 10;
}
.header-right {
  display: flex;
  align-items: center;
}
.content {
  flex: 1;
  overflow-y: auto;
  padding: 20px; /* Provides edge gutters for full-width cards! */
}
.page-content {
  background-color: transparent;
  min-height: 100%;
}
</style>
