public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Error: enter a name");
        }
        this.name = name;
        setBagSize(bagSize);
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public void setBagSize(int bagSize) {
        if (bagSize < 1 || bagSize > 100) {
            throw new IllegalArgumentException("Error: bag size must be 1 to 100");
        }
        this.bagSize = bagSize;
    }
}
