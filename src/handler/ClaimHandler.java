/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author tharu
 */
public abstract class ClaimHandler {

        protected abstract boolean process(Claim claim);
        protected ClaimHandler next;

        public ClaimHandler setNext(ClaimHandler next) {
            this.next = next;
            return next;
        }

        public void handle(Claim claim) {
            if (process(claim) && next != null) {
                next.handle(claim);
            }
        }
    }