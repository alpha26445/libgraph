import java.util.*;
public class BFS{

    
    public static ArrayList<Integer> bfsTraversal(int v, ArrayList<ArrayList<Integer>>adjList){
        
        ArrayList<Integer>bfs=new ArrayList<>();
        
        boolean visited[]=new boolean[v];
        Queue<Integer>q=new LinkedList<>();
        
        q.add(0);
        visited[0]=true;
        
        
        
      while(!q.isEmpty()){

          int node=q.poll();
          bfs.add(node);
          
          
          for(int neighbor:adjList.get(node)){
              if(visited[neighbor]==false){
              
                    visited[neighbor]=true;
                    q.add(neighbor);
              
              }
          
          
          
          }
          

    
    
    
    }
        
        return bfs;
    
    
      
    
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public static void main(String args[]){
          
          ArrayList<ArrayList<Integer>>adjList=new ArrayList<>();
          int v=7;
          
          
          
          for(int i=0; i<v; i++){
          adjList.add(new ArrayList<>());
          }
          
          adjList.get(0).add(1);
          adjList.get(0).add(2);
          adjList.get(1).add(3);
          adjList.get(1).add(4);
          adjList.get(2).add(5);
          adjList.get(2).add(6);
          
          
          ArrayList<Integer>result=bfsTraversal(v,adjList);
          
          
          for(int it:result){
              System.out.print(it+" ->");

          }
          

      
    
    
    
    
    }

    






}