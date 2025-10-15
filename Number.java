
public class Number {

    /*
     * The function takes a number and sums all the numbers
     * from 1 to the num entered. This will throw an exception
     * if the value of the input is not greater than zero.
     */
    public static long sumSeries(long num) throws Exception {
        if (num < 1) {
            throw (new Exception("The value must be greater than zero."));
        } //Base case - This is when the Recursion Stops
        else if (num == 1) {
            return 1;
        } else {
            //Recursive step to find the sum of the number before it.
            return num + sumSeries(num - 1);
        }

    }

    //TO DO: Implement the following function
    //Create a recursive function that caclculates the factorial of a number
    //passed into the method and returns the value. The function should throw an
    //exception if the value is not positive. This means zero is a good number
    //and should return the value of 1.
    public static long factorial(long num) throws IllegalArgumentException {
        if (num < 0) {
            throw new IllegalArgumentException("Number must be non-negative.");
        }
        if (num == 0) {
            return 1;
        }
        return num * factorial(num - 1);
    }

    //TO DO:Implement the following function
    //Create a recursive function that returns the nth value in the Fibonacci
    //Sequence. The Fibonacci sequence is based on the previous two values in
    //series so there should be two recursive calls to fib in the function. Likewise
    //since the sequence must have 2 numbers there are two base cases. The function
    //throws an error if the number called is less than 1.
    public static long fib(long num) throws IllegalArgumentException {
        if (num < 1) {
            throw new IllegalArgumentException("Number must be non-negative.");
        }
        if (num == 1 || num == 2) {
            return 1;
        }
        return fib(num - 1) + fib(num - 2);
    }
}
