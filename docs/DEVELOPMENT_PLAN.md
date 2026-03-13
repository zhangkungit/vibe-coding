# Simple Vibe Portfolio 开发计划

## 1. 项目目标

在本地完成一个 Vue 3 + Spring Boot 3 + H2 的前后端分离个人极简站，跑通以下完整链路：

`Vue 页面展示 -> Axios 请求接口 -> Spring Boot 接收处理 -> H2 内存数据库存储 -> 前端刷新展示`

最终交付成果：

- 一个可访问的 Vue3 单页应用
- 一个可运行的 Spring Boot 3 后端服务
- 一个可用的 H2 内存数据库和控制台
- 一个简短 README，说明启动和验证方式

## 2. 开发阶段规划

### 阶段一：项目初始化

目标：先把前后端基础工程搭起来，确保目录结构清晰、依赖完整。

任务：

1. 创建前端项目
   - 使用 Vite 初始化 Vue 3 项目
   - 安装 Tailwind CSS
   - 安装 Axios
2. 创建后端项目
   - 初始化 Spring Boot 3 + Maven 项目
   - 引入 Spring Web、Spring Data JPA、H2 Database、Lombok
3. 确认运行环境
   - Node.js / npm 或 pnpm
   - JDK 17+
   - Maven 3.8+

阶段产出：

- `frontend/` Vue 项目可启动
- `backend/` Spring Boot 项目可启动

### 阶段二：前端静态页面开发

目标：不接后端，先把界面做出来，建立页面结构和组件基础。

任务：

1. 实现首页 Hero 区域
2. 实现技能标签区域
3. 实现留言板 UI
4. 使用假数据渲染 3 条留言
5. 预留 API 调用逻辑位置

阶段产出：

- 页面视觉稿落地
- 前端基础交互完成
- 静态留言板可展示

### 阶段三：后端接口与数据库开发

目标：完成最小可用后端，支持留言查询和新增。

任务：

1. 定义实体类 `Message`
2. 创建 `MessageRepository`
3. 配置 H2 数据库与 H2 Console
4. 开发 REST API
   - `GET /api/messages`
   - `POST /api/messages`
5. 实现按创建时间倒序查询
6. 配置全局 CORS，允许 `http://localhost:5173`

阶段产出：

- 后端接口可被调用
- 数据可写入 H2 内存库
- H2 控制台可查看数据

### 阶段四：前后端联调

目标：把静态留言板替换成真实数据流。

任务：

1. 封装前端 API 请求
2. 页面加载时调用 `GET /api/messages`
3. 提交表单时调用 `POST /api/messages`
4. 提交成功后清空表单并刷新列表
5. 添加加载状态与错误提示

阶段产出：

- 留言可真实提交
- 列表可实时刷新
- 基础异常处理完成

### 阶段五：本地验证与文档整理

目标：确认项目完整可演示，并让别人能快速启动。

任务：

1. 启动后端 `mvn spring-boot:run`
2. 启动前端 `npm run dev`
3. 验证完整链路
4. 编写 README 启动说明与 H2 验证步骤

阶段产出：

- 项目本地可演示
- README 可指导他人启动验证

## 3. 推荐目录结构

```text
simple-vibe-portfolio/
├─ frontend/
│  ├─ src/
│  │  ├─ components/
│  │  ├─ services/
│  │  ├─ App.vue
│  │  └─ main.js
│  └─ package.json
├─ backend/
│  ├─ src/main/java/...
│  │  ├─ config/
│  │  ├─ controller/
│  │  ├─ dto/
│  │  ├─ entity/
│  │  └─ repository/
│  ├─ src/main/resources/
│  │  └─ application.properties
│  └─ pom.xml
└─ README.md
```

## 4. 开发优先级

建议按下面顺序推进：

1. 搭前后端空项目
2. 完成前端静态页面
3. 完成后端实体、仓库、接口、CORS
4. 接入 Axios 联调
5. 做本地验证与 README

## 5. 时间预估

- 项目初始化：0.5 天
- 前端静态页面：0.5 天
- 后端接口开发：0.5 天
- 前后端联调：0.5 天
- 验证与 README：0.5 天

总计：约 2 到 3 天

## 6. 风险点与注意事项

- CORS 是最容易卡住的点，后端必须允许 `5173` 端口访问
- H2 是内存数据库，后端重启后数据丢失属于正常现象
- Spring Boot 3 必须使用 Java 17+
- 前端若出现 `Network Error`，优先检查后端是否启动、接口地址是否正确、CORS 是否已配置

## 7. 验收标准

- 首页 Hero 区域和技能标签显示正常
- 留言板表单和留言列表显示正常
- 页面加载时能拉取真实留言数据
- 提交留言后能写入数据库并刷新列表
- H2 Console 中能查询到留言记录
- README 能指导独立启动与验证
