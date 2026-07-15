//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner scanner = new Scanner(System.in);

    int correctPin= 1234;
    int maxAttempts= 3;
    int attemptCount= 0;
    boolean loginSuccessful= false;

    while (attemptCount < maxAttempts && !loginSuccessful) {
        System.out.print("Enter your 4-digit PIN: ");
        int enteredPin = scanner.nextInt();

        if (enteredPin == correctPin) {
            loginSuccessful = true;
            System.out.println("Login successful!");
        } else {
            attemptCount++;
            int attemptsLeft = maxAttempts - attemptCount;

            if (attemptsLeft > 0) {
                System.out.println("Incorrect PIN. Attempts left: " + attemptsLeft);
            } else {
                System.out.println("Your account has been locked.");
            }
        }
    }
    if (loginSuccessful) {

        double accountBalance = 2500.75;
        int depositCount = 0;
        int withdrawCount = 0;
        int menuChoice;

        do {
            System.out.println("========= ATM =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Account Status");
            System.out.println("5. Exit");
            System.out.println("=======================");
            System.out.print("Choose an option: ");
            menuChoice = scanner.nextInt();

            switch (menuChoice) {
                case 1 -> System.out.println("Current Balance: " + accountBalance);

                case 2 -> {
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();

                    if (depositAmount > 0) {
                        accountBalance += depositAmount;
                        depositCount++;
                        System.out.println("Deposit successful.");
                        System.out.println("Updated Balance: " + accountBalance);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                }

                case 3 -> {
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();

                    if (withdrawAmount == 0) {
                        System.out.println("Transaction cancelled.");
                    } else if (withdrawAmount < 0) {
                        System.out.println("Invalid amount.");
                    } else if (withdrawAmount > accountBalance) {
                        System.out.println("Insufficient balance.");
                    } else {
                        accountBalance -= withdrawAmount;
                        withdrawCount++;
                        System.out.println("Withdrawal successful.");
                        System.out.println("Updated Balance: " + accountBalance);

                        if (accountBalance == 0) {
                            System.out.println("Warning: Your account is empty.");
                        }
                    }
                }

                case 4 -> {
                    if (accountBalance >= 5000) {
                        System.out.println("Account Status: VIP Customer");
                    } else if (accountBalance >= 1000) {
                        System.out.println("Account Status: Regular Customer");
                    } else {
                        System.out.println("Account Status: Low Balance");
                    }
                }

                case 5 -> {
                    System.out.println("Thank you for using our ATM.");
                    System.out.println("Total successful deposits: " + depositCount);
                    System.out.println("Total successful withdrawals: " + withdrawCount);
                }

                default -> System.out.println("Invalid option.");
            }

            System.out.println();

            if (menuChoice == 5) {
                break;
            }

        } while (true);
    }
}

