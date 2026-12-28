import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;

public class day2 {
	public static void main(String[] args) {
		int ans1 = solve1();
		System.out.println(ans1);
		int ans2 = solve2();
		System.out.println(ans2);
	}

	static Map<Character, Integer> map = Map.of(
			'r', 0,
			'o', 1,
			'y', 2,
			'g', 3,
			'b', 4,
			'v', 5
	);

	private static int solve1(){
		String command = read_command();
		int pos = 0;
		int mark = 0;
		for(char c: command.toCharArray()){
			int new_pos = map.get(c);
			if (new_pos < pos){
				mark += new_pos - pos + 6;
			} else if (new_pos == pos) {
				mark += 6;
			}	else{
				mark += new_pos - pos;
			}
			pos = new_pos;
		}
		return mark;
	}

	private static int solve2(){
		String command = read_command();
		int[] countArray = new int[6];
		// 	r o y g b v
		for (char c: command.toCharArray())
			countArray[map.get(c)] += 1;
		int pos = 0;
		int mark = 6*countArray[0];
		countArray[0] = 0;
		mainLoop:
		while(true) {
			System.out.println(Arrays.toString(countArray));
			int ptr = (pos + 5) % 6;
			while (countArray[ptr] == 0) {
				ptr = (ptr + 5)%6;
				if(ptr == pos)	break mainLoop;
			}

			if (ptr < pos) {
				mark += (ptr - pos + 6) + 6 * (countArray[ptr] - 1);
			} else {
				mark += (ptr - pos)  + 6*(countArray[ptr] - 1);
			}
			countArray[ptr] = 0;
			pos = ptr;
		}
		return mark;
	}

	private static String read_command() {
		String file_name = "2026/day_2_1.txt";
		File fileObj = new File(file_name);
		String command;
		try(var fileReader = new Scanner(fileObj)){
			command = fileReader.nextLine();
		} catch (FileNotFoundException e) {
			throw new RuntimeException(e);
		}
		return command;
	}
}
