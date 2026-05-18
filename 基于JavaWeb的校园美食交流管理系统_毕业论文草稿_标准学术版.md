# 河南科技职业大学
# 2025届本科毕业论文（设计）
# 题目：基于JavaWeb的校园美食交流管理系统的设计与实现

---

## 摘  要

近年来，随着高校信息化建设的不断推进，校园生活服务逐步向数字化、智能化方向发展。餐饮服务是校园生活的重要组成部分，其信息获取效率和服务反馈机制直接影响师生的就餐体验。当前，许多高校在餐饮信息发布与意见反馈方面仍存在信息分散、更新不及时、互动渠道不足等问题，难以满足师生对就餐信息查询和交流分享的实际需求。基于此，本文设计并实现了一套基于JavaWeb的校园美食交流管理系统，用于构建集信息展示、内容发布、互动评价和后台管理于一体的校园餐饮信息服务平台。

本系统采用前后端分离架构，前端基于Vue 3，并结合Element Plus和Vant实现用户端与管理端界面；后端基于Spring Boot 3框架开发，结合MyBatis-Plus完成业务处理与数据持久化；系统使用MySQL作为关系型数据库，并利用JWT实现身份认证与接口访问控制。系统主要实现了用户注册登录、美食分类浏览、多条件检索、帖子发布、评论互动以及后台用户管理、帖子审核、评论处理、分类与公告维护等功能。经测试，系统运行稳定，能够较好地满足校园美食信息交流与管理的基本需求，对提升校园餐饮服务的信息化水平具有一定的实际应用价值。

**关键词：** 校园美食；JavaWeb；Spring Boot；Vue.js；信息化管理

---

## ABSTRACT

In recent years, with the continuous advancement of higher education informatization, campus life services have gradually developed towards digitalization and intellectualization. In campus life, catering service serves as an important foundation to guarantee the quality of students' learning and living, and the efficiency and interactivity of its information acquisition are particularly crucial. However, at present, most universities still have problems in campus catering information management, such as lagging information updates, limited coverage, and unsmooth feedback channels for teachers and students, which are difficult to meet the needs of contemporary college students for personalized and diverse catering information. Therefore, this paper designs and implements a campus food exchange and management system based on JavaWeb, aiming to build an online service platform integrating food information display, retrieval, evaluation, and comprehensive backend management to effectively integrate campus catering resources.

This system uses Vue 3 combined with Element Plus and Vant to build a responsive front-end user interface, and interacts asynchronously with the back-end through Ajax technology. The back-end service is based on the Spring Boot 3 framework, adopts a standard three-tier architecture model, and combines the MyBatis-Plus persistence layer framework to achieve efficient data access. The system data storage selects the MySQL relational database, and utilizes JWT (JSON Web Token) technology to guarantee the system's data security and user authentication. The main functions of the system cover front desk users' registration and login, food categorization and browsing, multi-condition fuzzy screening, graphic evaluation release, and liking and commenting interaction functions; The backstage provides administrators with comprehensive operation and management tools such as global data statistics dashboard, user violation control, food posting audit, bad comment cleaning, and system basic configuration. After functional testing and performance validation, the system operates stably with timely operational feedback, which can effectively solve the problem of campus food information barriers, and has practical practical significance and application value for improving the level of campus logistics informatization management and enriching the extracurricular life of teachers and students.

**Key words:** Campus food; JavaWeb; Spring Boot; Vue.js; Informatization management

---

<div align="center" style="font-family:Songti SC,STSong,SimSun,serif; font-size:22px; font-weight:700; letter-spacing:0.2em; margin:12px 0 18px 0;">目 录</div>

<table style="width:100%; border-collapse:collapse; font-family:Songti SC,STSong,SimSun,serif; font-size:16px; line-height:1.8;">
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">摘  要</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">I</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">ABSTRACT</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">II</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">1 绪论</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">1</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">1.1 研究背景、目的与意义</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">1</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">1.1.1 研究背景</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">1</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">1.1.2 研究目的</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">1</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">1.1.3 研究意义</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">1</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">1.2 国内外研究现状</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">1</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">1.2.1 国外研究现状</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">2</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">1.2.2 国内研究现状</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">2</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">1.3 论文研究的主要内容</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">2</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">2 相关技术</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">2</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">2.1 前端技术</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">2</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">2.1.1 Vue.js</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">2</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">2.1.2 HTML+CSS</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">2</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">2.2 后端技术</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">3</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">2.2.1 SpringBoot</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">3</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">2.2.2 Java</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">3</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">2.3 数据库管理系统选择--MySQL</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">3</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">2.4 技术整合优势</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">3</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">3 需求分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">3</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">3.1 可行性分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">4</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.1.1 技术可行性分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">4</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.1.2 经济可行性分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">4</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">3.2 功能需求分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">4</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.2.1 系统管理员端功能需求分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">4</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.2.2 前台用户端功能需求分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">4</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.2.3 用户发帖业务流程分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">5</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.2.4 管理员审核业务流程分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">5</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">3.3 非功能需求分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">6</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.3.1 性能需求分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">6</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.3.2 安全性需求分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">6</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">3.3.3 易用性需求分析</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">6</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">4 系统设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">6</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">4.1 系统架构设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">6</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">4.2 系统功能模块设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">7</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">4.2.1 前台用户端详细功能结构设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">7</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">4.2.2 后台管理员端详细功能结构设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">8</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">4.3 数据库设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">8</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">4.3.1 数据库概念模型设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">8</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">4.3.2 数据库表结构设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">11</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">4.4 业务流程设计</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">15</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">5 系统实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">16</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">5.1 前台用户（学生/教师）端功能实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">16</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.1.1 注册与登录页面实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">16</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.1.2 首页浏览与多条件检索页面实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">16</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.1.3 美食详情与互动评论页面实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">17</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.1.4 帖子发布与个人中心页面实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">17</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">5.2 后台管理员端功能实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">17</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.2.1 管理员登录与统计大盘实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">17</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.2.2 用户与内容管理实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">18</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.2.3 分类字典与公告配置实现</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">18</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">5.3 系统集成与部署</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">19</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.3.1 前端应用集成与打包发布</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">19</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">5.3.2 服务端组件联调部署说明</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">19</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">6 系统测试</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">19</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">6.1 测试环境设定</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">19</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">6.2 测试用例设计及功能评估测试</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">20</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">6.2.1 系统管理员端功能测试</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">20</td></tr>
<tr><td style="padding:6px 0 6px 4em; border-bottom:1px dotted #000; font-weight:400;">6.2.2 前台用户端功能测试</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">20</td></tr>
<tr><td style="padding:6px 0 6px 2em; border-bottom:1px dotted #000; font-weight:400;">6.3 测试结果与系统优化展望</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:400;">21</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">结论</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">21</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">参考文献</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">21</td></tr>
<tr><td style="padding:6px 0 6px 0em; border-bottom:1px dotted #000; font-weight:700;">致  谢</td><td style="width:4em; text-align:right; padding:6px 0; border-bottom:1px dotted #000; font-weight:700;">23</td></tr>
</table>

