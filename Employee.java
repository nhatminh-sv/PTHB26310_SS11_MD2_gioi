// BƯỚC 1: ABSTRACT CLASS Employee

abstract class Employee {
    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters & Setters
    public int getId()
    { return id; }
    public void setId(int id)
    { this.id = id; }
    public String getName()
    { return name; }
    public void setName(String name)
    { this.name = name; }

    // Phương thức trừu tượng — lớp con bắt buộc ghi đè
    public abstract double calculateSalary();

    // Phương thức chung in thông tin cơ bản
    public void showInfo() {
        System.out.println("ID: " + id + " | Tên: " + name);
    }
}

// BƯỚC 2: INTERFACE BonusEligible

interface BonusEligible {
    double calculateBonus();
}






