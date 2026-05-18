from __future__ import annotations

import math
import subprocess
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
OUT_DIR = ROOT / "thesis_images"
RSVG = "/opt/homebrew/bin/rsvg-convert"
FONT = "'Songti SC','STSong','SimSun',serif"


def esc(text: str) -> str:
    return (
        text.replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace('"', "&quot;")
    )


class SvgDoc:
    def __init__(self, width: int, height: int, title: str):
        self.width = width
        self.height = height
        self.parts = [
            f'<svg xmlns="http://www.w3.org/2000/svg" width="{width}" height="{height}" viewBox="0 0 {width} {height}">',
            "<defs>",
            "<marker id=\"arrow\" markerWidth=\"10\" markerHeight=\"10\" refX=\"8\" refY=\"3\" orient=\"auto\" markerUnits=\"strokeWidth\">",
            "<path d=\"M0,0 L8,3 L0,6 z\" fill=\"#666\"/>",
            "</marker>",
            "</defs>",
            "<style>",
            ".box{fill:#fff;stroke:#666;stroke-width:1.2;}",
            ".round{fill:#fff;stroke:#666;stroke-width:1.2;rx:10;ry:10;}",
            ".line{stroke:#666;stroke-width:1.2;fill:none;}",
            ".arrow{stroke:#666;stroke-width:1.2;fill:none;marker-end:url(#arrow);}",
            ".oval{fill:#fff;stroke:#666;stroke-width:1.2;}",
            ".diamond{fill:#fff;stroke:#666;stroke-width:1.2;}",
            ".title{font-family:%s;font-size:18px;font-weight:700;fill:#333;}" % FONT,
            ".label{font-family:%s;font-size:14px;fill:#333;}" % FONT,
            ".small{font-family:%s;font-size:12px;fill:#333;}" % FONT,
            ".tiny{font-family:%s;font-size:11px;fill:#333;}" % FONT,
            ".key{font-family:%s;font-size:12px;font-weight:700;fill:#333;}" % FONT,
            "</style>",
            f'<rect width="{width}" height="{height}" fill="#fff"/>',
            f'<text x="{width/2:.1f}" y="38" text-anchor="middle" class="title">{esc(title)}</text>',
        ]

    def add(self, snippet: str):
        self.parts.append(snippet)

    def line(self, x1: float, y1: float, x2: float, y2: float, arrow: bool = False):
        cls = "arrow" if arrow else "line"
        self.add(f'<path d="M{x1:.1f} {y1:.1f} L{x2:.1f} {y2:.1f}" class="{cls}"/>')

    def polyline(self, pts: list[tuple[float, float]], arrow: bool = False):
        cls = "arrow" if arrow else "line"
        path = " L".join(f"{x:.1f} {y:.1f}" for x, y in pts)
        self.add(f'<path d="M{path}" class="{cls}"/>')

    def box(self, x: float, y: float, w: float, h: float, text: str, cls: str = "box", font: str = "label"):
        self.add(f'<rect x="{x:.1f}" y="{y:.1f}" width="{w:.1f}" height="{h:.1f}" class="{cls}"/>')
        self.multiline_text(x + w / 2, y + h / 2, text, font=font)

    def diamond(self, x: float, y: float, w: float, h: float, text: str):
        cx = x + w / 2
        cy = y + h / 2
        pts = [(cx, y), (x + w, cy), (cx, y + h), (x, cy)]
        path = " ".join(f"{px:.1f},{py:.1f}" for px, py in pts)
        self.add(f'<polygon points="{path}" class="diamond"/>')
        self.multiline_text(cx, cy, text, font="label")

    def ellipse(self, cx: float, cy: float, rx: float, ry: float, text: str, font: str = "small"):
        self.add(f'<ellipse cx="{cx:.1f}" cy="{cy:.1f}" rx="{rx:.1f}" ry="{ry:.1f}" class="oval"/>')
        self.multiline_text(cx, cy, text, font=font)

    def multiline_text(self, cx: float, cy: float, text: str, font: str = "label", line_gap: int = 16):
        lines = text.split("\n")
        start_y = cy - (len(lines) - 1) * line_gap / 2 + 4
        parts = [f'<text x="{cx:.1f}" y="{start_y:.1f}" text-anchor="middle" class="{font}">']
        for idx, line in enumerate(lines):
            dy = 0 if idx == 0 else line_gap
            parts.append(f'<tspan x="{cx:.1f}" dy="{dy}">{esc(line)}</tspan>')
        parts.append("</text>")
        self.add("".join(parts))

    def save(self, stem: str):
        self.parts.append("</svg>")
        svg_path = OUT_DIR / f"{stem}.svg"
        png_path = OUT_DIR / f"{stem}.png"
        svg_path.write_text("\n".join(self.parts), encoding="utf-8")
        subprocess.run([RSVG, str(svg_path), "-o", str(png_path)], check=True)


