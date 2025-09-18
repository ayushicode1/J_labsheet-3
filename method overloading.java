
class Vehicle {

    int speed;
    int maxSpeed;

    void setSpeed(int s) {
        speed = s;
    }

    void setSpeed(int s, int max) {
        speed = s;
        maxSpeed = max;
    }

    void display() {
        System.out.println("Speed: " + speed + ", Max Speed: " + maxSpeed);
    }

    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.setSpeed(80);
        v.display();

        v.setSpeed(100, 150);
        v.display();
    }
}
