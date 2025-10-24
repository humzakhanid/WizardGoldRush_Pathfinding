Java project from Honors Algorithms (Period 6, Mr. Pinta) — submitted March of 2025 (I think).
The algorithm controls a wizard named Algor as he navigates a grid world to collect coins and lockpicks using Breadth-First Search (BFS) for pathfinding and priority-based decision logic to optimize score and efficiency.

-----------------------------------------------------------------------

Overview
- Simulates a multi-level 2D environment with goals, chests, and lockpicks.
- Wizard moves automatically based on logic defined in Wizard1Update.java.
- Goal: maximize coin collection while ensuring Algor reaches the goal before running out of actions.
- Core algorithm dynamically decides between targets (goal, chest, or lockpick) based on current inventory and remaining time.
- If remaining moves are too few to safely reach the goal, the wizard redirects to the goal immediately.
- Prioritization logic:
  - Lockpicks: prioritized by closest distance using BFS.
  - Chests: prioritized by highest coin-to-distance ratio (coins ÷ distance).
  - Goal: chosen if no more valuable or reachable moves remain.
- Uses BFS (getPath) to determine the shortest path between any two squares.
- Achieved completion of all levels with 860 coins collected.

-----------------------------------------------------------------------

How it works (key methods)
Wizard1Update.update(map, algor, specialSquares, remainingActions, level)
1. Identify all special tiles from the map: goal, chests, and lockpicks.
2. If remaining actions are too few to reach the goal → path directly to goal.
3. Use priority queues to rank targets:
   - compareChests(a, b): sorts by coins-per-distance.
   - comparePicks(a, b): sorts by nearest distance.
4. Determine next move:
   - If no lockpick in inventory → move toward nearest lockpick.
   - If holding a lockpick → move toward the best chest.
   - If no valid targets → move toward goal.
5. Return the first step in the BFS path toward the selected target.
6. Special commands:
   - If on goal → return "goal"
   - If on chest → return "open chest"
   - If on lockpick → return "pickup lockpick"

getPath(map, start, end)
- Implements BFS to find the shortest path between any two squares.
- Stores directions in a 2D list of ArrayLists.
- Returns a list of movement commands: "move up", "move down", "move left", "move right".

compareChests(...) and comparePicks(...)
- Custom comparators for priority queues:
  - compareChests ranks by coin-to-distance ratio.
  - comparePicks ranks by closest distance.

-----------------------------------------------------------------------

Run

Option A — BlueJ
1. Open the project folder in BlueJ.
2. Right-click WizardWorld1 → Run main.
3. Press SPACE to move Algor.
4. Press N to advance to the next level.

Option B — Command line
javac *.java
java WizardWorld1

-----------------------------------------------------------------------

Files of interest
WizardWorld1.java — controls game rendering, input, and level flow
Wizard1Update.java — core AI logic and BFS pathfinding decisions
Square.java, Wizard.java, Game.java, DataFiles.java — supporting world and entity definitions

-----------------------------------------------------------------------

Performance summary
Levels completed: All
Coins collected: 860
Pathfinding method: Breadth-First Search (BFS)
Optimization methods: Priority queues, coin-to-distance ratio, dynamic goal selection
EOF
