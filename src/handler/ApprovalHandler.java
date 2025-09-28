/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author tharu
 */
    public class ApprovalHandler extends ClaimHandler {

        protected boolean process(Claim claim) {
            claim.setStatus("Approved");
            System.out.println("Claim Approved!");
            return false;
        }
    }
