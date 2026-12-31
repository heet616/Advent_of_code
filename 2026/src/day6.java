import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class day6 {
	public static void main(String[] args) {
		int ans1 = solve(false);
		System.out.println(ans1);
		solve(true);
	}

	private static int solve(boolean totalSize){
		Map<Integer, List<Integer>> map = getGridConnectionsMap();
		List<List<Integer>> connectionsList = getGridConnectionsList(map);
	 	int size = (int)Math.sqrt(map.size())/2;
		if(totalSize) 	size *= 2;
		int[][] grid = new int[size + 2][size + 2];
		Set<Integer> visited = new HashSet<>();

		grid[0][0] = connectionsList.get(2).getFirst();
		List<Integer> connections = map.get(grid[0][0]);
		visited.add(grid[0][0]);
		grid[0][1] = connections.get(0);
		visited.add(grid[0][1]);
		grid[1][0] = connections.get(1);
		visited.add(grid[1][0]);

		for(int i = 1; i <= size; i++){
			for(int j = 1; j <= size; j++){
				List<Integer> conList1 = map.get(grid[i - 1][j]), conList2 = map.get(grid[i][j - 1]);
				for(int node: conList1){
					if(conList2.contains(node) && !visited.contains(node)){
						grid[i][j] = node;
						visited.add(node);
						break;
					}
				}
				for(int node: conList1){
					if(!visited.contains(node))	{
						grid[i-1][j+1] = node;
						visited.add(node);
						break;
					}
				}
			}

			for(int node: map.get(grid[i][0])){
				if(!visited.contains(node)){
					visited.add(node);
					grid[i+1][0] = node;
					break;
				}
			}
		}

		if (totalSize) {
			for(int i = 0; i < size; i++){
				for(int j = 0; j < size; j++){
					switch (grid[i][j]){
						case 1 -> System.out.println("coord 1 : " + i + " " + j);
						case 2 -> System.out.println("coord 2 : " + i + " " + j);
						case 3 -> System.out.println("coord 3 : " + i + " " + j);
						case 2026 -> System.out.println("coord 2026 : " + i + " " + j);
						default -> {
						}
					}
				}
			}

		}

//		47 = x1 + xc
//		29 = x2 + xc
//		56 = x3 + xc
//		132 = 13 + 31 + 4 + 3xc ( not an integer)
//		132 = 3 * 40 - 13 - 31 - 4 + 3xc
//		xc = 20
//		x2026 = 40 - 16 + 20 = 44

//		30 = y1 + yc
//		59 = y2 + yc
//		35 = y3 + yc
//		124 = 36 + 7 + 31 + 3 * yc ( not an integer)
//		124 = 3 * 40 - 36 - 7 - 31 + 3 * yc
//		yc = 26
//		y2026 = 40 - 9 + 26 = 57

		return grid[size][size];
	}

	private static List<List<Integer>> getGridConnectionsList(Map<Integer, List<Integer>> map){
		List<List<Integer>> connectionsList = new ArrayList<>();
		connectionsList.add(new ArrayList<>());
		connectionsList.add(new ArrayList<>());
		connectionsList.add(new ArrayList<>());
		connectionsList.add(new ArrayList<>());
		connectionsList.add(new ArrayList<>());
		for(Map.Entry<Integer, List<Integer>> e: map.entrySet()){
			connectionsList.get(e.getValue().size()).add(e.getKey());
		}

		return connectionsList;
	}

	private static Map<Integer, List<Integer>> getGridConnectionsMap(){
		String fileName = "2026/day_6_1.txt";
		File fileObj = new File(fileName);
		Map<Integer, List<Integer>> connectionsMap = new HashMap<>();

		try (Scanner fileReader = new Scanner(fileObj)){
			while(fileReader.hasNext()){
				String line = fileReader.nextLine();
				String[] connection = line.split("-");
				int n1 = Integer.parseInt(connection[0]);
				connectionsMap.putIfAbsent(n1, new ArrayList<>());
				String[] otherNumbers = connection[1].split(",");
				for(String i: otherNumbers){
					connectionsMap.putIfAbsent(Integer.parseInt(i), new ArrayList<>());
					connectionsMap.get(n1).add(Integer.parseInt(i));
					connectionsMap.get(Integer.parseInt(i)).add(n1);
				}
			}
		}catch (FileNotFoundException e){
			System.out.println(e.getMessage());
		}
		return connectionsMap;
	}

}
