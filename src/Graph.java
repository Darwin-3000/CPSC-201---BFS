import java.io.FileNotFoundException;
import java.util.Queue;
import java.util.LinkedList;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import java.io.File;

public class Graph {

    private ArrayList<VertexList> vList;
    private int vCount = 0;

    // Default constructor
    public Graph() {
        vCount = readInteger("Number of Vertices", 1);
        vList = new ArrayList<VertexList>(vCount + 1);

        for (int i = 1; i <= vCount; i++) {
            vList.add(i - 1, new VertexList("" + i));
            int nCount = readInteger("Number of neighbors for vertex # " + i, 0);

            ArrayList<Vertex> neibs = new ArrayList<Vertex>(nCount);
            for (int k = 0; k < nCount; k++) {
                int vertexNum = readInteger("Enter neighbor # " + (k + 1) + " for vertex # " + i, 1);
                neibs.add(new Vertex("" + vertexNum));
            }
            vList.get(i - 1).setNeibs(neibs);
        }
    }

    // File constructor
    public Graph(boolean useFile) throws FileNotFoundException {
        JFileChooser fc = new JFileChooser(".");
        File file = null;

        int option = fc.showOpenDialog(null);
        if (option == JFileChooser.APPROVE_OPTION)
            file = fc.getSelectedFile();

        Scanner inFile = new Scanner(new FileReader(file));

        vCount = inFile.nextInt();
        inFile.nextLine(); // Consume newline

        vList = new ArrayList<VertexList>(vCount);

        for (int i = 1; i <= vCount; i++) {
            vList.add(i - 1, new VertexList("" + i));
            String neibslist = inFile.nextLine();
            String[] neibsArray = neibslist.split(" ");

            ArrayList<Vertex> neibs = new ArrayList<Vertex>(neibsArray.length);
            for (String s : neibsArray) {
                int vertexNum = Integer.parseInt(s);
                neibs.add(new Vertex("" + vertexNum));
            }

            vList.get(i - 1).setNeibs(neibs);
        }

        inFile.close();
    }

    public int size() {
        return vCount;
    }

    public void printNeighbors(int vertex) {
        System.out.print("Neighbors of vertex " + vertex + ": ");
        VertexList list = vList.get(vertex - 1);
        ArrayList<Vertex> myNeibs = list.getNeibs();

        for (Vertex neib : myNeibs)
            System.out.print(neib + " ");

        System.out.println();
    }

    public ArrayList<Vertex> getNeibs(int vertex) {
        VertexList list = vList.get(vertex - 1);
        ArrayList<Vertex> original = list.getNeibs();
        ArrayList<Vertex> copy = new ArrayList<>(original); // shallow copy
        return copy;
    }

    public void display() {
        for (int i = 1; i <= vList.size(); i++) {
            ArrayList<Vertex> neibs = vList.get(i - 1).getNeibs();
            System.out.print("[" + i + "] => [");
            Iterator<Vertex> it = neibs.iterator();
            while (it.hasNext()) {
                System.out.print(it.next());
                if (it.hasNext()) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }

    public void bfs(int start) {
        System.out.println("\nBFS starting ...");
        String solution = "[ ";

        Queue<Integer> queue = new LinkedList<>();
        Boolean[] visited = new Boolean[vCount + 1];

        for (int i = 0; i <= vCount; i++)
            visited[i] = false;

        visited[start] = true;
        System.out.println("Visiting vertex " + start);
        solution += start + " ";
        queue.add(start);

        while (!queue.isEmpty()) {
            int v = queue.poll();
            ArrayList<Vertex> neibs = getNeibs(v);

            for (Vertex w : neibs) {
                int wNum = w.getNumber();
                if (!visited[wNum]) {
                    visited[wNum] = true;
                    System.out.println("Visiting vertex " + wNum);
                    solution += wNum + " ";
                    queue.add(wNum);
                }
            }
        }

        solution += "]";
        System.out.println("BFS(" + start + ") = " + solution);
    }

    public void dfs(int start) {
        StringBuffer solution = new StringBuffer("[ ");
        Boolean[] visited = new Boolean[vCount + 1];

        for (int i = 0; i <= vCount; i++)
            visited[i] = false;

        dfs_(start, visited, solution);
        solution.append("]");
        System.out.println("DFS(" + start + ") = " + solution);
    }

    public void dfs_(int curr, Boolean[] visited, StringBuffer solution) {
        visited[curr] = true;
        System.out.println("Visiting vertex " + curr);
        solution.append(curr + " ");

        ArrayList<Vertex> neibs = getNeibs(curr);

        for (Vertex w : neibs) {
            int wNum = w.getNumber();
            if (!visited[wNum]) {
                dfs_(wNum, visited, solution);
            }
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Graph graph = null;
        int choose = readInteger("Manual = 1  File = 2", 1);

        if (choose == 1) {
            graph = new Graph();
        } else if (choose == 2) {
            graph = new Graph(true);
        }

        graph.display();

        int start = readInteger("BFS/DFS starting Vertex, 1-" + graph.size(), 1);
        graph.bfs(start);
        graph.dfs(start);
    }

    public static int readInteger(String prompt, int min) {
        int val = 0;
        do {
            String ans = JOptionPane.showInputDialog(null, prompt, "");
            try {
                val = Integer.parseInt(ans);
            } catch (NumberFormatException nfe) {
                val = 0;
            }
        } while (val < min);
        return val;
    }
}
