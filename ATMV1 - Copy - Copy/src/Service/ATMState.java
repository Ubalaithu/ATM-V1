package Service;

/* ENCAPSULATION (OOP): Static field is private - can only be accessed through public methods
   External code cannot directly modify paperCount, must use refillPaper() */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): This class only manages ATM physical state (paper) */
public class ATMState {
    private static double cashAmount = 1000.0;
    private static int paperCount = 2;
    private static int inkLevel = 10; // percentage
    private static int failedAttempts = 0; // simple global tracker
    private static String hardwareVersion = "1.0";
    private static String firmwareVersion = "1.0.0";

    public static double getCashAmount() {
        return cashAmount;
    }

    public static void refillCash(double amount) {
        if (amount >= 0) cashAmount = amount;
    }

    public static boolean hasPaper() {
        return paperCount > 0;
    }

    public static int decrementPaper() {
        if (paperCount > 0) paperCount--;
        return paperCount;
    }

    public static void refillPaper(int count) {
        if (count > 0) paperCount = count;
    }

    public static int getPaperCount() {
        return paperCount;
    }

    public static int getInkLevel() {
        return inkLevel;
    }

    public static void refillInk(int percent) {
        if (percent >= 0) {
            inkLevel = Math.min(100, percent);
        }
    }

    public static int getFailedAttempts() {
        return failedAttempts;
    }

    public static void resetUserAttempts() {
        failedAttempts = 0;
    }

    public static String getHardwareVersion() {
        return hardwareVersion;
    }

    public static String getFirmwareVersion() {
        return firmwareVersion;
    }

    public static void upgradeHardware(String newVersion) {
        if (newVersion != null && !newVersion.trim().isEmpty()) {
            hardwareVersion = newVersion.trim();
        }
    }

    public static void upgradeFirmware(String newVersion) {
        if (newVersion != null && !newVersion.trim().isEmpty()) {
            firmwareVersion = newVersion.trim();
        }
    }
}
