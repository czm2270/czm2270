# EnzCast 酶动力学推理服务

[English](README.md)

在南方科技大学徐鹰教授团队，我负责将 EnzCast 的预测功能接入网页服务。用户可以提交一组酶和底物，也可以上传包含多条记录的 CSV。我整理了单任务和多任务模型的调用方式，按预测目标选择权重，把结果返回到同一个界面。后端使用 FastAPI，部署环境用 Docker 封装。

在推理端，我用 PyTorch 处理 ESM-2 的蛋白序列特征，并接入结构图特征。单条和批量请求共用模型选择、结果处理流程。团队仓库中的[最小验证脚本](https://github.com/Mxc666/EnzCast/blob/main/examples/run_minimal_verification.py)和[参考输出](https://github.com/Mxc666/EnzCast/blob/main/examples/kinbench_sample_reference_predictions.csv)可以用来核对示例预测。

我是预印本的第四作者，预印本列出的论文贡献是正式分析（formal analysis）和验证（validation）。期刊稿 *Bayesian calibration of condition-aware enzyme kinetic priors yields patient-specific effective tumour kinetics* 于 2026 年 12 月 4 日获 *Advanced Science* 接收。预印本保留了以 *EnzCast* 开头的原标题。

[bioRxiv 预印本](https://doi.org/10.64898/2026.04.28.721430) · [团队代码仓库](https://github.com/Mxc666/EnzCast)
