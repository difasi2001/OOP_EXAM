/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_exam;

/**
 *
 * @author EMMA
 */

public interface Statement {
    String generateStatement();
    
    // Static method with implementation
    static void printWelcome() {
        System.out.println("Welcome to Community Bank");
    }
}