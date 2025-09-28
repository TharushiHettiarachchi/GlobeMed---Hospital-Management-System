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
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import model.MYSQL;
import security.AuditLogHandler;
import service.BasicPatientRecordService;
import service.PatientRecordService;
import service.SecureAccessDecorator;

/**
 *
 * @author tharu
 */
public class PatientPanel extends javax.swing.JPanel {

    PatientRecordService service = new BasicPatientRecordService();
    String query = "";
    String query1 = "";
    String query2 = "";
    String query3 = "";

    /**
     * Creates new form PatientPanel
     */
    public PatientPanel() {
        initComponents();
        loadTable(0);
        loadAddMedicineTable(0);
        loadTreatmentTable(0);
        loaddMedicineTable(0);
        jButton6.setEnabled(false);

        service = new SecureAccessDecorator(service, model.AccessVariables.user_role);
        System.out.println("------------ Patient UI Access -----------------");
        model.AccessVariables.add_medical_record_access = service.addMedicalInfo();
        model.AccessVariables.add_prices_access = service.addPrices();
        model.AccessVariables.delete_patient_access = service.deletePatient(model.AccessVariables.selected_user);

        model.AccessVariables.view_record_access = service.viewRecord();

        System.out.println("-------------------------------------------------");
        manageAcess();
    }

    public void manageAcess() {

        if (!model.AccessVariables.add_medical_record_access) {
            jPanel2.setVisible(false);
        }
        if (!model.AccessVariables.delete_patient_access) {
            jButton4.setEnabled(false);
            jButton3.setEnabled(false);
            jButton5.setEnabled(false);
        }
        if (!model.AccessVariables.add_prices_access) {
            jButton7.setEnabled(false);
        }
        if (!model.AccessVariables.view_record_access) {
            jTable1.setVisible(false);
            jScrollPane1.setVisible(false);
        }
    }

