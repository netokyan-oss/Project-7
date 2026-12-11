# Project-7
CSC2820 Programming Project 7 – Fix
This is a Java implementation of the Repair Bot game for CSC2820. The player guides repair bot MC-4-7 through the spaceship map to the broken wiring hatches to repair them. The bot has to move around the map taking the shortest route available and avoiding walls and blocked spaces.
Opening the project in Visual Studio Code 
1. Unzip the Neto7.zip file.
2. Launch Visual Studio Code.
3. Click on File → Open Folder, and navigate to the extracted Neto7 folder.
4. Check that you have installed the Java Extension Pack in VS Code.

5 . Open src/Driver.java and run the program. If it appears, you can also use the Run Repair Bot launch configuration.
Compile from the project folder and execute
You need to have a Java JDK installed.

Open the VS Code terminal to the main folder and run:
mkdir -p bin
javac -Xlint:unchecked -d bin $(find src -name '*.java')
java -cp bin Driver
Run the program from the main project folder so you know where to find the files in maps and assets.
Project directories- src/ – Java source code. Contains the game, graph, data structures, and pathfinding classes.
- maps/ – File mapa usado pelo jogo.
- assets/ – Images and other assets used in the game.
- .vscode/ – Settings for launching and building in Visual Studio Code.
- build.xml – Apache Ant build file. 
Major project work
The project instructions are to build the map graph, find a route with the A* search algorithm and use Euclidean distance as an example. The corresponding implementation can be found in spaceship/SpaceShip.java, datastructures/graph/DirectedGraph.java and spaceship/EuclideanHeuristic.java. When editing the project, keep the existing source folders and package layout.
