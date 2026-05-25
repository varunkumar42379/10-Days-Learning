package vamshi.Encapsulation;

class Student {
    private int marks; // can't access directly from outside
    public void setMarks(int m) {
        if (m >= 0) {
            marks = m;
        }
    } public int getMarks() {
        return marks;
    }
}
class EncapsulationDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.setMarks(85);
        System.out.println("Marks: " + s.getMarks());
    }
}