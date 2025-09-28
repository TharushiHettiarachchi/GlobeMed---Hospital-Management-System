/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;

/**
 *
 * @author tharu
 */
public class StaffData implements Request {
    private String data;

    public StaffData(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }
}