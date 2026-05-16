//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
		// to see how IntelliJ IDEA suggests fixing it.
		
		//task1
		
		int[] bus = new int[]{1, 2, 3};
		double[] car = {1.57, 7.654, 9.986};
		int[] grade = {5, 4, 3};
		
		//task2
		
		for (int index = 0; index < bus.length; index++) {
			if (index == bus.length - 1) {
				System.out.println(bus[index]);
				break;
			}
			System.out.print(bus[index] + ", ");
		}
		
		for (int index = 0; index < car.length; index++) {
			if (index == car.length - 1) {
				System.out.println(car[index]);
				break;
			}
			System.out.print(car[index] + ", ");
		}
		
		for (int index = 0; index < grade.length; index++) {
			if (index == grade.length - 1) {
				System.out.println(grade[index]);
				break;
			}
			System.out.print(grade[index] + ", ");
		}
		
		//task3
		
		for (int index = bus.length - 1; index >= 0; index--) {
			
			if (index == 0) {
				System.out.println(bus[index]);
				break;
			}
			System.out.print(bus[index] + ", ");
		}
		
		
		for (int index = car.length - 1; index >= 0; index--) {
			
			if (index == 0) {
				System.out.println(car[index]);
				break;
			}
			System.out.print(car[index] + ", ");
		}
		
		for (int index = grade.length - 1; index >= 0; index--) {
			
			if (index == 0) {
				System.out.println(grade[index]);
				break;
			}
			System.out.print(grade[index] + ", ");
		}
		//task4
		int[] road = new int[]{1, 2, 3};
		
		for (int index = 0; index < road.length; index++) {
			if (road[index] % 2 != 0) {
				road[index] = road[index] + 1;
			}
			if (index == road.length - 1) {
				System.out.println(road[index]);
				break;
			}
			System.out.print(road[index] + ", ");
		}
		//task4 исплользование метожда Arrays.toString
		
		int[] bot = {1, 2, 3};
		
		for (int index = 0; index < bot.length; index++) {
			if (bot[index] % 2 != 0) {
				bot[index] = bot[index] + 1;
			}
		}
		System.out.println(Arrays.toString(bot));
		
		
	}
}