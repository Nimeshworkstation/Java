abstract class Army {
    String DressColor;
    int Salary;
    String Gun;
    String Weapon;
    public String Government;

    abstract public void setDressColor(String color);

    abstract public void setSalary(int salary);

    abstract public void setGun(String Gun);

    abstract public void setWeapon(String Weapon);

    abstract public String getDressColor();

    abstract public int getSalary();

    abstract public String getGun();

    abstract public String getWeapon();

    public Army(String Government) {
        this.Government = Government;
    }

}

class NavyForce extends Army {
    public NavyForce(String Government) {
        super(Government);

    }

    public void setDressColor(String color) {
        this.DressColor = color;

    }

    public void setSalary(int salary) {
        this.Salary = salary;

    }

    public void setGun(String Gun) {
        this.Gun = Gun;

    }

    public void setWeapon(String Weapon) {
        this.Weapon = Weapon;

    }

    public String getDressColor() {
        return DressColor;

    }

    public int getSalary() {
        return Salary;

    }

    public String getGun() {
        return Gun;

    }

    public String getWeapon() {
        return Weapon;

    }

    public String getGovernment() {
        return Government;
    }

    void displayInfo() {
        System.out.println("Navy Force - Government: " + getGovernment());
    }

}

public class AbstractClass {
    public static void main(String[] args) {
        NavyForce troup1 = new NavyForce("Nepal Government");
        troup1.setDressColor("Green");
        troup1.setGun("AK-47");
        troup1.setSalary(50000);
        troup1.setWeapon("Fighter Airplanes !!! Atttttaaaaackkkkkkkk   ....");
        troup1.displayInfo();
        System.out.println(troup1.getDressColor());
        System.out.println(troup1.getGun());
        System.out.println(troup1.getSalary());
        System.out.println(troup1.getWeapon());

    }

}
