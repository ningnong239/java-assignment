// ไฟล์นี้อยู่ในโฟลเดอร์ 02-CreateYourOwnClass
public class MyInfo {
    public static void main(String[] args) {
        // สร้าง object จากคลาส Car
        Car myCar = new Car();

        // กำหนดค่าให้กับ brand และ speed ด้วย setter
        myCar.setBrand("Toyota");
        myCar.setSpeed(120);

        // เรียกใช้ method displayInfo()
        myCar.displayInfo();
    }
}

// ===== คลาส Car =====
class Car {
    // ประกาศ property แบบ private
    private String brand;
    private int speed;

    // Setter methods
    public void setBrand(String newBrand) {
        brand = newBrand;
    }

    public void setSpeed(int newSpeed) {
        speed = newSpeed;
    }

    // Getter methods
    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    // Method แสดงข้อมูลรถยนต์
    public void displayInfo() {
        System.out.println("Car brand: " + brand + ", Speed: " + speed + " km/h");
    }
}
