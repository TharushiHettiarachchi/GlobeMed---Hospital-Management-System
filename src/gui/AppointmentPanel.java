/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gui;

import java.awt.Color;
import java.awt.Font;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import mediator.AppointmentMediator;
import mediator.AppointmentMediatorImpl;
import model.MYSQL;
import security.AuditLogHandler;
import security.EncryptedData;
import security.Request;
import security.StaffData;

/**
 *
 * @author tharu
 */
public class AppointmentPanel extends javax.swing.JPanel {

    String query = "";
    HashMap<String, Integer> doctorMap = new HashMap<>();
    AppointmentMediator mediator = new AppointmentMediatorImpl();

    /**
     * Creates new form AppointmentPanel
     */
    public AppointmentPanel() {
        initComponents();
        loadDoctor();
        Date d = new Date();

        jDateChooser2.setDate(d);

        if (model.AccessVariables.user_role.equals("Admin")) {
            loadTable(0);
        } else if (model.AccessVariables.user_role.equals("Nurse") || model.AccessVariables.user_role.equals("Pharmacist")) {
            jPanel1.setVisible(false);
            jPanel2.setVisible(false);
        } else if (model.AccessVariables.user_role.equals("Doctor")) {
            jPanel2.setVisible(false);
            loadDoctorAppointment(Integer.parseInt(model.AccessVariables.user_id));
        }

    }

