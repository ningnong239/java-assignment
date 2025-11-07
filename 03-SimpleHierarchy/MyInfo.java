// อยู่ในโฟลเดอร์ 03-SimpleHierarchy

// ===== คลาสหลักที่ใช้รันโปรแกรม =====
public class MyInfo {
    public static void main(String[] args) {
        // สร้าง object ของคลาส Car
        Car myCar = new Car();

        // กำหนดยี่ห้อรถ
        myCar.brand = "Toyota";

        // เรียกใช้เมธอด start() และ drive()
        myCar.start();
        myCar.drive();
    }
}

// ===== คลาส Vehicle (แม่) =====
class Vehicle {
    // property
    String brand;

    // method
    void start() {
        System.out.println(brand + " กำลังสตาร์ท...");
    }
}

// ===== คลาส Car (ลูก) =====
class Car extends Vehicle {
    void drive() {
        System.out.println(brand + " กำลังขับเคลื่อนบนถนน");
    }
}
