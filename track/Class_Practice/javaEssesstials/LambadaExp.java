package track.Class_Practice.javaEssesstials;

@FunctionalInterface // if we use functional interface only single method is allowed in interface;
interface ProgramInterface {
    void disp1(int a, int b);
}

abstract class Program {
    abstract void disp1();

    abstract void disp2();
}

public class LambadaExp {
    public static void main(String[] args) {
        ProgramInterface p = (a, b) -> System.out.println(a + b);
        Program p1 = new Program() {
            void disp1() {
                System.out.println("insude program disply 1");
            }

            void disp2() {
                System.out.println("inside program diply 2");
            }
        };
        p1.disp1();
        p1.disp2();
        p.disp1(10, 20);

    }

}