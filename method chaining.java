class Car {
    String color;
    int speed;

    Car setColor(String c) {
        color = c;
        return this;
    }

    Car setSpeed(int s) {
        speed = s;
        return this;
    }

    void display() {
        System.out.println("Car Color: " + color + ", Speed: " + speed);
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.setColor("Red").setSpeed(120).display(); 
    }
}
