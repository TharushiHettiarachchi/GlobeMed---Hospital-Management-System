/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;

/**
 *
 * @author tharu
 */
public class AuthHandler extends SecurityHandler {
    private boolean authenticated;

    public AuthHandler(boolean authenticated) {
        this.authenticated = authenticated;
    }

    protected boolean check(Request req) {
        return authenticated;
    }
}
