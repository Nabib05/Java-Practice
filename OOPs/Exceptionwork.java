class Example {
    public static void main(String[] args) {
        try {
            int a = 10, b = 0;
            int result = a / b; // risky code (divide by zero error)
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Divide by Zero not allowed!");
        } 
        finally {
            System.out.println("Program execution completed.");
        }
    }
}