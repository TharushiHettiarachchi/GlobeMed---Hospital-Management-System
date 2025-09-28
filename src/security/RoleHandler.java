/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;

/**
 *
 * @author tharu
 */
public class RoleHandler extends SecurityHandler {
    private String role;

    public RoleHandler(String role) {
        this.role = role;
    }

    protected boolean check(Request req) {
        boolean roles = "Doctor".equals(role) || "Admin".equals(role) || "Nurse".equals(role) || "Pharmacist".equals(role);
        return roles;
    }
}
