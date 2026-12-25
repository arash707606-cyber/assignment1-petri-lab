public class Main {
    public static void main(String[] args) {

        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe m1 = new Microbe("Arash", "E.coli", 95, 1.0);
        Microbe m2 = new Microbe("orka", "E.coli", 70, 1.5);
        Microbe m3 = new Microbe("alish", "Bacillus", 60, 2.0);
        Microbe m4 = new Microbe("sus", "E.coli", 50, 0.5);
        Microbe m5 = new Microbe("kutosh", "Bacillus", 20, 5.0);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input: " + invalid);

        dish.printReport();
        for (int i = 0; i < 8; i++) {
            if (i < 2) {
                dish.feedAll(10);
            }

            int daughters = dish.tick();

            System.out.println("\nNew microbes: " + daughters);

            dish.printReport();

            int removed = dish.removeDead();
            System.out.println("Removed dead microbes: " + removed);
        }
        microbe(energy=2&&size=1.0){
            
        }

        System.out.println("\nFinal results:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + dish.averageEnergy());
        System.out.println()
    }
}
