import java.util.Scanner;

abstract class Beverage {
    protected Scanner scanner;

    public Beverage() {
        this.scanner = null;
    }

    public Beverage(Scanner scanner) {
        this.scanner = scanner;
    }

    public void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    protected void boilWater() {
        System.out.println("Кипячу воду...");
    }

    protected abstract void brew();

    protected void pourInCup() {
        System.out.println("Наливаю напиток в чашку.");
    }

    protected boolean customerWantsCondiments() {
        if (scanner == null) {
            return true;
        }

        String input;
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Добавить добавки? (y/n): ");
            input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            System.out.println("Неправильный ввод. Введите 'y' или 'n'.");
            attempts++;
        }
        System.out.println("Превышено число попыток — добавки не будут добавлены.");
        return false;
    }

    protected void addCondiments() {
        System.out.println("Добавляю стандартные добавки.");
    }
}

class Tea extends Beverage {
    public Tea() { super(); }
    public Tea(Scanner scanner) { super(scanner); }

    protected void brew() {
        System.out.println("Завариваю чай (насыпаю чайные листья).");
    }

    protected void addCondiments() {
        System.out.println("Добавляю лимон и/или сахар по вкусу.");
    }
}

class Coffee extends Beverage {
    private Boolean forceAddCondiments = null;

    public Coffee() { super(); }
    public Coffee(Scanner scanner) { super(scanner); }
    public Coffee(Boolean forceAddCondiments) {
        super(null);
        this.forceAddCondiments = forceAddCondiments;
    }

    protected void brew() {
        System.out.println("Сварил крепкий кофе (эспрессо/френч-пресс).");
    }

    protected boolean customerWantsCondiments() {
        if (forceAddCondiments != null) return forceAddCondiments;
        return super.customerWantsCondiments();
    }

    protected void addCondiments() {
        System.out.println("Добавляю молоко и сахар.");
    }
}

class HotChocolate extends Beverage {
    public HotChocolate() { super(); }
    public HotChocolate(Scanner scanner) { super(scanner); }

    protected void brew() {
        System.out.println("Растворяю горячий шоколадный порошок в воде/молоке.");
    }

    protected void addCondiments() {
        System.out.println("Добавляю маршмеллоу или сливки.");
    }
}

class SpecialCoffee extends Coffee {
    public SpecialCoffee() { super(); }
    public SpecialCoffee(Scanner scanner) { super(scanner); }

    public final void prepareRecipe() {

        boilWater();
        if (customerWantsCondiments()) {
            addCondiments();
        }
        brew();
        pourInCup();
    }

    protected void addCondiments() {
        System.out.println("Добавляю специальный сироп и пряности.");
    }

    protected void brew() {
        System.out.println("Завариваю Special Coffee с особым способом.");
    }
}

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nГотовим чай:");
        Beverage tea = new Tea(scanner);
        tea.prepareRecipe();

        System.out.println("\nГотовим кофе:");
        Beverage coffee = new Coffee(scanner);
        coffee.prepareRecipe();

        System.out.println("\nГотовим горячий шоколад:");
        Beverage hotChoc = new HotChocolate(scanner);
        hotChoc.prepareRecipe();

        System.out.println("\nКофе — авто: добавить добавки (true):");
        Beverage testCoffeeYes = new Coffee(true);
        testCoffeeYes.prepareRecipe();

        System.out.println("\nКофе — авто: НЕ добавлять добавки (false):");
        Beverage testCoffeeNo = new Coffee(false);
        testCoffeeNo.prepareRecipe();

        System.out.println("\nSpecialCoffee (изменённая последовательность):");
        Beverage special = new SpecialCoffee();
        special.prepareRecipe();

        scanner.close();
    }
}