    public void loadTable(int appointmentID) {
        try {
            Color c1 = new Color(32, 201, 151);
            Font f = new Font("Bahnschrift", 1, 16);
            DefaultTableModel model1 = (DefaultTableModel) jTable1.getModel();
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader = jTable1.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model1.setRowCount(0);

            for (int i = 0; i < jTable1.getColumnCount(); i++) {
                jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
                jTable1.getTableHeader().setBackground(c1);
                jTable1.getTableHeader().setFont(f);
                jTable1.getTableHeader().setForeground(Color.WHITE);
            }
            Date date = jDateChooser2.getDate();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String appointment_date = sdf.format(date);
            if (appointmentID == 0 && jCheckBox1.isSelected()) {
                if (model.AccessVariables.user_role.equals("Doctor")) {
                    query = "SELECT * FROM `appointments` "
                            + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                            + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` WHERE `user`.`id` = '" + model.AccessVariables.user_id + "'"
                            + " ORDER BY `appointment_date` ASC";
                } else {
                    query = "SELECT * FROM `appointments` "
                            + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                            + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` "
                            + " ORDER BY `appointment_date` ASC";
                }

            } else if (appointmentID == 0 && !jCheckBox1.isSelected()) {
                if (model.AccessVariables.user_role.equals("Doctor")) {
                    query = "SELECT * FROM `appointments` "
                            + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                            + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` WHERE `user`.`id` = '" + model.AccessVariables.user_id + "'AND `appointment_date` = '" + appointment_date + "'"
                            + " ORDER BY `appointment_date` ASC";
                } else {
                    query = "SELECT * FROM `appointments` "
                            + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                            + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` WHERE `appointment_date` = '" + appointment_date + "'"
                            + " ORDER BY `appointment_date` ASC";
                }

            } else if (appointmentID != 0 && jCheckBox1.isSelected()) {

                if (model.AccessVariables.user_role.equals("Doctor")) {
                    query = "SELECT * FROM `appointments`"
                            + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                            + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` "
                            + " WHERE `appointments`.`id` LIKE '" + appointmentID + "%' AND `user`.`id` = '" + model.AccessVariables.user_id + "' ";
                } else {
                    query = "SELECT * FROM `appointments`"
                            + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                            + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` "
                            + " WHERE `appointments`.`id` LIKE '" + appointmentID + "%'";
                }
            } else {

                if (model.AccessVariables.user_role.equals("Doctor")) {
                    query = "SELECT * FROM `appointments`"
                            + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                            + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` "
                            + " WHERE `appointments`.`id` LIKE '" + appointmentID + "%' AND `user`.`id` = '" + model.AccessVariables.user_id + "' AND `appointment_date` = '" + appointment_date + "'";
                } else {
                    query = "SELECT * FROM `appointments`"
                            + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                            + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` "
                            + " WHERE `appointments`.`id` LIKE '" + appointmentID + "%'AND `appointment_date` = '" + appointment_date + "'";
                }
            }

            ResultSet resultSet = MYSQL.search(query);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v = new Vector<>();
                count = count + 1;

                v.add(resultSet.getString("appointments.id"));
                v.add(resultSet.getString("date_time"));
                v.add(resultSet.getString("patients.fname") + " " + resultSet.getString("patients.lname"));
                v.add(resultSet.getString("user.fname") + " " + resultSet.getString("user.lname"));
                v.add(resultSet.getString("appointment_date"));
                v.add(resultSet.getString("appointment_time"));

                model1.addRow(v);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading All Appointments", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadDoctorAppointment(int doctorID) {
        try {
            Color c1 = new Color(32, 201, 151);
            Color c2 = new Color(255, 255, 255);

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader = jTable1.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model.setRowCount(0);

            for (int i = 0; i < jTable1.getColumnCount(); i++) {
                jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
                jTable1.getTableHeader().setBackground(c1);
                jTable1.getTableHeader().setForeground(Color.WHITE);
            }
            if (doctorID == 0) {
                query = "SELECT * FROM `appointments` "
                        + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                        + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` "
                        + " ORDER BY `appointment_date` ASC";
            } else {
                query = "SELECT * FROM `appointments`"
                        + "INNER JOIN `patients` ON `patients`.`id` = `appointments`.`patients_id`"
                        + " INNER JOIN `user` ON `user`.`id` = `appointments`.`user_id` "
                        + " WHERE `user_id` = '" + doctorID + "'";
            }

            ResultSet resultSet = MYSQL.search(query);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v = new Vector<>();
                count = count + 1;

                v.add(resultSet.getString("appointments.id"));
                v.add(resultSet.getString("date_time"));
                v.add(resultSet.getString("patients.fname") + " " + resultSet.getString("patients.lname"));
                v.add(resultSet.getString("user.fname") + " " + resultSet.getString("user.lname"));
                v.add(resultSet.getString("appointment_date"));
                v.add(resultSet.getString("appointment_time"));

                model.addRow(v);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Doctor Appointments", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadDoctor() {
        try {
            Vector v = new Vector();
            v.add("Select");

            ResultSet resultset = MYSQL.search("SELECT * FROM `user` WHERE `user_roles_id` = 1");
            while (resultset.next()) {
                String doctorName = resultset.getString("fname") + " " + resultset.getString("lname");
                v.add(doctorName);
                doctorMap.put(doctorName, resultset.getInt("id"));
            }
            DefaultComboBoxModel doctorModel = new DefaultComboBoxModel(v);
            jComboBox1.setModel(doctorModel);
        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Doctor List - Appointments", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTimeChooser1 = new lu.tudor.santec.jtimechooser.JTimeChooser();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        jCheckBox1 = new javax.swing.JCheckBox();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(184, 243, 226));
        jPanel2.setPreferredSize(new java.awt.Dimension(500, 472));

        jLabel2.setFont(new java.awt.Font("Gill Sans Ultra Bold", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(32, 201, 151));
        jLabel2.setText("Add Appointment");

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel3.setText("Patient Mobile Number");

        jTextField2.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTextField2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField2KeyReleased(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 0, 0));

        jComboBox1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel5.setText("Doctor");

        jLabel6.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel6.setText("Date of Appointment");

        jLabel7.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel7.setText("Time of Appointment");

        jButton1.setBackground(new java.awt.Color(32, 201, 151));
        jButton1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Save Appointment");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(32, 201, 151));
        jButton2.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Delete Appointment");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jLabel2))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel6)
                            .addComponent(jLabel5)
                            .addComponent(jLabel3)
                            .addComponent(jTextField2)
                            .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7)
                            .addComponent(jTimeChooser1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 438, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTimeChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(69, Short.MAX_VALUE))
        );

        add(jPanel2, java.awt.BorderLayout.EAST);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel1.setText("Appointment ID");

        jTextField1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jScrollPane1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jScrollPane1MouseClicked(evt);
            }
        });

        jTable1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "#", "Date", "Patient", "Doctor", "Appointment Date", "Appointment Time"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setSelectionBackground(new java.awt.Color(184, 243, 226));
        jTable1.setSelectionForeground(new java.awt.Color(32, 201, 151));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(25);
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(25);
            jTable1.getColumnModel().getColumn(0).setMaxWidth(25);
        }

        jLabel8.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel8.setText("Sort By Date");

        jDateChooser2.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jDateChooser2FocusLost(evt);
            }
        });
        jDateChooser2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jDateChooser2MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jDateChooser2MouseExited(evt);
            }
        });
        jDateChooser2.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                jDateChooser2PropertyChange(evt);
            }
        });
        jDateChooser2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jDateChooser2KeyReleased(evt);
            }
        });

        jCheckBox1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jCheckBox1.setText("Show all Appointments");
        jCheckBox1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jCheckBox1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)
                                .addComponent(jCheckBox1)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(19, 19, 19))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jCheckBox1)
                        .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 390, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField2KeyReleased
        try {
            String patientMobile = jTextField2.getText();
            if (patientMobile.isBlank()) {
                jLabel4.setText("");
            } else {
                ResultSet resultSet1 = MYSQL.search("SELECT * FROM `patients` WHERE `mobile` = '" + patientMobile + "'");
                while (resultSet1.next()) {
                    jLabel4.setText(resultSet1.getString("fname") + " " + resultSet1.getString("lname"));
                }
            }

        } catch (Exception e) {
            AuditLogHandler.logAction("Searching Patient - Appointments", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

    }//GEN-LAST:event_jTextField2KeyReleased

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        try {
            String patientMobile = jTextField2.getText();
            String doctor = String.valueOf(jComboBox1.getSelectedItem());
            int doctorID = doctorMap.get(doctor);
            Date date = jDateChooser1.getDate();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String appointment_date = sdf.format(date);

            String appointment_time = jTimeChooser1.getFormatedTime();

            ResultSet resultSet1 = MYSQL.search("SELECT * FROM `patients` WHERE `mobile` = '" + patientMobile + "'");

            while (resultSet1.next()) {
                boolean appointment_status = mediator.bookAppointment(resultSet1.getString("id"), doctorID, appointment_date, appointment_time);
                if (appointment_status) {
                    loadTable(0);
                    jTextField2.setText("");
                    jLabel4.setText("");
                    jComboBox1.setSelectedIndex(0);
                    AuditLogHandler.logAction("Adding Appointment - " + resultSet1.getString("fname") + " " + resultSet1.getString("lname"), "Success");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Adding Appointment", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        String appointmentID = jTextField1.getText();
        int id;
        try {
            id = Integer.parseInt(appointmentID);

        } catch (Exception e) {
            id = 0;

        }
        loadTable(id);

    }//GEN-LAST:event_jTextField1KeyReleased

    private void jCheckBox1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jCheckBox1MouseClicked
        loadTable(0);
    }//GEN-LAST:event_jCheckBox1MouseClicked

    private void jDateChooser2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jDateChooser2KeyReleased

    }//GEN-LAST:event_jDateChooser2KeyReleased

    private void jDateChooser2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jDateChooser2MouseClicked

    }//GEN-LAST:event_jDateChooser2MouseClicked

    private void jDateChooser2FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jDateChooser2FocusLost

    }//GEN-LAST:event_jDateChooser2FocusLost

    private void jDateChooser2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jDateChooser2MouseExited

    }//GEN-LAST:event_jDateChooser2MouseExited

    private void jDateChooser2PropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_jDateChooser2PropertyChange
        loadTable(0);

    }//GEN-LAST:event_jDateChooser2PropertyChange

    private void jScrollPane1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jScrollPane1MouseClicked
        
    }//GEN-LAST:event_jScrollPane1MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (model.AccessVariables.selected_appointmentID != "0") {
            if (model.AccessVariables.deleteAppointments) {
                
                JPasswordField passwordField = new JPasswordField();

                int option = JOptionPane.showConfirmDialog(
                        null,
                        passwordField,
                        "Enter Password",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if (option == JOptionPane.OK_OPTION) {
                    char[] password = passwordField.getPassword();
                    Request rawPassword = new StaffData(String.valueOf(password));
                    Request encryptedPassword = new EncryptedData(rawPassword);
                  
                    try {
                        ResultSet rs = MYSQL.search("SELECT * FROM `user` INNER JOIN `user_roles` ON `user`.`user_roles_id` = `user_roles`.`id` WHERE `password` = '" + encryptedPassword.getData() + "' AND `role` = '" + model.AccessVariables.user_role + "'");
                        if (rs.next()) {
                            System.out.println("noo");
                            MYSQL.iud("DELETE FROM `appointments` WHERE `id` = '" + model.AccessVariables.selected_appointmentID + "'");
                            loadTable(0);
                            model.AccessVariables.selected_appointmentID = "0";
                        }
                    } catch (Exception e) {
                    }
                } else {
                    System.out.println("User cancelled.");
                }
            }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
     if (evt.getClickCount() == 2) {
            try {

                int selectedRow = jTable1.getSelectedRow();
                model.AccessVariables.selected_appointmentID = String.valueOf(jTable1.getValueAt(selectedRow, 0));

            } catch (Exception e) {
                e.printStackTrace();
                AuditLogHandler.logAction("Selecting Appointment", "Failed");
                JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

            }
        }
    }//GEN-LAST:event_jTable1MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JComboBox<String> jComboBox1;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private lu.tudor.santec.jtimechooser.JTimeChooser jTimeChooser1;
    // End of variables declaration//GEN-END:variables
}
