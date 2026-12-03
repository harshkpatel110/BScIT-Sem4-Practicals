public class BooleanDemo {
    public static void main(String[] args) {
        // Declaring and initialising boolean variables
        boolean isJavaFun = true;
        boolean isFishTasty = false;

        // A local variable must be assigned before it is used
        boolean isDefault;
        isDefault = true;

        System.out.println("isJavaFun = " + isJavaFun);
        System.out.println("isFishTasty = " + isFishTasty);
        System.out.println("isDefault = " + isDefault);

        // Boolean values produced by relational operators
        int a = 10, b = 20;
        boolean greater = a > b;
        boolean lessOrEqual = a <= b;
        boolean equal = (a == b);

        System.out.println("\nRelational operators (a = " + a + ", b = " + b + ")");
        System.out.println("a > b : " + greater);
        System.out.println("a <= b : " + lessOrEqual);
        System.out.println("a == b : " + equal);

        // Logical operators
        System.out.println("\nLogical operators");
        System.out.println("isJavaFun && isFishTasty : " + (isJavaFun && isFishTasty));
        System.out.println("isJavaFun || isFishTasty : " + (isJavaFun || isFishTasty));
        System.out.println("!isJavaFun               : " + (!isJavaFun));

        // Using a boolean in a decision
        if (isJavaFun) {
            System.out.println("\nJava is fun, so let's keep learning!");
        }
        else {
            System.out.println("\nKeep practising, Java will be fun.");
        }
    }
}