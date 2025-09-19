/*🧮 Multiplication Table Generator
Concepts used: Loops, input/output.

Ask the user for a number.
Print its multiplication table (1–10) using a for loop.
        Example for input 5:
        5 x 1 = 5
        5 x 2 = 10
        ...
        5 x 10 = 50
 */

public class Main {
    public static void main(String[] args) {
        MultiplicationTableGenerator generator = new MultiplicationTableGenerator();
        generator.generateTable();
    }
}