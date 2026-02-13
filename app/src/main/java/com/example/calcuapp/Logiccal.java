package com.example.calcuapp;

public class Logiccal {
    // ลบ constructor และตัวแปร x, y ออกเพื่อให้คลาสสะอาดขึ้น
    public Logiccal() {
        // Constructor ว่าง
    }

    public int plus(int x, int y) {
        return x + y;
    }

    public int minus(int x, int y) {
        return x - y;
    }

    public int times(int x, int y) {
        return x * y;
    }

    public int divided(int x, int y) {
        // เพิ่มการเช็กเบื้องต้นเพื่อไม่ให้แอปเด้งเวลาหารด้วยศูนย์
        if (y == 0) return 0;
        return x / y;
    }
}