import { chromium } from 'playwright';
import path from 'node:path';

const outDir = path.resolve('thesis_images');
const userBase = 'http://localhost:5173';
const demoNoticeImage = `${userBase}/demo/banner-new.svg`;
const demoPosts = [
  {
    id: 4,
    title: '录屏演示示例帖子',
    content: '用于论文截图展示的示例帖子，突出标题、内容、评分和位置信息。',
    price: 16.8,
    score: 4.5,
    location: '第一餐厅二楼',
    images: `${userBase}/demo/food-fruit.svg`,
    viewCount: 4,
    likeCount: 0,
    commentCount: 3,
  },
  {
    id: 3,
    title: '校外水果捞甜品打卡',
    content: '校门口水果捞分量扎实，配料选择多，适合晚自习后购买。',
    price: 13,
    score: 4,
    location: '校外商业街',
    images: `${userBase}/demo/food-fruit.svg`,
    viewCount: 95,
    likeCount: 12,
    commentCount: 4,
  },
  {
    id: 2,
    title: '一餐番茄牛腩盖饭',
    content: '出餐速度快，米饭分量足，适合中午高峰时段选择。',
    price: 15,
    score: 4,
    location: '第一餐厅一楼',
    images: `${userBase}/demo/food-rice.svg`,
    viewCount: 95,
    likeCount: 16,
    commentCount: 1,
  },
  {
    id: 1,
    title: '二餐麻辣香锅测评',
    content: '第二餐厅二楼麻辣香锅配菜比较新鲜，微辣口味更适合大多数同学。',
    price: 18.5,
    score: 4.5,
    location: '第二餐厅二楼8号档口',
    images: `${userBase}/demo/food-hotpot.svg`,
    viewCount: 126,
    likeCount: 23,
    commentCount: 2,
  },
];

const demoUsers = [
  { id: 1, username: 'admin', realname: '超级管理员', phone: '13800000000', email: 'admin@test.com', role: 1, status: 0, createTime: '2026-03-05 20:46:21' },
  { id: 2, username: 'student1', realname: '张三', phone: '13800000001', email: 's1@test.com', role: 0, status: 0, createTime: '2026-03-05 20:46:21' },
  { id: 3, username: 'foodlover', realname: '李静', phone: '13800000002', email: 'food@test.com', role: 0, status: 0, createTime: '2026-03-05 20:48:32' },
];

const demoCategories = [
  { id: 1, name: '第一餐厅', type: 0, sort: 1 },
  { id: 2, name: '第二餐厅', type: 0, sort: 2 },
  { id: 3, name: '校外周边', type: 0, sort: 3 },
  { id: 4, name: '川湘菜', type: 1, sort: 1 },
];

const demoNotices = [
  { id: 1, title: '本周食堂新品推荐', type: 2 },
  { id: 2, title: '校园美食节活动', type: 2 },
];

