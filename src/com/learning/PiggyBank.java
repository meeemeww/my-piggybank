package com.learning;

public class PiggyBank {

    // 1. Fields: ตัวแปรสำหรับเก็บข้อมูล
    String ownerName;
    double money;
    public PiggyBank(String ownerName, double money) {
        this.ownerName = ownerName;
        this.money = 0.0;
    }

    public void addMoney(double amount) {
        this.money = this.money + amount; // หรือใช้ this.money += amount;
        System.out.println("หยอดเงินใส่กระปุกของ " + this.ownerName + " จำนวน " + amount + " บาท");
    }

    public void showMoney() {
        System.out.println("กระปุกของ " + this.ownerName + " มีเงินทั้งหมด " + this.money + " บาท");
    }

    public static void main(String[] args) {
        PiggyBank porjai = new PiggyBank("น้องพอใจ", 0.0);

        porjai.showMoney();

        porjai.addMoney(300.0);
        porjai.addMoney(6000.0);

        porjai.showMoney();
    }
}