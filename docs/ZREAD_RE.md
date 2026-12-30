# Z阅读逆向分析（2026-12-30，jadx 反编译 17645 个文件）

基底：Legado fork（io.legado.app），Kotlin + Rhino + Cronet。
在其上加了整套 AI/TTS 层，关键结构：

## AI 多角色
- CharacterProfile 实体：name/aliases/gender/age/identity/personality/
  speakingStyle/traits/background/relations/timeline/confidence/mentionCount，
  按 bookUrl 存，跨章累积更新（firstChapter/lastChapterIndex）
- AiProfileTemplate：prompt + apiConfig + chapterGap（隔几章分析一次）+
  retryCount/timeoutSeconds/autoEnable，分析脚本即模板，可多套切换
- AiChapterFixTemplate / AiImageTemplate：章节修复、AI 生图同为模板化

## API 设置
- BgmAIProvider：name/url/apiKey/modelId/enabled，多供应商并存可切换
- BgmAIPrompt：音效/BGM 的 AI 提示词模板
- help/hunyuan：本地网关代理（混元/百炼/DeepSeek/MiniMax 客户端），
  把各家网页版接口转成统一 chat 接口

## TTS 插件与脚本
- help/audiobook/JReadVoicePluginRuntime + TtsPluginJsBridge：jread_voice 插件运行时
- TtsScript 实体：code + bindTtsEngines + isEnabled/order，分析/朗读脚本可绑引擎
- ui/tts/plugin：插件管理/编辑/登录页；ui/tts/script：脚本管理/编辑页

## 对听澜的启示
角色档案跨章累积、分析模板化、API 多供应商、脚本绑引擎——四点照此设计，
代码自研不复制。
