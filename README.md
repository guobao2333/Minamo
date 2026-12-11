# Minamo

Minamo 源自日语「水面」（みなも，语源为「水（み）の面（も）」）  
> 视野止步于表面，内核潜藏于水下——跨越用户态边界，借助 Shizuku 一窥水底，直达深处的权限界面。  
> Where the surface ends, the kernel begins. Bridging the boundary from user space to the depths beneath.

Minamo 是 LSPrivilege 的分支，一款面向 Android 的模块化内核临时提权工具，用于在支持的内核上获取临时 root 并加载 KernelSU、APatch 等 root 管理器。

本分支会延续 CVE-2026-43499 在 4.14 内核上的特化实现，并关闭所有对非4.14内核的支持。

未来可能会扩展至所有4系。  
由于4系**内核与系统碎片化严重**，因此这个愿景最终可能无法在本项目实现，我们会**尽力而为**。

> Q：为什么不保留5、6系内核支持？
> A：我无法把本就不是支持目标的工作尽数揽下，请不要为难开源项目的贡献和维护者。

## 支持设备

以下是已测试的内核及明确支持设备。

欢迎各位在相同内核但不同系统的设备上测试。

| 名称 | 型号 | 内核 | 系统版本号 |
| --- | --- | --- | --- |
| OPPO A53 5G | `PECM30` | `4.14.168+` | C.05 |

## 使用

1. 从 [KernelSU](https://github.com/tiann/KernelSU)、[SukiSU Nova(Ultra)](https://github.com/SukiSU-Nova/SukiSU-Nova)、[BakaSU/ReSukiSU](https://github.com/Baka-SU/BakaSU)、[KowSU](https://github.com/KOWX712/KernelSU) 或 [APatch](https://github.com/bmax121/APatch) 下载并安装管理器 APK。
2. Releases 中安装 APK 并打开。
3. 确认内核受支持后，点击 **执行**。

内核必须精确匹配 `uname -r`。

首先通过 ADB 启动 Shizuku，再运行 Minamo。然后点击状态卡授权。

任何自带 `libksud.so` 或 `libapd.so` 的 root 管理器都可提供 `ksud`/`apd` 用于加载模块。内置列表（KernelSU、SukiSU Nova(Ultra)、ReSukiSU、BakaSU、KowSU、APatch）会自动检测；其他管理器可在 **设置 → 根管理器** 中手动选择。缺 `ksud`/`apd` 时 W1/W2 仍可拿到 uid 0，但不会加载模块。

## 添加内核 profile

由于上游仅支持5、6系配置，而 Minamo 维护者目前没有太多精力实现4系**通用**配置（或许也是行不通的），因此我们暂不支持该功能。

## 参考

- [原生核心](src/core/README_ZH.md)
- [新增组件](docs/development/adding-a-component_ZH.md)、[工程规范](docs/development/engineering-standards_ZH.md)和[文档规范](docs/development/documentation-standards_ZH.md)

## 来源与许可证

跟随上游，同样采用 [Apache License 2.0](LICENSE)，基于以下项目：

- [NebuSec/CyberMeowfia](https://github.com/NebuSec/CyberMeowfia)
- [JoinChang/ghostlock-oneplus](https://github.com/JoinChang/ghostlock-oneplus)
- [x-spy/CVE-2026-43499-popsicle](https://github.com/x-spy/CVE-2026-43499-popsicle)