---

## 1 绪论

### 1.1 研究背景、目的与意义

#### 1.1.1 研究背景

随着信息技术的发展和智能终端的普及，互联网已经广泛应用于校园生活的各个方面。餐饮服务是校园生活的重要组成部分，其信息获取效率和反馈机制会直接影响师生的就餐体验。当前，许多高校在餐饮信息发布方面仍以线下通知或零散传播为主，存在信息更新不及时、覆盖范围有限、互动渠道不足等问题。学生难以及时了解食堂档口、菜品价格和真实评价，管理方也缺乏稳定的意见收集渠道。因此，建设一套面向校园场景的美食交流平台，具有较强的现实需求。

#### 1.1.2 研究目的

本课题旨在运用JavaWeb相关技术设计并实现一套校园美食交流管理系统，构建面向师生的校园餐饮信息服务平台。具体目标如下：
1. 构建统一的信息展示平台，集中发布校园内外餐饮信息，方便师生查询菜品、价格和评价内容。
2. 提供帖子发布、点赞、收藏和评论等互动功能，形成校园内部的美食交流机制。
3. 建立后台管理模块，实现对用户、帖子、评论、分类和公告的统一管理，提高平台运行与维护效率。

#### 1.1.3 研究意义

本课题具有一定的实践意义和应用价值。从技术层面看，系统综合运用了Vue 3、Spring Boot 3、MyBatis-Plus、MySQL和JWT等主流开发技术，是对前后端分离架构在校园生活服务场景中的一次具体实践。通过系统设计与实现，可以进一步验证相关技术在中小型信息管理系统中的适用性[6][9][10][11][12]。

从应用层面看，系统能够为师生提供较为便捷的校园美食信息获取与交流渠道，提升就餐信息透明度；同时，后台积累的用户反馈和互动数据也可为校园餐饮管理提供一定参考，有助于推动校园餐饮服务的优化。

### 1.2 国内外研究现状

#### 1.2.1 国外研究现状

国外高校在信息化建设方面起步较早，校园餐饮服务通常已纳入综合校园服务平台或移动应用中。学生可以通过系统查询菜单、营养信息、营业时间，并完成线上预订、支付等操作。同时，Yelp、TripAdvisor 等第三方平台在餐饮评价和推荐方面也提供了较成熟的应用模式。总体来看，国外相关研究更关注餐饮信息透明化、服务流程一体化以及推荐技术在餐饮场景中的应用。

#### 1.2.2 国内研究现状

近年来，国内高校智慧校园建设不断推进，部分院校已经实现食堂支付、线上点餐和取餐提醒等功能。但从现有应用情况来看，多数系统仍以支付和点餐为主，围绕校园餐饮评价、内容分享和互动交流的功能相对薄弱。虽然社会化餐饮平台较为成熟，但其服务对象面向社会公众，难以准确覆盖高校内部具体餐饮场景。因此，开发一套面向校园用户、兼具交流与管理功能的美食信息系统仍具有现实意义。

### 1.3 论文研究的主要内容

本文按照软件工程中需求分析、系统设计、编码实现和测试验证的一般过程组织内容[1][2]，主要包括以下几个部分：第一章介绍课题研究背景、研究目的与研究意义，并对国内外相关研究现状进行分析；第二章阐述系统开发所采用的相关技术；第三章从可行性、功能需求和非功能需求等方面对系统进行分析；第四章给出系统架构、功能模块、数据库和业务流程等设计内容；第五章结合系统实际运行效果，对前台、后台及部署实现进行说明；第六章对系统测试过程和测试结果进行总结，并分析后续可改进方向。

## 2 相关技术

### 2.1 前端技术

#### 2.1.1 Vue.js

Vue.js 是一种渐进式前端框架，适用于构建交互式单页面应用[12]。本系统采用 Vue 3 作为前端开发框架，利用其响应式数据绑定机制实现页面状态与界面展示的同步更新。与此同时，Vue Router 用于页面路由管理，Pinia 用于部分状态数据的统一管理[16]，从而提高了前端代码的组织性和可维护性。界面组件方面，前台用户端使用 Vant 适配移动端交互，后台管理端使用 Element Plus 构建表格、表单和弹窗等管理界面[14][15]；前后端数据请求则通过 Axios 统一封装，以便集中处理请求头、响应结果和异常提示[17]。

#### 2.1.2 HTML+CSS

