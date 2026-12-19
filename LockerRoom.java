public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Error: capacity cannot be negative");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public int getCount() {
        return count;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("Error: no more space for lockers");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker findStudent(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                if (lockers[i].getOwner().getName().equals(name)) {
                    return lockers[i];
                }
            }
        }
        return null;
    }

    public String put(Student student) {
        if (student == null) {
            return "Error: wrong student";
        }

        if (findStudent(student.getName()) != null) {
            return "Error: " + student.getName() + " already has a locker";
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null) {
                    best = current;
                } else if (current.getSize() < best.getSize()) {
                    best = current;
                } else if (current.getSize() == best.getSize() && current.getNumber() < best.getNumber()) {
                    best = current;
                }
            }
        }

        if (best == null) {
            return "Error: no free locker for " + student.getName();
        }

        best.put(student);
        return student.getName() + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = findStudent(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        locker.take();
        return name + " took the bag from locker " + locker.getNumber();
    }

    public String where(String name) {
        Locker locker = findStudent(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + locker.getNumber();
    }

    public String showAll() {
        String text = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                text = text + "\n";
            }
            text = text + lockers[i].getStatusText();
        }
        return text;
    }

    public String showReport() {
        String text = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (i > 0) {
                text = text + "\n";
            }
            text = text + current.getReportText();

            if (current.isFree()) {
                freeVolume = freeVolume + current.getSize();
            } else {
                occupied++;
                occupiedVolume = occupiedVolume + current.getSize();
                bagsVolume = bagsVolume + current.getOwner().getBagSize();
                emptyVolume = emptyVolume + current.getEmptySpace();
            }
        }

        text = text + "\nOccupied lockers: " + occupied + " of " + count;
        text = text + "\nFree volume: " + freeVolume + " l";
        text = text + "\nOccupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyVolume + " l)";
        return text;
    }
}
