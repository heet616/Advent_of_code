import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class day4 {
	public static void main(String[] args) {
		int ans1 = solve1();
		System.out.println(ans1);
		int ans2 = solve2();
		System.out.println(ans2);
	}

	static int solve1(){
		List<String> codes = readCodes();
		int cost = 0;
		for(String code: codes){
			cost += makeBarCode(code);
		}
		return cost;
	}

	static int solve2(){
		List<String> codes = readCodes();
		StringBuilder code = new StringBuilder();
		for(String s: codes){
			code.append(s);
		}
		return makeBarCode(code.toString());
	}

	private static int makeBarCode(String code) {
		int cost = 0;
		List<Character> chars = new ArrayList<>();
		for(char c: code.toCharArray()){
			if(c!= '?' && !chars.contains(c))	chars.add(c);
		}
		int length = chars.size();
		int maxSize = code.length();
		if(length <= 1){
			cost++;
			return cost;
		} else if (length == code.length()) {
			cost += length;
			return cost;
		}
		char[] finalInstruction = new char[maxSize], possibleInstruction;
		for(int i = 0; i < length; i++){
			finalInstruction[i] = code.charAt(i);
		}
		cost += maxSize;
		lengthLoop: for(int currentSize = length; currentSize < maxSize; currentSize++){
			possibleInstruction = finalInstruction.clone();
			possibleInstruction[currentSize - 1] = code.charAt(currentSize - 1);
			finalInstruction[currentSize - 1] = code.charAt(currentSize - 1);
			for(int i = currentSize; i < maxSize; i++){
				if(possibleInstruction[i%currentSize] == '?'){
					possibleInstruction[i%currentSize] = code.charAt(i);
				} else if (code.charAt(i) != '?' && possibleInstruction[i%currentSize] != code.charAt(i)) {
					continue lengthLoop;
				}
			}
			cost += currentSize;
			cost -= maxSize;
			break;
		}
		return cost;
	}

	private static List<String> readCodes() {
		String fileName = "2026/day_4_1.txt";
		File fileObj = new File(fileName);
		List<String> codes = new ArrayList<>();
		try(Scanner fileReader = new Scanner(fileObj)){
			while(fileReader.hasNext()){
				codes.add(fileReader.nextLine());
			}
		} catch (FileNotFoundException e){
			System.err.println(e.getMessage());
		}

		return codes;
	}



}
