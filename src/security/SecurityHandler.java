/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;

/**
 *
 * @author tharu
 */
public abstract class SecurityHandler {

    private SecurityHandler next;

    public void setNext(SecurityHandler next) {
        this.next = next;
    }

    public void handle(Request req) {

        if (check(req)) {
            if (next != null) {
                next.handle(req);
            } else {
                System.out.println("------------------ Login Validity --------------");
                System.out.println("Valid Login : " + req.getData());
                System.out.println("-------------------------------------------------\n \n");
            }
        } else {
            System.out.println("------------------ Login Validity --------------");
            System.out.println("Invalid Login: " + this.getClass().getSimpleName());
            System.out.println("-------------------------------------------------\n \n");
        }

    }

    protected abstract boolean check(Request req);
}
