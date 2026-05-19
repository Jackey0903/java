# 校园美食交流管理系统

本项目为“基于 JavaWeb 的校园美食交流管理系统”的完整交付目录，包含 Spring Boot 后端、Vue 前台用户端、Vue 后台管理端、MySQL 初始化脚本、Docker 一键运行配置、论文文档与配图。

## 交付给客户时必须一起提供的内容

如果目标是让客户在 Windows 电脑上开箱即用，交付时至少要把下面这些文件和目录一起提供：

- `compose.yaml`
- `schema.sql`
- `README.md`
- `start-docker.bat`
- `stop-docker.bat`
- `reset-docker-data.bat`
- `food-exchange`
- `user-frontend`
- `admin-frontend`

不建议只发源码目录，否则客户无法直接完成数据库初始化、容器启动和默认账号验证。

## 一键运行方式（推荐给客户）

客户电脑只需要安装 Docker Desktop，不需要单独配置 JDK、Node.js、Maven 或 MySQL。

### 1. 安装 Docker Desktop

Windows 客户端推荐安装 Docker Desktop for Windows。

安装要求：

- 安装时勾选 WSL 2 相关选项
- 安装完成后启动 Docker Desktop
- 等待左下角状态变为 `Docker is running`

### 2. 放置项目目录

建议先把项目解压到路径较短的位置，例如：

```text
D:\campus-food
```

不建议放到层级很深、带空格、带中文过多的同步盘目录里，否则 Windows 下偶发挂载路径问题时更难排查。

### 3. 启动系统

确认项目根目录中能看到这些文件：

- `compose.yaml`
- `schema.sql`
- `start-docker.bat`

然后在项目根目录双击：

```bat
start-docker.bat
```

也可以在项目根目录打开 PowerShell 执行：

```powershell
docker compose up -d --build
```

首次启动会自动完成以下工作：

- 拉取 MySQL、JDK、Node、Nginx 镜像
- 构建 Spring Boot 后端镜像
- 构建前台用户端静态资源
- 构建后台管理端静态资源
- 初始化 MySQL 数据库
- 导入管理员账号、前台用户账号
- 导入公告、轮播图、帖子、评论等演示数据
- 创建帖子图片上传目录，用于保存用户发布的不同图片

首次构建通常需要几分钟，具体取决于客户电脑性能和网络速度。

### 4. 判断是否启动成功

执行完成后，可以在命令行执行：

```bash
docker compose ps
```

如果下面 4 个服务都处于 `Up`、`running` 或健康状态正常，即表示系统已启动成功：

- `campus-food-mysql`
- `campus-food-backend`
- `campus-food-user-frontend`
- `campus-food-admin-frontend`

如果 MySQL 仍显示 `starting`，属于正常情况，等待 10 到 30 秒后再刷新页面即可。

### 5. 访问地址

启动完成后，浏览器访问：

- 前台用户端：http://localhost:5173
- 后台管理端：http://localhost:5174
- 后端接口：http://localhost:8080
- MySQL 端口：localhost:3307

### 6. 默认账号

后台管理员账号：

```text
用户名：admin
密码：123456
```

前台普通用户账号：

```text
用户名：student1
密码：123456
```

### 7. 交付后建议客户验收的最小流程

建议客户第一次启动后按下面顺序检查：

1. 打开前台 `http://localhost:5173`，确认首页轮播图和帖子图片能正常显示。
2. 使用 `student1 / 123456` 登录前台，确认可以进入个人中心。
3. 打开后台 `http://localhost:5174`，使用 `admin / 123456` 登录。
4. 进入后台“用户管理”“分类与公告管理”“评论管理”，确认列表能正常加载。
5. 如需恢复初始演示数据，执行 `reset-docker-data.bat`。

## Docker 常用命令

启动并重新构建：

```bash
docker compose up -d --build
```

查看运行状态：

```bash
docker compose ps
```

查看全部日志：

```bash
docker compose logs -f
```

只看后端日志：

```bash
docker compose logs -f backend
```

停止系统：

```bash
docker compose down
```

清空数据库并重新初始化：

```bash
docker compose down -v
docker compose up -d --build
```

Windows 客户也可以直接双击：

- `start-docker.bat`：启动系统
- `stop-docker.bat`：停止系统
- `reset-docker-data.bat`：清空数据库并重新初始化

说明：

- `stop-docker.bat` 只停止容器，不删除数据库数据。
- `reset-docker-data.bat` 会删除 MySQL 数据卷，所有运行期间新增的数据都会丢失，然后重新执行 `schema.sql`。

## Docker 服务说明

本项目的容器编排文件为：

- [compose.yaml](/Users/jack/work/外包/基于JavaWeb的校园美食交流管理系统的设计与实现/compose.yaml)

容器组成：

| 服务名 | 说明 | 容器端口 | 本机端口 |
| --- | --- | --- | --- |
| `mysql` | MySQL 8.0 数据库 | 3306 | 3307 |
| `backend` | Spring Boot 后端接口 | 8080 | 8080 |
| `user-frontend` | 前台用户端 Nginx | 80 | 5173 |
| `admin-frontend` | 后台管理端 Nginx | 80 | 5174 |

数据库初始化脚本：

- [schema.sql](/Users/jack/work/外包/基于JavaWeb的校园美食交流管理系统的设计与实现/schema.sql)

MySQL 容器第一次启动时会自动执行 `schema.sql`。如果数据库卷已经存在，MySQL 不会重复初始化。需要重置时请执行 `docker compose down -v` 或双击 `reset-docker-data.bat`。

