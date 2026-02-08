import java.util.HashSet;
import java.util.Set;

public class User {
    String userName;
    Set<Role> roless=new HashSet<>();
    public User(String userName){
        this.userName=userName;
    }
    public void addRoles(Role rolee){
        roless.add(rolee);
    }
}
