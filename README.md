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

## 技术栈

- 前端：Vue 3、Vite、Tailwind CSS、Axios
- 后端：Java 17+、Spring Boot 3、Spring Data JPA、H2
- 数据库：H2 内存数据库

## 本地启动

启动前请先确认：

- `java -version` 为 `17+`
- `node -v` 与 `npm -v` 可正常使用

如果你的终端默认还是 Java 8，可以先临时切到 JDK 17：

```powershell
$env:JAVA_HOME='C:\Users\DELL\.jdks\corretto-17.0.15'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
java -version
```

### 1. 启动后端

进入后端目录：

```powershell
cd D:\project\opensource\vibe-coding\backend
```

运行：

```powershell
mvn spring-boot:run
```

后端默认地址：

- `http://localhost:8080`
- H2 Console: `http://localhost:8080/h2-console`

H2 连接信息：

- JDBC URL: `jdbc:h2:mem:testdb`
- User Name: `sa`
- Password: 留空

### 2. 启动前端

进入前端目录：

```powershell
cd D:\project\opensource\vibe-coding\frontend
npm install
npm run dev
```

前端默认地址：

- `http://localhost:5173`

## 验证流程

1. 打开前端页面 `http://localhost:5173`
2. 填写昵称和留言内容并提交
3. 页面应提示发送成功，并刷新留言列表
4. 打开 H2 Console，登录后执行：

```sql
select * from messages order by create_time desc;
```

如果能查到刚提交的数据，说明前端请求、后端接口和 H2 内存库链路已经打通。

## 注意事项

- H2 使用的是内存模式，重启后端后数据会清空
- 如果前端报 `Network Error`，优先检查后端是否启动以及 CORS 配置
- Spring Boot 3 必须搭配 Java 17 或更高版本
