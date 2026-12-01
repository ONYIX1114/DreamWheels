package dreamwheels;

public class Menu extends MainMenu {

    public static void showWelcome() {
        System.out.println();
        System.out.println("  ===========================================");
        System.out.println("  |                                         |");
        System.out.println("  |        WELCOME TO DREAM WHEELS          |");
        System.out.println("  |       Find the car that fits you        |");
        System.out.println("  |                                         |");
        System.out.println("  ===========================================");
        System.out.println();
    }

   
}
class MainMenu{
     public static void showMenu() {
        System.out.println("  ------------- MAIN MENU -------------");
        System.out.println("   1. Car List");
        System.out.println("   2. View a car details");
        System.out.println("   3. Buy a car");
        System.out.println("   0. Exit");
        System.out.println("  -------------------------------------");
    }
}
