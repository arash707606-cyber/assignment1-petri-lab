public class PetriDish {

    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        if (capacity >= 1 && capacity <= 100) {
            slots = new Microbe[capacity];
        } else {
            slots = new Microbe[10];
        }

        count = 0;
        tickNumber = 0;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }
    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {
            return false;
        }

        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }

        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int countAlive() {
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }

        return aliveCount;
    }
    public int tick() {
        tickNumber++;
        int before = count;
        int daughters = 0;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();

            if (daughter != null) {
                if (add(daughter)) {
                    daughters++;
                }
            }
        }

        return daughters;
    }

    public Microbe strongest() {
        Microbe strongest = null;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (strongest == null || slots[i].getEnergy() > strongest.getEnergy()) {
                    strongest = slots[i];
                }
            }
        }

        return strongest;
    }

    public double averageEnergy() {
        int sum = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum = sum + slots[i].getEnergy();
                aliveCount++;
            }
        }

        if (aliveCount == 0) {
            return 0.0;
        }

        return (double) sum / aliveCount;
    }
    public int removeDead() {
        int newCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[newCount] = slots[i];
                newCount++;
            }
        }

        int removed = count - newCount;

        for (int i = newCount; i < count; i++) {
            slots[i] = null;
        }

        count = newCount;

        return removed;
    }

    public void printReport() {
        System.out.println("Dish: " + label
                + " | Tick: " + tickNumber
                + " | Alive: " + countAlive()
                + " | Count: " + count
                + " | Capacity: " + slots.length);

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i].toString());
        }
    }

    public String toString() {
        return label + ": " + count + "/" + slots.length
                + " microbes, " + countAlive() + " alive"
                + ", average energy: "
                + String.format("%.1f", averageEnergy());
    }
}