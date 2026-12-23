本项目用于实验三 Git 协作与持续集成演示，前后端通过 RESTful API 联调。

## 项目结构
- `lab`：Spring Boot 后端（Maven），提供 `/api/users` RESTful 接口
- `lab-frontend`：Vue 3 + Vite + Axios 前端

## 本地运行
```powershell
mvn spring-boot:run
cd lab-frontend
npm install
npm run dev