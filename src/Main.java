//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Voidcat cat1 = new Voidcat();


        cat1.name="milo";
        cat1.chaoslevel= 40;

        Voidcat cat2 = new Voidcat();
        cat2.name="Rick";
        cat2.chaoslevel= 90;

        Voidcat cat3 = new Voidcat();
        cat3.name="Grumpy";
        cat3.chaoslevel= 70;


       System.out.println("multiple voi-cats have apppeared");
       System.out.println("target 1 "+ cat1.name +" has chaose level of "+ cat1.chaoslevel);
        System.out.println("target 2 "+ cat2.name +" has chaose level of "+ cat2.chaoslevel);
        System.out.println("target 3 "+ cat3.name +" has chaose level of "+ cat3.chaoslevel);
        cat1.phaseshift();
        cat2.phaseshift();
        cat3.phaseshift();
        System.out.println("There new chaos level are");
        System.out.println( cat1.name + " = "+ cat1.chaoslevel);
        System.out.println( cat2.name+ " = "+ cat2.chaoslevel);
        System.out.println( cat3.name + " = "+ cat3.chaoslevel);


    }
    }
