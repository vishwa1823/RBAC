

public class AccessManager {
    public static boolean canAccess(User user,String permissionName){
        for(Role role: user.roless){
            for(Permission permission: role.permissionsss){
                if(permission.name.equals(permissionName)){
                    return true;
                }
            }
        }
        return false;
    }
}