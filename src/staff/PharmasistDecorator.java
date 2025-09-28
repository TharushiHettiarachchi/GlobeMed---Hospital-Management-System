/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package staff;

/**
 *
 * @author tharu
 */
 public class PharmasistDecorator extends StaffServiceDecorator {

    public PharmasistDecorator(StaffService staffService) {
        super(staffService);
    }


    @Override
    public boolean viewBilling() {
          System.out.println("View Records Acess : false");
       return false;
    }

    @Override
    public boolean viewStaff() {
           System.out.println("View Staff Acess : false");
      return false;
    }

    @Override
    public boolean viewSettings() {
        System.out.println("View Settings Acess : false");
      return false;
    }

    @Override
    public boolean viewReports() {
        System.out.println("View Reports Acess : false");
      return false;
    }
      @Override
    public boolean viewAppointments() {
        System.out.println("View Appointments Acess : false");
        return false;
    }
       @Override
    public boolean viewPatients() {
        System.out.println("View Patients Acess : true");
        return true;
    }
    
    @Override
    public boolean deleteAppointment() {
       System.out.println("Delete Appointmnets Acess : false");
       return false;
    }
       @Override
    public boolean deleteStaff() {
       System.out.println("Delete Staff Acess : false");
       return false;
    }
}
