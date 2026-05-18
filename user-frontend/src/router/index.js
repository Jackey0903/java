import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: '/',
            redirect: '/home'
        },
        {
            path: '/login',
            name: 'login',
            component: () => import('../views/LoginView.vue'),
            meta: { title: '登录' }
        },
        {
            path: '/register',
            name: 'register',
            component: () => import('../views/RegisterView.vue'),
            meta: { title: '注册' }
        },
        {
            path: '/post/:id',
            name: 'postDetail',
            component: () => import('../views/PostDetailView.vue'),
            meta: { title: '美食详情' }
        },
        {
            path: '/find-password',
            name: 'findPassword',
            component: () => import('../views/FindPassword.vue'),
            meta: { title: '找回密码' }
        },
        {
            path: '/profile/posts',
            name: 'myPosts',
            component: () => import('../views/MyPosts.vue'),
            meta: { title: '我的发布', requiresAuth: true }
        },
        {
            path: '/profile/collects',
            name: 'myCollects',
            component: () => import('../views/MyCollects.vue'),
            meta: { title: '我的收藏', requiresAuth: true }
        },
        {
            path: '/profile/comments',
            name: 'myComments',
            component: () => import('../views/MyComments.vue'),
            meta: { title: '我的评论', requiresAuth: true }
        },
        {
            path: '/profile/edit',
            name: 'editProfile',
            component: () => import('../views/EditProfile.vue'),
            meta: { title: '个人设置', requiresAuth: true }
        },
        {
            path: '/layout',
            name: 'layout',
            component: () => import('../views/Layout.vue'),
            children: [
                {
                    path: '/home',
                    name: 'home',
                    component: () => import('../views/HomeView.vue'),
                    meta: { title: '发现' }
                },
                {
                    path: '/publish',
                    name: 'publish',
                    component: () => import('../views/PublishView.vue'),
                    meta: { title: '发布', requiresAuth: true }
                },
                {
                    path: '/profile',
                    name: 'profile',
                    component: () => import('../views/ProfileView.vue'),
                    meta: { title: '我的', requiresAuth: true }
                }
            ]
        }
    ]
})

router.beforeEach((to, from, next) => {
    document.title = to.meta.title ? `${to.meta.title} - 校园美食` : '校园美食交流'

    if (to.meta.requiresAuth && !localStorage.getItem('token')) {
        next('/login')
    } else {
        next()
    }
})

export default router
