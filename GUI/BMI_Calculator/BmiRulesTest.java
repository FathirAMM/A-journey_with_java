package BMI_Calculator;

/** Plain-Java checks for BmiRules. Run: javac -d out *.java && java -ea -cp out BMI_Calculator.BmiRulesTest */
public class BmiRulesTest {
    private static int passed = 0;

    private static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError("FAILED: " + name);
        passed++;
    }

    private static boolean rejects(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }

    public static void main(String[] args) {
        check(Math.abs(BmiRules.bmi(1.75, 70) - 22.857) < 0.001, "BMI formula");
        check(BmiRules.category(17.0).equals("Underweight"), "underweight");
        check(BmiRules.category(22.9).equals("Normal weight"), "normal");
        check(BmiRules.category(24.99).equals("Normal weight"), "24.99 is normal");
        check(BmiRules.category(27.0).equals("Overweight"), "overweight");
        check(BmiRules.category(42.0).equals("Obesity class III"), "class III");
        check(BmiRules.parse(" 1,8 ", "height") == 1.8, "comma decimal");
        check(rejects(() -> BmiRules.parse("", "height")), "empty input");
        check(rejects(() -> BmiRules.parse("abc", "weight")), "letters");
        check(rejects(() -> BmiRules.bmi(175, 70)), "height in cm is caught");
        check(rejects(() -> BmiRules.bmi(0, 70)), "zero height");
        System.out.println("All " + passed + " checks passed.");
    }
}
