# My MineSweeper #

© Created by: Christos Kormaris, Athens 2021

Programming Language: `Java`

Video for this project:
- https://www.youtube.com/watch?v=U_sGzbV3Km0

Download `.jar` executable:
- https://drive.google.com/file/d/1YcjcuRR6RwrMMjujnRqvIXgv56RSB4cE

Play the traditional Minesweeper game, on a 10x10, or 16x30 dimension board (or with other dimensions of your choice).
Your goal is to flag only the mine squares and probe all other squares, without making a mistake or running out of time!

The AI does the following process:

First, it searches the Knowledge Base (KB) for subclauses with a single literal, for all the squares of the board.
Then, if no such sub-clause is found, it applies PL resolution on all the squares of the board.
The PL resolution algorithm is slow, thus sometimes the AI may take longer to make a move, but it has high probability
to win!

### My Minesweeper on Google Play

I am using the `api` module for the implementation of the following Android game, which I've also created:
- https://play.google.com/store/apps/details?id=com.chriskormaris.myminesweeper


### Screenshots

![10 x 10 Minesweeper](/screenshots/10x10_minesweeper.png)
![16 x 30 Minesweeper](/screenshots/16x30_minesweeper.png)
