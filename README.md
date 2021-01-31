# My MineSweeper #

Play the traditional MineSweeper game, on a 10x10, or 16x30 dimension board (or with other dimensions of your choice).
You goal is to flag only the mine cells and probe all other cells, without making a mistake or running out of time!

Also, I've implemented an AI algorithm that uses Propositional Logic with subclauses in CNF, to win the game. There are two options for the AI:
1. A fast AI approach with slightly lower win probability. It just searches the Knowldegde Base (KB) for subclauses with a single literal, for all the cells of the board.
2. A slow and safer AI approach with a bigger win probability. The difference is that is applies PL resolution on all the cells of the board. The PL resolution algorithm is slow, thus the AI takes longer to make a move.


© Created by: Christos Kormaris, Athens 2021


### Screenshot

![screenshot](/screenshots/minesweeper.png)