HTML 和 CSS 是构建 Web 页面结构与样式的基础技术。在本系统中，HTML 主要用于页面内容组织，CSS 主要用于页面布局、样式控制和响应式适配。通过合理使用弹性布局等方式，系统能够较好地适配不同尺寸的浏览设备，满足前台移动端和后台桌面端的界面展示需求。

### 2.2 后端技术

#### 2.2.1 SpringBoot

Spring Boot 是当前 Java Web 开发中应用较广的后端框架，具有配置简化、集成方便和开发效率较高等特点[5][6]。本系统基于 Spring Boot 3 构建后端服务，用于实现接口开发、业务处理、权限控制以及异常处理等功能。借助其自动装配机制和完善的配套生态，可以有效降低系统开发与部署的复杂度。

#### 2.2.2 Java

Java 具有跨平台、稳定性好、面向对象等特点，在企业级应用开发中应用广泛。本系统采用 Java 17 作为后端开发语言[8]，并结合分层设计思想，将系统划分为控制层、业务层、数据访问层和实体层。该结构有助于提高代码的可读性、可维护性和后续扩展能力。

### 2.3 数据库管理系统选择--MySQL

系统涉及用户信息、帖子内容、评论数据、分类信息和公告内容等多类结构化数据，因此采用关系型数据库进行存储更为合适。MySQL 作为常用的开源关系型数据库，具有性能稳定、成本较低、易于维护等特点，能够满足本系统的数据存储需求[10]。系统使用 InnoDB 存储引擎，以保证事务处理能力和数据一致性，并结合 MyBatis-Plus 完成 Java 实体与数据表之间的映射处理[9]。

### 2.4 技术整合优势

本系统采用前后端分离架构。前端负责页面展示与交互处理，后端负责业务逻辑、数据访问和权限控制，前后端之间通过 HTTP 接口进行数据通信，该接口设计思想与 REST 架构风格保持一致[3]。该架构有利于前后端并行开发，提升系统维护效率；同时，结合 Spring Security 和 JWT 机制，也能够较好地满足系统在身份认证和接口访问控制方面的基本要求[7][11]。

## 3 需求分析

### 3.1 可行性分析

#### 3.1.1 技术可行性分析

从技术实现角度看，本系统采用的 Vue 3、Spring Boot 3、MyBatis-Plus 和 MySQL 等技术均较为成熟，相关资料丰富，开发工具和运行环境完善，能够满足系统设计与实现需求。系统采用前后端分离架构，功能边界清晰，便于模块划分和后期维护。同时，系统的主要业务场景集中在用户登录、帖子浏览、信息发布和后台管理等方面，技术实现路径明确，因此具备较好的技术可行性。

#### 3.1.2 经济可行性分析

从开发成本看，本系统所使用的开发框架、数据库和开发工具均为开源或常用免费软件，不需要额外支付较高的软件授权费用。系统部署对硬件要求较低，可在普通开发环境或轻量级服务器上运行，能够满足毕业设计项目的实施条件。因此，从经济投入与预期效果来看，本系统具有较好的经济可行性。

### 3.2 功能需求分析

#### 3.2.1 系统管理员端功能需求分析

系统管理员端主要负责平台运行维护和内容管理，核心需求包括数据统计、用户管理、帖子审核、评论处理以及分类与公告维护等功能。管理员需要通过后台及时掌握系统运行情况，对异常用户和违规内容进行处理，并维护前台展示所需的基础数据，以保证平台内容的规范性和系统运行的稳定性。系统管理员用例图如图一所示。

![系统管理员用例图](./thesis_images/admin_usecase.png)

<p align="center">图一 系统管理员用例图</p>

#### 3.2.2 前台用户端功能需求分析

前台用户端面向在校师生，主要需求包括注册登录、首页浏览、条件检索、帖子详情查看、点赞收藏、评论互动、帖子发布以及个人中心管理等功能。用户既可以通过系统获取校园餐饮信息，也可以发布个人体验和评价内容，从而形成校园内部的美食交流环境。前台用户端用例图如图二所示。

![前台用户端用例图](./thesis_images/user_usecase.png)

<p align="center">图二 前台用户端用例图</p>

#### 3.2.3 用户发帖业务流程分析

用户发帖流程主要包括信息录入、内容校验、登录状态确认、帖子保存和结果反馈等环节。用户在发布页面填写标题、内容、价格、评分和分类信息后，系统先判断关键信息是否完整；若信息完整且用户已登录，则继续保存帖子内容并返回处理结果；若条件不满足，则提示用户补充信息或重新登录。该流程能够保证发帖操作的完整性和数据的一致性，具体过程如图三所示。

![用户发帖业务流程图](./thesis_images/user_post_flowchart.png)

<p align="center">图三 用户发帖业务流程图</p>

#### 3.2.4 管理员审核业务流程分析

管理员审核流程主要包括帖子查看、内容判断、状态处理和结果反馈等环节。管理员进入帖子管理页面后，可查看帖子正文、配图及相关信息，并根据内容是否符合平台规范将帖子设置为正常、待审核或违规下架状态。系统在保存审核结果后刷新管理列表，从而完成帖子审核处理流程。具体过程如图四所示。

![管理员帖子审核业务流程图](./thesis_images/admin_audit_flowchart.png)

<p align="center">图四 管理员帖子审核业务流程图</p>

#### 3.2.5 评论与互动业务流程分析

评论与互动流程覆盖帖子详情浏览、登录校验、互动参数校验、评论写入及互动状态更新等环节。用户在帖子详情页可发起评论、点赞与收藏操作；系统在校验参数合法性后写入评论数据或更新互动计数，并返回操作结果与最新展示状态。流程如图四-1所示。

![评论与互动流程图](./thesis_images/comment_interaction_flowchart.png)

