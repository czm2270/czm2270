# 陈梓民 · Zimin Chen

[English](https://github.com/czm2270) · [Google Scholar](https://scholar.google.com/citations?user=4CJaF6YAAAAJ) · [ORCID](https://orcid.org/0009-0008-2950-2748)

南方科技大学统计与数据科学系本科生。我目前在香港中文大学（深圳）做智能体技能迁移和三维视觉研究。我关心两个问题：一个智能体学到的技能，换了任务还管不管用？视觉模型看过一个场景后，它的特征里还保留了多少空间信息？

## 代表性研究

**EnzCast 酶动力学推理服务 · 南方科技大学**

这项工作的期刊稿于 2026 年 12 月 4 日获 *Advanced Science* 接收，我是第四作者。我开发并部署了团队的推理服务，按预测任务选择模型，用 FastAPI 处理单条查询和 CSV 批量预测，并用 Docker 部署。[个人工作](https://github.com/czm2270/czm2270/blob/main/projects/enzcast/README.zh-CN.md) · [预印本](https://doi.org/10.64898/2026.04.28.721430) · [团队代码](https://github.com/Mxc666/EnzCast)

**智能体技能迁移与三维空间理解 · 香港中文大学（深圳）**

我在接收技能的一端实现了筛选和试用规则。同样的试用预算下，模拟实验中有用技能的接纳率从 25.4% 提高到 51.4%。在三维视觉项目里，我复现了 Qwen-3D 在 ScanRefer 和 ScanQA 上的推理流程，再用 RGB 和深度解码器检查不同层的特征。[技能筛选与视觉实验](https://github.com/czm2270/czm2270/blob/main/projects/agent-skills-and-3d/README.zh-CN.md)

**机器人世界模型 · 圣母大学远程科研**

我把 CausalWorld 推物仿真接到 DreamerV3，改变物体质量和摩擦系数，记录同一起点下的不同轨迹。在第 16 步仍未成功的 157 条校准轨迹上，静态模型预测最终失败的 Brier 分数是 0.2345，读过动作和观测历史的世界模型是 0.1879。只给前 8 步时，静态模型反而更好。[项目说明](https://github.com/czm2270/czm2270/blob/main/projects/robot-world-models/README.zh-CN.md) · [三种预测方法的比较](https://github.com/czm2270/czm2270/blob/main/projects/robot-world-models/step-16.md)

## 检索与语言模型

| 项目 | 我做的部分 |
| --- | --- |
| [BioX 生物医学检索](https://github.com/czm2270/czm2270/tree/main/projects/biox) | 开发文献检索与问答前端，做了按年份筛选及从文本查图的结果页。我还写了 JATS XML 原型，在一万篇 PMC 论文中统计到 43,477 个图节点。 |
| [教育问答模型](https://github.com/czm2270/czm2270/tree/main/projects/educational-llm) | 负责 Qwen2.5-0.5B 的教学指令微调、偏好对齐和回答评测。页面保留了三个版本回答同一道递归题的原文，也链接了两个公开适配器。 |
| [推理与置信度校准](https://github.com/czm2270/czm2270/tree/main/projects/reasoning-calibration) | 负责比较直接作答、逐步推理和强制反思，统一置信度评分。Qwen1.5-7B-Chat 在一组 200 题的反思回答里，有 84 次没给出脚本能识别的选项；项目页保留了这项计数。 |

## 课程项目

| 项目 | 工作与材料 |
| --- | --- |
| [陨石图像识别](https://github.com/czm2270/czm2270/tree/main/projects/meteorite-recognition) | 整理图像背景、比较整图与裁剪图的训练和融合，并按感知哈希划分验证集。课程项目的 Kaggle 私榜 F1 为 0.80446。[训练代码](https://github.com/czm2270/meteorite-identification-stage-2) |
| [高频行情因子计算](https://github.com/czm2270/czm2270/tree/main/projects/distributed-factors) | 在 Hadoop Mapper 内做局部聚合，直接解析报价字节并调优 JVM。四核 Docker 上，整套作业从 146 秒缩短到 16 秒。项目页附原解析代码节选和可运行的小例子。 |
| [MNIST 上的 Dropout 实验](https://github.com/czm2270/czm2270/tree/main/projects/dropout) | 参与全连接网络的对照实验，整理原论文的基准结果并汇报训练曲线。完整训练集和小训练集上，最后一轮测试准确率的变化方向相反。 |

## 另一篇合著论文

我也参与过大理州洱海流域白族手工艺的研究，合著论文发表于《南方论刊》2024 年第 7 期，署名第三。文章讨论扎染、刺绣、甲马、建筑彩绘和瓦猫泥塑如何传给下一代。[论文题名与出处](https://github.com/czm2270/czm2270/tree/main/projects/erhai-heritage)
