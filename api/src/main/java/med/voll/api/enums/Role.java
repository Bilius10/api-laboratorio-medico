package med.voll.api.enums;

public enum Role {

    SECRETARIA("secretaria"),
    VISITANTE("visitante");

    private String role;

    Role(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