const userScreenshotStyle = `
  :root {
    font-family: "PingFang SC", "Hiragino Sans GB", "Microsoft YaHei", sans-serif !important;
  }
  html, body {
    background: #eef2f6 !important;
    color: #243447 !important;
  }
  body, input, textarea, button {
    font-family: "PingFang SC", "Hiragino Sans GB", "Microsoft YaHei", sans-serif !important;
  }
  .desktop-layout {
    background: #eef2f6 !important;
  }
  .sidebar {
    width: 228px !important;
    background: #2f3a4b !important;
    color: #d6deea !important;
  }
  .logo {
    height: 68px !important;
    line-height: 68px !important;
    background: #263242 !important;
    color: #ffffff !important;
    font-size: 26px !important;
    font-weight: 700 !important;
    letter-spacing: 0.5px !important;
    margin-bottom: 0 !important;
  }
  .menu {
    padding-top: 12px !important;
  }
  .menu-item {
    padding: 16px 22px !important;
    font-size: 17px !important;
    color: #d3dbe7 !important;
  }
  .menu-item .van-icon {
    font-size: 18px !important;
    margin-right: 10px !important;
  }
  .menu-item.active {
    background: #ead7b4 !important;
    color: #2f3a4b !important;
    box-shadow: inset 4px 0 0 #f1b75c !important;
    border-left: none !important;
  }
  .main-wrapper {
    background: #eef2f6 !important;
  }
  .header {
    height: 68px !important;
    padding: 0 28px !important;
    background: #ffffff !important;
    box-shadow: none !important;
    border-bottom: 1px solid #e4eaf0 !important;
  }
  .header-breadcrumb span {
    font-size: 17px !important;
    color: #3f4d5f !important;
    font-weight: 600 !important;
  }
  .header-right span {
    font-size: 15px !important;
    color: #6b7685 !important;
  }
  .content {
    padding: 22px 24px !important;
    background: #eef2f6 !important;
  }
  .page-content,
  .home-container,
  .profile-container,
  .my-comments-container,
  .my-posts-container,
  .detail-container {
    max-width: 1320px !important;
    margin: 0 auto !important;
  }
  .login-container {
    min-height: 100vh !important;
    padding: 72px 24px !important;
    background: #eef2f6 !important;
    display: flex !important;
    flex-direction: column !important;
    align-items: center !important;
    justify-content: center !important;
  }
  .login-container .logo {
    width: 680px !important;
    background: transparent !important;
    color: #243447 !important;
    font-size: 42px !important;
    text-align: center !important;
    height: auto !important;
    line-height: 1.3 !important;
    margin-bottom: 26px !important;
  }
  .login-container .van-form {
    width: 680px !important;
    background: #ffffff !important;
    border: 1px solid #e2e8f0 !important;
    border-radius: 20px !important;
    padding: 34px 38px 24px !important;
    box-shadow: 0 18px 40px rgba(15, 23, 42, 0.08) !important;
  }
  .login-container .van-cell-group {
    margin: 0 !important;
    background: transparent !important;
  }
  .login-container .van-cell {
    padding: 12px 0 !important;
    background: transparent !important;
  }
  .login-container .van-field__label {
    width: 88px !important;
    color: #526072 !important;
    font-size: 18px !important;
  }
  .home-container .van-search {
    padding: 0 0 16px 0 !important;
    background: transparent !important;
  }
  .home-container .van-search__content {
    background: #ffffff !important;
    border: 1px solid #dbe4ec !important;
    border-radius: 10px !important;
    box-shadow: 0 8px 24px rgba(15, 23, 42, 0.04) !important;
  }
  .my-swipe {
    overflow: hidden !important;
    border-radius: 14px !important;
    box-shadow: 0 12px 28px rgba(15, 23, 42, 0.06) !important;
    margin-bottom: 16px !important;
  }
  .my-swipe .van-image__img {
    object-fit: cover !important;
    object-position: center center !important;
  }
  .home-container .van-dropdown-menu {
    background: transparent !important;
  }
  .home-container .van-dropdown-menu__bar {
    height: 56px !important;
    background: #ffffff !important;
    border: 1px solid #dfe6ee !important;
    border-radius: 12px !important;
    box-shadow: 0 8px 20px rgba(15, 23, 42, 0.04) !important;
  }
  .posts-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr)) !important;
    gap: 16px !important;
    padding: 18px 0 0 !important;
  }
  .post-item {
    border: 1px solid #e2e8f0 !important;
    border-radius: 16px !important;
    background: #ffffff !important;
    box-shadow: 0 10px 24px rgba(15, 23, 42, 0.04) !important;
  }
  .post-item .van-card {
    padding: 18px !important;
    background: transparent !important;
  }
  .post-item .van-card__thumb,
  .post-item .van-card__thumb img {
    width: 124px !important;
    height: 124px !important;
    border-radius: 12px !important;
    overflow: hidden !important;
  }
  .van-card__title {
    font-size: 21px !important;
    line-height: 1.45 !important;
    font-weight: 700 !important;
    color: #1f2937 !important;
  }
  .van-card__desc {
    font-size: 17px !important;
    line-height: 1.6 !important;
    color: #6b7280 !important;
  }
  .van-card__price {
    font-size: 28px !important;
    font-weight: 700 !important;
    color: #172131 !important;
  }
  .card-footer-stats span {
    font-size: 15px !important;
    color: #66758a !important;
  }
  .van-nav-bar {
    background: #ffffff !important;
    border-bottom: 1px solid #e4eaf0 !important;
  }
  .van-nav-bar__title {
    font-size: 26px !important;
    font-weight: 700 !important;
    color: #243447 !important;
  }
  .van-nav-bar__text,
  .van-nav-bar .van-icon {
    font-size: 14px !important;
    color: #66758a !important;
  }
  .info-section,
  .comments-section,
  .comment-card,
  .post-card {
    background: #ffffff !important;
    border: 1px solid #e2e8f0 !important;
    border-radius: 16px !important;
    box-shadow: 0 12px 26px rgba(15, 23, 42, 0.04) !important;
  }
  .info-section,
  .comments-section {
    padding: 22px 24px !important;
  }
  .info-section h2,
  .user-info h3 {
    font-size: 26px !important;
    line-height: 1.45 !important;
    font-weight: 700 !important;
    color: #1f2937 !important;
  }
  .user-info p,
  .location,
  .desc,
  .comment-item,
  .comment-content,
  .post-content,
  .van-cell__title,
  .van-cell__value,
  .van-field__label,
  .van-field__control,
  .van-search__content input,
  .van-dropdown-item__title {
    font-size: 19px !important;
    line-height: 1.7 !important;
    color: #425466 !important;
  }
  .van-field__control::placeholder,
  .van-search__content input::placeholder {
    color: #7a8797 !important;
  }
  .price {
    font-size: 34px !important;
    font-weight: 700 !important;
    color: #111827 !important;
  }
  .comments-section h3,
  .post-header h3 {
    font-size: 22px !important;
    color: #243447 !important;
  }
  .comment-item {
    padding: 14px 0 !important;
    border-bottom: 1px solid #edf2f7 !important;
  }
  .comment-item .user {
    font-size: 18px !important;
    font-weight: 700 !important;
    color: #2563eb !important;
  }
  .empty-comment,
  .post-footer .time,
  .comment-footer span,
  .extra-actions span,
  .status-tag {
    font-size: 16px !important;
    color: #6b7280 !important;
  }
  .comment-card,
  .post-card {
    padding: 18px 20px !important;
  }
  .status-tag {
    display: inline-flex !important;
    align-items: center !important;
    padding: 4px 10px !important;
    border-radius: 999px !important;
  }
  .profile-container .header {
    padding: 10px 0 22px !important;
    box-shadow: none !important;
    border-bottom: none !important;
    background: transparent !important;
  }
  .user-info {
    margin-left: 18px !important;
  }
  .van-cell-group {
    overflow: hidden !important;
    border-radius: 14px !important;
    box-shadow: 0 10px 24px rgba(15, 23, 42, 0.04) !important;
  }
  .van-cell {
    min-height: 60px !important;
    padding: 16px 18px !important;
  }
  .detail-container {
    padding-bottom: 96px !important;
    background: #eef2f6 !important;
  }
  .inner-container {
    max-width: 1320px !important;
    margin: 0 auto !important;
  }
  .detail-container .my-swipe,
  .detail-container .van-image,
  .detail-container .van-image img {
    border-radius: 16px !important;
  }
  .van-action-bar {
    width: calc(100% - 48px) !important;
    max-width: 1320px !important;
    left: 50% !important;
    transform: translateX(-50%) !important;
    bottom: 16px !important;
    border: 1px solid #e2e8f0 !important;
    border-radius: 16px !important;
    overflow: hidden !important;
    box-shadow: 0 16px 32px rgba(15, 23, 42, 0.08) !important;
    background: #ffffff !important;
  }
  .van-action-bar-icon__text {
    font-size: 16px !important;
  }
  .van-popup {
    width: 860px !important;
    max-width: calc(100vw - 40px) !important;
    border-radius: 18px 18px 0 0 !important;
    padding: 22px !important;
    box-shadow: 0 18px 44px rgba(15, 23, 42, 0.16) !important;
  }
  .van-button,
  .van-button__text {
    font-size: 18px !important;
    font-weight: 600 !important;
  }
  .van-toast,
  .van-image__error {
    display: none !important;
  }
`;

