import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        PickupService pickup = new PickupService();
        ScheduleManager schedule = new ScheduleManager();
        User currentUser = null;

        System.out.println("=== Waste2Worth ===");
        while (true) {
            System.out.println("\n1. Register\n2. Login\n3. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                // --- REGISTER ---
                System.out.print("Username: ");
                String u = sc.nextLine();

                // ✅ Check if username already exists
                if (auth.userExists(u)) {
                    System.out.println("❌ Username already exists! Please choose another.");
                    continue;
                }

                // ✅ Email input
                System.out.print("Email: ");
                String e = sc.nextLine();

                // ✅ Password validation
                String p;
                while (true) {
                    System.out.print("Password (min 6 chars, 1 number, 1 letter): ");
                    p = sc.nextLine();
                    if (isValidPassword(p)) break;
                    else System.out.println("⚠️ Weak password! Try again.");
                }

                // ✅ Role input as 1 or 2
                String r = "";
                while (true) {
                    System.out.println("Choose Role:\n1. Household\n2. Collector");
                    System.out.print("Enter choice: ");
                    int roleChoice = sc.nextInt();
                    sc.nextLine();
                    if (roleChoice == 1) {
                        r = "household";
                        break;
                    } else if (roleChoice == 2) {
                        r = "collector";
                        break;
                    } else {
                        System.out.println("⚠️ Invalid choice! Please enter 1 or 2.");
                    }
                }

                // ✅ Pass email to User constructor
                auth.register(new User(u, e, p, r));
            }

            else if (choice == 2) {
                // --- LOGIN ---
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();
                currentUser = auth.login(u, p);

                if (currentUser != null) {
                    while (true) {
                        System.out.println("\n--- MENU ---");
                        System.out.println("1. Push Request");
                        System.out.println("2. View Pull Requests");
                        System.out.println("3. Accept Request");
                        System.out.println("4. Add Collection Schedule");
                        System.out.println("5. View Schedule");
                        System.out.println("6. Logout");
                        System.out.print("Choose: ");
                        int ch = sc.nextInt();
                        sc.nextLine();

                        if (ch == 1) {
                            System.out.print("Category: ");
                            String c = sc.nextLine();
                            System.out.print("Location: ");
                            String l = sc.nextLine();
                            System.out.print("Weight (kg): ");
                            double w = sc.nextDouble();
                            System.out.print("Estimated Value: ");
                            double v = sc.nextDouble();
                            sc.nextLine();
                            pickup.add(new PickupRequest(currentUser.getUsername(), c, l, w, v));
                        }
                        else if (ch == 2) pickup.viewRequests();
                        else if (ch == 3) {
                            System.out.print("Enter request ID to accept: ");
                            int id = sc.nextInt();
                            pickup.acceptRequest(id);
                        }
                        else if (ch == 4) {
                            schedule.addSchedule(currentUser.getUsername());
                        }
                        else if (ch == 5) {
                            schedule.showSchedules(currentUser.getUsername());
                        }
                        else if (ch == 6) break;
                    }
                }
            }

            else if (choice == 3) {
                System.out.println("👋 Exiting...");
                break;
            }
        }
        sc.close();
    }

    // ✅ Simple password validation
    private static boolean isValidPassword(String password) {
        if (password.length() < 6) return false;
        boolean hasLetter = false, hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isLetter(c)) hasLetter = true;
            if (Character.isDigit(c)) hasDigit = true;
        }
        return hasLetter && hasDigit;
    }
}
