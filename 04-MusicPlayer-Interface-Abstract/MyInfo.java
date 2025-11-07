// อยู่ในโฟลเดอร์ 04-MusicPlayer-Interface-Abstract

// ===== Interface =====
interface Playable {
    void play();
}

// ===== Abstract Class =====
abstract class MusicDevice {
    String brand;

    // Method ปกติ
    void info() {
        System.out.println("เครื่องเล่นเพลงยี่ห้อ " + brand);
    }

    // Abstract method
    abstract void connect();
}

// ===== คลาส CDPlayer =====
class CDPlayer extends MusicDevice implements Playable {
    @Override
    void connect() {
        System.out.println("เชื่อมต่อแผ่น CD...");
    }

    @Override
    public void play() {
        System.out.println("กำลังเล่นเพลงจาก CD");
    }
}

// ===== คลาส Smartphone =====
class Smartphone extends MusicDevice implements Playable {
    @Override
    void connect() {
        System.out.println("เชื่อมต่อผ่าน Bluetooth...");
    }

    @Override
    public void play() {
        System.out.println("กำลังเล่นเพลงจาก Spotify");
    }
}

// ===== คลาสหลักที่มี main() =====
public class MyInfo {
    public static void main(String[] args) {
        // สร้าง object CDPlayer
        CDPlayer cd = new CDPlayer();
        cd.brand = "Sony";
        cd.connect();
        cd.info();
        cd.play();

        System.out.println("-------------------------");

        // สร้าง object Smartphone
        Smartphone phone = new Smartphone();
        phone.brand = "iPhone";
        phone.connect();
        phone.info();
        phone.play();
    }
}