    public void loadTable(int patientID) {
        try {
            Color c1 = new Color(32, 201, 151);

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader = jTable1.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model.setRowCount(0);
            Font f = new Font("Bahnschrift", 1, 16);
            for (int i = 0; i < jTable1.getColumnCount(); i++) {
                jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
                jTable1.getTableHeader().setBackground(c1);
                jTable1.getTableHeader().setFont(f);
                jTable1.getTableHeader().setForeground(Color.WHITE);
            }
            if (patientID == 0) {
                query = "SELECT * FROM `patients` WHERE `status_id` = 1";
            } else {
                query = "SELECT * FROM `patients` WHERE `id` LIKE '" + patientID + "%' AND `status_id` = 1";
            }

            ResultSet resultSet = MYSQL.search(query);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v = new Vector<>();
                count = count + 1;
                Date today = new Date();
                Date dob = resultSet.getDate("dob");

                int age = today.getYear() - dob.getYear();
                v.add(resultSet.getString("id"));
                v.add(resultSet.getString("fname") + " " + resultSet.getString("lname"));
                v.add(resultSet.getString("mobile"));
                v.add(String.valueOf(age));

                model.addRow(v);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Patients", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadAddMedicineTable(int patientID) {
        try {
            Color c1 = new Color(32, 201, 151);
            Font f = new Font("Bahnschrift", 1, 16);
            DefaultTableModel model1 = (DefaultTableModel) jTable2.getModel();
            DefaultTableCellRenderer centerRenderer1 = new DefaultTableCellRenderer();
            centerRenderer1.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader1 = jTable2.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader1;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model1.setRowCount(0);

            for (int i = 0; i < jTable2.getColumnCount(); i++) {
                jTable2.getColumnModel().getColumn(i).setCellRenderer(centerRenderer1);
                jTable2.getTableHeader().setBackground(c1);
                jTable2.getTableHeader().setFont(f);
                jTable2.getTableHeader().setForeground(Color.WHITE);
            }

            query1 = "SELECT * FROM `temp_medicine` WHERE `patients_id` = '" + patientID + "'";

            ResultSet resultSet = MYSQL.search(query1);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v1 = new Vector<>();
                count = count + 1;

                v1.add(resultSet.getString("medicine_name"));
                v1.add(resultSet.getString("qty"));
                v1.add(resultSet.getString("times"));

                model1.addRow(v1);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Add Medicine Table", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadTreatmentTable(int patientID) {
        try {
            Color c1 = new Color(32, 201, 151);
            Font f = new Font("Bahnschrift", 1, 16);
            DefaultTableModel model2 = (DefaultTableModel) jTable3.getModel();
            DefaultTableCellRenderer centerRenderer2 = new DefaultTableCellRenderer();
            centerRenderer2.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader2 = jTable3.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader2;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model2.setRowCount(0);

            for (int i = 0; i < jTable3.getColumnCount(); i++) {
                jTable3.getColumnModel().getColumn(i).setCellRenderer(centerRenderer2);
                jTable3.getTableHeader().setBackground(c1);
                jTable3.getTableHeader().setFont(f);
                jTable3.getTableHeader().setForeground(Color.WHITE);
            }

            query2 = "SELECT * FROM `treatments` WHERE `patients_id` = '" + patientID + "'";

            ResultSet resultSet = MYSQL.search(query2);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v2 = new Vector<>();
                count = count + 1;
                v2.add(resultSet.getString("id"));
                v2.add(resultSet.getString("date_time"));
                v2.add(resultSet.getString("medical_conditions"));

                model2.addRow(v2);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Treatment Table", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loaddMedicineTable(int treatementID) {
        try {
            Color c1 = new Color(32, 201, 151);

            Font f = new Font("Bahnschrift", 1, 16);
            DefaultTableModel model3 = (DefaultTableModel) jTable4.getModel();
            DefaultTableCellRenderer centerRenderer3 = new DefaultTableCellRenderer();
            centerRenderer3.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader3 = jTable4.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader3;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model3.setRowCount(0);

            for (int i = 0; i < jTable4.getColumnCount(); i++) {
                jTable4.getColumnModel().getColumn(i).setCellRenderer(centerRenderer3);
                jTable4.getTableHeader().setBackground(c1);
                jTable4.getTableHeader().setFont(f);
                jTable4.getTableHeader().setForeground(Color.WHITE);
            }

            query3 = "SELECT * FROM `medicine_details` WHERE `treatments_id` = '" + treatementID + "'";

            ResultSet resultSet = MYSQL.search(query3);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v3 = new Vector<>();
                count = count + 1;

                v3.add(resultSet.getString("medicine_name"));
                v3.add(resultSet.getString("qty"));
                v3.add(resultSet.getString("times"));
                v3.add(resultSet.getString("price"));

                model3.addRow(v3);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Medicine Table", "Failed");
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
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(184, 243, 226));
        jPanel2.setMaximumSize(new java.awt.Dimension(100, 32767));
        jPanel2.setPreferredSize(new java.awt.Dimension(500, 0));

        jLabel2.setFont(new java.awt.Font("Gill Sans Ultra Bold Condensed", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(32, 201, 151));
        jLabel2.setText("Add Medical Record");

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel3.setText("Medical Condition");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jTextArea1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextArea1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTextArea1);

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel4.setText("Name of the Medicine");

        jLabel5.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel5.setText("Amount");

        jLabel6.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel6.setText("No. of times");

        jTable2.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Medicine Name", "Qunatity", "Times"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setSelectionBackground(new java.awt.Color(184, 243, 226));
        jTable2.setSelectionForeground(new java.awt.Color(32, 201, 151));
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTable2);

        jButton1.setBackground(new java.awt.Color(32, 201, 151));
        jButton1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Add");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton1.setOpaque(true);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(32, 201, 151));
        jButton2.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Save");
        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton2.setOpaque(true);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(32, 201, 151));
        jButton6.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Delete");
        jButton6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 462, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel4)
                            .addGap(150, 150, 150)
                            .addComponent(jLabel5))
                        .addComponent(jScrollPane2)
                        .addComponent(jLabel3)
                        .addComponent(jLabel2)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jTextField3))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 258, Short.MAX_VALUE)
                                .addComponent(jTextField4, javax.swing.GroupLayout.Alignment.LEADING))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(19, 19, 19))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        add(jPanel2, java.awt.BorderLayout.EAST);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel1.setText("Patient ID ");

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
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
                "#", "Name", "Mobile Number", "Age"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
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

        jButton3.setBackground(new java.awt.Color(32, 201, 151));
        jButton3.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("New Patient");
        jButton3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(32, 201, 151));
        jButton4.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Delete");
        jButton4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jTable3.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "#", "Date", "Medical Condition"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable3.setSelectionBackground(new java.awt.Color(184, 243, 226));
        jTable3.setSelectionForeground(new java.awt.Color(32, 201, 151));
        jTable3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable3MouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(jTable3);
        if (jTable3.getColumnModel().getColumnCount() > 0) {
            jTable3.getColumnModel().getColumn(0).setMinWidth(25);
            jTable3.getColumnModel().getColumn(0).setPreferredWidth(25);
            jTable3.getColumnModel().getColumn(0).setMaxWidth(25);
        }

        jTable4.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Medicine Name", "Quantity", "Times", "Price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable4.setSelectionBackground(new java.awt.Color(184, 243, 226));
        jTable4.setSelectionForeground(new java.awt.Color(32, 201, 151));
        jScrollPane5.setViewportView(jTable4);

        jButton5.setBackground(new java.awt.Color(32, 201, 151));
        jButton5.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Update");
        jButton5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/reload.png"))); // NOI18N
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel7MouseClicked(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(32, 201, 151));
        jButton7.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Add Prices");
        jButton7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel7)
                                .addGap(19, 19, 19)))))
                .addGap(15, 15, 15))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel7))
                .addGap(36, 36, 36)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 179, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        String typedID = jTextField1.getText();
        int patientID;
        try {
            patientID = Integer.parseInt(typedID);
        } catch (NumberFormatException e) {
            patientID = 0;
        }
        loadTable(patientID);
        loadAddMedicineTable(patientID);
        loadTreatmentTable(patientID);
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jTextArea1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextArea1MouseClicked

    }//GEN-LAST:event_jTextArea1MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String medicine_name = jTextField2.getText();
        String qty = jTextField3.getText();
        String times_per_day = jTextField4.getText();
        String patientID = jTextField1.getText();
        if (!patientID.isBlank()) {
            MYSQL.iud("INSERT INTO `temp_medicine` (`medicine_name`,`qty`,`times`,`patients_id`) VALUES('" + medicine_name + "','" + qty + "','" + times_per_day + "','" + patientID + "')");
            jTextField2.setText("");
            jTextField3.setText("");
            jTextField4.setText("");
            loadAddMedicineTable(Integer.parseInt(patientID));
        } else {
            JOptionPane.showMessageDialog(this, "Please Select a Record", "Error", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (evt.getClickCount() == 2) {
            try {

                int selectedRow = jTable1.getSelectedRow();
                String patientID = String.valueOf(jTable1.getValueAt(selectedRow, 0));
                model.AccessVariables.selected_user = patientID;
                jTextField1.setText(patientID);
                loadAddMedicineTable(Integer.parseInt(patientID));
                loadTreatmentTable(Integer.parseInt(patientID));
                loaddMedicineTable(0);

            } catch (Exception e) {
                e.printStackTrace();
                AuditLogHandler.logAction("Selecting Patient", "Failed");
                JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

        service = new SecureAccessDecorator(service, model.AccessVariables.user_role);
        service.deletePatient(model.AccessVariables.selected_user);
        loadTable(0);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        String medical_condition = jTextArea1.getText();
        Date date1 = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = formatter.format(date1);
        String patientID = jTextField1.getText();

        if (!patientID.isBlank()) {
            MYSQL.iud("INSERT INTO `treatments` (`date_time`,`patients_id`,`medical_conditions`) VALUES ('" + date + "','" + patientID + "','" + medical_condition + "')");

            try {
                ResultSet resultSet = MYSQL.search("SELECT * FROM `treatments` WHERE `date_time` = '" + date + "' AND `patients_id` = '" + patientID + "' AND `medical_conditions` = '" + medical_condition + "'");
                AuditLogHandler.logAction("Adding Treatments", "Success");
                while (resultSet.next()) {
                    String id = resultSet.getString("id");
                    ResultSet resultSet1 = MYSQL.search("SELECT * FROM `temp_medicine` WHERE `patients_id` = '" + patientID + "'");
                    while (resultSet1.next()) {
                        MYSQL.iud("INSERT INTO `medicine_details` (`medicine_name`,`qty`,`times`,`treatments_id`) VALUES('" + resultSet1.getString("medicine_name") + "','" + resultSet1.getString("qty") + "','" + resultSet1.getString("times") + "','" + id + "')");
                        MYSQL.iud("DELETE  FROM `temp_medicine` WHERE `id` = '" + Integer.parseInt(resultSet1.getString("id")) + "'");
                        jTextArea1.setText("");
                        loadAddMedicineTable(Integer.parseInt(patientID));
                        loadTreatmentTable(Integer.parseInt(patientID));
                    }

                }
                AuditLogHandler.logAction("Added Medicines", "Success");
                service.addMedicalInfo();

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please Select a Record", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTable3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable3MouseClicked
        if (evt.getClickCount() == 2) {
            int selectedRow = jTable3.getSelectedRow();
            String treatmentID = String.valueOf(jTable3.getValueAt(selectedRow, 0));
            model.AccessVariables.selected_treatment_id = treatmentID;

            loaddMedicineTable(Integer.parseInt(treatmentID));
        }
    }//GEN-LAST:event_jTable3MouseClicked

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        String patientID = jTextField1.getText();
        MYSQL.iud("DELETE FROM `temp_medicine` WHERE `medicine_name` = '" + model.AccessVariables.selected_medicine + "' AND `qty` = '" + model.AccessVariables.selected_qty + "' AND `times` = '" + model.AccessVariables.selected_times + "' AND `patients_id` = '" + Integer.valueOf(patientID) + "'");
        model.AccessVariables.selected_medicine = "";
        model.AccessVariables.selected_qty = "";
        model.AccessVariables.selected_times = "";
        jButton6.setEnabled(false);
        loadAddMedicineTable(Integer.parseInt(patientID));
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseClicked
        if (evt.getClickCount() == 2) {
            int selectedRow = jTable2.getSelectedRow();
            model.AccessVariables.selected_medicine = String.valueOf(jTable2.getValueAt(selectedRow, 0));
            model.AccessVariables.selected_qty = String.valueOf(jTable2.getValueAt(selectedRow, 1));
            model.AccessVariables.selected_times = String.valueOf(jTable2.getValueAt(selectedRow, 2));
            jButton6.setEnabled(true);

        }
        if (evt.getClickCount() == 1) {
            model.AccessVariables.selected_medicine = "";
            model.AccessVariables.selected_qty = "";
            model.AccessVariables.selected_times = "";
            jButton6.setEnabled(false);
        }
    }//GEN-LAST:event_jTable2MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        AddPatient patient = new AddPatient();
        patient.setVisible(true);

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jLabel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel7MouseClicked
        loadTable(0);
    }//GEN-LAST:event_jLabel7MouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed

        if (model.AccessVariables.selected_user != "0") {
            UpdatePatient update = new UpdatePatient(model.AccessVariables.selected_user);
            update.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Please Select a Record", "Error", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        if (model.AccessVariables.selected_treatment_id != "0") {
            try {
                ResultSet resultSet = MYSQL.search("SELECT * FROM `medicine_details` WHERE `treatments_id` = '" + model.AccessVariables.selected_treatment_id + "'");

                while (resultSet.next()) {
                    String price = JOptionPane.showInputDialog(null, "Enter the price for :\n Medicine :" + resultSet.getString("medicine_name") + "\n Qty :" + resultSet.getString("qty") + "\n Dosage Frequency :" + resultSet.getString("times"));
                    double priceN = Double.parseDouble(price);
                    MYSQL.iud("UPDATE `medicine_details` SET `price` = '" + priceN + "' WHERE `id` = '" + resultSet.getString("id") + "'");
                }
                loaddMedicineTable(Integer.parseInt(model.AccessVariables.selected_treatment_id));
            } catch (Exception e) {
                AuditLogHandler.logAction("Adding Medicine Prices", "Failed");
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please Select a Record", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton7ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable4;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}