系统运行过程中上传的帖子图片会保存到 Docker 数据卷 `upload-data`，不会和前端固定演示图片混在一起。

`schema.sql` 当前包含：

- 数据库表结构
- 管理员账号
- 前台普通用户账号
- 公告与轮播图示例数据
- 示例帖子和评论数据

## 项目结构

```text
.
├── admin-frontend              # Vue 3 + Element Plus 后台管理端
├── food-exchange               # Spring Boot 3 后端服务
├── user-frontend               # Vue 3 + Vant 前台用户端
├── schema.sql                  # MySQL 建表与初始化数据
├── compose.yaml                # Docker Compose 一键运行配置
├── start-docker.bat            # Windows 一键启动脚本
├── stop-docker.bat             # Windows 停止脚本
├── reset-docker-data.bat       # Windows 清库重置脚本
├── thesis_images               # 论文图片资源
└── 基于JavaWeb的校园美食交流管理系统_毕业论文草稿_标准学术版.md
```

## 本地开发方式（不使用 Docker）

如果开发者需要单独调试代码，可使用本地开发方式。

环境要求：

- JDK 17
- Node.js 20 或 22
- MySQL 8.x
- Maven 3.9+

### 1. 初始化数据库

创建数据库并执行根目录下的 `schema.sql`：

```sql
CREATE DATABASE campus_food_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

默认后端数据库配置位于：

- [application.yml](/Users/jack/work/外包/基于JavaWeb的校园美食交流管理系统的设计与实现/food-exchange/src/main/resources/application.yml)

默认连接：

```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3307/campus_food_db?useUnicode=true&characterEncoding=utf-8&serverTimezone=GMT%2B8
    username: root
    password: 123456
```

也可以通过环境变量覆盖：

```bash
SPRING_DATASOURCE_URL=jdbc:mysql://127.0.0.1:3306/campus_food_db
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=123456
```

### 2. 启动后端

```bash
cd food-exchange
./mvnw spring-boot:run
```

默认端口为 `8080`。

### 3. 启动前台用户端

```bash
cd user-frontend
npm install
npm run dev
```

默认地址：http://localhost:5173

### 4. 启动后台管理端

```bash
cd admin-frontend
npm install
npm run dev
```

默认地址：http://localhost:5174

## 常见问题

### 端口被占用

如果 `5173`、`5174`、`8080` 或 `3307` 被占用，可以先关闭占用端口的软件，或修改 [compose.yaml](/Users/jack/work/外包/基于JavaWeb的校园美食交流管理系统的设计与实现/compose.yaml) 中左侧的本机端口。

示例：

```yaml
ports:
  - "15173:80"
```

修改后访问 `http://localhost:15173`。

### 页面能打开，但登录提示网络异常

先检查后端和 MySQL 是否启动：

```bash
docker compose ps
docker compose logs -f backend
```

如果后端日志中出现数据库连接错误，通常是 MySQL 还在初始化，等待 30 秒后刷新页面即可。

如果前台或后台页面可以打开，但列表为空、轮播图不显示或接口一直失败，请优先检查：

- `backend` 容器是否已经启动成功
- `schema.sql` 是否在首次启动时被正确执行
- 是否误删过数据库卷或手工改坏过数据库数据

### 修改了 schema.sql 但数据没变化

MySQL 容器只会在第一次创建数据卷时执行初始化脚本。需要重新初始化时执行：

```bash
docker compose down -v
docker compose up -d --build
```

### Docker Desktop 没启动

如果出现 `cannot connect to Docker daemon`、`docker API`、`Docker is not running` 等提示，请先打开 Docker Desktop，并等待状态变为运行中。

### Windows 路径问题

如果客户电脑出现挂载文件失败、找不到 `schema.sql` 等提示，建议把项目移动到英文短路径，例如 `D:\campus-food`，再重新执行启动命令。

### 客户电脑无法执行 .bat

少数公司电脑会限制双击脚本执行。这种情况下可以：

1. 打开 PowerShell
2. 切换到项目根目录
3. 手动执行 `docker compose up -d --build`

如果 PowerShell 提示没有 `docker` 命令，说明 Docker Desktop 没有安装好，或者还没有完全启动。

### 想恢复到最初演示数据

执行下面任一方式即可：

```bash
docker compose down -v
docker compose up -d --build
```

或双击：

```text
reset-docker-data.bat
```

恢复后，数据库会重新执行 `schema.sql`，账号、公告、帖子、评论等演示数据都会回到初始状态。

## 当前交付状态

当前目录已经具备客户直接运行所需的最小交付条件：

- 已提供 `compose.yaml`
- 已提供 `schema.sql`
- 已提供 Windows 一键启动、停止、重置脚本
- 已提供前后端和后端服务的 Dockerfile
- `README.md` 已包含安装、启动、验证、重置、常见故障说明

如果交付时保持当前目录结构不变，客户拿到后可以直接按本文档启动。

## 论文相关文件

论文主稿：

- [基于JavaWeb的校园美食交流管理系统_毕业论文草稿_标准学术版.md](/Users/jack/work/外包/基于JavaWeb的校园美食交流管理系统的设计与实现/基于JavaWeb的校园美食交流管理系统_毕业论文草稿_标准学术版.md)

论文图片目录：

- [thesis_images](/Users/jack/work/外包/基于JavaWeb的校园美食交流管理系统的设计与实现/thesis_images)
