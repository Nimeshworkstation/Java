package Inheritance;

class Father {
    int medicine;

    public String FatherName() {
        return "Dhurba Ghimire";
    }

    public Father(int medicine) {
        this.medicine = medicine;
        System.out.println("Medicine Money from son" + medicine);
    }

}

class Mother {
    int beautyparlour;

    public String MotherName() {
        return "Anu Ghimire";
    }

    public Mother(int beautyparlour) {
        this.beautyparlour = beautyparlour;
        System.out.println("Beauty Parlour Money from Son " + beautyparlour);
    }

}

class Son {

    int salary;

    public String sonName() {
        return "Nimesh Ghimire";
    }

    public Son(int salary) {
        this.salary = salary;
    }

}

public class Multiple {
    public static void main(String[] args) {

    }

}
