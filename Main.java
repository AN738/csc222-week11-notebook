//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.printf("Welcome to Week 11 Notebook.");
        //countdown(10);

        //System.out.println("Factorial of 5 is " + factorial(5));
        mirror("Christiansburg", 0);
        System.out.println();


    }//Ends our main Method/driver

    //Here's a countdown recursive function
    static void countdown(int n) {
        if (n > 0) {
            System.out.print(n + " ");
            countdown(n - 1);
        }//ends our if n>0 condition
    }// ends our countdown recursive function

    //here's a recursive function for factorial
    static int factorial(int n) {
        if (n > 1) {
            return n * factorial(n - 1); //return - call it
        } //ends our if n>1 condition

        else {
            return 1; //Here is a return
        }//ends pir else for if in n>1
    } //Ends our factorial method


    //Start our mirror recursive method

    public static void mirror(String word, int index) {
        if (index == word.length()) {
            return; // Base case
        } //ends our if

        System.out.println("→ Entering level " + index + " with char '" + word.charAt(index) + "'");
        System.out.print(word.charAt(index)); // forward
        mirror(word, index + 1);              // recursive call
        System.out.println("\\n← Returning from level " + index);
        System.out.print(word.charAt(index)); // backward
    }//ends our mirror method


}//Ends our main Class