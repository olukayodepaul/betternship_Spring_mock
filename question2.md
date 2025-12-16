Step 2 — Core Function Implementation

This function is used to create a payment order.
It will first check and deduct the account balance, then mark the order as COMPLETED, and finally emit an order.created event by logging it as JSON.

To stop two orders from using the same money at the same time, the balance check and deduction are done in one protected block. This means only one order can update the balance at once, so the account cannot go below zero.

All data like accounts, wallets, and orders are stored in memory to keep things simple.
UUIDs are used for account IDs and order IDs.

