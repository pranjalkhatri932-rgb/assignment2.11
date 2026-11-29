public class Voidcat {

        String name;
        int chaoslevel;

        public void phaseshift(){
            System.out.println(name + " is shifting it's colour");
            int change = (int) (Math.random()*10)+1;
            if (Math.random()<0.5) {
                chaoslevel = chaoslevel + change;
            }
            else {
                chaoslevel = chaoslevel - change;
            }
            System.out.println("new chose level"+ chaoslevel);

            }
        }


