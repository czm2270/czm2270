# How early can a world model predict a failed push?

[中文版](README.zh-CN.md)

I worked on this project remotely with Prof. Meng Jiang at the University of Notre Dame in July and August 2026. I wanted to know how many steps of a robot's motion it takes to tell whether a push will ultimately fail.

I connected the CausalWorld pushing simulator to DreamerV3 and collected 480 trajectories across 96 scenes. I kept the initial layout fixed within each comparison and varied the object's mass or friction. I built a predictor that reads the world model's hidden state after the first few actions and observations and estimates the probability of failure. I also used these risk estimates to filter trajectories offline and checked how well the world model could predict 32 steps ahead without receiving new observations. [CausalWorld](https://github.com/rr-learning/CausalWorld) · [DreamerV3](https://github.com/danijar/dreamerv3)

## What the first 16 steps reveal

I compared three predictors on the same 157 calibration trajectories where the robot had yet to succeed by step 16. All three predictors knew the mass and friction. They differed in what else they could see.

| Information available to the predictor | Brier score |
| --- | ---: |
| Geometry at the start of the trial | 0.2345 |
| Observation at step 16 | 0.2314 |
| Frozen Dreamer model's hidden state after step 16 | 0.1879 |

The Brier score is the mean squared difference between the predicted probability of failure and the final outcome (1 for failure, 0 for success). Lower is better. At step 16, the predictor using the motion history scored about 19.9% lower than the one using the initial geometry. At step 8, the initial-geometry predictor still had the lower score.
