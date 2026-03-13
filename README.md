# Simple Vibe Portfolio

一个基于 Vue 3 + Spring Boot 3 + H2 的前后端分离极简个人站示例项目，用来演示从页面展示、接口请求到内存数据库写入的完整开发链路。

## 项目结构

```text
.
├─ frontend/    # Vue 3 + Vite + Tailwind CSS
├─ backend/     # Spring Boot 3 + Spring Data JPA + H2
└─ docs/        # 需求拆解与开发计划
```

## 开发计划

开发阶段、任务拆解和验收标准见：

- [docs/DEVELOPMENT_PLAN.md](D:\project\opensource\vibe-coding\docs\DEVELOPMENT_PLAN.md)

## 当前目标

按开发计划逐步完成以下能力：

1. 前端静态首页与留言板界面
2. 后端留言查询与新增接口
3. H2 内存数据库接入
4. 前后端联调与本地验证
