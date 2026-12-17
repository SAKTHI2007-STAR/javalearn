public class LoginSecurity {

    static class User {
        static final int MAX_ATTEMPTS = 3;

        static {
            System.out.println("Security Policy Loaded");
            System.out.println("Maximum Login Attempts: " + MAX_ATTEMPTS);
            System.out.println();
        }

        String username;
        String password;
        int attempts;
        boolean locked;

        User(String username, String password) {
            this.username = username;
            this.password = password;
            this.attempts = 0;
            this.locked = false;
        }

        void login(String enteredPassword) {

            if (!isEligible(this)) {
                System.out.println(username + " account is locked");
                return;
            }

            if (password.equals(enteredPassword)) {
                System.out.println(username + " login successful");
                attempts = 0;
            } else {
                attempts++;

                System.out.println(username + " incorrect password");
                System.out.println("Attempts: " + attempts);

                if (attempts >= MAX_ATTEMPTS) {
                    locked = true;
                    System.out.println(username + " account locked");
                }
            }

            System.out.println();
        }

        static boolean isEligible(User user) {
            return !user.locked && user.attempts < MAX_ATTEMPTS;
        }
    }

    public static void main(String[] args) {

        User u1 = new User("Arun", "1234");
        User u2 = new User("Bala", "5678");
        User u3 = new User("Charan", "9999");

        u1.login("1234");

        u2.login("1111");
        u2.login("2222");
        u2.login("3333");

        u3.login("9999");
        u3.login("wrong");

        System.out.println("Arun eligible: " + User.isEligible(u1));
        System.out.println("Bala eligible: " + User.isEligible(u2));
        System.out.println("Charan eligible: " + User.isEligible(u3));
    }
}