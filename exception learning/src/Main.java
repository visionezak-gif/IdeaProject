//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {

        try {
            int result = 10 / 0;
            System.out.println(result);
            System.out.println("calculation completed");

        } catch (ArithmeticException exception) {
            System.out.println("cannot divide by zero");

        } finally {
            System.out.println("Finally block executed.");

            IO.println("i = " + i);
            System.out.println("Program finished.");
        }


    }
}
