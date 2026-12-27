import java.util.Scanner;

/** Mini project 1: BMI calculator in the console (no GUI). */
public class BMI {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		double weight = readPositive(input, "Enter your weight in kg: ");
		double height = readPositive(input, "Enter your height in meters: ");
		if (height > 3) {
			height = height / 100; // looks like centimeters, so convert
			System.out.printf("Treating that as %.2f meters.%n", height);
		}

		double bmi = weight / (height * height);
		System.out.printf("Your BMI is %.2f (%s)%n", bmi, category(bmi));
	}

	/** Keeps asking until the user types a number above zero. */
	static double readPositive(Scanner input, String prompt) {
		while (true) {
			System.out.print(prompt);
			if (input.hasNextDouble()) {
				double value = input.nextDouble();
				if (value > 0) return value;
			} else {
				input.next(); // skip the word that wasn't a number
			}
			System.out.println("Please enter a number greater than 0.");
		}
	}

	/** Adult BMI categories (World Health Organization ranges). */
	static String category(double bmi) {
		if (bmi < 18.5) return "Underweight";
		if (bmi < 25.0) return "Normal weight";
		if (bmi < 30.0) return "Overweight";
		return "Obese";
	}
}
