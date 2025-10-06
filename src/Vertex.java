import java.util.*;

public class Vertex{
    private String name;
    public Vertex(String name){
        this.name = name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getNumber(){
        return Integer.parseInt(name);
    }
    public String toString(){
        return name;
    }
}