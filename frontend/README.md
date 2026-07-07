# No_cutting_in_line
Short-term course assignments
# 校园综合服务预约系统
## 项目模块
1. 前端：Vue2 + ElementUI，实现学生/管理员/超级管理员三角色页面
2. 后端：Java后端 + MySQL，5张数据表存储用户、服务、预约、评价、通知（后端代码后续上传至仓库server文件夹）

## 开发环境要求
1. Node.js 16.0 及以上版本
2. VS Code 代码编辑器
3. Vue2 CLI 脚手架项目

## 本地启动步骤
### 1. 后端启动（后端代码上传后执行）
1. 打开MySQL，执行 server/sql/init.sql 导入数据表
2. 修改后端数据库连接配置（账号、端口）
3. 启动后端服务，默认端口8080

### 2. 前端启动
1. cd frontend
2. npm install
3. 两种运行模式：
- 本地调试（无需后端）：登录页使用内置mock账号
- 联调后端：修改src/utils/request.js baseURL = http://localhost:8080/api
4. npm run serve 访问 http://localhost:8080/login

## 测试账号（本地调试模式）
- 校内学生：姓名`李明`，账号`2026001`，密码`123456`
- 系统管理员：姓名`管理员王`，账号`admin01`，密码`admin123`
- 超级管理员：姓名`超级管理员`，账号`super01`，密码`super123`

## 功能清单
1. 学生端：登录、首页服务卡片、校内服务预约、校外人员入校预约、我的预约、评价、通知、个人中心改密码
2. 管理员端：服务管理、预约审核、评价管理、数据可视化报表
3. 超级管理员：批量导入账号、重置密码、权限分配
