// ============================================================
//  Exception.java — Java Exception Handling (Beginner to Advanced)
// ============================================================

// ── 1. Custom Checked Exception ──────────────────────────────
class InsufficientBalanceException extends Exception {
    private double amount;

    public InsufficientBalanceException(double amount) {
        super("Insufficient balance! Tried to withdraw: ₹" + amount);
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}

// ── 2. Custom Unchecked Exception ────────────────────────────
class InvalidAgeException extends RuntimeException {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// ── 3. BankAccount to demo checked exception ─────────────────
class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    // throws checked exception — caller MUST handle it
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException(amount);
        }
        balance -= amount;
        System.out.println("  Withdrew ₹" + amount + " | Remaining: ₹" + balance);
    }

    public double getBalance() {
        return balance;
    }
}

// ── 4. Registration to demo unchecked exception ──────────────
class Registration {
    public static void register(String name, int age) {
        if (age < 18) {
            // unchecked — no need to declare in method signature
            throw new InvalidAgeException("Age must be 18+. Provided age: " + age);
        }
        System.out.println("  Registered: " + name + " (Age: " + age + ")");
    }
}

// ── 5. Resource that needs closing (AutoCloseable) ───────────
class DatabaseConnection implements AutoCloseable {
    public DatabaseConnection() {
        System.out.println("  [DB] Connection opened.");
    }

    public void query(String sql) {
        System.out.println("  [DB] Running query: " + sql);
        if (sql == null || sql.isEmpty()) {
            throw new IllegalArgumentException("SQL query cannot be empty!");
        }
    }

    @Override
    public void close() {
        System.out.println("  [DB] Connection closed automatically.");
    }
}

// ── Main Class ───────────────────────────────────────────────
public class Exception {

    public static void main(String[] args) {

        // ─────────────────────────────────────────────────────
        // DEMO 1: try-catch-finally (basic)
        // ─────────────────────────────────────────────────────
        System.out.println("=== DEMO 1: try-catch-finally ===");
        try {
            int result = 10 / 0; // ArithmeticException
            System.out.println("Result: " + result); // never reached
        } catch (ArithmeticException e) {
            System.out.println("  Caught: " + e.getMessage());
        } finally {
            System.out.println("  finally block ALWAYS runs.\n");
        }

        // ─────────────────────────────────────────────────────
        // DEMO 2: Multiple catch blocks
        // ─────────────────────────────────────────────────────
        System.out.println("=== DEMO 2: Multiple catch blocks ===");
        String[] names = { "Alice", null, "Bob" };

        for (int i = 0; i <= 4; i++) {
            try {
                System.out.println("  Name length: " + names[i].length());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("  Index " + i + " is out of bounds!");
            } catch (NullPointerException e) {
                System.out.println("  Index " + i + " has null value!");
            }
        }
        System.out.println();

        // ─────────────────────────────────────────────────────
        // DEMO 3: Multi-catch (Java 7+)
        // ─────────────────────────────────────────────────────
        System.out.println("=== DEMO 3: Multi-catch ===");
        try {
            String text = null;
            System.out.println(text.toUpperCase()); // NullPointerException
        } catch (NullPointerException | IllegalArgumentException e) {
            System.out.println("  Caught (multi): " + e.getClass().getSimpleName());
        }
        System.out.println();

        // ─────────────────────────────────────────────────────
        // DEMO 4: Custom Checked Exception
        // ─────────────────────────────────────────────────────
        System.out.println("=== DEMO 4: Custom Checked Exception ===");
        BankAccount account = new BankAccount("Ravi", 1000.0);
        try {
            account.withdraw(500); // OK
            account.withdraw(800); // InsufficientBalanceException!
        } catch (InsufficientBalanceException e) {
            System.out.println("  Error: " + e.getMessage());
            System.out.println("  Failed amount: ₹" + e.getAmount());
        }
        System.out.println();

        // ─────────────────────────────────────────────────────
        // DEMO 5: Custom Unchecked Exception
        // ─────────────────────────────────────────────────────
        System.out.println("=== DEMO 5: Custom Unchecked Exception ===");
        try {
            Registration.register("Priya", 25); // OK
            Registration.register("Raj", 15); // InvalidAgeException!
        } catch (InvalidAgeException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        System.out.println();

        // ─────────────────────────────────────────────────────
        // DEMO 6: try-with-resources (AutoCloseable)
        // ─────────────────────────────────────────────────────
        System.out.println("=== DEMO 6: try-with-resources ===");
        try (DatabaseConnection db = new DatabaseConnection()) {
            db.query("SELECT * FROM users");
            db.query(""); // throws IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        // db.close() is called AUTOMATICALLY — no need for finally!
        System.out.println();

        // ─────────────────────────────────────────────────────
        // DEMO 7: Exception chaining (cause)
        // ─────────────────────────────────────────────────────
        System.out.println("=== DEMO 7: Exception Chaining ===");
        try {
            loadConfig();
        } catch (Exception e) {
            System.out.println("  Top-level error : " + e.getMessage());
            System.out.println("  Root cause      : " + e.getCause().getMessage());
        }
        System.out.println();

        // ─────────────────────────────────────────────────────
        // DEMO 8: Stack Trace info
        // ─────────────────────────────────────────────────────
        System.out.println("=== DEMO 8: Stack Trace ===");
        try {
            int[] arr = new int[3];
            arr[10] = 99; // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  Exception type   : " + e.getClass().getName());
            System.out.println("  Message          : " + e.getMessage());
            System.out.println("  (full stack trace below)");
            e.printStackTrace();
        }
    }

    // ─────────────────────────────────────────────────────────
    // Helper for Demo 7: wraps low-level exception
    // ─────────────────────────────────────────────────────────
    static void loadConfig() throws Exception {
        try {
            // simulating a low-level IO problem
            throw new java.io.IOException("config.properties not found");
        } catch (java.io.IOException e) {
            // wrap and rethrow with context
            throw new Exception("Failed to load application config", e);
        }
    }
}
