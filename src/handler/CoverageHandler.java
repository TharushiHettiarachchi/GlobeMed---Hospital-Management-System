/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

import java.sql.ResultSet;

import model.MYSQL;

/**
 *
 * @author tharu
 */
    public class CoverageHandler extends ClaimHandler {

        protected boolean process(Claim claim) {
            System.out.println("Checking insurance coverage...");
            try {
                ResultSet resultset = MYSQL.search("SELECT * FROM `insurance_providers` WHERE `id` = '" +  model.AccessVariables.selected_insurance_id + "'");
                while (resultset.next()) {
                    double company_max = resultset.getDouble("maximum_claim");
                 
                    double bill =    claim.getAmount();;

                    if (company_max > bill) {
                        return true;

                    } else {
                        return false;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }
    }
