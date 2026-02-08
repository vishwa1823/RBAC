

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        System.out.println(
                AccessManagerDB.canAccess("Vishwa", "READ_MARKS")
                        ? "READ_MARKS : ALLOWED"
                        : "READ_MARKS : DENIED"
        );

        System.out.println(
                AccessManagerDB.canAccess("Vishwa", "DELETE_STUDENT")
                        ? "DELETE_STUDENT : ALLOWED"
                        : "DELETE_STUDENT : DENIED");

    }
}