import java.util.List;

public class Menu {

    public static void Startup() {
        Interface.Clear();
        Interface.printTable(List.of("JAVA ARENA"), 1, true, true);
        System.out.println();
        System.out.println(Interface.Center("Welcome to Java Arena !"));
        System.out.println(
            Interface.Center("The best Arena Game in the world!!!")
        );
    }
}
