# Zimin Chen

[中文版](https://github.com/czm2270/czm2270/blob/main/README.zh-CN.md) · [Google Scholar](https://scholar.google.com/citations?user=4CJaF6YAAAAJ) · [ORCID](https://orcid.org/0009-0008-2950-2748)

I'm a data science undergraduate at Southern University of Science and Technology (SUSTech). In Fangxin Wang’s group at the Chinese University of Hong Kong, Shenzhen, I study how agents decide which skills to reuse and what vision-language models remember about the layout of a scene.

## Selected research

**EnzCast — SUSTech**

I built and deployed the web service for our enzyme kinetics models. Researchers can submit one enzyme–substrate pair or a CSV file and get predictions from the appropriate model. I’m the fourth author of the paper, which *Advanced Science* accepted on December 4, 2026. [Inference service and my role](https://github.com/czm2270/czm2270/tree/main/projects/enzcast) · [Preprint](https://doi.org/10.64898/2026.04.28.721430) · [Team code](https://github.com/Mxc666/EnzCast)

**Skill transfer and 3D visual understanding — CUHK-Shenzhen**

I wrote the rule an agent uses to try out another agent’s skill before adopting it. With the same number of trials, the revised rule accepted 51.4% of useful skills in simulation, up from 25.4%. I also reproduced Qwen-3D inference on ScanRefer and ScanQA and trained decoders to see how much of an image could be recovered from different layers. [Skill selection and visual decoding experiments](https://github.com/czm2270/czm2270/tree/main/projects/agent-skills-and-3d)

**Early failure prediction for robot world models — University of Notre Dame, remote**

Can the first few movements of a robot pushing an object tell us whether the push will fail? I collected 480 simulated trajectories and compared three ways to predict failure. At step 16, a predictor using DreamerV3’s state had a lower Brier score than one using only the starting conditions (0.1879 vs. 0.2345). At step 8, the static predictor still did better. [Experiment and results](https://github.com/czm2270/czm2270/tree/main/projects/robot-world-models)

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
