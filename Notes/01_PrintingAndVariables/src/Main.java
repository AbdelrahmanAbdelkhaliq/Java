public class Main {
    public static void main(String[] args) {
        /* Section 1:  sout section */
        System.out.print("Mr GoldeN is saying: \"Hello, World!\"\n");
        System.out.println("Mr GoldeN is testing another print.");
        System.out.println("I like fries.");

        /* Section 2: Variables */
        /* ********************************
        *  Variables are of two types:
        *   1. Primitive: int, float, double, char, boolean, void, short, ... (Same as C)
        *       -> they are stored directly in stack.
        *   2. Reference: string, array, object.
        *       -> they are memory addresses in stack that point the heap
        *********************************/
        int age;    // declaration
        age = 22;   // assignment
        System.out.println(age);
        int year = 2027; // declaration and assignment
        System.out.println("The year is " + year);

        double goldenNetWorth = 0.157;
        System.out.println("GoldeN Net Worth is currently " + goldenNetWorth + "$");

        char grade = 'A';
        System.out.println("GoldeN got an '" + grade + "' last semester");

        boolean isGoldenCool = true;
        System.out.println(isGoldenCool);
        if(isGoldenCool){
            System.out.println("GoldeN is cool");
        }

        String name = "GoldeN";
        System.out.println("My name is " + name);
    }

}
