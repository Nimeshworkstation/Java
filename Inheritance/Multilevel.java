package Inheritance;

class GrandFatherMoney {
    public GrandFatherMoney(int x) {
        System.out.println(x);
        System.out.println("This is GrandFather Money");
    }

    public void Money() {
        System.out.println("This is GrandFather's Pension Money");
    }

}

class FatherMoney extends GrandFatherMoney {

    public FatherMoney(int y, int x) {
        super(x);
        System.out.println(y);
        System.out.println("This is Father Money");
    }

    public void Money() {
        System.out.println("This is Father's Pension Money");
    }

}

class SonMoney extends FatherMoney {

    public SonMoney(int y, int x, int z) {
        super(y, x);
        System.out.println(z);
        System.out.println("This is Son Money");
    }

    public void Money() {
        System.out.println("This is Son's Salary");
    }

}

public class Multilevel {
    public static void main(String[] args) {
        SonMoney son = new SonMoney(250, 500, 1000);
        son.Money();

    }

}