def draw_user_post_flowchart():
    doc = SvgDoc(1220, 900, "用户发帖业务流程图")
    bw, bh = 230, 44
    doc.box(495, 70, bw, bh, "开始")
    doc.box(450, 140, 320, 50, "进入发布页面")
    doc.box(420, 220, 380, 54, "录入标题、正文、价格、评分、位置、图片等信息")
    doc.diamond(465, 310, 290, 90, "发帖信息是否\n填写完整")
    doc.box(120, 430, 280, 52, "提示补全必填项并返回编辑")
    doc.diamond(465, 430, 290, 90, "当前是否\n已登录")
    doc.box(850, 430, 250, 52, "提示先登录后再发布")
    doc.box(465, 550, 290, 52, "提交发帖请求")
    doc.diamond(465, 640, 290, 90, "帖子是否\n发布成功")
    doc.box(120, 760, 280, 52, "提示发布失败并返回编辑")
    doc.box(850, 760, 250, 52, "返回成功并跳转帖子列表")
    doc.box(495, 830, bw, bh, "结束")

    for top, bottom in [(114, 140), (190, 220), (274, 310)]:
        doc.line(610, top, 610, bottom, arrow=True)
    doc.line(610, 400, 610, 430, arrow=True)
    doc.line(610, 520, 610, 550, arrow=True)
    doc.line(610, 602, 610, 640, arrow=True)
    doc.line(610, 730, 610, 830, arrow=True)

    doc.polyline([(465, 355), (260, 355), (260, 430)], arrow=True)
    doc.multiline_text(420, 344, "否", font="small")
    doc.polyline([(260, 482), (260, 600), (420, 600), (420, 247)], arrow=True)

    doc.polyline([(755, 355), (755, 430)], arrow=True)
    doc.multiline_text(780, 344, "是", font="small")

    doc.polyline([(755, 475), (850, 475)], arrow=True)
    doc.multiline_text(800, 464, "否", font="small")
    doc.polyline([(975, 482), (975, 610), (800, 610), (800, 247)], arrow=True)

    doc.polyline([(755, 685), (850, 685), (850, 760)], arrow=True)
    doc.multiline_text(800, 674, "是", font="small")
    doc.polyline([(850, 812), (850, 852), (725, 852)], arrow=True)

    doc.polyline([(465, 685), (260, 685), (260, 760)], arrow=True)
    doc.multiline_text(420, 674, "否", font="small")
    doc.polyline([(400, 786), (420, 786), (420, 247)], arrow=True)
    doc.save("user_post_flowchart")


def draw_admin_audit_flowchart():
    doc = SvgDoc(1260, 920, "管理员帖子审核业务流程图")
    doc.box(520, 70, 220, 44, "开始")
    doc.box(500, 140, 260, 44, "管理员登录后台管理系统")
    doc.box(470, 215, 320, 52, "进入帖子管理页面并查看\n待处理帖子信息")
    doc.box(490, 300, 280, 44, "选择目标帖子并查看正文、图片等内容")
    doc.diamond(495, 385, 270, 90, "内容是否存在明显\n违规或失真信息")
    doc.box(900, 405, 250, 56, "设置状态为 2（违规下架）\n禁止前台继续展示")
    doc.diamond(495, 525, 270, 90, "信息是否完整且\n允许公开展示")
    doc.box(110, 545, 250, 56, "设置状态为 0（待审核）\n保留后续复核入口")
    doc.box(900, 545, 250, 56, "设置状态为 1（正常）\n允许前台检索与详情访问")
    doc.box(470, 680, 320, 56, "保存审核结果并更新帖子状态")
    doc.box(500, 790, 260, 44, "刷新管理列表并展示审核结果")
    doc.box(520, 855, 220, 44, "结束")

    for a, b in [(114, 140), (184, 215), (267, 300), (344, 385), (615, 680), (736, 790), (834, 855)]:
        doc.line(630, a, 630, b, arrow=True)

    doc.polyline([(765, 430), (900, 430)], arrow=True)
    doc.multiline_text(815, 418, "是", font="small")
    doc.polyline([(1025, 461), (1025, 708), (790, 708)], arrow=True)
    doc.polyline([(495, 430), (235, 430), (235, 570), (495, 570)], arrow=True)
    doc.multiline_text(435, 418, "否", font="small")
    doc.polyline([(495, 570), (360, 570)], arrow=True)
    doc.multiline_text(432, 558, "否", font="small")
    doc.polyline([(235, 601), (235, 708), (470, 708)], arrow=True)
    doc.polyline([(765, 570), (900, 570)], arrow=True)
    doc.multiline_text(815, 558, "是", font="small")
    doc.polyline([(900, 601), (900, 708), (790, 708)], arrow=True)
    doc.save("admin_audit_flowchart")


