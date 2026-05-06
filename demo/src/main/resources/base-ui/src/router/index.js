import Vue from 'vue';
import Router from 'vue-router';
// 启用路由
Vue.use(Router);

import Home from '@/views/home/index';
import Login from '@/views/login/index';


export default new Router({
    routes: [
        {
            path: '/',
            name: '',
            component: Home,
            hidden: true
        },
        {
            path: '/login',
            component: Login,
            hidden: true
        },
    ]
})
