import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: '/',
            redirect: '/login'
        },
        {
            path: '/login',
            name: 'login',
            component: () => import('../views/Login.vue')
        },
        {
            path: '/layout',
            component: () => import('../layout/index.vue'),
            children: [
                {
                    path: '/home',
                    name: 'home',
                    component: () => import('../views/Home.vue'),
                    meta: { title: '控制台大盘' }
                },
                {
                    path: '/user',
                    name: 'user',
                    component: () => import('../views/UserManage.vue'),
                    meta: { title: '用户管理' }
                },
                {
                    path: '/post',
                    name: 'post',
                    component: () => import('../views/PostManage.vue'),
                    meta: { title: '美食帖子审核' }
                },
                {
                    path: '/category',
                    name: 'category',
                    component: () => import('../views/CategoryManage.vue'),
                    meta: { title: '分类与公告管理' }
                },
                {
                    path: '/comment',
                    name: 'comment',
                    component: () => import('../views/CommentManage.vue'),
                    meta: { title: '评论管理' }
                }
            ]
        }
    ]
})

router.beforeEach((to, from, next) => {
    const token = localStorage.getItem('admin_token')
    if (to.path !== '/login' && !token) {
        next('/login')
    } else {
        next()
    }
})

export default router
