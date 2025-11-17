    public class PredefinedExceptions {
        public static void main(String[] args) {
            try {
                int result = 10 / 0; // ArithmeticException
            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero");
            }

            try {
                int[] arr = new int[5];
                arr[10] = 100; // ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Array index out of bounds");
            }
        }
    }
