/*# THIS SECTION MUST BE COMPLETED IN ORDER TO RECEIVE CREDIT
 * Name: Humza Khan
 * Per: Pinta 6th
 * Summary: Level completed: ALL       coins collected: 860  
 *
 * Full description of your strategy/algorithm:
 * (An average coder should be able to reproduce your code from your description here)        |
 * (bullet points or a numbered list is better than paragraphs)                               |
 *                    (Each line of your commented description should not be longer than this-|
 *
 * - Identify key locations: Find goal, chests, and lockpicks from the `specialSquares` list.
 * - Add the special locations to ArrayLists so they can easily be added to priority queues.
 * - If there are not enough steps left to reach the goal, move directly towards the exit.
 * - Prioritize chests based on coins per distance (c/d), ensuring we maximize gold collection.
 * - Prioritize lockpicks based on closest distance, as all lockpicks are equal.
 * - If Algor does not have a lockpick, move toward the best available lockpick.
 * - If Algor has a lockpick, move toward the best reachable chest.
 * - If no more moves are beneficial (no picks or goals), head to goal before time runs out.
 * - Uses Breadth-First Search (BFS) to determine shortest paths.
 * - Implements priority queues and custom comparators for chests and lockpicks for efficiency.
 *
 */
//#-------------------------------------------------------------------------------------------|

import java.util.*;

public class Wizard1Update
{
    public static String update(
                                    Square[][] map,
                                    Wizard algor,
                                    ArrayList<Square> specialSquares,
                                    int remainingActions,
                                    int level_
                                )
    {
        Square start = map[algor.getRow()][algor.getColumn()];
        Square goal = specialSquares.get(0);
       
        ArrayList<Square> chests = new ArrayList<>();
        ArrayList<Square> picks = new ArrayList<>();
       
        for(int i = 0; i < specialSquares.size(); i++)
        {
            if(specialSquares.get(i).getType().equals("goal"))
            {
                goal = specialSquares.get(i);
            }
            if(specialSquares.get(i).getChest() != null)
            {
                chests.add(specialSquares.get(i));
            }
            if(specialSquares.get(i).getItem() != null && specialSquares.get(i).getItem().equals("lockpick"))
            {
                picks.add(specialSquares.get(i));
            }
        }
       
        if(remainingActions <= getPath(map, start, goal).size() + 1)
        {
            if(getPath(map, start, goal).size() != 0)
            {
                return getPath(map, start, goal).get(0);
            }
            return "goal";
        }
       
        PriorityQueue<Square> chestOrder = new PriorityQueue<>((a, b) -> compareChests(a, b, algor, map));        
        for(int i = 0; i < chests.size(); i++)
        {
            chestOrder.offer(chests.get(i));
        }
        PriorityQueue<Square> pickOrder = new PriorityQueue<>((a, b) -> comparePicks(a, b, algor, map));
        for(int i = 0; i < picks.size(); i++)
        {
            pickOrder.offer(picks.get(i));
        }
       
        boolean hasLockpick = algor.inInventory("lockpick") > 0;
        Square target = null;
       
        if(!hasLockpick && !pickOrder.isEmpty())
        {
            target = pickOrder.poll();
        }
        else if(hasLockpick && !chestOrder.isEmpty())
        {
            target = chestOrder.poll();
        }
        else
        {
            target = goal;
        }
       
        if(start.equals(target) && target.getItem() != null && target.getItem().getType().equals("goal"))
        {
            return "goal";
        }
        if(start.equals(target) && target.getChest() != null)
        {
            return "open chest";
        }
        if(start.equals(target) && target.getItem() != null && target.getItem().getType().equals("lockpick"))
        {
            return "pickup lockpick";
        }
       
        System.out.println("---------------------------BAD--------------------------");
        //return "move down";
        System.out.println(target);
        if(getPath(map, start, target).size() != 0)
        {
            return getPath(map, start, target).get(0);
        }
        return "goal";
    }
   
    public static int compareChests(Square chest1, Square chest2, Wizard algor, Square[][] board)
    {
        int row = algor.getRow();
        int col = algor.getColumn();
        int d1 = getPath(board, board[row][col], chest1).size();
        int d2 = getPath(board, board[row][col], chest2).size();
        d1 = Math.max(d1, 1);
        d2 = Math.max(d2, 1);
       
        return chest2.getChest().getCoins() / d2 - chest1.getChest().getCoins() / d1;
    }
   
    public static int comparePicks(Square pick1, Square pick2, Wizard algor, Square[][] board)
    {
        int row = algor.getRow();
        int col = algor.getColumn();
        int d1 = getPath(board, board[row][col], pick1).size();
        int d2 = getPath(board, board[row][col], pick2).size();
        return d1 - d2;
    }
   
    public static ArrayList<String> getPath(Square[][] squares, Square start, Square end)
    {
        ArrayList<String>[][] paths = new ArrayList[squares.length][squares[0].length];
        for(int i = 0; i < paths.length; i++)
        {
            for(int j = 0; j < paths[i].length; j++)
            {
                paths[i][j] = new ArrayList<>();
            }
        }
        ArrayList<String> path = new ArrayList<>();
        ArrayList<Square> visited = new ArrayList<>();
        Queue<Square> open = new LinkedList<>();
        //add start to open and mark as visited
        open.add(start);
        visited.add(start);
        while(!open.isEmpty())
        {
            //get the oldest element in open and find its row and column
            Square current = open.remove();
            int row = current.getRow();
            int column = current.getColumn();
           
            if(row == end.getRow() && column == end.getColumn())
                return paths[row][column];
           
            //Is up possible, open, and not already visited
            if(row > 0  && !visited.contains(squares[row-1][column]) &&
                (squares[row-1][column].equals(end) || squares[row-1][column].getWalkable()))
            {
                //add to visited and to the open list
                visited.add(squares[row-1][column]);
                open.add(squares[row-1][column]);
                //add how you get to this square to its path.
                paths[row-1][column].addAll(paths[row][column]);
                paths[row-1][column].add("move up");
            }
            //Is down possible, open, and not already visited
            if(row < squares.length-1 && !visited.contains(squares[row+1][column]) &&
                (squares[row+1][column].equals(end) ||
                 squares[row+1][column].getWalkable()))
            {
                //add to visited and to the open list
                visited.add(squares[row+1][column]);
                open.add(squares[row+1][column]);
                //add how you get to this square to its path.
                paths[row+1][column].addAll(paths[row][column]);
                paths[row+1][column].add("move down");
               
            }
            //Is left possible, open, and not already visited
            if(column > 0 && !visited.contains(squares[row][column-1]) &&
                (squares[row][column-1].equals(end) ||
                squares[row][column-1].getWalkable()))
            {
                //add to visited and to the open list
                visited.add(squares[row][column-1]);
                open.add(squares[row][column-1]);
                //add how you get to this square to its path.
                paths[row][column-1].addAll(paths[row][column]);
                paths[row][column-1].add("move left");
               
            }
            //Is right possible, open, and not already visited
            if(column < squares[row].length-1 && !visited.contains(squares[row][column+1]) &&
                (squares[row][column+1].equals(end) ||
                squares[row][column+1].getWalkable()))
            {
                //add to visited and to the open list
                visited.add(squares[row][column+1]);
                open.add(squares[row][column+1]);
                //add how you get to this square to its path.
                paths[row][column+1].addAll(paths[row][column]);
                paths[row][column+1].add("move right");
               
            }
        }
       
        return null;
    }
}
