/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package staff;

/**
 *
 * @author tharu
 */
public class AdminDecorator extends StaffServiceDecorator {

    public AdminDecorator(StaffService staffService) {
        super(staffService);
    }

  
    @Override
    public boolean viewBilling() {
        System.out.println("View Records Acess : true");
        return super.viewBilling();
    }

    @Override
    public boolean viewStaff() {
        System.out.println("View Staff Acess : true");
        return super.viewStaff();
    }

    @Override
    public boolean viewSettings() {
        System.out.println("View Settings Acess : true");
        return true;
    }

    @Override
    public boolean viewReports() {
        System.out.println("View Reports Acess : true");
        return true;
    }
         @Override
    public boolean viewAppointments() {
        System.out.println("View Appointments Acess : true");
        return true;
    }
        @Override
    public boolean viewPatients() {
        System.out.println("View Patients Acess : true");
        return true;
    }
      @Override
    public boolean deleteAppointment() {
       System.out.println("Delete Appointmnets Acess : true");
       return true;
    }
       @Override
    public boolean deleteStaff() {
       System.out.println("Delete Staff Acess : true");
       return true;
    }
}
