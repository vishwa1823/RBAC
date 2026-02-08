import java.util.HashSet;
import java.util.Set;

public class Role {
    String roleName;
    Set<Permission> permissionsss=new HashSet<>() ;
    public Role(String roleName){
        this.roleName=roleName;
    }
    public void addPermissions(Permission permi){
        permissionsss.add(permi);
    }
}
