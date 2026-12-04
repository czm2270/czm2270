# EnzCast: serving enzyme kinetics predictions

[中文版](README.zh-CN.md)

I worked on EnzCast in Ying Xu’s group at Southern University of Science and Technology. My part was the inference service. A researcher can enter one enzyme–substrate pair in the web interface or upload a CSV to run a batch of predictions.

## From a request to a prediction

The team had both single-task and multitask models. I brought them into one inference pipeline so the service could select the right checkpoint for each prediction target. In PyTorch, I handled the ESM-2 sequence features and connected the protein structure graph features to the inference pipeline. Individual requests and CSV batches share the same model selection and output processing. I built the API with FastAPI and packaged the service in Docker for deployment.

The team repository includes a [verification script](https://github.com/Mxc666/EnzCast/blob/main/examples/run_minimal_verification.py) and [reference predictions](https://github.com/Mxc666/EnzCast/blob/main/examples/kinbench_sample_reference_predictions.csv) for checking the sample outputs.

## Paper

I’m the fourth author. The preprint lists my contributions as formal analysis and validation. On December 4, 2026, *Advanced Science* accepted the manuscript under the title *Bayesian calibration of condition-aware enzyme kinetic priors yields patient-specific effective tumour kinetics*. The bioRxiv version uses the earlier title beginning with *EnzCast*.

[bioRxiv preprint](https://doi.org/10.64898/2026.04.28.721430) · [Team repository](https://github.com/Mxc666/EnzCast)
