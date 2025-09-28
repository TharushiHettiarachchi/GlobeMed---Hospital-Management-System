/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediator;

/**
 *
 * @author tharu
 */
  public interface AppointmentMediator {

        boolean bookAppointment(String patientID, int doctorID, String appointmentDate, String appointmentTime);
    }
