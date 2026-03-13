package DSA;

public class graphExitEmergency {

	private int vertex;
	private int edges;
	private int[][] arr;
	private String[] Vrooms;

	public graphExitEmergency(int v) {
		this.vertex = v;
		this.edges = 0;
		this.arr = new int[v][v];
		this.Vrooms = new String[v];
	}
	 public int minDistance(int[] dist, boolean[] visited) {
	        int min = Integer.MAX_VALUE;
	        int	minIndex = -1;

	        for (int v = 0; v < vertex; v++) {
	            if (!visited[v] && dist[v] <= min) {
	                min = dist[v];
	                minIndex = v;
	            }
	        }

	        return minIndex;
	    }
	public void setVertexNames(String[] names) {
		if (names.length == vertex) {
			Vrooms = names;
		} else {
			System.out.println("number of vertices not match with number of names");
		}
	}

	public void add(int source, int dest, int weight) {
		if (source < vertex && dest < vertex) {
			arr[source][dest] = weight;
			arr[dest][source] = weight;
		}else{
			System.out.println("source or destination out of bound");
			
		}
	}
		 public void dijkstra(int sourceV) {
		        int[] distance = new int[vertex];
		        boolean[] shortestPathSet = new boolean[vertex];

		        for (int i = 0; i < vertex; i++) {
		            distance[i] = Integer.MAX_VALUE;
		            shortestPathSet[i] = false;
		        }
		        distance[sourceV] = 0;
		        for (int count = 0; count < vertex - 1; count++) {
		            int u = minDistance(distance, shortestPathSet);
		            shortestPathSet[u] = true;

		            for (int v = 0; v < vertex; v++) {
		                if (!shortestPathSet[v] && arr[u][v] != 0 && distance[u] != Integer.MAX_VALUE
		                        && distance[u] + arr[u][v] < distance[v]) {
		                    distance[v] = distance[u] + arr[u][v];
		                }
		            }
		        }
		        
		        printSolution(distance);
		    }

		 public void printSolution(int[] distance) {
			    System.out.println("Vertex Distance from Source");
			    for (int i = 0; i < vertex; i++) {
			        String vertexName;
			        if (Vrooms[i] != null) {
			            vertexName = Vrooms[i];
			        } else {
			            vertexName = String.valueOf(i);
			        }
			        System.out.println(vertexName + "\t" + distance[i]);
			    }
			}

}
	
	
	        
	        
	


