import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class App {

    public static List<Apple> filterApples(List<Apple> apples, Predicate<Apple> predicate){
        List<Apple> result = new ArrayList<>();

        for(Apple apple : apples){
            if(predicate.test(apple)){
                result.add(apple);
            }
        }

        return result;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("\nEsercizio di programmazione funzionale a tema fruttesco\n".toUpperCase());

        // Lista di mele
        System.out.println("Mele totali a disposizione".toUpperCase());
        List<Apple> apples = List.of(
            new Apple(Color.GREEN, 120),
            new Apple(Color.RED,120),
            new Apple(Color.RED, 99),
            new Apple(Color.RED, 60),
            new Apple(Color.GREEN, 89),
            new Apple(Color.GREEN, 100),
            new Apple(Color.RED, 97),
            new Apple(Color.GREEN, 134),
            new Apple(Color.RED, 156),
            new Apple(Color.GREEN, 119),
            new Apple(Color.YELLOW, 90)
        );

        Iterator<Apple> itApple = apples.iterator();
        while(itApple.hasNext()){
            Apple apple = itApple.next();
            System.out.println("Color: " + apple.getColor() + ", Weight: " + apple.getWeight());
        }

        // Liste di mele di diverso tipo 
        // VERDI
        System.out.println("\nElenco di mele verdi:".toUpperCase());
        List<Apple> greenApples = filterApples(apples, (Apple a) -> a.getColor().equals(Color.GREEN));
        for(Apple apple : greenApples){
            System.out.println(apple.getColor() + " " + apple.getWeight());
        }

        // ROSSE
        System.out.println("\nElenco di mele rosse:".toUpperCase());
        List<Apple> redApples = filterApples(apples, (Apple a) -> a.getColor().equals(Color.RED));
        for(Apple apple : redApples){
            System.out.println(apple.getColor() + " " + apple.getWeight());
        }

        // GIALLE
        System.out.println("\nElenco di mele gialle:".toUpperCase());
        List<Apple> yellowApples = filterApples(apples, (Apple a) -> a.getColor().equals(Color.YELLOW));
        for(Apple apple : yellowApples){
            System.out.println(apple.getColor() + " " + apple.getWeight());
        }

        // Pesanti
        System.out.println("\nElenco di mele grandi:".toUpperCase());
        List<Apple> bigApples = filterApples(apples, (Apple a) -> a.getWeight() >= 100);
        for(Apple apple : bigApples){
            System.out.println(apple.getColor() + " " + apple.getWeight());
        }

        System.out.println("\nElenco di mele piccole:".toUpperCase());
        List<Apple> smallApples = filterApples(apples, (Apple a) -> a.getWeight() < 100);
        for(Apple apple : smallApples){
            System.out.println(apple.getColor() + " " + apple.getWeight());
        }

        // VERDI E GRANDI 
        System.out.println("\nElenco di mele verdi e piccole:".toUpperCase());
        List<Apple> smallGreenApples = filterApples(apples, (Apple a) -> a.getWeight() < 100 && a.getColor().equals(Color.GREEN));
        for(Apple apple : smallGreenApples){
            System.out.println(apple.getColor() + " " + apple.getWeight());
        }
    }
}
