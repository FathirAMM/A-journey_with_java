package BMI_Calculator;

/** BMI maths and categories, kept apart from the window so they can be tested. */
public final class BmiRules {
    private BmiRules() { }

    /** BMI = weight (kg) / height (m) squared. Throws if a value is missing or not sensible. */
    public static double bmi(double heightMeters, double weightKg) {
        if (!(heightMeters > 0.3 && heightMeters < 3.0)) {
            throw new IllegalArgumentException("Height should be in meters, for example 1.75");
        }
        if (!(weightKg > 1 && weightKg < 500)) {
            throw new IllegalArgumentException("Weight should be in kg, for example 70");
        }
        return weightKg / (heightMeters * heightMeters);
    }

    /** Parses the text from a box; accepts a comma as the decimal mark too. */
    public static double parse(String text, String what) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter your " + what);
        }
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Your " + what + " must be a number");
        }
    }

    /** The adult BMI category (World Health Organization ranges). */
    public static String category(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25.0) return "Normal weight";
        if (bmi < 30.0) return "Overweight";
        if (bmi < 35.0) return "Obesity class I";
        if (bmi < 40.0) return "Obesity class II";
        return "Obesity class III";
    }
}
