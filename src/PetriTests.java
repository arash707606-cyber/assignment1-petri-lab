public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        // Normal cases

        Microbe m1 = new Microbe("orka", "E.coli", 50, 1.0);

        m1.eat(20);
        check("Eating", m1.getEnergy() == 70);

        m1.live();
        check("Living", m1.getEnergy() == 67);

        Microbe m2 = new Microbe("Alish", "E.coli", 90, 1.0);
        Microbe daughter = m2.divide();

        check("Division", daughter != null && m2.getEnergy() == 45);
        check("Generation", daughter != null && daughter.getGeneration() == 2);

        // Boundary cases

        Microbe m3 = new Microbe("sus", "E.coli", 95, 0.5);
        m3.eat(20);

        check("Maximum energy", m3.getEnergy() == 100);

        Microbe m4 = new Microbe("kutosh", "Bacillus", 3, 1.0);
        m4.live();

        check("Death", !m4.isAlive() && m4.getEnergy() == 0);

        Microbe m5 = new Microbe("Test", "E.coli", 80, 1.0);

        check("Minimum division energy", m5.canDivide());

        // Invalid cases

        Microbe invalid = new Microbe("", "", 500, -3);

        check("Invalid name", invalid.getName().equals("microbe"));
        check("Invalid species", invalid.getSpecies().equals("unknown"));
        check("Invalid energy", invalid.getEnergy() == 50);
        check("Invalid size", invalid.getSize() == 1.0);

        check("Negative food", !invalid.eat(-10));

        // PetriDish tests

        PetriDish dish = new PetriDish("Test dish", 1);

        check("Add microbe", dish.add(m1));
        check("Full dish", !dish.add(m2));
        check("Invalid index", dish.get(-1) == null);

        PetriDish dish2 = new PetriDish("Test dish 2", 5);
        dish2.add(m4);
        dish2.add(m1);

        check("Remove dead", dish2.removeDead() == 1);
        check("Count after removing", dish2.getCount() == 1);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
