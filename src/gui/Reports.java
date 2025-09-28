/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gui;

import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import model.MYSQL;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
import security.AuditLogHandler;
import visitor.InsuranceClaimReportVisitor;
import visitor.InsurancePaymentReportVisitor;
import visitor.PaymentReportVisitor;
import visitor.ReportVisitor;
import visitor.StaffReportVisitor;
import visitor.TreatmentReportVisitor;

/**
 *
 * @author tharu
 */
public class Reports extends javax.swing.JPanel {

    String query = "";
   
    int reportId = 0;
    HashMap<String, Integer> reportMap = new HashMap<>();

    /**
     * Creates new form Settings
     */
    public Reports() {
        initComponents();
        loadRportTypes();
        loadTable(0);
        jLabel3.setVisible(false);
        jTextField1.setVisible(false);
    }

    public void loadRportTypes() {
        try {
            Vector v = new Vector();
            v.add("Select");

            ResultSet resultset = MYSQL.search("SELECT * FROM `report_types`");
            while (resultset.next()) {
                v.add(resultset.getString("type"));
                reportMap.put(resultset.getString("type"), resultset.getInt("id"));
            }
            DefaultComboBoxModel roleModel = new DefaultComboBoxModel(v);
            jComboBox1.setModel(roleModel);
        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Report List - Reports", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadTable(int report) {
        try {
            Color c1 = new Color(32, 201, 151);
            Font f = new Font("Bahnschrift", 1, 16);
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
                jTable1.getTableHeader().setFont(f);
                jTable1.getTableHeader().setForeground(Color.WHITE);
            }
            if (report == 0) {
                query = "SELECT * FROM `reports` "
                        + "INNER JOIN `report_types` ON `report_types`.`id` = `reports`.`report_types_id`";
            } else {
                query = "SELECT * FROM `reports` "
                        + "INNER JOIN `report_types` ON `report_types`.`id` = `reports`.`report_types_id` WHERE `reports`.`id` = '" + report + "'";
            }

            ResultSet resultSet = MYSQL.search(query);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v = new Vector<>();
                count = count + 1;

                v.add(resultSet.getString("reports.id"));
                v.add(resultSet.getString("date_time"));
                v.add(resultSet.getString("report_types.type"));
                v.add(resultSet.getString("reports.type"));

                model.addRow(v);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Reports Table", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadTreatmentTable(int treatment) {
        try {
            Color c1 = new Color(32, 201, 151);
            Font f = new Font("Bahnschrift", 1, 16);
            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader = jTable2.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model.setRowCount(0);

            for (int i = 0; i < jTable2.getColumnCount(); i++) {
                jTable2.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
                jTable2.getTableHeader().setBackground(c1);
                jTable2.getTableHeader().setFont(f);
                jTable2.getTableHeader().setForeground(Color.WHITE);
            }
            if (treatment == 0) {
                model.setRowCount(0);
            } else {
                query = "SELECT * FROM `treatments` "
                        + "INNER JOIN `patients` ON `patients`.`id` = `treatments`.`patients_id` WHERE `patients`.`id` = '" + treatment + "'";
            }

            ResultSet resultSet = MYSQL.search(query);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v = new Vector<>();
                count = count + 1;

                v.add(resultSet.getString("treatments.id"));
                v.add(resultSet.getString("date_time"));

                model.addRow(v);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Reports Table", "Failed");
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
        jLabel1 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(184, 243, 226));
        jPanel2.setPreferredSize(new java.awt.Dimension(500, 562));
        jPanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel2MouseClicked(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Gill Sans Ultra Bold", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(32, 201, 151));
        jLabel2.setText("Generate Reports");

        jLabel1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel1.setText("Report Type");

        jComboBox1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox1ItemStateChanged(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel3.setText("Patient ID");

        jTextField1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(32, 201, 151));
        jButton1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Generate Report");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField1)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 410, Short.MAX_VALUE))
                .addContainerGap(45, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel2)
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(315, Short.MAX_VALUE))
        );

        add(jPanel2, java.awt.BorderLayout.EAST);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel4.setText("Report ID");

        jTextField2.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTextField2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField2KeyReleased(evt);
            }
        });

        jTable1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "#", "Date", "Report Name", "Type"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(25);
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(25);
            jTable1.getColumnModel().getColumn(0).setMaxWidth(25);
        }

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "#", "Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTable2);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(0).setMinWidth(25);
            jTable2.getColumnModel().getColumn(0).setPreferredWidth(25);
            jTable2.getColumnModel().getColumn(0).setMaxWidth(25);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane3)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 501, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(19, 19, 19))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jPanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseClicked

    }//GEN-LAST:event_jPanel2MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String selected_report = String.valueOf(jComboBox1.getSelectedItem());
        reportId = reportMap.get(selected_report);

        String patientMobile = jTextField1.getText();
        Date date1 = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = formatter.format(date1);

        try {
            switch (selected_report) {
                case "Staff Summary" -> {
                    HashMap<String, Object> parameters = new HashMap<>();

                    parameters.put("date", new java.util.Date());

                    ReportVisitor visitor = new StaffReportVisitor();
                    JasperPrint report = visitor.generateReport(parameters);
                    JasperViewer.viewReport(report, false);

                }
                case "Total Payment Summary" -> {
                    HashMap<String, Object> parameters = new HashMap<>();

                    parameters.put("date", new java.util.Date());

                    ReportVisitor visitor = new PaymentReportVisitor();
                    JasperPrint report = visitor.generateReport(parameters);
                    JasperViewer.viewReport(report, false);
                }
                case "Insurance Payments Summary" -> {
                    HashMap<String, Object> parameters = new HashMap<>();

                    parameters.put("date", new java.util.Date());

                    ReportVisitor visitor = new InsurancePaymentReportVisitor();
                    JasperPrint report = visitor.generateReport(parameters);
                    JasperViewer.viewReport(report, false);
                }
                case "Insurance Claim summary" -> {
                    HashMap<String, Object> parameters = new HashMap<>();

                    parameters.put("date", new java.util.Date());

                    ReportVisitor visitor = new InsuranceClaimReportVisitor();
                    JasperPrint report = visitor.generateReport(parameters);
                    JasperViewer.viewReport(report, false);
                }
                case "Treatment Report" -> {
                    try {
                        ResultSet resultSet1 = MYSQL.search("SELECT * FROM `treatments` "
                                + "INNER JOIN `patients` ON `patients`.`id` = `treatments`.`patients_id` "
                                + "INNER JOIN `user` ON `user`.`id` = `treatments`.`user_id` WHERE `patients`.`mobile` = '" + patientMobile + "' AND `treatments`.`id` = '" + model.AccessVariables.selected_treatment_id + "'");
                        while (resultSet1.next()) {

                            ResultSet resultSet2 = MYSQL.search("SELECT * FROM `medicine_details` WHERE `treatments_id` = '" + resultSet1.getString("id") + "'");
                            if (!resultSet2.next()) {

                            } else {
                                Date today = new Date();
                                Date dob = resultSet1.getDate("dob");

                                int age = today.getYear() - dob.getYear();
                                HashMap<String, Object> parameters = new HashMap<>();
                                parameters.put("fname", resultSet1.getString("patients.fname"));
                                parameters.put("lname", resultSet1.getString("patients.lname"));
                                parameters.put("mobile", resultSet1.getString("patients.mobile"));
                                parameters.put("condition", resultSet1.getString("medical_conditions"));
                                parameters.put("doctor", resultSet1.getString("user.fname") + " " + resultSet1.getString("user.lname"));
                                parameters.put("date", new java.util.Date());
                                parameters.put("age", String.valueOf(age));
                                parameters.put("treatments_id", String.valueOf(model.AccessVariables.selected_treatment_id));

                                ReportVisitor visitor = new TreatmentReportVisitor();
                                JasperPrint report = visitor.generateReport(parameters);
                                JasperViewer.viewReport(report, false);

                            }

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                default -> {
                }
            }
            MYSQL.iud("INSERT INTO `reports` (`report_types_id`,`type`,`date_time`) VALUES('" + reportId + "','PDF','" + date + "')");
            loadTable(0);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating report: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            AuditLogHandler.logAction("Generating Report", "Failed");
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField2KeyReleased
        String typedID = jTextField2.getText();
        int report;
        try {
            report = Integer.parseInt(typedID);
        } catch (NumberFormatException e) {
            report = 0;
        }
        loadTable(report);
    }//GEN-LAST:event_jTextField2KeyReleased

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        try {
            ResultSet rs = MYSQL.search("SELECT * FROM `patients` WHERE `mobile` = '" + jTextField1.getText() + "'");
            while (rs.next()) {
                loadTreatmentTable(Integer.parseInt(rs.getString("id")));
            }
        } catch (Exception e) {
        }
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseClicked
        if (evt.getClickCount() == 2) {
            int selectedRow = jTable2.getSelectedRow();
            String treatmentID = String.valueOf(jTable2.getValueAt(selectedRow, 0));
            model.AccessVariables.selected_treatment_id = treatmentID;

        }
    }//GEN-LAST:event_jTable2MouseClicked

    private void jComboBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox1ItemStateChanged
        String selected_report = String.valueOf(jComboBox1.getSelectedItem());
        if (selected_report.equals("Treatment Report")) {
            jLabel3.setVisible(true);
            jTextField1.setVisible(true);
        } else {
            jLabel3.setVisible(false);
            jTextField1.setVisible(false);
        }

    }//GEN-LAST:event_jComboBox1ItemStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
