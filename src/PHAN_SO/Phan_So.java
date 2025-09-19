/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PHAN_SO;

/**
 *
 * @author ADMIN
 */
public class Phan_So {
    protected int tu301;
    protected int mau301;
    
    
    //Constructor

    public Phan_So() {
    }

    public Phan_So(int tu, int mau) {
        if (mau==0)
        {
             throw new IllegalArgumentException("Mẫu không được bằng 0");
        }
        
        if (mau < 0){
            mau = -mau;
            tu = -tu;
        }
        this.tu301 = tu;
        this.mau301 = mau;
    }
    
    public Phan_So sum(Phan_So ps){
        int t = this.tu301*ps.mau301 + ps.tu301*this.mau301;
        int m = this.mau301*ps.mau301;
        
        return new Phan_So(t, m);
    }
    
    public Phan_So subtract(Phan_So ps){
        int t = this.tu301*ps.mau301 - ps.tu301*this.mau301;
        int m = this.mau301*ps.mau301;
        
        return new Phan_So(t, m);
    }
    
    public Phan_So multiply(Phan_So ps){
        int t = this.tu301*ps.tu301;
        int m = this.mau301*ps.mau301;
        
        return new Phan_So(t, m);
    }
    
    public Phan_So divide(Phan_So ps){
        if(ps.tu301 == 0){
            throw new IllegalArgumentException("Không thể chia cho 0");
        }
        int t = this.tu301*ps.mau301;
        int m = this.mau301*ps.tu301;
        
        return new Phan_So(t, m);
    }
    
    //Tìm UCLN
    public int ucln(int a, int b){
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    //Kiểm tra phân số tối giản
    public boolean ktra_toigian(){
        return ucln(tu301, mau301)==1; //Tối giản
    }
    
    //Làm tối giản phân số
    public Phan_So toigian() {
    int u = ucln(tu301, mau301);
    return new Phan_So(tu301 / u, mau301 / u);
    }
    
    @Override
    public String toString(){
        if (mau301 == 1)
            return String.valueOf(tu301);
        return tu301 + "/" + mau301;
    }
}
        
 

