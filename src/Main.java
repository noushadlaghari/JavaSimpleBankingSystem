import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Bank bank = new Bank();
        Scanner input = new Scanner(System.in);
        int guestOption;

        do {

            displayGuestMenu();
            System.out.print("👉 Enter option: ");
            guestOption = input.nextInt();
            input.nextLine();

            if (guestOption == 1) {
                System.out.println("\n✨--------------------------------------------✨");
                System.out.println("        🏦 Create New Bank Account");
                System.out.println("✨--------------------------------------------✨");
                System.out.print("👤 Full Name: ");
                String fullName = input.nextLine();
                System.out.print("🔑 Password: ");
                String password = input.nextLine();
                System.out.print("🏷️  Account Number: ");
                String accountNumber = input.nextLine();

               bank.createAccount(fullName, password, accountNumber);


            } else if (guestOption == 2) {

                System.out.println("\n✨--------------------------------------------✨");
                System.out.println("              🔐 Login to Your Account");
                System.out.println("✨--------------------------------------------✨");
                System.out.print("👤 Username: ");
                String username = input.nextLine();
                System.out.print("🔑 Password: ");
                String password = input.nextLine();

                Account currentUser = bank.login(username, password);

                if (currentUser!=null) {
                    System.out.println("\n✅ Logged In Successfully!");

                    int userOption;
                    do {

                        displayMenu();
                        System.out.print("👉 Enter option: ");
                        userOption = input.nextInt();
                        input.nextLine();

                        if (userOption == 1) {
                            displayAccountDetails(currentUser);
                        }

                        else if (userOption == 2) {
                            System.out.print("\n💵 Enter Amount to Deposit: ");
                            double depositAmount = input.nextDouble();
                            input.nextLine();
                            boolean deposit =  currentUser.deposit(depositAmount);
                            if(deposit) {
                            System.out.println("✅ Deposit Successful!");
                            System.out.println("💰 Current Balance: " + currentUser.getBalance());
                            }else{
                                System.out.println("Error During Deposit!");
                            }
                        }

                        else if (userOption == 3) {
                            System.out.print("\n💸 Enter Amount to Withdraw: ");
                            double withdrawAmount = input.nextDouble();
                            input.nextLine();
                            boolean withdraw = currentUser.withdraw(withdrawAmount);
                            if (withdraw) {
                            System.out.println("✅ Withdrawal Successful!");
                            System.out.println("💰 Current Balance: " + currentUser.getBalance());
                            }else{
                                System.out.println("Error During Withdrawal!");
                            }
                        }

                        else if (userOption == 4) {

                            System.out.print("\n👤 Enter Receiver Username: ");
                            String recieverUsername = input.nextLine();
                            System.out.print("💰 Enter Amount to Transfer: ");
                            double transferAmount = input.nextDouble();
                            input.nextLine();

                            bank.transfer(currentUser.getUsername(), recieverUsername, transferAmount);


                        }

                        else if (userOption == 5) {
                            System.out.println("\n📜 --------- Mini Statement ---------");
                            if (currentUser.statement.isEmpty()) {
                                System.out.println("No transactions found.");
                            } else {
                                for (int i = currentUser.statement.size() - 1; i >= 0; i--) {
                                    System.out.println("• " + currentUser.statement.get(i));
                                }
                            }
                            System.out.println("--------------------------------------------");
                        }else if(userOption==6) {
                            System.out.println("--------------------------------------------");
                            bank.getAllAccounts();
                            System.out.println("--------------------------------------------");

                        }

                        else if (userOption == 0) {
                           currentUser = null;
                            System.out.println("\n🚪 Logged out successfully.");
                        }

                        else {
                            System.out.println("❌ Invalid Option! Please try again.");
                        }

                    } while (userOption != 0);

                } else {
                    System.out.println("\n❌ Invalid Username or Password. Please try again.");
                }

            }else if(guestOption==3){

                    System.out.println("--------------------------------------------");
                    bank.getAllAccounts();
                    System.out.println("--------------------------------------------");

            } else{
                System.out.println("⚠️  Invalid Option! Please enter 0, 1, 2 or 3.");
            }

        } while (guestOption != 0);

        System.out.println("\n🙏 Thank you for using the Banking System!");
        System.out.println("Have a great day! 🌟");
        input.close();
    }

    public static void displayMenu() {
        System.out.println("\n============================================");
        System.out.println("            🏦 BANKING SYSTEM MENU");
        System.out.println("============================================");
        System.out.println("1️⃣  Check Account Details");
        System.out.println("2️⃣  Deposit");
        System.out.println("3️⃣  Withdraw");
        System.out.println("4️⃣  Transfer");
        System.out.println("5️⃣  View Mini Statement");
        System.out.println("6️⃣  View All Accounts");
        System.out.println("0️⃣  Logout");
        System.out.println("============================================");
    }

    public static void displayGuestMenu() {
        System.out.println("\n============================================");
        System.out.println("             💰 WELCOME TO BANK 💰");
        System.out.println("============================================");
        System.out.println("1️⃣  Create Account");
        System.out.println("2️⃣  Login Account");
        System.out.println("3️⃣  View All Accounts");
        System.out.println("0️⃣  Exit");
        System.out.println("============================================");
    }

    public static void displayAccountDetails(Account user) {
        System.out.println("\n--------------------------------------------");
        System.out.println("💳 ACCOUNT DETAILS");
        System.out.println("--------------------------------------------");
        System.out.println("👤 Name       : " + user.getUsername());
        System.out.println("🏷️  Account No : " + user.getAccountNumber());
        System.out.println("💰 Balance    : " + user.getBalance());
        System.out.println("--------------------------------------------");
    }


}
