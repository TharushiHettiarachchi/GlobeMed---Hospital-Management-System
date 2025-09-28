/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import model.MYSQL;

/**
 *
 * @author tharu
 */
public class AuditLogHandler extends SecurityHandler {

    public static void logAction(String action, String status) {
        try {
            if (model.AccessVariables.logActions) {
                Date date1 = new Date();
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String date = formatter.format(date1);
                MYSQL.iud("INSERT INTO audit_log (username, role, action, status,date_time) "
                        + "VALUES('" + model.AccessVariables.user_username + "', '" + model.AccessVariables.user_role + "', '" + action + "', '" + status + "','" + date + "')");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected boolean check(Request req) {
        System.out.println("not called");
        return true;
    }

}
