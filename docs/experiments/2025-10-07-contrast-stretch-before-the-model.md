# Contrast stretch before the model

Date: 2025-10-07
Who: Priya Raman
Uncertainty: U1 Small model on faded thermal paper

## Plan (written before the run)

Hypothesis: A learned contrast stretch layer recovers faded strokes.
What changes: Small learned contrast layer (40 KB) added in front of the student.
Setup: Held-out phone test set (1,200 receipts, never used in training or tuning), on-device.

## Result (written the same day)

Result: 96.1% overall, 94.2% on faded thermal; 26 MB; 180 ms per receipt.
Learned: Overall target met. Faded thermal is 0.8 points short.
Outcome: Partly worked
