/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gui;

import handler.ApprovalHandler;
import handler.Claim;
import handler.ClaimHandler;
import handler.CoverageHandler;
import handler.ValidationHandler;
import java.awt.Color;
import java.awt.Font;
import java.util.Vector;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import model.MYSQL;
import security.AuditLogHandler;

/**
 *
 * @author tharu
 */
public class BillPanel extends javax.swing.JPanel {

    String query = "";
    String query1 = "";
    String query2 = "";

    HashMap<String, Integer> insuranceMap = new HashMap<>();

    /**
     * Creates new form BillPanel
     */
    public BillPanel() {
        initComponents();
        jTextField3.setEditable(false);
        jTextField4.setEditable(false);
        jTextField5.setEditable(false);
        jTextField6.setEditable(false);
        jButton1.setVisible(false);
        jLabel18.setVisible(false);
        jLabel19.setVisible(false);
        jLabel20.setVisible(false);
        jLabel21.setVisible(false);

        jComboBox1.setVisible(false);
        jTextField7.setVisible(false);

        loadInsurance();
        loadPaymentTable(0);
        loadInsuranceClaimTable();
        loadInsurancePaymentTable(0);

    }

    public void loadInsurance() {
        try {
            Vector v = new Vector();
            v.add("Select");

            ResultSet resultset = MYSQL.search("SELECT * FROM `insurance_providers`");
            while (resultset.next()) {
                v.add(resultset.getString("provider_name"));
                insuranceMap.put(resultset.getString("provider_name"), resultset.getInt("id"));
            }
            DefaultComboBoxModel insuranceModel = new DefaultComboBoxModel(v);
            jComboBox1.setModel(insuranceModel);
        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Insurance List - Billing", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadPaymentTable(int billID) {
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
            if (billID == 0) {
                query = "SELECT * FROM `payments` "
                        + "INNER JOIN `patients` ON `patients`.`id` = `payments`.`patients_id`";
            } else {
                query = "SELECT * FROM `payments` "
                        + "INNER JOIN `patients` ON `patients`.`id` = `payments`.`patients_id` WHERE `payments`.`id` = '" + billID + "'";
            }

            ResultSet resultSet = MYSQL.search(query);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v = new Vector<>();
                count = count + 1;

                v.add(resultSet.getString("payments.id"));
                v.add(resultSet.getString("date_time"));
                v.add(resultSet.getString("patients.fname") + " " + resultSet.getString("patients.lname"));
                v.add(resultSet.getString("amount"));

                model.addRow(v);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Payments", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadInsurancePaymentTable(int billID) {
        try {

            Color c1 = new Color(32, 201, 151);
            Font f = new Font("Bahnschrift", 1, 16);
            DefaultTableModel model2 = (DefaultTableModel) jTable2.getModel();
            DefaultTableCellRenderer centerRenderer2 = new DefaultTableCellRenderer();
            centerRenderer2.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader2 = jTable2.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader2;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model2.setRowCount(0);

            for (int i = 0; i < jTable2.getColumnCount(); i++) {
                jTable2.getColumnModel().getColumn(i).setCellRenderer(centerRenderer2);
                jTable2.getTableHeader().setBackground(c1);
                jTable2.getTableHeader().setFont(f);
                jTable2.getTableHeader().setForeground(Color.WHITE);
            }
            if (billID == 0) {
                query2 = "SELECT * FROM `insurance_payments` "
                        + "INNER JOIN `patients` ON `patients`.`id` = `insurance_payments`.`patients_id`";
            } else {
                query2 = "SELECT * FROM `insurance_payments` "
                        + "INNER JOIN `patients` ON `patients`.`id` = `insurance_payments`.`patients_id` WHERE `insurance_payments`.`id` = '" + billID + "'";
            }

            ResultSet resultSet = MYSQL.search(query2);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v2 = new Vector<>();
                count = count + 1;

                v2.add(resultSet.getString("insurance_payments.id"));
                v2.add(resultSet.getString("date_time"));
                v2.add(resultSet.getString("patients.fname") + " " + resultSet.getString("patients.lname"));
                v2.add(resultSet.getString("amount"));

                model2.addRow(v2);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Insurance Payamnets", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void loadInsuranceClaimTable() {
        try {
            Color c1 = new Color(32, 201, 151);
            Font f = new Font("Bahnschrift", 1, 16);
            DefaultTableModel model3 = (DefaultTableModel) jTable3.getModel();
            DefaultTableCellRenderer centerRenderer3 = new DefaultTableCellRenderer();
            centerRenderer3.setHorizontalAlignment(JLabel.CENTER);
            TableCellRenderer rendererFromHeader = jTable3.getTableHeader().getDefaultRenderer();
            JLabel headerLabel = (JLabel) rendererFromHeader;

            headerLabel.setHorizontalAlignment(JLabel.CENTER);

            model3.setRowCount(0);

            for (int i = 0; i < jTable3.getColumnCount(); i++) {
                jTable3.getColumnModel().getColumn(i).setCellRenderer(centerRenderer3);
                jTable3.getTableHeader().setBackground(c1);
                jTable3.getTableHeader().setFont(f);
                jTable3.getTableHeader().setForeground(Color.WHITE);
            }

            query1 = "SELECT * FROM `insurance_claims` "
                    + "INNER JOIN `patients` ON `patients`.`id` = `insurance_claims`.`patients_id` "
                    + "INNER JOIN `insurance_providers` ON `insurance_providers`.`id` = `insurance_claims`.`insurance_providers_id` ";

            ResultSet resultSet = MYSQL.search(query1);
            int count = 0;
            while (resultSet.next()) {

                Vector<String> v3 = new Vector<>();
                count = count + 1;

                v3.add(resultSet.getString("insurance_claims.id"));
                v3.add(resultSet.getString("insurance_claims.date_time"));
                v3.add(resultSet.getString("patients.fname") + " " + resultSet.getString("patients.lname"));

                v3.add(resultSet.getString("amount"));
                v3.add(resultSet.getString("provider_name"));
                v3.add(resultSet.getString("status"));
                v3.add(resultSet.getString("policy_number"));

                model3.addRow(v3);

            }

        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Loading Insurance Claims", "Failed");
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
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jTextField7 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel26 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(184, 243, 226));
        jPanel2.setPreferredSize(new java.awt.Dimension(500, 514));

        jLabel2.setFont(new java.awt.Font("Gill Sans Ultra Bold", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(32, 201, 151));
        jLabel2.setText("Add Bill");

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel3.setText("Patients Mobile Number");

        jTextField2.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTextField2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField2KeyReleased(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 0, 0));

        jLabel5.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel5.setText("Billing Details");

        jLabel6.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel6.setText("Appointment Fee");

        jLabel7.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel7.setText("Doctor Chargers");

        jLabel8.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel8.setText("Pharmacy Chargers");

        jLabel9.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel9.setText(":");

        jLabel10.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel10.setText(":");

        jLabel11.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel11.setText(":");

        jTextField3.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N

        jTextField4.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N

        jTextField5.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel12.setText("Other Chargers");

        jLabel13.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel13.setText(":");

        jTextField6.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N

        jLabel14.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel14.setText("Total Bill");

        jLabel15.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel15.setText(":");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel17.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel17.setText("Insurance Details");

        jCheckBox1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jCheckBox1.setText("Have Insurance");
        jCheckBox1.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jCheckBox1StateChanged(evt);
            }
        });
        jCheckBox1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jCheckBox1MouseClicked(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel18.setText("Insurance Provider");

        jLabel19.setText(":");

        jComboBox1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox1ItemStateChanged(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel20.setText("Policy Number");

        jLabel21.setText(":");

        jTextField7.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N

        jButton1.setBackground(new java.awt.Color(32, 201, 151));
        jButton1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Claim Insurance");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(32, 201, 151));
        jButton2.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Make Payment");
        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(32, 201, 151)));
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
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel12)
                            .addComponent(jLabel14)
                            .addComponent(jLabel18)
                            .addComponent(jLabel20))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel13)
                                            .addGap(18, 18, 18)
                                            .addComponent(jTextField6))
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel11)
                                            .addGap(18, 18, 18)
                                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel21)
                                            .addGap(18, 18, 18)
                                            .addComponent(jTextField7))
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel19)
                                            .addGap(18, 18, 18)
                                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(15, 15, 15))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jTextField2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jCheckBox1)
                                .addComponent(jLabel17)
                                .addComponent(jLabel5)
                                .addComponent(jLabel3)
                                .addComponent(jLabel2)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel6)
                                        .addComponent(jLabel7))
                                    .addGap(30, 30, 30)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel10)
                                            .addGap(18, 18, 18)
                                            .addComponent(jTextField4))
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel9)
                                            .addGap(18, 18, 18)
                                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jButton2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 459, Short.MAX_VALUE)
                                    .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 459, Short.MAX_VALUE))))
                        .addGap(25, 25, 25)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel9)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel10)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel11)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jLabel15)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jCheckBox1)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(jLabel19)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(jLabel21)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        add(jPanel2, java.awt.BorderLayout.EAST);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel1.setText("Bill No");

        jTextField1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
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
                "#", "Date", "Patient", "Amount"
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
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(25);
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(25);
            jTable1.getColumnModel().getColumn(0).setMaxWidth(25);
        }

        jLabel24.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel24.setText("Bill Payments");

        jLabel25.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel25.setText("Insurance Payments");

        jTable2.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "#", "Date", "Patient", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setSelectionBackground(new java.awt.Color(184, 243, 226));
        jTable2.setSelectionForeground(new java.awt.Color(32, 201, 151));
        jScrollPane2.setViewportView(jTable2);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(0).setMinWidth(25);
            jTable2.getColumnModel().getColumn(0).setPreferredWidth(25);
            jTable2.getColumnModel().getColumn(0).setMaxWidth(25);
        }

        jLabel26.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel26.setText("Insurance Claims");

        jTable3.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "#", "Date", "Patient", "Amount", "Insurance", "Status", "Policy Number"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable3.setSelectionBackground(new java.awt.Color(184, 243, 226));
        jTable3.setSelectionForeground(new java.awt.Color(32, 201, 151));
        jScrollPane3.setViewportView(jTable3);
        if (jTable3.getColumnModel().getColumnCount() > 0) {
            jTable3.getColumnModel().getColumn(0).setMinWidth(25);
            jTable3.getColumnModel().getColumn(0).setPreferredWidth(25);
            jTable3.getColumnModel().getColumn(0).setMaxWidth(25);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel24)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel26)
                            .addComponent(jLabel25))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 486, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(17, 17, 17))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel24)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel25)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 142, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jLabel26)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                .addContainerGap(122, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jCheckBox1StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jCheckBox1StateChanged

    }//GEN-LAST:event_jCheckBox1StateChanged

    private void jCheckBox1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jCheckBox1MouseClicked
        if (jCheckBox1.isSelected()) {
            jLabel18.setVisible(true);
            jLabel19.setVisible(true);
            jLabel20.setVisible(true);
            jLabel21.setVisible(true);

            jComboBox1.setVisible(true);
            jTextField7.setVisible(true);

            jButton1.setVisible(true);
            jButton2.setEnabled(false);

        } else {
            jLabel18.setVisible(false);
            jLabel19.setVisible(false);
            jLabel20.setVisible(false);
            jLabel21.setVisible(false);

            jComboBox1.setVisible(false);
            jTextField7.setVisible(false);

            jButton1.setVisible(false);
            jButton2.setEnabled(true);
        }
    }//GEN-LAST:event_jCheckBox1MouseClicked

    private void jTextField2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField2KeyReleased
        try {
            String patientMobile = jTextField2.getText();
            if (patientMobile.isBlank()) {
                jLabel4.setText("");
                jTextField3.setText("");
            } else {
                ResultSet resultset = MYSQL.search("SELECT * FROM `patients` WHERE `mobile` = '" + patientMobile + "'");
                if (resultset.next()) {
                    jLabel4.setText(resultset.getString("fname") + " " + resultset.getString("lname"));
                    Date date1 = new Date();
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                    String date = formatter.format(date1);
                    model.AccessVariables.paying_user_id = resultset.getString("id");
                    ResultSet resultset1 = MYSQL.search("SELECT * FROM `appointments` WHERE `appointment_date` = '" + date + "' AND `patients_id` = '" + resultset.getString("id") + "'");
                    if (resultset1.next()) {

                        ResultSet resultset2 = MYSQL.search("SELECT * FROM `service_chargers` WHERE `service` = 'Appointment'");
                        while (resultset2.next()) {
                            jTextField3.setText(resultset2.getString("charge"));

                        }
                        ResultSet resultset3 = MYSQL.search("SELECT * FROM `doctor_chargers` WHERE `user_id` = '" + resultset1.getString("user_id") + "'");
                        if (resultset3.next()) {
                            jTextField4.setText(resultset3.getString("amount"));
                        } else {
                            jTextField4.setText("0.00");
                        }
                    } else {
                        jTextField3.setText("0.00");
                        jTextField4.setText("0.00");
                    }

                    ResultSet resultset4 = MYSQL.search("SELECT * FROM `treatments` WHERE DATE(`date_time`) = '" + date + "' AND `patients_id` = '" + resultset.getString("id") + "'");
                    if (resultset4.next()) {
                        ResultSet resultset5 = MYSQL.search("SELECT * FROM `medicine_details` WHERE `treatments_id` = '" + resultset4.getString("id") + "'");
                        double total_price = 0;
                        while (resultset5.next()) {
                            double thisAmount = resultset5.getDouble("price");

                            total_price = thisAmount + total_price;
                        }
                        jTextField5.setText(String.valueOf(total_price));
                        jTextField6.setText("0.00");

                    } else {
                        jTextField6.setText("0.00");
                        jTextField5.setText("0.00");

                    }
                    double total_bill = Double.parseDouble(jTextField3.getText()) + Double.parseDouble(jTextField4.getText()) + Double.parseDouble(jTextField5.getText()) + Double.parseDouble(jTextField6.getText());
                    jLabel16.setText(String.valueOf(total_bill));
                } else {
                    jLabel4.setText("");
                    jTextField3.setText("");
                    jTextField5.setText("");
                }

            }

        } catch (Exception e) {
            AuditLogHandler.logAction("Adding Payment", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }//GEN-LAST:event_jTextField2KeyReleased

    private void jComboBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox1ItemStateChanged
        String company = String.valueOf(jComboBox1.getSelectedItem());
        if (!"Select".equals(company)) {
            model.AccessVariables.selected_insurance_id = insuranceMap.get(company);

        }
    }//GEN-LAST:event_jComboBox1ItemStateChanged

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        ClaimHandler chain = new ValidationHandler();
        chain.setNext(new CoverageHandler())
                .setNext(new ApprovalHandler());

        String policy_no = jTextField7.getText();
        Double amount = Double.valueOf(jLabel16.getText());

        Claim claim = new Claim(policy_no, amount);
        chain.handle(claim);
        System.out.println("Final Status: " + claim.getStatus());
        JOptionPane.showMessageDialog(null, "Insurance claim " + claim.getStatus(), "Success", JOptionPane.INFORMATION_MESSAGE);
        Date date1 = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = formatter.format(date1);
        MYSQL.iud("INSERT INTO `insurance_claims` (`date_time`,`patients_id`,`amount`,`insurance_providers_id`,`status`,`policy_number`) VALUES('" + date + "','" + model.AccessVariables.paying_user_id + "','" + amount + "','" + model.AccessVariables.selected_insurance_id + "','" + claim.getStatus() + "','" + policy_no + "')");

        loadInsuranceClaimTable();
        if ("Approved".equals(claim.getStatus())) {
            AuditLogHandler.logAction("Claiming Insurance", "Success");
            jButton1.setEnabled(false);
            jButton2.setEnabled(true);

            model.AccessVariables.pay_method = "insurance";
        } else {
            AuditLogHandler.logAction("Claiming Insurance", "Failed");
        }
        try {
            ResultSet rs = MYSQL.search("SELECT * FROM `insurance_claims` WHERE `date_time`= '" + date + "' AND `patients_id` = '" + model.AccessVariables.paying_user_id + "' AND `amount` = '" + amount + "'");
            if (rs.next()) {
                model.AccessVariables.claim_id = rs.getString("id");

            }
        } catch (Exception e) {
            e.printStackTrace();
            AuditLogHandler.logAction("Claiming Insurance", "Failed");
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Date date1 = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = formatter.format(date1);
        Double amount = Double.valueOf(jLabel16.getText());
        if (null == model.AccessVariables.pay_method) {

            AuditLogHandler.logAction("Payment Type Recognition", "Failed");
        } else
            switch (model.AccessVariables.pay_method) {
                case "cash" -> {
                    MYSQL.iud("INSERT INTO `payments` (`patients_id`,`date_time`,`amount`) VALUES('" + model.AccessVariables.paying_user_id + "','" + date + "','" + amount + "')");
                    loadPaymentTable(0);
                    jTextField2.setText("");
                    jTextField3.setText("");
                    jTextField4.setText("");
                    jTextField5.setText("");
                    jTextField6.setText("");
                    jLabel16.setText("");
                    jLabel4.setText("");
                    AuditLogHandler.logAction("Adding Payment", "Success");
                }
                case "insurance" -> {
                    MYSQL.iud("INSERT INTO `insurance_payments` (`patients_id`,`date_time`,`amount`,`insurance_claims_id`) VALUES('" + model.AccessVariables.paying_user_id + "','" + date + "','" + amount + "','" + Integer.parseInt(model.AccessVariables.claim_id) + "')");
                    model.AccessVariables.pay_method = "cash";
                    jTextField2.setText("");
                    jTextField3.setText("");
                    jTextField4.setText("");
                    jTextField5.setText("");
                    jTextField6.setText("");
                    jLabel16.setText("");
                    jLabel4.setText("");
                    jCheckBox1.setSelected(false);
                    jTextField7.setText("");
                    jLabel18.setVisible(false);
                    jLabel19.setVisible(false);
                    jLabel20.setVisible(false);
                    jLabel21.setVisible(false);

                    jComboBox1.setVisible(false);
                    jTextField7.setVisible(false);

                    jButton1.setVisible(false);
                    jButton2.setEnabled(true);
                    jComboBox1.setSelectedIndex(0);
                    loadInsurancePaymentTable(0);
                    AuditLogHandler.logAction("Adding Insurance Payment", "Success");
                }
                default ->
                    AuditLogHandler.logAction("Payment Type Recognition", "Failed");
            }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        String typeId = jTextField1.getText();
        int billId;
        try {
            billId = Integer.parseInt(typeId);
        } catch (Exception e) {
            billId = 0;

        }

        loadInsurancePaymentTable(billId);
        loadPaymentTable(billId);
    }//GEN-LAST:event_jTextField1KeyReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    // End of variables declaration//GEN-END:variables
}
