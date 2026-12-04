# 从岩石照片辨认陨石

南方科技大学 STA326 数据科学实践课程项目，2026 年 4–5 月。任务是给一张岩石照片，判断它是不是陨石。训练照片的背景杂乱，而测试照片大多是白底，背景本身就可能影响模型判断。

我们先分割训练照片中的石块、统一背景，再分别用整图和前景裁剪图训练 ConvNeXt-Large，最后合并两种视角的预测。划分验证集时，先按感知哈希把近似重复的照片分到同一组，减少同一块石头的近似照片同时出现在训练和验证中的机会。这个方案在 Kaggle 私榜上的 F1 为 0.80446。

我在第二阶段比较整张照片和裁剪图的作用，并针对容易被误判成陨石的普通石块试了困难负样本挖掘。最终提交还要把概率变成类别，我比较了不同阳性比例下的阈值，再确定提交方案。

[项目代码和运行方法](https://github.com/czm2270/meteorite-identification-stage-2) · [训练图像预处理](https://github.com/czm2270/meteorite-identification-stage-2/blob/main/scripts/preprocess_train_match_test.py) · [分类训练流程](https://github.com/czm2270/meteorite-identification-stage-2/blob/main/stage2_pipeline.py)
