package Assignment;

import java.awt.geom.Arc2D.Double;
import java.util.*;

public class prmg16_exception3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum = 0;
		try {
			ArrayList<Integer> marks = new ArrayList<Integer>();
			marks.add(80);
			marks.add(75);
			marks.add(90);
			marks.add(85);
			marks.add(70);

			for (int i = 0; i < marks.size(); i++) {
				sum = sum + marks.get(i);

			}

			double average = sum / marks.size();

			System.out.println("Total Marks: " + sum);
			System.out.println("Number of Subjects: " + marks.size());
			System.out.println("Average Marks: " + average);
		}

		catch (Exception ex) {

			System.out.println(ex.getMessage());

		} finally

		{
			System.out.println("Marks calculation process completed");
		}

	}
}
