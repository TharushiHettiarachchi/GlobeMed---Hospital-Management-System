/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author tharu
 */
public  class ValidationHandler extends ClaimHandler {

        protected boolean process(Claim claim) {
            if (claim.getAmount() <= 0) {
                claim.setStatus("Rejected: Invalid Amount");
                return false;
            }
            System.out.println("Validation passed");
            return true;
        }
    }