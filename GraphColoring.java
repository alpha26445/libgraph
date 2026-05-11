public class GraphColoring{
    public static int v=4;
    
    public static boolean isSafe(int graph[][], int color[], int vertex, int c){

        for(int i=0; i<v; i++){
             if(graph[vertex][i]==1 && color[i]==c){
                return false;

             }



        }

        
        
        
        
        return true;


    }
    
    
    
    public static boolean graphColoring(int graph[][], int color[], int vertex, int m){

        if(vertex==v){
            return true;
        }


        for(int c=1; c<=m; c++){
            if(isSafe(graph, color, vertex, c)){
                color[vertex]=c;

            
                if(graphColoring(graph,color,vertex+1, m)){

                     return true;

                     
                }
                color[vertex]=0;

            }

        }



        

        return false;

    }
    
    
    
    
    
    
    
    
    
    public static void main(String[] args) {
       
        int m=3;
       
        int graph[][]={

            {0,1,1,1},
            {1,0,1,0},
            {1,1,0,1},
            {1,0,1,0}

        };
        

        int color[]=new int[v];



      if(graphColoring(graph, color, 0, m)){
            System.out.println("Assigned colors: ");
            for(int i=0; i<v; i++){
                System.out.println("Vertex "+i+" Color "+color[i]);
            }



      }else{
        System.out.println("Solution doesnt exists");
      }


    }



    
}