/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import gui.Login;
import javax.swing.JOptionPane;
import model.MYSQL;
import security.AuditLogHandler;

/**
 *
 * @author tharu
 */
public class BasicPatientRecordService implements PatientRecordService {

    @Override
    public boolean viewRecord() {

        return true;
    }

    @Override
    public boolean deletePatient(String patientID) {
        if (patientID != "0") {
            MYSQL.iud("UPDATE `patients` SET `status_id` = '2' WHERE `id` = '" + patientID + "'");
            JOptionPane.showMessageDialog(null, "Patient Deleted", "Success", JOptionPane.ERROR_MESSAGE);
            System.out.println("Deleting patient: " + patientID);
            AuditLogHandler.logAction("Deleting Patient of ID - " + patientID, "Success");
        }

        return true;
    }

    @Override
    public boolean addMedicalInfo() {

        return true;
    }

    @Override
    public boolean addPrices() {

        return true;
    }

}