def draw_comment_interaction_flowchart():
    doc = SvgDoc(1260, 920, "评论与互动流程图")
    doc.box(520, 70, 220, 44, "开始")
    doc.box(470, 140, 320, 50, "用户进入帖子详情页并查看正文与评论区")
    doc.diamond(495, 230, 270, 90, "用户是否已登录")
    doc.box(900, 250, 250, 50, "提示登录后才可评论、点赞、收藏")
    doc.box(470, 355, 320, 50, "选择互动类型：评论 / 点赞 / 收藏")
    doc.diamond(495, 445, 270, 90, "互动请求参数\n是否合法")
    doc.box(120, 465, 250, 50, "提示参数错误并返回详情页")
    doc.box(470, 580, 320, 50, "后端写入评论或更新互动状态")
    doc.diamond(495, 670, 270, 90, "操作是否成功")
    doc.box(120, 790, 250, 50, "提示操作失败并返回详情页")
    doc.box(900, 790, 250, 50, "刷新互动计数与评论列表并提示成功")
    doc.box(520, 855, 220, 44, "结束")

    for a, b in [(114, 140), (190, 230), (320, 355), (405, 445), (535, 580), (630, 670), (760, 855)]:
        doc.line(630, a, 630, b, arrow=True)

    doc.polyline([(765, 275), (900, 275)], arrow=True)
    doc.multiline_text(812, 264, "否", font="small")
    doc.polyline([(1025, 300), (1025, 350), (790, 350)], arrow=True)

    doc.polyline([(495, 490), (370, 490)], arrow=True)
    doc.multiline_text(445, 478, "否", font="small")
    doc.polyline([(245, 515), (245, 740), (470, 740)], arrow=True)

    doc.polyline([(765, 715), (900, 715), (900, 790)], arrow=True)
    doc.multiline_text(810, 704, "是", font="small")
    doc.polyline([(900, 840), (900, 875), (740, 875)], arrow=True)

    doc.polyline([(495, 715), (245, 715), (245, 790)], arrow=True)
    doc.multiline_text(445, 704, "否", font="small")
    doc.polyline([(370, 815), (470, 815), (470, 380)], arrow=True)
    doc.save("comment_interaction_flowchart")


