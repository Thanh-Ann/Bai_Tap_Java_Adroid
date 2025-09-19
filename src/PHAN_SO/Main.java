/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PHAN_SO;

/**
 *
 * @author ADMIN
 */
public class Main {
    public static void main(String[] args) {
    Phan_So sp1 = new Phan_So(1, 2);
    Phan_So sp2 = new Phan_So(3, 4);
    Phan_So spTong;

    
    // Kiểm tra và tối giản sp1
    System.out.println("sp1 = " + sp1);
    if (!sp1.ktra_toigian()) {
        System.out.println("sp1 chưa tối giản → sau khi rút gọn: " + sp1.toigian());
    } else {
        System.out.println("sp1 đã tối giản");
    }

    // Kiểm tra và tối giản sp2
    System.out.println("sp2 = " + sp2);
    if (!sp2.ktra_toigian()) {
        System.out.println("sp2 chưa tối giản → sau khi rút gọn: " + sp2.toigian());
    } else {
        System.out.println("sp2 đã tối giản");
    }
    
    
    // Cộng
    spTong = sp1.sum(sp2);
    System.out.println("Cộng: " + sp1 + " + " + sp2 + " = " + spTong);

    // Trừ
    spTong = sp1.subtract(sp2);
    System.out.println("Trừ: " + sp1 + " - " + sp2 + " = " + spTong);

    // Nhân
    spTong = sp1.multiply(sp2);
    System.out.println("Nhân: " + sp1 + " * " + sp2 + " = " + spTong);

    // Chia
    spTong = sp1.divide(sp2);
    System.out.println("Chia: " + sp1 + " / " + sp2 + " = " + spTong);
}

}
