import java.util.Scanner;

public class lab1_week1 {

        public static void main(String[] args ) {

            int numInputs = 4; // This is how many values the user will provide for the variable x.
            int numEquations = 8; // This is the number of equations to be computed for each x value.
            double[][] xValues = new double[numInputs][numEquations]; // Two-dimensional array to hold the output.
            Scanner userInput = new Scanner(System.in);

            // Notice to user.
            System.out.println("This program will prompt you for an integer value for x and compute the following equations: ");
            System.out.println("log(x)  x log(x)  x^2  x^3  x^4  2x  3x  x^x");

            // Loop through each x value.
            for (int i = 0; i < numInputs; i++) {
                System.out.println("\nEnter a value for x: ");
                int userNumber = userInput.nextInt();

                // Compute all eight equations for each value of x specified by the user
                double xLog = Math.log10(userNumber);
                xValues[i][0] = xLog;

                double xLogX = userNumber * Math.log10(userNumber);
                xValues[i][1] = xLogX;

                int xSquared = userNumber * userNumber;
                xValues[i][2] = xSquared;

                int xCubed = userNumber * userNumber * userNumber;
                xValues[i][3] = xCubed;

                int xFourth = userNumber * userNumber * userNumber * userNumber;
                xValues[i][4] = xFourth;

                int twoX = 2 * userNumber;
                xValues[i][5] = twoX;

                int threeX = 3 * userNumber;
                xValues[i][6] = threeX;

                double xPowerX = Math.pow(userNumber, userNumber);
                xValues[i][7] = xPowerX;

                // Display the output from the eight equations for each user provided value for x.
                System.out.printf("For x = %d, the output for each equation is: \n", userNumber);
                for (int j = 0; j < numEquations; j++) {
                    System.out.printf("%.2f\n", xValues[i][j]);
                }

            }

        }
}