def draw_system_overall_business_flowchart():
    doc = SvgDoc(1360, 980, "系统总体业务流程图")
    doc.box(570, 70, 220, 44, "开始")
    doc.box(520, 140, 320, 50, "用户注册 / 登录系统")
    doc.box(500, 220, 360, 50, "首页浏览与多条件检索，查看帖子详情")
    doc.diamond(545, 310, 270, 90, "是否发起\n内容互动")
    doc.box(140, 330, 280, 50, "执行点赞、收藏、评论并更新互动数据")
    doc.diamond(545, 430, 270, 90, "是否发布\n新帖子")
    doc.box(140, 450, 280, 50, "继续浏览帖子与历史内容")
    doc.box(500, 560, 360, 50, "提交发帖请求并进入审核队列")
    doc.box(500, 650, 360, 50, "管理员登录后台执行用户、帖子、评论管理")
    doc.diamond(545, 740, 270, 90, "审核是否\n通过")
    doc.box(140, 760, 280, 50, "驳回或下架并反馈原因")
    doc.box(940, 760, 280, 50, "帖子公开展示并进入后续互动循环")
    doc.box(570, 900, 220, 44, "结束")

    for a, b in [(114, 140), (190, 220), (270, 310), (520, 560), (610, 650), (700, 740), (830, 900)]:
        doc.line(680, a, 680, b, arrow=True)

    doc.polyline([(545, 355), (420, 355), (420, 330)], arrow=True)
    doc.multiline_text(500, 344, "是", font="small")
    doc.polyline([(420, 380), (420, 430), (545, 430)], arrow=True)

    doc.polyline([(815, 355), (960, 355), (960, 430), (815, 430)], arrow=True)
    doc.multiline_text(855, 344, "否", font="small")

    doc.polyline([(545, 475), (420, 475), (420, 450)], arrow=True)
    doc.multiline_text(500, 464, "否", font="small")
    doc.polyline([(420, 500), (420, 675), (500, 675)], arrow=True)

    doc.polyline([(815, 475), (815, 560)], arrow=True)
    doc.multiline_text(840, 464, "是", font="small")

    doc.polyline([(545, 785), (420, 785), (420, 760)], arrow=True)
    doc.multiline_text(500, 774, "否", font="small")
    doc.polyline([(420, 810), (420, 930), (570, 930)], arrow=True)

    doc.polyline([(815, 785), (940, 785)], arrow=True)
    doc.multiline_text(860, 774, "是", font="small")
    doc.polyline([(1080, 810), (1080, 930), (790, 930)], arrow=True)
    doc.save("system_overall_business_flowchart")


def draw_function_structure(stem: str, title: str, root_label: str, modules: list[tuple[str, list[str]]]):
    width, height = 1440, 980
    doc = SvgDoc(width, height, title)
    root_w, root_h = 180, 44
    root_x, root_y = (width - root_w) / 2, 72
    doc.box(root_x, root_y, root_w, root_h, root_label)

    parent_w, parent_h = 170, 44
    child_w, child_h = 140, 36
    gap = 32
    total_parent_width = len(modules) * parent_w + (len(modules) - 1) * gap
    start_x = (width - total_parent_width) / 2
    parent_y = 190
    branch_y = 150
    doc.line(width / 2, root_y + root_h, width / 2, branch_y)
    doc.line(start_x + parent_w / 2, branch_y, start_x + total_parent_width - parent_w / 2, branch_y)

    child_top = 330
    for idx, (parent, children) in enumerate(modules):
        px = start_x + idx * (parent_w + gap)
        pcx = px + parent_w / 2
        doc.line(pcx, branch_y, pcx, parent_y)
        doc.box(px, parent_y, parent_w, parent_h, parent)
        doc.line(pcx, parent_y + parent_h, pcx, child_top - 24)
        for c_idx, child in enumerate(children):
            cy = child_top + c_idx * 74
            cx = px + (parent_w - child_w) / 2
            doc.line(pcx, child_top - 24, pcx, cy)
            doc.box(cx, cy, child_w, child_h, child, font="small")

    doc.save(stem)


def draw_entity_attr(stem: str, title: str, entity_name: str, entity_desc: str, attrs: list[tuple[str, str, bool]], width: int = 1200, height: int = 860):
    doc = SvgDoc(width, height, title)
    cx, cy = width / 2, height / 2 + 20
    box_w, box_h = 220, 70

    rx_pos = width * 0.34
    ry_pos = height * 0.29
    count = len(attrs)
    for idx, (attr, desc, is_key) in enumerate(attrs):
        angle = -math.pi / 2 + idx * (2 * math.pi / count)
        ax = cx + rx_pos * math.cos(angle)
        ay = cy + ry_pos * math.sin(angle)
        doc.line(cx, cy, ax, ay)
        label = f"{attr}\n{desc}"
        doc.ellipse(ax, ay, 108, 40, label, font="key" if is_key else "small")
    doc.box(cx - box_w / 2, cy - box_h / 2, box_w, box_h, f"{entity_name}\n{entity_desc}")
    doc.save(stem)