<p align="center">图四-1 评论与互动流程图</p>

#### 3.2.6 系统总体业务流程分析

系统总体业务流程从用户注册登录开始，经过首页浏览与筛选、帖子详情互动、发帖申请、管理员审核与后台治理，最终形成“展示—互动—发布—审核—再展示”的闭环。该流程能够体现前台业务与后台治理之间的协同关系。流程如图四-2所示。

![系统总体业务流程图](./thesis_images/system_overall_business_flowchart.png)

<p align="center">图四-2 系统总体业务流程图</p>

### 3.3 非功能需求分析

#### 3.3.1 性能需求分析

系统需要满足校园场景下的基本访问性能要求。对于帖子列表查询、分类筛选和详情查看等常用功能，系统应保证较稳定的响应速度。为提高系统处理效率，后端在分页查询、条件筛选等场景中采用数据库分页和条件查询方式，减少一次性加载过多数据带来的性能压力，从而保证系统在常规使用场景下能够稳定运行。

#### 3.3.2 安全性需求分析

系统需要在身份认证、权限控制和数据存储等方面满足基本安全要求。用户登录成功后由后端签发 JWT 令牌，前端在后续请求中通过请求头携带令牌完成身份校验[11]。管理员接口通过 Spring Security 进行权限控制[7]，普通用户无法直接访问后台管理功能。与此同时，用户密码在入库前采用 BCrypt 加密存储，数据访问过程采用参数化方式处理，以降低安全风险。

#### 3.3.3 易用性需求分析

系统在界面设计上兼顾前台用户端和后台管理端的使用特点。前台页面以简洁、直观为原则，便于用户快速完成浏览、检索和互动操作；后台页面侧重信息展示与功能集中管理，便于管理员进行日常维护。对于登录、发帖、评论等关键操作，系统提供明确的表单提示和结果反馈，以降低用户操作难度并提升使用体验。

---

## 4 系统设计

### 4.1 系统架构设计

本系统采用前后端分离架构，前端负责页面展示与交互处理，后端负责业务逻辑、数据访问和权限控制，前后端通过 RESTful 风格接口进行通信[3]。前台用户端基于 Vue 3 开发，后台管理端同样采用 Vue 技术栈实现[12]；后端基于 Spring Boot 3 构建[6]，结合 MyBatis-Plus 完成数据持久化处理[9]，数据库选用 MySQL[10]。该架构具有结构清晰、开发效率较高、便于维护和扩展等特点，系统整体架构如图五所示。

![系统架构图](./thesis_images/system_architecture.png)

<p align="center">图五 系统架构图</p>

### 4.2 系统功能模块设计

系统按照使用角色划分为前台用户端和后台管理员端两个主要模块。前台用户端主要面向师生，承担信息浏览、内容发布与互动交流等功能；后台管理员端主要承担用户管理、内容审核、评论处理以及基础数据维护等任务。系统功能模块划分如图六所示。

![系统功能模块图](./thesis_images/system_function_modules.png)

<p align="center">图六 系统功能模块图</p>

在总体结构之下，前台与后台又分别向下拆解为更细粒度的业务功能单元。前台用户端更强调内容发现、交互体验与个人数据管理；后台管理员端则更强调权限控制、内容监管和基础配置维护。通过对两类角色功能的继续细化，可进一步明确页面设计、接口划分和数据库建模的边界。

#### 4.2.1 前台用户端详细功能结构设计

前台用户端的功能围绕“信息获取、互动交流和个人管理”展开，主要包括账户认证、首页浏览、条件检索、帖子互动、内容发布和个人中心等模块。其中，账户认证用于完成注册登录，首页浏览与条件检索用于获取餐饮信息，帖子互动和内容发布用于支持用户交流，个人中心用于管理个人历史数据。具体结构如图七所示。

![前台用户端详细功能结构图](./thesis_images/user_function_structure_detail.png)

<p align="center">图七 前台用户端详细功能结构图</p>

#### 4.2.2 后台管理员端详细功能结构设计

后台管理员端的功能围绕“运行维护与内容管理”展开，主要包括权限认证、数据总览、用户管理、内容监管、基础配置和公告管理等模块。通过这些模块，管理员能够完成系统运行监控、违规内容处理以及前台展示数据维护等工作。具体结构如图八所示。

![后台管理员端详细功能结构图](./thesis_images/admin_function_structure_detail.png)

<p align="center">图八 后台管理员端详细功能结构图</p>

### 4.3 数据库设计

#### 4.3.1 数据库概念模型设计

依据系统功能需求，并结合数据密集型应用中关于实体关系、事务一致性和查询效率的设计原则[4]，数据库概念模型主要包含6类核心实体：系统用户表`sys_user`、分类字典表`sys_category`、美食帖子表`food_post`、帖子评论表`post_comment`、用户互动表`user_interaction`以及系统公告表`sys_notice`。其中，用户与帖子之间是一对多关系，帖子与评论之间是一对多关系，用户与帖子之间又通过互动表建立点赞和收藏的多对多关系；分类字典表为帖子发布与首页筛选提供静态业务参数；公告表用于支撑首页轮播与普通通知展示。整体实体关系如图九所示。

![数据库E-R图](./thesis_images/er_diagram.png)

<p align="center">图九 数据库E-R图</p>

在总体E-R关系模型基础上，为进一步明确各核心实体所包含的关键属性字段、主键及外键关联信息，本文继续对系统中的六类核心实体进行实体属性展开分析，便于后续数据库表结构设计与接口字段映射。各实体属性图如下所示。

（1）系统用户实体属性分析

系统用户实体主要用于保存平台账号的基础身份信息、联系方式、角色标识和启停状态，是系统进行认证授权与用户资料管理的核心数据载体。其属性组成如图十所示。

