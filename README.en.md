# Zimin Chen

I study Data Science and Big Data Technology at the Southern University of Science and Technology (SUSTech). At the Chinese University of Hong Kong, Shenzhen, I work on how an agent decides whether to reuse a skill and how much spatial information a vision-language model retains after encoding a scene.

[中文主页](https://github.com/czm2270/czm2270) · [Google Scholar](https://scholar.google.com/citations?user=4CJaF6YAAAAJ) · [ORCID](https://orcid.org/0009-0008-2950-2748)

## Research

**Skill transfer and 3D visual understanding — CUHK-Shenzhen**

I implemented receiver-side skill selection and active probing. At a fixed probe budget, the revised rule admitted 51.4% of useful skills in simulation, up from 25.4%. In a separate set of experiments, I reproduced Qwen-3D inference on the ScanRefer and ScanQA validation sets and decoded RGB and depth from intermediate features. With decoder depth and training steps matched, layer 16 gave 4.081 dB higher RGB reconstruction PSNR than the output of the visual merger. [Project notes (中文)](https://github.com/czm2270/czm2270/tree/main/projects/agent-skills-and-3d)

**Early failure prediction for robot world models — University of Notre Dame, remote**

I collected 480 CausalWorld trajectories across 96 scenes and built a DreamerV3 pipeline to study the effect of changing object mass and friction. At step 16, 157 calibration trajectories had not yet reached success. On those trajectories, the failure predictor using the model's latent state scored 0.1879 on Brier loss, compared with 0.2345 for a static predictor. The static predictor still did better at step 8. [Experiment and comparison](https://github.com/czm2270/czm2270/blob/main/projects/robot-world-models/step-16.md)

**EnzCast — SUSTech**

I developed and deployed the enzyme kinetics inference service. I organized model selection by prediction target and exposed single-record and batch inference through a FastAPI service packaged with Docker. I am the fourth author of the paper, accepted by *Advanced Science* on December 4, 2026. The linked preprint uses the earlier EnzCast title. [Contribution and publication](https://github.com/czm2270/czm2270/tree/main/projects/enzcast) · [bioRxiv](https://doi.org/10.64898/2026.04.28.721430) · [Group repository](https://github.com/Mxc666/EnzCast)

## Retrieval and language models

- **BioX.** I developed frontend workflows for paper search and question answering, including date filtering and text-to-figure results. I also wrote a JATS XML prototype and counted 43,477 figure nodes in 10,000 PMC articles. [Project and figure lookup example](https://github.com/czm2270/czm2270/tree/main/projects/biox)
- **Education LLM.** I led a course project on instruction tuning and preference alignment with Qwen2.5-0.5B. The released SFT and DPO adapters and the three models' answers to the same recursion question show where the training helped and where the examples still fall short. [Adapters and example](https://github.com/czm2270/czm2270/tree/main/projects/educational-llm)
- **Reasoning and confidence calibration.** I led the comparison of direct answers, step-by-step reasoning and forced reflection. We recorded 2,400 responses across two models and two benchmarks. I kept track of unparseable answers because they changed the interpretation of the accuracy numbers. [Counts and scoring script](https://github.com/czm2270/czm2270/tree/main/projects/reasoning-calibration)

## Course projects

| Project | Contribution and result |
| --- | --- |
| [Meteorite image recognition](https://github.com/czm2270/czm2270/tree/main/projects/meteorite-recognition) | I worked on background normalization, full-image and crop-view training, and perceptual-hash grouping for validation. Our classifier scored 0.80446 F1 on the private Kaggle leaderboard. [Training code](https://github.com/czm2270/meteorite-identification-stage-2) |
| [Distributed factor computation](https://github.com/czm2270/czm2270/tree/main/projects/distributed-factors) | I worked on mapper-side aggregation, byte parsing and JVM tuning. End-to-end runtime fell from 146 to 16 seconds in the four-core Docker setup. The project includes a parser excerpt and a small runnable aggregation example. |
| [Dropout on MNIST](https://github.com/czm2270/czm2270/tree/main/projects/dropout) | I helped run the MLP comparisons and presented the training curves alongside the results from the original paper. The full-data and reduced-data experiments ended with opposite changes in test accuracy. |

## Other publication

I am the third author of a study of five Bai craft traditions in the Erhai Lake basin, published in *Nanfang Lunkan* in 2024 (issue 7). [Chinese title and citation](https://github.com/czm2270/czm2270/tree/main/projects/erhai-heritage)