def main():
    draw_user_post_flowchart()
    draw_admin_audit_flowchart()
    draw_comment_interaction_flowchart()
    draw_system_overall_business_flowchart()

    draw_function_structure(
        "user_function_structure_detail",
        "前台用户端详细功能结构图",
        "前台用户端",
        [
            ("账户认证", ["用户注册", "账号登录", "密码重置"]),
            ("首页浏览", ["轮播公告", "帖子列表", "下拉刷新与分页"]),
            ("条件检索", ["关键字查询", "食堂筛选", "菜系/口味筛选", "价格排序"]),
            ("帖子互动", ["详情浏览", "点赞操作", "收藏操作", "评论盖楼"]),
            ("图文发布", ["新建帖子", "编辑帖子", "评分与价格录入", "图片地址维护"]),
            ("个人中心", ["我的发布", "我的收藏", "我的评论", "资料维护"]),
        ],
    )

    draw_function_structure(
        "admin_function_structure_detail",
        "后台管理员端详细功能结构图",
        "后台管理员端",
        [
            ("权限认证", ["管理员登录", "令牌校验", "角色鉴权"]),
            ("数据总览", ["用户总量", "帖子总量", "待审核统计", "热门帖子排行"]),
            ("用户管理", ["分页查询", "关键字检索", "账号禁用/恢复"]),
            ("内容监管", ["帖子审核", "违规下架", "评论删除"]),
            ("基础配置", ["食堂分类维护", "菜系分类维护", "口味分类维护"]),
            ("公告管理", ["普通公告发布", "轮播图配置", "排序控制"]),
        ],
    )

    draw_entity_attr(
        "entity_user_attr",
        "系统用户实体属性图",
        "sys_user",
        "系统用户",
        [
            ("id(PK)", "主键编号", True),
            ("username", "登录账号", False),
            ("password", "加密密码", False),
            ("realname", "真实姓名", False),
            ("email", "邮箱地址", False),
            ("phone", "联系电话", False),
            ("avatar", "头像地址", False),
            ("role", "角色标识", False),
            ("status", "账号状态", False),
            ("create_time", "创建时间", False),
            ("update_time", "更新时间", False),
        ],
    )

    draw_entity_attr(
        "entity_post_attr",
        "美食帖子实体属性图",
        "food_post",
        "美食帖子",
        [
            ("id(PK)", "帖子主键", True),
            ("user_id(FK)", "发布者编号", False),
            ("title", "帖子标题", False),
            ("content", "正文内容", False),
            ("images", "图片地址集", False),
            ("price", "价格信息", False),
            ("score", "评分值", False),
            ("canteen_id(FK)", "食堂分类", False),
            ("dish_id(FK)", "菜系分类", False),
            ("flavor_id(FK)", "口味分类", False),
            ("location", "具体地点", False),
            ("status", "审核状态", False),
            ("view_count", "浏览次数", False),
            ("like_count", "点赞数量", False),
            ("comment_count", "评论数量", False),
            ("collect_count", "收藏数量", False),
            ("create_time", "发布时间", False),
            ("update_time", "更新时间", False),
        ],
        width=1480,
        height=1020,
    )

    draw_entity_attr(
        "entity_comment_attr",
        "评论实体属性图",
        "post_comment",
        "帖子评论",
        [
            ("id(PK)", "评论主键", True),
            ("post_id(FK)", "所属帖子", False),
            ("user_id(FK)", "评论用户", False),
            ("content", "评论内容", False),
            ("parent_id", "父评论编号", False),
            ("reply_to_user_id", "回复对象", False),
            ("status", "评论状态", False),
            ("create_time", "评论时间", False),
        ],
    )

    draw_entity_attr(
        "entity_interaction_attr",
        "用户互动实体属性图",
        "user_interaction",
        "用户互动",
        [
            ("id(PK)", "互动主键", True),
            ("user_id(FK)", "互动用户", False),
            ("target_id(FK)", "目标帖子", False),
            ("type", "点赞/收藏", False),
            ("create_time", "互动时间", False),
        ],
    )

    draw_entity_attr(
        "entity_category_attr",
        "分类字典实体属性图",
        "sys_category",
        "分类字典",
        [
            ("id(PK)", "分类主键", True),
            ("name", "分类名称", False),
            ("type", "分类类型", False),
            ("sort", "排序值", False),
            ("create_time", "创建时间", False),
        ],
    )

    draw_entity_attr(
        "entity_notice_attr",
        "系统公告实体属性图",
        "sys_notice",
        "系统公告",
        [
            ("id(PK)", "公告主键", True),
            ("title", "公告标题", False),
            ("content", "公告内容", False),
            ("type", "公告类型", False),
            ("image", "封面地址", False),
            ("status", "显示状态", False),
            ("sort", "排序值", False),
            ("create_time", "创建时间", False),
            ("update_time", "更新时间", False),
        ],
    )


if __name__ == "__main__":
    main()