![系统用户实体属性图](./thesis_images/entity_user_attr.png)

<p align="center">图十 系统用户实体属性图</p>

（2）美食帖子实体属性分析

美食帖子实体是本系统最核心的业务实体，既保存用户发布的标题、正文、图片、评分和价格信息，也承担审核状态与互动统计结果的持久化任务。其属性组成如图十一所示。

![美食帖子实体属性图](./thesis_images/entity_post_attr.png)

<p align="center">图十一 美食帖子实体属性图</p>

（3）评论实体属性分析

评论实体用于支撑帖子详情页下的楼层评论与回复关系维护，既要记录评论人与所属帖子，也需要记录父评论和回复对象，以满足盖楼互动场景。其属性组成如图十二所示。

![评论实体属性图](./thesis_images/entity_comment_attr.png)

<p align="center">图十二 评论实体属性图</p>

（4）用户互动实体属性分析

用户互动实体用于记录用户针对帖子执行的点赞与收藏行为，是驱动帖子互动统计与个人中心“我的收藏”功能的重要中间实体。其属性组成如图十三所示。

![用户互动实体属性图](./thesis_images/entity_interaction_attr.png)

<p align="center">图十三 用户互动实体属性图</p>

（5）分类字典实体属性分析

分类字典实体用于维护食堂、菜系和口味等静态筛选项数据，为首页过滤条件和发帖分类选择提供统一参数来源。其属性组成如图十四所示。

![分类字典实体属性图](./thesis_images/entity_category_attr.png)

<p align="center">图十四 分类字典实体属性图</p>

（6）系统公告实体属性分析

系统公告实体主要服务于首页轮播和普通通知展示，需要同时保存公告标题、正文、封面地址、排序值与显示状态等信息。其属性组成如图十五所示。

![系统公告实体属性图](./thesis_images/entity_notice_attr.png)

<p align="center">图十五 系统公告实体属性图</p>

#### 4.3.2 数据库表结构设计

在设计数据库表时，主要考虑了字段的数据类型、长度、是否允许为空以及主键设置等属性。结合系统实际业务需求，本文对核心数据表的存储结构进行设计，具体表结构如下。

（1）系统用户表（`sys_user`）
系统用户表用于保存普通用户和管理员的账号信息、联系方式、角色标识与状态信息，表结构如表1所示。

<p align="center">表1 系统用户表</p>

| 字段 | 数据类型 | 长度 | 是否为空 | 是否主键 | 注释 |
| ---- | -------- | ---- | -------- | -------- | ---- |
| id | bigint | 20 | 否 | 是 | 用户主键 |
| username | varchar | 50 | 否 | 否 | 登录账号，唯一 |
| password | varchar | 100 | 否 | 否 | BCrypt加密密码 |
| realname | varchar | 50 | 是 | 否 | 真实姓名 |
| email | varchar | 100 | 是 | 否 | 邮箱 |
| phone | varchar | 20 | 是 | 否 | 手机号 |
| avatar | varchar | 255 | 是 | 否 | 头像地址 |
| role | tinyint | 4 | 否 | 否 | 角色：0普通用户，1管理员 |
| status | tinyint | 4 | 否 | 否 | 状态：0正常，1禁用 |
| create_time | datetime | 6 | 否 | 否 | 创建时间 |
| update_time | datetime | 6 | 否 | 否 | 更新时间 |

（2）美食帖子表（`food_post`）
美食帖子表用于保存用户发布的图文内容、分类信息、价格评分以及互动统计等数据，表结构如表2所示。

<p align="center">表2 美食帖子表</p>

| 字段 | 数据类型 | 长度 | 是否为空 | 是否主键 | 注释 |
| ---- | -------- | ---- | -------- | -------- | ---- |
| id | bigint | 20 | 否 | 是 | 帖子主键 |
| user_id | bigint | 20 | 否 | 否 | 发布者ID |
| title | varchar | 100 | 否 | 否 | 帖子标题 |
| content | text | - | 否 | 否 | 帖子正文 |
| images | varchar | 1000 | 是 | 否 | 图片地址列表 |
| price | decimal | 10,2 | 是 | 否 | 价格 |
| score | decimal | 2,1 | 是 | 否 | 评分 |
| canteen_id | bigint | 20 | 是 | 否 | 食堂分类ID |
| dish_id | bigint | 20 | 是 | 否 | 菜系分类ID |
| flavor_id | bigint | 20 | 是 | 否 | 口味分类ID |
| location | varchar | 255 | 是 | 否 | 具体位置 |
| status | tinyint | 4 | 否 | 否 | 状态：0待审核，1正常，2下架 |
| view_count | int | 11 | 是 | 否 | 浏览数 |
| like_count | int | 11 | 是 | 否 | 点赞数 |
| comment_count | int | 11 | 是 | 否 | 评论数 |
| collect_count | int | 11 | 是 | 否 | 收藏数 |
| create_time | datetime | 6 | 否 | 否 | 发布时间 |
| update_time | datetime | 6 | 否 | 否 | 更新时间 |

（3）评论表（`post_comment`）
评论表用于保存用户针对帖子发表的评论内容及回复关系，表结构如表3所示。

<p align="center">表3 评论表</p>

| 字段 | 数据类型 | 长度 | 是否为空 | 是否主键 | 注释 |
| ---- | -------- | ---- | -------- | -------- | ---- |
| id | bigint | 20 | 否 | 是 | 评论主键 |
| post_id | bigint | 20 | 否 | 否 | 所属帖子ID |
| user_id | bigint | 20 | 否 | 否 | 评论用户ID |
| content | varchar | 500 | 否 | 否 | 评论内容 |
| parent_id | bigint | 20 | 是 | 否 | 父评论ID |
| reply_to_user_id | bigint | 20 | 是 | 否 | 回复目标用户ID |
| status | tinyint | 4 | 否 | 否 | 状态：0正常，1删除 |
| create_time | datetime | 6 | 否 | 否 | 评论时间 |

