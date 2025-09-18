class Student {
    String name;
    int marks;

    Student(String n, int m) {
        name = n;
        marks = m;
    }

    static Student updateMarks(Student s, int extra) {
        return new Student(s.name, s.marks + extra);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Ayushi", 80);
        Student s2 = updateMarks(s1, 10);

        System.out.println("Original: " + s1.marks);
        System.out.println("Updated: " + s2.marks);
    }
}
