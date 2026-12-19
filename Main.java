import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            return;
        }

        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Error: enter a number");
            return;
        }

        if (n < 0) {
            System.out.println("Error: number must be 0 or more");
            return;
        }

        LockerRoom room = new LockerRoom(n);

        if (n > 0) {
            if (!scanner.hasNextLine()) {
                System.out.println("Error: enter locker sizes");
                return;
            }
            String[] sizes = scanner.nextLine().trim().split(" ");
            if (sizes.length != n) {
                System.out.println("Error: wrong number of sizes");
                return;
            }
            for (int i = 0; i < sizes.length; i++) {
                try {
                    int size = Integer.parseInt(sizes[i]);
                    room.addLocker(size);
                } catch (Exception e) {
                    System.out.println("Error: locker size must be 1 to 100");
                    return;
                }
            }
            System.out.println(room.showAll());
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equals("exit")) {
                break;
            }

            String[] words = line.split(" ");
            String command = words[0];

            if (command.equals("put")) {
                if (words.length != 3) {
                    System.out.println("Error: write put <name> <size>");
                    continue;
                }
                try {
                    int bagSize = Integer.parseInt(words[2]);
                    Student student = new Student(words[1], bagSize);
                    System.out.println(room.put(student));
                } catch (Exception e) {
                    System.out.println("Error: bag size must be 1 to 100");
                }
            } else if (command.equals("take")) {
                if (words.length != 2) {
                    System.out.println("Error: write take <name>");
                    continue;
                }
                System.out.println(room.take(words[1]));
            } else if (command.equals("where")) {
                if (words.length != 2) {
                    System.out.println("Error: write where <name>");
                    continue;
                }
                System.out.println(room.where(words[1]));
            } else if (command.equals("status")) {
                System.out.println(room.showAll());
            } else if (command.equals("report")) {
                System.out.println(room.showReport());
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }
}
