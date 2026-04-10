package task2;

public class GenericNumericTest {
    public static void main(String[] args) {
        GenericNumeric<Double> test = new GenericNumeric<>(9.76);
        GenericNumeric<Float> k = new GenericNumeric<>(-9.76f);
        
        System.out.println("1st number (Double): " + test);
        System.out.println("Reciprocal: " + test.getReciprocal());
        System.out.println("Fraction: " + test.getFractionalPart());
        System.out.print("\n2nd number (Float): " + k + "\n");

        System.out.print("Comparing abs values of " + test + " and " + k + ": " );
        if(test.absEqual(k)){
            System.out.println("They are equal");
        }
        else{
            System.out.println("They are NOT equal");
        }
    }
}
