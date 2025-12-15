/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Discount;

/**
 *
 * @author Vortigern
 */
public abstract class Frame {
    protected String namaDiskon;
    
    public Frame(String namaDiskon) {
        this.namaDiskon = namaDiskon;
    }
    
    public abstract double hitungPotongan(double totalBelanja);

//    public void info() {
//        System.out.println("Jenis Diskon: " + this.namaDiskon);
//    }

}
