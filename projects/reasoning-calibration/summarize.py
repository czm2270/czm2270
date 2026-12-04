"""Reconstruct the experiment's metrics from confidence-level counts."""

import csv
from collections import defaultdict
from pathlib import Path


def main():
    counts_path = Path(__file__).with_name("confidence-counts.csv")
    groups = defaultdict(list)
    with counts_path.open(encoding="utf-8", newline="") as stream:
        for row in csv.DictReader(stream):
            key = row["dataset"], row["model"], row["prompt"]
            groups[key].append(row)

    print("dataset | model | prompt | n | accuracy | Brier | unparsed")
    for key, rows in groups.items():
        total = sum(int(row["n"]) for row in rows)
        correct = sum(int(row["correct"]) for row in rows)
        unparsed = sum(int(row["unparsed"]) for row in rows)
        squared_error = 0.0
        for row in rows:
            probability = float(row["confidence"])
            hits = int(row["correct"])
            misses = int(row["n"]) - hits
            squared_error += hits * (1 - probability) ** 2 + misses * probability ** 2
        print(" | ".join((*key, str(total), f"{correct / total:.1%}",
                          f"{squared_error / total:.4f}", str(unparsed))))


if __name__ == "__main__":
    main()
