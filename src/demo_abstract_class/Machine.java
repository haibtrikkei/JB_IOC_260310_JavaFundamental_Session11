package demo_abstract_class;

import java.time.LocalDate;

public abstract class Machine {
    private double horsePower;
    private Integer yearMaking;
    private LocalDate yearWarranty;

    public Machine() {
        //cài đặt 1 số lệnh để tính toán hoặc khởi taạo giá trị ban đầu ở lớp cha
        horsePower = 2;
        yearMaking = 5;
        yearWarranty = LocalDate.of(2025,12,21);
    }

    public Machine(double horsePower, Integer yearMaking, LocalDate yearWarranty) {
        this.horsePower = horsePower;
        this.yearMaking = yearMaking;
        this.yearWarranty = yearWarranty;
    }

    public void setHorsePower(double horsePower) {
        this.horsePower = horsePower;
    }

    public void setYearMaking(Integer yearMaking) {
        this.yearMaking = yearMaking;
    }

    public void setYearWarranty(LocalDate yearWarranty) {
        this.yearWarranty = yearWarranty;
    }

    public abstract Integer getYearsRemains();
    public abstract double calculatePrice();
}
