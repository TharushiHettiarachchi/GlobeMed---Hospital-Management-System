/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author tharu
 */
 public class Claim {

        private String id;
        private double amount;
        private String status = "Not Approved";

        public Claim(String id, double amount) {
            this.id = id;
            this.amount = amount;
        }

        public double getAmount() {
            return amount;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getStatus() {
            return status;
        }
    }