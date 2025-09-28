/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package visitor;

import java.util.HashMap;
import java.sql.Connection;
import java.sql.DriverManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

/**
 *
 * @author tharu
 */
public class PaymentReportVisitor implements ReportVisitor {

    @Override
    public JasperPrint generateReport(HashMap<String, Object> parameters) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/globe_med", "root", "T200275701170h@"
        );

        return JasperFillManager.fillReport(
            "src/templates/TotalPaymentSummary.jasper",
            parameters,
            con
        );
    }
}