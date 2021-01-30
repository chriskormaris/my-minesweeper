# My MineSweeper #

A traditional MineSweeper game.
AI that uses CNF expressions has been implemented.
There are two AI options:
- A fast AI approach that, on every turn, checks the Knowledge Base (KB) for CNF subclauses that contain only the given literal, for all possible literals.
- A slow but more accurate and safer AI approach that, on every turn, checks whether we can infer the given literal from our KB, using Propositional Logic (PL) Resolution, for all possible literals.


© Created by: Christos Kormaris, Athens 2021


### Screenshot

![screenshot](/screenshots/minesweeper.png)
