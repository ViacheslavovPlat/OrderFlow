package dev.platon.orderflow.enums;

public enum UserRole {
    ADIMN("ADMIN"),
    MANAGER("MANAGER"),
    USER("USER"),
    GUEST("GUEST");

    private final String roleName;

    private UserRole(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleName(){
        return roleName;
    }
}
