package Assignment;

import java.awt.geom.Arc2D.Double;
import java.util.*;

public class prmg17_exception4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Scanner sc = new Scanner(System.in);
			ArrayList<Integer> marks = new ArrayList<Integer>();
			for (int i = 0; i < 5; i++) {

				marks.add(sc.nextInt());

			}
			System.out.println("Marks: " + marks);

		}

		catch (InputMismatchException ex) {

			System.out.println("Invalid input! Please enter integer marks.");

		} finally

		{
			System.out.println("Marks calculation process completed");
		}

	}
}
