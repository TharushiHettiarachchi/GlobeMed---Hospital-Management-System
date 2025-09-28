/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package staff;

/**
 *
 * @author tharu
 */
public class BasicStaffService implements StaffService {

    @Override
    public boolean viewBilling() {

        return true;
    }

    @Override
    public boolean viewStaff() {
        return true;
    }

    @Override
    public boolean viewSettings() {
        return true;
    }

    @Override
    public boolean viewReports() {
        return true;
    }

    @Override
    public boolean viewAppointments() {
        return true;
    }

    @Override
    public boolean viewPatients() {
        return true;
    }

    @Override
    public boolean deleteAppointment() {
        return true;
    }

    @Override
    public boolean deleteStaff() {
        return true;
    }

}
