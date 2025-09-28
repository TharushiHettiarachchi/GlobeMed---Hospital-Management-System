/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author tharu
 */
public interface PatientRecordService {
    boolean viewRecord();
    boolean deletePatient(String patientID);
    boolean addMedicalInfo();
    boolean addPrices();

}