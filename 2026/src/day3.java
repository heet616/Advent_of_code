import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static java.lang.Math.abs;

public class day3 {
	public static void main(String[] args) {
		int ans1 = solve1();
		System.out.println(ans1);
		int ans2 = solve2();
		System.out.println(ans2);
	}

	private static int solve1(){
		int sqCount = 0;
		List<List<Integer>> grid = readInputGrid();
		int length = grid.size();
		for(int i = 0; i < grid.size(); i++){
			List<Integer> row = grid.get(i);
			List<Integer> indexes = new ArrayList<>();
			for(int j = 0; j < row.size(); j++){
				if(row.get(j) == 1){
					for (Integer index : indexes) {
						int sideLen = j - index;
						if ((i + sideLen < length) &&
							(grid.get(i + sideLen).get(index) == 1) &&
							(grid.get(i + sideLen).get(index + sideLen) == 1))
								sqCount++;
					}
					indexes.add(j);
				}
			}
		}
		return sqCount;
	}

	private static int solve2() {
		int sqCount = 0;
		List<List<Integer>> grid = readInputGrid();
		int length = grid.size();
		int width = grid.getFirst().size();
		for(int i1 = 0; i1 < grid.size(); i1++){
			List<Integer> row = grid.get(i1);
			for(int j1 = 0; j1 < row.size(); j1++){
				if(row.get(j1) == 1){
					for(int i2 = i1 + 1; i2 < length; i2++){
						for(int j2 = j1; j2 < width; j2++){
							if(grid.get(i2).get(j2) == 1){
								int iDist = i2 - i1, jDist = abs(j2 - j1);
								if(
										(i1 + jDist < length) &&
										(j1 - iDist >= 0) &&
										(grid.get(i1 + jDist).get(j1 - iDist) == 1) &&
										(i1 + iDist + jDist < length) &&
										(j2 - iDist >= 0) &&
										(grid.get(i1 + iDist + jDist).get(j2 - iDist) == 1)
								){
									sqCount++;
								}
							}
						}
					}

				}
			}
		}
		return sqCount ;
	}

	private static List<List<Integer>> readInputGrid() {
		String fileName = "2026/day_3_1.txt";
		File fileObj = new File(fileName);
		List<List<Integer>> grid = new ArrayList<>();
		try(Scanner fileReader = new Scanner(fileObj)){
			while(fileReader.hasNext()){
				var gridRow = new ArrayList<Integer>();
				String line = fileReader.nextLine();
				for(int i = 0; i < line.length(); i++){
					gridRow.add( line.charAt(i) == '.' ? 0 : 1);
				}
				grid.add(gridRow);
			}
		}
		catch (FileNotFoundException e){
			System.out.println(e.getMessage());
		}
		return grid;
	}

}
