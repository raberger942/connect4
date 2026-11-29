Connect 4

An online version of conenct4 that can be played through two computers

Physical board games force people to play in person, making it near impossible to play over a distance, making it hard for people to play with others who they aren't  able to meet with in person. This is meant to solve that problem by creating an online version of connect 4 that would allow for two players to connect together and play through the terminal.

How it works:

The host runs the ConenctFourServer.java file. This then either pulls from or creates a file for the winrate on  the host computer and hosts the session for player 2 to connect to. It prints the current wins stored on the     hosts computer to the terminal and the game starts, with the host acting as player 1 (X). When the game ends, the ConnectFourServer.java will update the stats file to the new wins/draws

A second computer runs the ConnectFourClient.java, which once entered the hosts IP will connect to the hosts     session, acting as player 2

The ConnectFour.java file contains the game logic, where it creates the board and hosts the win/draw logic and   how the board is displayed.

images/preview.png](docs/systemDiagram.pdf)

Before having this installed, be sure to have java and git installed. after cloning the repository, Player 1, or the host, needs to run the ConnectFourServer file. Player 2 then needs to run the ConnectFourClient file, then   type in the IP Address of the host. After doing so, the game will run with the host starting, running a normal   game of connect four.  


Technologies:

Java
Git


MVP scope:

Creating the game Structure

1. Making player input - [x]
2. Implement win/loss logic - [x]
3. Implement valid move logic - [x]
4. Create and store win rates on player PCs - [x]
5. Implement Client Server connection - [x]


Future Plans:

1. Improve code organization and documentation - [x]
2. Improve code optimization
3. Create a large number of test cases

Video:

https://drive.google.com/file/d/1bdFS8gFNMaDtpW-oHB4uD0UmhhenR4kO/view?usp=sharing
