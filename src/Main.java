//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Voidcat cat1 = new Voidcat();


        cat1.name="milo";
        cat1.chaoslevel= 40;

        System.out.println("A void cat has surfaced");
        System.out.println("Name: " + cat1.name);
        System.out.println("It's chaose level is " + cat1.chaoslevel);

        cat1.phaseshift();
        System.out.println("It's " + cat1.chaoslevel);
        }
    }
