Digital chess with local multiplayer.

HOW TO PLAY:  
Run the executable file chessCBL.java
Upon doing so you are faced with the home screen and 3 options.  

- New Game  
  Creates a new game that can be played on one computer. Players take turns making moves.  
- Create Game  
  Opens new window and creates a new game. At the top of the window is your IP address. Another user running the game on the same network can then join using said IP address.  
- Join Game  
  Opens window asking for IP address. You must input the hosts IP address which will then connect you to the same server and allow you to play together on seperate computers.  

When playing you first click a figure to select it and then click the target position to move it. If the move is illegal or it is not your turn nothing will happen. White goes first.

You can also press new game if you are dissatisfied with the current one. This will start a new game from the beginning.

The game only reaches a conclusion if you take the other players king or lock them into a checkmate.

TOPICS OF CHOICE:
- Networking
- Git Version Control

ASSETS:  
All assets (.png and .jpg files) that are used are included in the program.

FEATURES TO TEST:
- Checkmate Logic  
  Try to force the other king into checkmate. You will notice that only when the king has nowhere to go and the path cannot be blocked does a checkmate occur.
  
- Networking  
  Run 2 instances of the program on your device. On one host the game, on the other join the game using your IP address (will be on the top of the host window). You will notice once you start
  playing that the 2 programs are able to communicate with each other and sync the game state. Can also test with 2 seperate devices on the same network if able to.
  
- Figure Movement  
  Attempt to make any illegal move. Not possible. All figures have their respective path detection methods for checking validity of a move in accordance with the game rules and their allowed
  movement. Also implemented is obstacle detection to prevent figures jumping over each other (with the exception of the knight).