（4）用户互动表（`user_interaction`）
用户互动表用于记录用户对帖子执行的点赞和收藏行为，表结构如表4所示。

<p align="center">表4 用户互动表</p>

| 字段 | 数据类型 | 长度 | 是否为空 | 是否主键 | 注释 |
| ---- | -------- | ---- | -------- | -------- | ---- |
| id | bigint | 20 | 否 | 是 | 互动主键 |
| user_id | bigint | 20 | 否 | 否 | 用户ID |
| target_id | bigint | 20 | 否 | 否 | 目标帖子ID |
| type | tinyint | 4 | 否 | 否 | 类型：0点赞，1收藏 |
| create_time | datetime | 6 | 否 | 否 | 互动时间 |

（5）分类字典表（`sys_category`）
分类字典表用于维护食堂、菜系和口味等筛选项基础数据，表结构如表5所示。

<p align="center">表5 分类字典表</p>

| 字段 | 数据类型 | 长度 | 是否为空 | 是否主键 | 注释 |
| ---- | -------- | ---- | -------- | -------- | ---- |
| id | bigint | 20 | 否 | 是 | 分类主键 |
| name | varchar | 50 | 否 | 否 | 分类名称 |
| type | tinyint | 4 | 否 | 否 | 类型：0食堂，1菜系，2口味 |
| sort | int | 11 | 是 | 否 | 排序值 |
| create_time | datetime | 6 | 否 | 否 | 创建时间 |

（6）系统公告表（`sys_notice`）
系统公告表用于维护首页轮播图和普通公告内容，表结构如表6所示。

<p align="center">表6 系统公告表</p>

| 字段 | 数据类型 | 长度 | 是否为空 | 是否主键 | 注释 |
| ---- | -------- | ---- | -------- | -------- | ---- |
| id | bigint | 20 | 否 | 是 | 公告主键 |
| title | varchar | 100 | 否 | 否 | 公告标题 |
| content | text | - | 否 | 否 | 公告内容 |
| type | tinyint | 4 | 否 | 否 | 类型：0普通通知，1活动，2首页轮播 |
| image | varchar | 255 | 是 | 否 | 轮播图地址 |
| status | tinyint | 4 | 否 | 否 | 状态：0隐藏，1显示 |
| sort | int | 11 | 是 | 否 | 排序值 |
| create_time | datetime | 6 | 否 | 否 | 创建时间 |
| update_time | datetime | 6 | 否 | 否 | 更新时间 |

### 4.4 业务流程设计

业务流程设计用于说明系统核心功能在前后端之间的处理过程。本文以用户发帖为例，对页面录入、请求提交、后端校验、数据写入和结果返回等关键环节进行说明。通过时序图可以更直观地展示各模块之间的调用关系和数据流转过程，如图十六所示。

![帖子发布操作核心时序控制图](./thesis_images/publish_sequence.png)

<p align="center">图十六 帖子发布操作核心时序控制图</p>

## 5 系统实现

系统实现部分主要结合项目实际运行效果，对前台用户端、后台管理员端以及系统部署过程进行说明，以验证系统设计方案的可实现性和完整性。

### 5.1 前台用户（学生/教师）端功能实现

#### 5.1.1 注册与登录页面实现

用户认证模块由登录、注册与密码重置三部分组成。前端通过Vant表单组件收集用户名、密码与真实姓名等信息，并在提交前完成必填校验；后端在登录成功后返回JWT令牌，前端将其写入本地存储，用于后续已登录接口访问。注册页面重点保证用户名唯一性和密码长度校验，密码找回功能则通过“用户名+真实姓名”的组合完成重置。图十七为前台登录页面的实际运行效果。

![前台用户认证登录页面](./thesis_images/user_login_real.png)

<p align="center">图十七 前台用户认证登录页面</p>

#### 5.1.2 首页浏览与多条件检索页面实现

首页主要承担公告展示、条件筛选和帖子浏览三项功能。页面顶部通过轮播组件展示后台发布的公告信息；中部提供关键字搜索、食堂筛选、菜系筛选、口味筛选和价格排序等条件；列表区域以卡片形式展示帖子标题、封面、价格和互动数据，并支持下拉刷新与分页加载。页面实际运行效果如图十八所示。

![首页美食图文检索与轮播展示页面](./thesis_images/user_home_real.png)

<p align="center">图十八 首页美食图文检索与轮播展示页面</p>

#### 5.1.3 美食详情与信息展示页面实现

帖子详情页主要展示单篇美食内容的完整信息。页面包括图片轮播、标题、价格、评分、位置说明、正文描述以及评论列表；底部操作栏提供评论、点赞与收藏按钮，用户可在弹出层内直接输入评论内容并提交。为提升可读性，详情页对图片区域、信息区域和评论区域进行了分块布局，实际运行界面如图十九所示。

![美食详情与信息展示页面](./thesis_images/user_info_real.png)

<p align="center">图十九 美食详情与信息展示页面</p>

#### 5.1.4 帖子发布页面实现

系统提供了帖子发布页面，用户可以填写标题、正文、价格、评分、位置等信息，并通过图片地址字段完成图文内容提交。页面实际效果如图二十所示。

![新建发布页面实现](./thesis_images/user_publish_real.png)

<p align="center">图二十 新建发布页面实现</p>

#### 5.1.5 个人中心页面实现

个人中心集中展示“我的发布”“我的收藏”“我的评论”和“个人设置”等入口，便于用户统一管理个人相关数据。页面实际效果如图二十-1所示。

![个人中心页面实现](./thesis_images/user_profile_real.png)

