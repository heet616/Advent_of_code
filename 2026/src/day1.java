import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class day1 {
	public static void main(String[] args) {
		var ans1 = solve1();
		System.out.println(ans1);
		var ans2 = solve2();
		System.out.println(ans2);
	}

	static int solve1(){
		HashMap<Integer, Integer> freqMap = getFrequencyMap();
		return freqMap.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).mapToInt(Map.Entry::getKey).limit(3).reduce(1, (a, b) -> a*b);
	}

	static int solve2(){
		HashMap<Integer, Integer> freqMap = getFrequencyMap();
		return freqMap.entrySet().stream().sorted(Map.Entry.comparingByValue()).mapToInt(Map.Entry::getKey).limit(3).reduce(1, (a, b) -> a*b);
	}

	private static HashMap<Integer, Integer> getFrequencyMap() {
		List<Integer> ids = new ArrayList<>();
		String input_file_name = "2026/day_1_1.txt";
		File input_file = new File(input_file_name);
		try(var fileReader = new Scanner(input_file)) {
			while(fileReader.hasNext())
				ids.add(Integer.parseInt(fileReader.nextLine()));
		} catch (FileNotFoundException e){
			System.out.println(e.getMessage());
		}

		HashMap<Integer, Integer> freqMap = new HashMap<>();
		for(int id: ids){
			freqMap.putIfAbsent(id, 0);
			freqMap.put(id, freqMap.get(id) + 1);
		}
		return freqMap;
	}
}