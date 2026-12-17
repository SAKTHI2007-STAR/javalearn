public class SmartLocker {
    static class Permissions {
        static final int ENTER = 1;
        static final int LOCK = 2;
        static final int GUEST = 4;
        static final int FREEZE = 8;

        static int grant(int current, int flag) {
            return current | flag;
        }

        static int revoke(int current, int flag) {
            return current & ~flag;
        }

        static boolean has(int current, int flag) {
            return (current & flag) != 0;
        }

        static int toggle(int current, int flag) {
            return current ^ flag;
        }

        static String describe(int current) {
            StringBuilder result = new StringBuilder();

            if (has(current, ENTER)) result.append("ENTER|");
            if (has(current, LOCK)) result.append("LOCK|");
            if (has(current, GUEST)) result.append("GUEST|");
            if (has(current, FREEZE)) result.append("FREEZE|");

            if (result.length() == 0) return "NONE";

            return result.substring(0, result.length() - 1);
        }
    }

    public static void main(String[] args) {
        int permissions = 0;

        permissions = Permissions.grant(permissions, Permissions.ENTER);
        permissions = Permissions.grant(permissions, Permissions.GUEST);
        System.out.println(Permissions.describe(permissions));

        permissions = Permissions.toggle(permissions, Permissions.LOCK);
        System.out.println(Permissions.describe(permissions));

        permissions = Permissions.revoke(permissions, Permissions.ENTER);
        System.out.println(Permissions.describe(permissions));
    }
}