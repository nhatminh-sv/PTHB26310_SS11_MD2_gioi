public class Main {
    public static void main(String[] args) {
        Employee[] employees = {
                new FullTimeEmployee(1, "Nguyễn Văn A", 15_000_000),
                new FullTimeEmployee(2, "Trần B",   20_000_000),
                new PartTimeEmployee(3, "Lê C",  80, 50_000),
                new PartTimeEmployee(4, "Phạm D", 60, 45_000)
        };

        System.out.println("========== DANH SÁCH NHÂN VIÊN ==========");
        for (Employee emp : employees) {
            System.out.println("------------------------------------------");
            emp.showInfo();
            System.out.printf("Lương thực nhận: %.0f VNĐ%n", emp.calculateSalary());

            // Kiểm tra điều kiện
            if (emp instanceof BonusEligible) {
                BonusEligible bonusEmp = (BonusEligible) emp;
                System.out.printf("Tiền thưởng:     %.0f VNĐ%n", bonusEmp.calculateBonus());
            } else {
                System.out.println("Tiền thưởng:     Không có thưởng");
            }
        }
        System.out.println("==========================================");
    }
}