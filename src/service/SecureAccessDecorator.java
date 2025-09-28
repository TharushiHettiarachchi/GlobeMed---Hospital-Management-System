/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author tharu
 */
public class SecureAccessDecorator extends PatientRecordDecorator {

    private final String role;

    public SecureAccessDecorator(PatientRecordService service, String role) {
        super(service);
        this.role = role;
    }

    @Override
    public boolean viewRecord() {
        if (role.equals("Doctor") || role.equals("Nurse") || role.equals("Admin")) {
            System.out.println("View Records Acess : true");
            return super.viewRecord();
        } else {
            System.out.println("View Records Acess : false");
            return false;
        }
    }

    @Override
    public boolean addMedicalInfo() {
        if (role.equals("Doctor")) {
            System.out.println("Add Medical Records Acess : true");
            return super.addMedicalInfo();
        }
        System.out.println("Add Medical Records Acess : false");
        return false;
    }

    @Override
    public boolean deletePatient(String patientID) {
        if (role.equals("Admin")) {
            System.out.println("Delete Patient Records Acess : true");
            return super.deletePatient(patientID);
        }
        System.out.println("Delete Patient Records Acess : false");
        return false;
    }

    @Override
    public boolean addPrices() {
        if (role.equals("Pharmacist") || role.equals("Admin")) {
            System.out.println("Add Prices Acess : true");
            return super.addPrices();
        }
        System.out.println("Add Prices Acess : false");
        return false;
    }


}
