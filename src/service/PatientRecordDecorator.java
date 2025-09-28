/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author tharu
 */
public abstract class PatientRecordDecorator implements PatientRecordService {

    protected PatientRecordService service;

    public PatientRecordDecorator(PatientRecordService service) {
        this.service = service;
    }

    @Override
    public boolean viewRecord() {
       return service.viewRecord();
    }

    @Override
    public boolean deletePatient(String patientID) {
      return  service.deletePatient(patientID);
    }

    @Override
    public boolean addMedicalInfo() {
       return service.addMedicalInfo();
    }

    @Override
    public boolean addPrices() {
      return  service.addPrices();
    }


}