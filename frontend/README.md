# 校园综合服务预约系统 前端 README
## 项目简介
Vue2 + ElementUI 前后端分离项目，分学生、管理员两类角色，实现校园场地预约、访客申请、后台账号运维等业务，已完成接口对接适配。
前端端口：`localhost:8080`；后端接口前缀：`http://localhost:8080/api`

## 技术栈
Vue2、ElementUI、Vue Router、Axios、ESLint、Vuex

## 目录结构
front
├── node_modules # npm 依赖包
├── public # 静态资源
├── src
│ ├── api # 分模块接口封装
│ │ ├── comment.js
│ │ ├── evaluate.js
│ │ ├── notice.js
│ │ ├── reservation.js
│ │ ├── reserve.js
│ │ ├── service.js
│ │ └── user.js
│ ├── assets # 全局样式、图片
│ │ ├── global.css
│ │ └── logo.png
│ ├── components # 公共组件
│ │ └── HelloWorld.vue
│ ├── router # 路由 + 鉴权守卫
│ │ └── index.js
│ ├── store # Vuex 状态管理
│ │ └── index.js
│ ├── utils
│ │ └── request.js # axios 全局封装
│ ├── views
│ │ ├── admin # 管理员后台页面
│ │ │ ├── AdminLayout.vue
│ │ │ ├── commentManage.vue
│ │ │ ├── dataReport.vue
│ │ │ ├── orderManage.vue
│ │ │ ├── permissionManage.vue
│ │ │ ├── reserveAudit.vue
│ │ │ ├── resetPwd.vue
│ │ │ ├── serviceManage.vue
│ │ │ └── userImport.vue
│ │ ├── user # 学生端页面
│ │ │ ├── UserLayout.vue
│ │ │ ├── comment.vue
│ │ │ ├── home.vue
│ │ │ ├── myReserve.vue
│ │ │ ├── notice.vue
│ │ │ ├── profile.vue
│ │ │ ├── service.vue
│ │ │ ├── serviceDetail.vue
│ │ │ └── visitorApply.vue
│ │ ├── AboutView.vue
│ │ ├── HomeView.vue
│ │ └── LoginPage.vue # 登录页
│ ├── App.vue
│ └── main.js # 项目入口
├── .browserslistrc
├── .eslintrc.js
├── .gitignore
├── babel.config.js
├── jsconfig.json
├── package-lock.json
├── package.json
├── vue.config.js
└── README.md

## 接口约定
统一后端返回格式：
```json
{"code":200,"msg":"提示文案","data":{}}