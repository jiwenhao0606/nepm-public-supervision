import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import 'font-awesome/css/font-awesome.min.css'

//vue路由守卫实现权限认证
router.beforeEach(function(to, from, next) {
    let supervisor = sessionStorage.getItem('supervisor');
    if (to.path == '/selectGrid' || to.path == '/selectAqi' || to.path == '/feedbackList') {
        if (supervisor == null) {
            next('/login');
            return;
        }
    }
    next();
});

const app = createApp(App)
app.use(router)
app.use(ElementPlus)
app.mount('#app')
