[English](profile-ui-disable-plan.md) | [简体中文](profile-ui-disable-plan_ZH.md)

# 禁用 profile 管理界面计划（2026-12-10）

## 范围

Minamo 是 LSPrivilege 的下游分支，本分支当前只以 Linux 4.14 为支持目标。在经过验证的 4.14 profile 工作流就绪前，profile 编辑/导入界面保持禁用。上游 5.x/6.x 资产原样保留，但本分支不得将这些内核报告为受支持。

界面改动应可逆：profile 页面、Repository、ViewModel action、适配器和 profile 资产均保留。应用仍会独立加载并校验执行配置，不依赖用户打开配置页面。

## 入口与不变量

进入 profile 管理的两个入口是：
- Advanced 页的 Parameters 项；
- 主界面的激活/状态卡片。

Parameters 项置灰并显示原因。点击状态卡的非 Shizuku 分支时改为 Toast，不再导航；原有 Shizuku 授权分支保持不变。导航路径构建会提前退出，不论旧的可见性标志是否残留，都不会加入 profile 页面。About 路由仍可正常进入。

运行按钮根据实际阻塞原因提示：
- 内核不属于受支持的 4.14 范围：显示内核不受支持；
- profile 缺失或无效且配置管理已禁用：显示配置管理不可用；
- Shizuku 未就绪：保留原有 Shizuku 提示。

`kernelSupported`、`executionHasProfile` 与 profile 校验错误继续保持不同语义。

## 内核支持策略

`KernelSupportPolicy` 仅接受 4.14 系列版本，并且要求存在精确匹配的 profile。即使 5.x 或 6.x 存在匹配 profile，本分支也一律视为不受支持。这是应用侧的分支策略，不修改上游 profile 定义，也不代表这些 profile 在上游无效。

4.14 内核验证实现与攻击路径不属于本次改动范围。

## 改动内容

- 使用统一的 `ProfileEditingSupported = false` 开关控制 profile 导航和入口。
- Advanced 页 Parameters 项禁用并显示多语言说明。
- 状态卡使用既有 Toast effect；Shizuku 分支不变。
- 运行按钮提示区分内核不受支持与 profile 缺失/无效。
- 导航和内核策略单元测试覆盖 profile 子树不可达、About 路由、4.14 接受及 5.x/6.x 拒绝。
- 应用 package、namespace、applicationId、生成的 BuildInfo 包路径、AIDL 包、R8 keep 规则、测试、profile-core exporter 和 CI 测试类名统一迁移至 `io.github.guobao2333.minamo`。
- 应用显示名、Gradle root 名称、Release 产物名称及仓库入口统一使用 Minamo。

## 保留项

- `app/src/main/assets/kernel_profiles/` 不作修改；5.x/6.x profile 仍随包保留。
- profile 页面、ViewModel handler、适配器以及导入/导出实现继续留在代码库。
- Native exploit 源码、PRIV1 编码、内核验证例程和 native 可执行文件名均不变。
- 禁用/profile 相关界面内原有的上游 profile 文档 URL 暂时保留为上游引用，本批不重做这些卡片。

## 验证

- 五份 Android 语言资源 XML 均可解析，且拥有完全一致的 264 个键。
- 本批范围内的空白检查及独立 Kotlin 内核策略 harness 通过。
- 包名迁移前的 UI 改动已由用户在真机手动测试通过。
- 当前环境无法重复完整 Gradle 构建/测试：Wrapper 无法解析 `services.gradle.org`，不能下载 Gradle 9.7.1；同时没有配置 Android SDK。
- Native host tests 与本次改动无关；在 x86_64 宿主上会被现存 ARM `yield` 指令阻断。

包名迁移会产生新的 Android application ID。已有 LSPrivilege 安装及其数据不会自动迁移；除非后续有意设计迁移方案，否则 Minamo 会作为独立应用安装。
