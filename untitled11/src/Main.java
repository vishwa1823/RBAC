

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Permission readMarks = new Permission("READ_MARKS");
        Permission editMarks = new Permission("EDIT_MARKS");
        Permission deleteStudent = new Permission("DELETE_STUDENT");

        // Step 2: Create roles
        Role student = new Role("STUDENT");
        student.addPermissions(readMarks);

        Role teacher = new Role("TEACHER");
        teacher.addPermissions(readMarks);
        teacher.addPermissions(editMarks);

        Role principal = new Role("PRINCIPAL");
        principal.addPermissions(readMarks);
        principal.addPermissions(editMarks);
        principal.addPermissions(deleteStudent);

        // Step 3: Create user
        User vishwa = new User("Vishwa");
        vishwa.addRoles(student);

        // Step 4: Check access
        System.out.println(
                AccessManager.canAccess(vishwa, "edit_MARKS")
                        ? "READ_MARKS : ALLOWED"
                        : "READ_MARKS : DENIED"
        );

        System.out.println(
                AccessManager.canAccess(vishwa, "DELETE_STUDENT")
                        ? "DELETE_STUDENT : ALLOWED"
                        : "DELETE_STUDENT : DENIED"
        );
    }
}