const adminScreenshotStyle = `
  :root {
    font-family: "PingFang SC", "Hiragino Sans GB", "Microsoft YaHei", sans-serif !important;
  }
  html, body {
    background: #eef2f6 !important;
    color: #243447 !important;
  }
  body, input, button, textarea {
    font-family: "PingFang SC", "Hiragino Sans GB", "Microsoft YaHei", sans-serif !important;
  }
  .layout-container {
    background: #eef2f6 !important;
  }
  .aside {
    width: 228px !important;
    background: #2f3a4b !important;
  }
  .logo {
    height: 68px !important;
    line-height: 68px !important;
    background: #263242 !important;
    color: #ffffff !important;
    font-size: 26px !important;
    font-weight: 700 !important;
    letter-spacing: 0.5px !important;
  }
  .el-menu {
    background: transparent !important;
    border-right: none !important;
  }
  .el-menu-item {
    height: 52px !important;
    line-height: 52px !important;
    padding-left: 22px !important;
    font-size: 17px !important;
    color: #d4dce7 !important;
    background: transparent !important;
  }
  .el-menu-item .el-icon {
    font-size: 16px !important;
    margin-right: 10px !important;
  }
  .el-menu-item.is-active {
    color: #f3bc63 !important;
    background: #364255 !important;
    box-shadow: inset 3px 0 0 #f3bc63 !important;
  }
  .header {
    height: 68px !important;
    padding: 0 28px !important;
    background: #ffffff !important;
    border-bottom: 1px solid #e4eaf0 !important;
    box-shadow: none !important;
  }
  .header-breadcrumb {
    background: #3a4657 !important;
    border-radius: 6px !important;
    padding: 10px 16px !important;
    min-width: 420px !important;
  }
  .el-breadcrumb__inner,
  .el-breadcrumb__separator {
    color: #f8fbff !important;
    font-size: 16px !important;
    font-weight: 600 !important;
  }
  .el-dropdown-link,
  .header-right {
    font-size: 17px !important;
    color: #3f4d5f !important;
    font-weight: 600 !important;
  }
  .main-content {
    background: #eef2f6 !important;
    padding: 22px !important;
  }
  .el-card {
    border: 1px solid #e1e8f0 !important;
    border-radius: 10px !important;
    box-shadow: 0 10px 26px rgba(15, 23, 42, 0.04) !important;
    background: #ffffff !important;
  }
  .el-card__header {
    padding: 16px 20px !important;
    font-size: 22px !important;
    font-weight: 700 !important;
    color: #243447 !important;
  }
  .el-card__body {
    padding: 16px 18px 18px !important;
  }
  .card-header,
  .header {
    align-items: center !important;
  }
  .el-input__wrapper {
    min-height: 44px !important;
    border-radius: 8px !important;
    box-shadow: 0 0 0 1px #d7e0ea inset !important;
    background: #ffffff !important;
  }
  .el-input__inner {
    font-size: 16px !important;
    color: #334155 !important;
  }
  .el-button {
    height: 40px !important;
    padding: 0 18px !important;
    border-radius: 8px !important;
    font-size: 17px !important;
    font-weight: 600 !important;
  }
  .el-table,
  .el-pagination,
  .el-tag,
  .el-switch__label {
    font-size: 16px !important;
  }
  .el-table th.el-table__cell {
    background: #f7fafc !important;
    color: #526072 !important;
    font-weight: 700 !important;
    padding: 15px 0 !important;
  }
  .el-table td.el-table__cell {
    color: #2f3a4b !important;
    padding: 15px 0 !important;
  }
  .el-table .cell {
    padding: 0 8px !important;
    line-height: 1.6 !important;
    white-space: normal !important;
    word-break: break-word !important;
  }
  .el-tag {
    border-radius: 999px !important;
    font-weight: 600 !important;
  }
  .el-statistic__head {
    font-size: 16px !important;
    color: #64748b !important;
  }
  .el-statistic__content {
    font-size: 34px !important;
    color: #1f2937 !important;
  }
`;