<p align="center">图二十-1 个人中心页面实现</p>

### 5.2 后台管理员端功能实现

#### 5.2.1 管理员登录与统计大盘实现

管理员登录后进入后台首页，页面集中展示用户总数、帖子总数、待审核帖子数以及热门帖子排行等信息，便于管理人员快速了解系统运行情况。页面左侧为功能导航区域，右侧为统计卡片和排行列表区域，适合日常管理和运行巡查。实际界面如图二十一所示。

![后台宏观统计大盘展示](./thesis_images/admin_dashboard_real.png)

<p align="center">图二十一 后台宏观统计大盘展示</p>

#### 5.2.2 用户管理实现

后台管理模块中的用户管理用于账号检索与状态维护。管理员可以在用户列表中查看角色、注册时间等信息，并对普通用户进行启用或禁用管理。用户管理页面的实际运行效果如图二十二所示。

![后台用户管理页面](./thesis_images/admin_user_manage_real.png)

<p align="center">图二十二 后台用户管理页面</p>

#### 5.2.3 评论管理实现

评论管理页面支持按帖子编号查询评论记录，并可对违规或无效评论执行删除处理。系统在后台将被处理评论标记为删除状态，并同步维护帖子评论数量，从而保障前台评论区内容质量和统计数据一致性。页面效果如图二十二-1所示。

![后台评论管理页面](./thesis_images/admin_comment_manage_real.png)

<p align="center">图二十二-1 后台评论管理页面</p>

#### 5.2.4 帖子审核实现

帖子审核页面用于对用户发布内容进行状态管理。管理员可根据内容规范将帖子设置为正常展示或驳回/下架，从而完成内容治理流程。页面效果如图二十二-2所示。

![后台帖子审核页面](./thesis_images/admin_post_manage_real.png)

<p align="center">图二十二-2 后台帖子审核页面</p>

#### 5.2.5 分类字典与公告配置实现

为便于系统维护，后台提供了分类字典和公告配置功能。管理员可以新增、删除食堂、菜系和口味分类，也可以新增、编辑、隐藏、显示或删除首页轮播图和普通公告内容，从而在不修改前端代码的情况下调整前台展示信息。相关页面效果如图二十三所示。

![分类字典参数与系统通告配置展示](./thesis_images/admin_category_real.png)

<p align="center">图二十三 分类字典参数与系统通告配置展示</p>

### 5.3 系统集成与部署

#### 5.3.1 前端应用集成与打包发布

前台和后台前端项目均采用 Vite 构建[13]。开发完成后，分别在 `user-frontend` 和 `admin-frontend` 目录中执行 `npm run build`，即可生成对应的 `dist` 静态资源目录。经实际验证，两套前端项目均能够顺利完成打包，并满足用户端和管理端的部署需求。

#### 5.3.2 服务端组件联调部署说明

后端服务基于 Spring Boot 3 开发，可通过 Maven 打包为可执行 Jar 文件[20]。部署时需要准备 JDK 17 和 MySQL 8.x 运行环境[8][10]，前端静态资源可通过 Nginx 等服务器进行托管，并将接口请求转发至后端应用[19]。在交付部署中，系统也可通过 Docker Compose 编排数据库、后端和两个前端服务，以降低跨操作系统环境配置成本[18]。经联调验证，系统能够完成登录、浏览、发布、互动和后台管理等主要业务流程。

## 6 系统测试

### 6.1 测试环境设定

系统测试主要在本地开发环境中完成，测试环境如表7所示。

表7 测试环境配置
| 项目 | 配置说明 |
| ---- | -------- |
| 操作系统 | macOS |
| 后端框架 | Spring Boot 3.2.4 |
| 开发语言 | Java 17 |
| 前端框架 | Vue 3 + Vite |
| 移动端组件 | Vant 4 |
| 后台组件 | Element Plus 2 |
| 数据库 | MySQL 8.x |
| 浏览器 | Chromium / Chrome |
| Node.js | 18+ |

### 6.2 测试用例设计及功能评估测试

系统测试采用黑盒测试方法，以前台用户使用流程和后台管理员操作流程为主线，重点覆盖登录认证、信息浏览、内容发布、互动操作、帖子审核以及基础配置等核心业务。

#### 6.2.1 系统管理员端功能测试

管理员端测试结果如表8所示。

表8 管理员端核心功能测试
| 测试项 | 测试过程 | 预期结果 | 实际结果 |
| ------ | -------- | -------- | -------- |
| 管理员登录 | 使用`admin/123456`登录后台 | 成功进入控制台首页并显示统计数据 | 通过 |
| 用户状态管理 | 在用户管理页切换普通用户状态 | 用户状态成功更新，页面提示操作成功 | 通过 |
| 帖子审核 | 在帖子管理页执行“通过”或“违规下架” | 帖子状态正确变化并刷新列表 | 通过 |
| 评论管理 | 在评论管理页删除指定评论 | 评论被标记删除，前台不再展示，帖子评论数同步更新 | 通过 |
| 分类新增/删除 | 在分类管理页新增或删除分类 | 分类列表同步变化 | 通过 |
| 公告发布与维护 | 在公告管理区新增、编辑、隐藏或删除轮播公告 | 首页轮播只展示处于显示状态的轮播公告 | 通过 |

#### 6.2.2 前台用户端功能测试

前台用户端测试结果如表9所示。

