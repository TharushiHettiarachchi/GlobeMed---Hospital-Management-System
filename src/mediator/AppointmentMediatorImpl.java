/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediator;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import model.MYSQL;

/**
 *
 * @author tharu
 */
    public class AppointmentMediatorImpl implements AppointmentMediator {

        @Override
        public boolean bookAppointment(String patientID, int doctorID, String appointmentDate, String appointmentTime) {
            try {
                ResultSet resultset1 = MYSQL.search("SELECT * FROM `appointments` WHERE `user_id` = '" + doctorID + "' AND `appointment_date` = '" + appointmentDate + "' AND `appointment_time` = '" + appointmentTime + "'");
                if (resultset1.next()) {
                    JOptionPane.showMessageDialog(null, "Time slot Reserved", "Error", JOptionPane.ERROR_MESSAGE);

                    return false;
                } else {
                    Date date1 = new Date();
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    String date = formatter.format(date1);
                    MYSQL.iud("INSERT INTO `appointments` (`date_time`,`patients_id`,`user_id`,`appointment_date`,`appointment_time`) VALUES ('" + date + "','" + patientID + "','" + doctorID + "','" + appointmentDate + "','" + appointmentTime + "')");
                    JOptionPane.showMessageDialog(null, "Appointment Placed Successfully", "Success", JOptionPane.PLAIN_MESSAGE);
                    return true;
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }

    }