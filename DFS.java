import java.util.ArrayList;

public class DFS {

    
    public static ArrayList<Integer> dfsTraversal(ArrayList<ArrayList<Integer>>adjList,boolean visited[],ArrayList<Integer>dfsList, int node, int v){

          
            
            visited[node]=true;

            dfsList.add(node);

            for(int neighbor:adjList.get(node)){

                if(!visited[neighbor]){
                    dfsTraversal(adjList,visited,dfsList, neighbor, v);
                }
            }
        








            return dfsList;




    }
    
    
    
    
    
    
    
    
    
    
    
    public static void main(String[] args) {
        
        int v=7;
        ArrayList<ArrayList<Integer>>adjList=new ArrayList<>();
        for(int i=0; i<v; i++){
            adjList.add(new ArrayList<>());


        }

          boolean visited[]=new boolean[v];
            ArrayList<Integer> dfsList=new ArrayList<>();
          

        adjList.get(0).add(1);
        adjList.get(0).add(2);
        adjList.get(1).add(3);
        adjList.get(1).add(4);
        adjList.get(2).add(5);
        adjList.get(2).add(6);


       ArrayList<Integer>result=dfsTraversal(adjList,visited,dfsList,0,v);


        for(int it:result){
            System.out.print(it+" ->");
        }


    }
    
}