async function applyUserStyle(page) {
  await page.addStyleTag({ content: userScreenshotStyle });
}

async function applyAdminStyle(page) {
  await page.addStyleTag({ content: adminScreenshotStyle });
}

async function capture() {
  const browser = await chromium.launch({ headless: true });

  const userContext = await browser.newContext({
    viewport: { width: 1440, height: 980 },
    deviceScaleFactor: 2,
  });
  const userPage = await userContext.newPage();
  userPage.setDefaultTimeout(60000);

  await userPage.route('**/api/interaction/my/comments', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: [
          { id: 201, postId: 3, content: '这家水果捞口感新鲜，适合晚自习后购买。', createTime: '2026-03-08T19:20:00' },
          { id: 202, postId: 2, content: '番茄牛腩盖饭分量足，性价比比较高。', createTime: '2026-03-09T12:15:00' },
          { id: 203, postId: 1, content: '页面筛选很直观，查看原文也很方便。', createTime: '2026-03-10T09:05:00' }
        ],
      }),
    });
  });

  await userPage.route('**/api/interaction/comments/*', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: [
          { id: 1, userId: 5, content: '水果很新鲜，晚上买的人很多。' },
          { id: 2, userId: 2, content: '界面清晰，分类筛选也比较方便。' },
          { id: 3, userId: 2, content: '适合作为日常点餐参考，位置描述也准确。' }
        ],
      }),
    });
  });

  await userPage.route('**/api/notice/list**', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: [
          { id: 1, title: '周末美食节', image: demoNoticeImage },
        ],
      }),
    });
  });

  await userPage.route('**/api/category/list**', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: demoCategories,
      }),
    });
  });

  await userPage.route('**/api/post/page**', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: {
          records: demoPosts.slice(0, 2),
          total: 2,
        },
      }),
    });
  });

  await userPage.route('**/api/post/*', async (route) => {
    const url = new URL(route.request().url());
    const id = Number(url.pathname.split('/').pop());
    const matched = demoPosts.find((item) => item.id === id);
    if (!matched) {
      await route.fallback();
      return;
    }
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: matched,
      }),
    });
  });

  await userPage.goto('http://localhost:5173/login', { waitUntil: 'domcontentloaded' });
  await applyUserStyle(userPage);
  await userPage.waitForTimeout(600);
  await userPage.screenshot({ path: path.join(outDir, 'user_login_real.png'), fullPage: true });

  await userPage.getByPlaceholder('用户名').fill('student1');
  await userPage.getByPlaceholder('密码').fill('123456');
  await userPage.getByRole('button', { name: '登录' }).click();
  await userPage.waitForURL('**/home');
  await applyUserStyle(userPage);
  await userPage.waitForTimeout(1200);
  await userPage.screenshot({ path: path.join(outDir, 'user_home_real.png'), fullPage: true });

  await userPage.locator('.post-item').first().click();
  await userPage.waitForURL('**/post/**');
  await applyUserStyle(userPage);
  await userPage.waitForTimeout(1200);
  await userPage.screenshot({ path: path.join(outDir, 'user_detail_real.png'), fullPage: true });
  await userPage.screenshot({ path: path.join(outDir, 'user_info_real.png'), fullPage: true });

  await userPage.getByRole('button', { name: '评论' }).click();
  await userPage.waitForTimeout(500);
  await userPage.getByPlaceholder('写下你的评论...').fill('这是一条用于论文截图展示的互动评论内容，重点展示清晰字号和完整信息。');
  await userPage.waitForTimeout(300);
  await userPage.screenshot({ path: path.join(outDir, 'user_interaction_comment_real.png'), fullPage: true });

  await userPage.goto('http://localhost:5173/publish', { waitUntil: 'domcontentloaded' });
  await applyUserStyle(userPage);
  await userPage.waitForTimeout(700);
  await userPage.screenshot({ path: path.join(outDir, 'user_publish_real.png'), fullPage: true });

  await userPage.goto('http://localhost:5173/profile', { waitUntil: 'domcontentloaded' });
  await applyUserStyle(userPage);
  await userPage.waitForTimeout(1000);
  await userPage.screenshot({ path: path.join(outDir, 'user_profile_real.png'), fullPage: true });

  await userPage.goto('http://localhost:5173/profile/comments', { waitUntil: 'domcontentloaded' });
  await applyUserStyle(userPage);
  await userPage.waitForTimeout(1000);
  await userPage.screenshot({ path: path.join(outDir, 'user_comment_list_real.png'), fullPage: true });

  await userContext.close();

  const adminContext = await browser.newContext({
    viewport: { width: 1600, height: 980 },
    deviceScaleFactor: 2,
  });
  const adminPage = await adminContext.newPage();
  adminPage.setDefaultTimeout(60000);

  await adminPage.route('**/api/admin/users**', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: {
          records: demoUsers,
          total: demoUsers.length,
        },
      }),
    });
  });

  await adminPage.route('**/api/admin/posts**', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: {
          records: demoPosts,
          total: demoPosts.length,
        },
      }),
    });
  });

  await adminPage.route('**/api/category/list**', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: demoCategories,
      }),
    });
  });

  await adminPage.route('**/api/notice/list**', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: demoNotices,
      }),
    });
  });

  await adminPage.goto('http://localhost:5174/login', { waitUntil: 'domcontentloaded' });
  await applyAdminStyle(adminPage);
  await adminPage.getByPlaceholder('管理员账号').fill('admin');
  await adminPage.getByPlaceholder('密码').fill('123456');
  await adminPage.getByRole('button', { name: '登 录' }).click();
  await adminPage.waitForURL('**/home');
  await applyAdminStyle(adminPage);
  await adminPage.waitForTimeout(1400);
  await adminPage.screenshot({ path: path.join(outDir, 'admin_dashboard_real.png'), fullPage: true });

  await adminPage.goto('http://localhost:5174/post', { waitUntil: 'domcontentloaded' });
  await applyAdminStyle(adminPage);
  await adminPage.waitForTimeout(900);
  await adminPage.screenshot({ path: path.join(outDir, 'admin_post_manage_real.png'), fullPage: true });

  await adminPage.goto('http://localhost:5174/category', { waitUntil: 'domcontentloaded' });
  await applyAdminStyle(adminPage);
  await adminPage.waitForTimeout(900);
  await adminPage.screenshot({ path: path.join(outDir, 'admin_category_real.png'), fullPage: true });

  await adminPage.goto('http://localhost:5174/user', { waitUntil: 'domcontentloaded' });
  await applyAdminStyle(adminPage);
  await adminPage.waitForTimeout(900);
  await adminPage.screenshot({ path: path.join(outDir, 'admin_user_manage_real.png'), fullPage: true });

  await adminPage.route('**/api/admin/comments**', async (route) => {
    await route.fulfill({
      status: 200,
      contentType: 'application/json',
      body: JSON.stringify({
        code: 200,
        msg: 'success',
        data: {
          records: [
            {
              id: 101,
              postId: 3,
              userId: 2,
              content: '这份美食测评很实用，位置描述也很准确。',
              createTime: '2026-03-08T10:22:00',
            },
            {
              id: 102,
              postId: 2,
              userId: 5,
              content: '评论区互动活跃，系统响应速度比较稳定。',
              createTime: '2026-03-09T14:10:00',
            },
          ],
          total: 2,
        },
      }),
    });
  });

  await adminPage.goto('http://localhost:5174/comment', { waitUntil: 'domcontentloaded' });
  await applyAdminStyle(adminPage);
  await adminPage.waitForTimeout(1300);
  await adminPage.screenshot({ path: path.join(outDir, 'admin_comment_manage_real.png'), fullPage: true });

  await adminContext.close();
  await browser.close();
}

capture().catch((err) => {
  console.error(err);
  process.exit(1);
});
