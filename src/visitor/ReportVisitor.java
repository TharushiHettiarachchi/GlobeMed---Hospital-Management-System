/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package visitor;

import java.util.HashMap;
import net.sf.jasperreports.engine.JasperPrint;

/**
 *
 * @author tharu
 */

public interface ReportVisitor {
    JasperPrint generateReport(HashMap<String, Object> parameters) throws Exception;
}