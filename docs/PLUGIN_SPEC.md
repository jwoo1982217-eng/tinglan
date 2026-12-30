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
