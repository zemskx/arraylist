import java.util.ArrayList;

public class Main {
    public static void main(String [] args){

        ArrayList<String> name = new ArrayList<>();

        name.add("Artem");
        name.add("Oleg");
        name.add("Masha");

        for(String names : name){
            System.out.println(names);
        }
    }
}