表9 前台用户端核心功能测试
| 测试项 | 测试过程 | 预期结果 | 实际结果 |
| ------ | -------- | -------- | -------- |
| 用户注册 | 输入新用户名、密码与真实姓名提交注册 | 注册成功并跳转登录页 | 通过 |
| 用户登录 | 使用`student1/123456`登录 | 成功进入首页 | 通过 |
| 首页检索 | 输入关键字并切换食堂、菜系、口味条件 | 列表按条件正确筛选 | 通过 |
| 帖子详情浏览 | 打开帖子详情页 | 正常显示图片、价格、评分、评论信息 | 通过 |
| 点赞/收藏/评论 | 在详情页执行互动操作 | 对应统计值正确变化，评论成功写入 | 通过 |
| 发布帖子 | 在发布页填写标题、内容、评分等信息并提交 | 新帖子成功写入数据库并可在列表查看 | 通过 |
| 个人信息修改 | 在个人设置页修改姓名或联系方式 | 保存成功并重新读取正确数据 | 通过 |

### 6.3 测试结果与系统优化展望

从测试结果来看，系统已经实现了毕业设计范围内的主要功能。前台用户能够完成注册、登录、浏览、筛选、查看详情、评论互动和帖子发布等操作；后台管理员能够完成统计查看、用户管理、帖子审核、评论处理以及分类和公告维护等操作，系统整体运行较为稳定。

但从工程应用角度看，系统仍有进一步完善的空间。例如，当前图片上传功能仍以演示性实现为主，后续可接入独立文件上传接口和对象存储服务；互动状态回显、系统日志记录和性能优化等方面也可以继续加强，以进一步提升系统完整性和可维护性。

## 结论

本文围绕校园餐饮信息获取不集中、交流渠道不足和后台管理效率不高等问题，设计并实现了一套基于 JavaWeb 的校园美食交流管理系统。系统采用前后端分离架构，前端基于 Vue 3 开发，后端基于 Spring Boot 3、MyBatis-Plus 和 MySQL 实现，完成了用户注册登录、美食浏览与检索、帖子发布、评论互动以及后台统计、用户管理、帖子审核、分类与公告维护等核心功能[6][9][10][12]。

经过系统联调与功能测试，项目能够较稳定地支撑毕业设计要求下的主要业务流程，具备一定的实用价值。后续还可以围绕图片上传、对象存储接入、性能优化和日志监控等方面继续完善，以提升系统的工程化水平和实际应用能力。

## 参考文献

[1] Pressman R S, Maxim B R. Software Engineering: A Practitioner's Approach[M]. 9th ed. New York: McGraw-Hill Education, 2019.
[2] Sommerville I. Software Engineering[M]. 10th ed. Boston: Pearson, 2015.
[3] Fielding R T. Architectural Styles and the Design of Network-based Software Architectures[D]. Irvine: University of California, Irvine, 2000.
[4] Kleppmann M. Designing Data-Intensive Applications[M]. Sebastopol: O'Reilly Media, 2017.
[5] Walls C. Spring Boot in Action[M]. Shelter Island: Manning Publications, 2016.
[6] Webb P, Syer D, Long J, et al. Spring Boot Reference Documentation: Version 3.2.4[EB/OL]. (2024-03-21)[2026-05-14]. https://docs.spring.io/spring-boot/docs/3.2.4/reference/html/
[7] Spring. Spring Security Reference[EB/OL]. [2026-05-14]. https://spring.io/projects/spring-security/
[8] Oracle. JDK 17 Documentation[EB/OL]. [2026-05-14]. https://docs.oracle.com/en/java/javase/17/
[9] Baomidou. MyBatis-Plus Documentation[EB/OL]. [2026-05-14]. https://baomidou.com/en/
[10] Oracle. MySQL 8.0 Reference Manual[EB/OL]. (2026-05-07)[2026-05-14]. https://dev.mysql.com/doc/refman/8.0/en/
[11] Jones M, Bradley J, Sakimura N. RFC 7519: JSON Web Token (JWT)[S]. IETF, 2015.
[12] Vue.js Team. Vue.js Guide: Introduction[EB/OL]. [2026-05-14]. https://vuejs.org/guide/introduction.html
[13] Vite Team. Building for Production[EB/OL]. [2026-05-14]. https://vite.dev/guide/build
[14] Element Plus Team. Element Plus Documentation[EB/OL]. [2026-05-14]. https://element-plus.org/en-US/
[15] Vant Team. Vant 4 Documentation[EB/OL]. [2026-05-14]. https://vant-ui.github.io/vant/
[16] Pinia Team. Pinia Documentation[EB/OL]. [2026-05-14]. https://pinia.vuejs.org/
[17] Axios Contributors. Axios Documentation[EB/OL]. [2026-05-14]. https://axios-http.com/docs/intro
[18] Docker Inc. Docker Compose Documentation[EB/OL]. [2026-05-14]. https://docs.docker.com/compose/
[19] F5 NGINX. NGINX Reverse Proxy Documentation[EB/OL]. [2026-05-14]. https://docs.nginx.com/nginx/admin-guide/web-server/reverse-proxy/
[20] Apache Maven Project. Maven Getting Started Guide[EB/OL]. [2026-05-14]. https://maven.apache.org/guides/getting-started/

## 致  谢

在本次毕业设计与论文撰写过程中，我得到了许多老师、同学和家人的帮助与支持。在此，谨向所有关心和帮助过我的人表示衷心的感谢。

首先，衷心感谢我的指导教师。在课题选题、系统设计、代码实现和论文修改过程中，老师都给予了耐心细致的指导，并提出了许多宝贵意见，使我能够顺利完成本次毕业设计。

其次，感谢学院各位任课教师在大学期间对我的培养。正是通过系统学习专业课程，我才能够较为完整地掌握软件开发的基础知识和实践方法。

同时，感谢同学和朋友在系统测试与论文完善过程中给予的帮助。大家提出的建议和支持，对本次课题的完成起到了积极作用。

最后，感谢家人在学习和生活上给予我的理解、鼓励与支持。正是因为有你们的陪伴，我才能够坚持完成本次毕业设计。
