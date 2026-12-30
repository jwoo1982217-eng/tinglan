# 听澜 Tinglan 插件协议 v1

宿主只做四件事：书架、阅读器、听书播放器、插件运行时。
搜书、书源、TTS、主题全部由插件提供，宿主不内置任何书源/TTS 服务。

## 插件包格式
单个 JSON 文件（兼容墨听插件习惯），字段：
- id: 唯一标识，如 `tinglan.search.wanjuan`
- name / version / type: `search` | `tts` | `theme`
- permissions.network: 域名白名单（确切域名，禁止通配符，条数克制）
- userVars: 用户可填配置（API Key、代理地址等），宿主加密存储
- code: JS 代码字符串，运行在沙箱中

## 沙箱 API（宿主注入）
- `ctx.fetch(url, opts)` 受白名单约束的网络请求
- `ctx.storage.get/set` 插件私有存储
- `ctx.log(msg)` 调试日志
- 无文件系统、无任意代码执行、无宿主内部对象访问

## search 插件接口
- `search(query, page)` -> [{title, author, cover, intro, url, source}]
- `toc(bookUrl)` -> [{title, url}]
- `content(chapterUrl)` -> {title, text}

## tts 插件接口
- `voices()` -> [{id, displayName, voiceTag, group, subGroup, thirdGroup}]
  （兼容 jread_voice 三级分组：库名/年龄性别/风格）
- `synthesize(text, voiceId, opts)` -> {audioUrl | audioBase64, format}
- opts 含情绪指令透传（方括号指令由插件决定是否支持）

## theme 插件接口
- 纯数据：颜色、阅读背景、字体、行距，无代码执行

## JS 书源兼容模式（用户 2026-12-30 定）
除自有插件协议外，兼容 Legado/Z阅读 JS 书源格式：导入书源 JSON，
宿主用 Rhino 执行其规则（searchUrl/ruleSearch/ruleBookInfo/ruleToc/ruleContent，
含 @js: 与 <js> 片段、java.* 桥接子集），发现页与自有搜书插件并列可选。
先支持常用子集：GET/POST 搜索、CSS/XPath/JSONPath 规则、目录与正文抓取；
冷门 API 逐步补。书源文件不内置，用户自行导入。
- 源类型：小说/漫画/视频/听书四类，JS 书源按 bookSourceType 分流，
  漫画走图片阅读器、视频走播放器、听书走听书页；发现页顶部类型切换（用户 2026-12-30 定）
- 播放器：听书与视频共用 player 模块，底层用 open-ani/mediamp
  （Compose Multiplatform 音视频播放器，安卓/iOS/桌面）；听书加后台播放、
  通知栏控制、倍速、定时；视频加全屏、手势亮度音量、选集
- AI 多角色朗读（用户 2026-12-30 定，仿 Z阅读）：听书前用 AI 分析章节，
  拆分旁白/对白、识别角色性别年龄情绪，按音色库三级分组自动配音色，
  情绪指令透传 TTS 插件；角色-音色映射可手动改并跨章记住。
  AI 接口走插件（用户自填 API），分析结果缓存避免重复消耗。
- API 设置：AI 分析接口（地址/Key/模型）统一在我的页配置，多角色与净化共用
- 分析脚本：多角色分析提示词/脚本可编辑、可导入导出，支持自定义角色识别规则
- 音效：听书环境音效（雨声/篝火/海浪等）与背景音乐混音，音量独立调节，音效包插件化
