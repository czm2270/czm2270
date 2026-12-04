# Skill transfer and 3D visual understanding

[中文版](README.zh-CN.md)

Since August 2026, I have worked with Prof. Fangxin Wang at the Chinese University of Hong Kong, Shenzhen. My experiments look at how agents choose skills to reuse and what a vision-language model remembers about a scene.

## When should an agent adopt a skill?

A skill that helps on one set of tasks can cause errors on another. I implemented a way for the receiving agent to try a candidate skill on a small set of examples before deciding whether to keep it. I tracked both kinds of changes in its answers, counting which mistakes the skill fixed and which correct answers it turned into mistakes.

With the same number of trials available, the revised rule accepted 51.4% of the useful skills in simulation, up from 25.4% under the original rule. [SkillOpt](https://github.com/microsoft/SkillOpt)

## What can we recover from a visual representation?

I reproduced Qwen-3D inference on the ScanRefer and ScanQA validation sets. To see which visual features retained image detail, I trained decoders to reconstruct RGB images and depth maps from different layers. With decoder depth and training steps held constant, the features from layer 16 gave **4.081 dB higher RGB reconstruction PSNR** than the output of the visual merger. PSNR measures how closely the reconstruction matches the image. Spatial question answering can be tested separately against the answers in ScanQA. [ScanRefer](https://github.com/daveredrum/ScanRefer) · [ScanQA](https://github.com/ATR-DBI/ScanQA)

I also adapted CroCo to encode a depth map in one eighth as many scalar values as the original. In a separate experiment, I varied the visual input or its positional encoding and recorded how the answers changed across 164 intervention settings and 103,440 predictions.
