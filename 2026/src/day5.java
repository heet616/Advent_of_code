import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.List;

public class day5 {
	public static void main(String[] args) {
		day5 day5 = new day5();
		int ans1 = day5.solve1();
		System.out.println(ans1);

		int ans2 = day5.solve2();
		System.out.println(ans2);
	}

	private int solve1(){
		int number = 0;
		int ans = 0;
		List<Button> buttonsList = getButtonList();

		Set<Integer> reachableNumbers = new HashSet<>();
		for(Button button1: buttonsList){
			int number1 = button1.operation(number);
			if(!reachableNumbers.contains(number1)){
				reachableNumbers.add(number1);
				ans += number1;
			}
			for (Button button2: buttonsList){
				int number2 = button2.operation(number1);
				if(!reachableNumbers.contains(number2)){
					reachableNumbers.add(number2);
					ans += number2;
				}
				for(Button button3: buttonsList){
					int number3 = button3.operation(number2);
					if(!reachableNumbers.contains(number3)){
						reachableNumbers.add(number3);
						ans += number3;
					}
				}
			}
		}

		return ans;
	}

	private int solve2(){
		int ans = 0;
		List<Button> buttonsList = getButtonList();
		Set<Integer> reachableNumbers = new HashSet<>();
		List<Integer> numberQueue = new ArrayList<>();
		numberQueue.add(0);
		while (!numberQueue.isEmpty()){
			int currentNumber = numberQueue.removeLast();
			for (Button button : buttonsList) {
				int value = button.operation(currentNumber);
				if (value >= 10000) continue;
				if (!reachableNumbers.contains(value)) {
					reachableNumbers.add(value);
					numberQueue.add(value);
					ans += value;
				}
			}
		}

		return ans;
	}

	private List<Button> getButtonList() {
		List<String> buttons = readButtons();
		Button button;
		List<Button> buttonsList= new ArrayList<>();
		for(String b: buttons){
			if(b.charAt(1) == '*')
				button = new ButtonAStar(Integer.parseInt(b.substring(2, b.length() -1)));
			else if (b.charAt(1) == '/')
				button = new ButtonADivide(Integer.parseInt(b.substring(2, b.length() -1)));
			else if (b.charAt(2) == '-' && b.charAt(3) == '>')
				button = new ButtonSwapWithA(Integer.parseInt(String.valueOf(b.charAt(1))), Integer.parseInt(String.valueOf(b.charAt(4))));
			else if (b.contains("oct"))
				button = new ButtonOctal(	);
			else if ( b.contains("bksp"))
				button = new ButtonBackspace();
			else {
				button = new ButtonA(Integer.parseInt(b.substring(1, b.length()-1)));
			}
			buttonsList.add(button);
		}
		return buttonsList;
	}

	static abstract class Button{
		int a;
		int b;
		abstract int operation(int number);
	}

	static class ButtonA extends Button{
		@Override
		int operation(int number) {
			return number*10 + a;
		}

		ButtonA(int a){
			this.a = a;
		}
	}

	static class ButtonAStar extends Button{
		ButtonAStar(int a){
			this.a = a;
		}

		@Override
		int operation(int number) {
			return number*a;
		}
	}

	static class ButtonADivide extends Button{
		ButtonADivide(int a){
			this.a = a;
		}

		@Override
		int operation(int number) {
			return Math.floorDiv(number, a);
		}
	}

	static class ButtonSwapWithA extends Button{
		ButtonSwapWithA(int a, int b){
			this.a = a;
			this.b = b;
		}

		@Override
		int operation(int number) {
			return Integer.parseInt(Integer.toString(number).replaceAll(Integer.toString(a), Integer.toString(b)));
		}
	}

	static class ButtonOctal extends Button{
		@Override
		int operation(int number) {
			return Integer.parseInt(Integer.toOctalString(number));
		}
	}

	static class ButtonBackspace extends Button{
		@Override
		int operation(int number) {
			return Math.floorDiv(number, 10);
		}
	}

	private List<String> readButtons(){
		String fileName = "2026/day_5_1.txt";
		File fileObj = new File(fileName);
		List<String> buttons = new ArrayList<>();
		try(Scanner fileReader = new Scanner(fileObj)){
			String buttonsLine = fileReader.nextLine();
			buttons = Arrays.asList(buttonsLine.split(" "));
		}catch (FileNotFoundException e){
			System.out.println(e.getMessage());
		}
		return buttons;
	}

}
