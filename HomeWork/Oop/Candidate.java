package HomeWork.Oop;
public class Candidate {
	String id;
    String name;
    double math;
    double physics;
    double chemistry;
    public Candidate(String id, String name, double math, double physics, double chemistry) {
        this.id = id;
        this.name = name;
        this.math = math;
        this.physics = physics;
        this.chemistry = chemistry;
    }
    public double getTotal() {
        return math + physics + chemistry;
    }
    public double getAverage() {
        return getTotal() / 3;
    }
    public String getRank() {
        double avg = getAverage();
        if (avg >= 8.0) return "Giỏi";
        if (avg >= 6.5) return "Khá";
        if (avg >= 5.0) return "Trung bình";
        return "Yếu";
    }
    public void display() {
        System.out.println(
            id + "  " + name + "  " +
            math + "  " + physics + "  " + chemistry + "  " +
            getTotal() + "  " + getAverage() + "  " + getRank()
        );
    }

}
