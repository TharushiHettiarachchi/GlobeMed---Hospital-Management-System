/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package staff;

/**
 *
 * @author tharu
 */
public abstract class StaffServiceDecorator implements StaffService {

    protected StaffService staffService;

    public StaffServiceDecorator(StaffService staffService) {
        this.staffService = staffService;
    }

    @Override
    public boolean viewBilling() {
        return staffService.viewBilling();

    }

    @Override
    public boolean viewStaff() {
        return staffService.viewBilling();

    }

    @Override
    public boolean viewReports() {
        return staffService.viewReports();

    }

    @Override
    public boolean viewSettings() {
        return staffService.viewSettings();

    }

    public boolean viewAppointmnets() {
        return staffService.viewAppointments();

    }

    @Override
    public boolean viewPatients() {
        return staffService.viewSettings();

    }

    @Override
    public boolean deleteAppointment() {
        return staffService.deleteAppointment();

    }
      @Override
    public boolean deleteStaff() {
        return staffService.deleteStaff();

    }

}
