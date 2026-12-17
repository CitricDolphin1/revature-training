package com.banking;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;

import org.slf4j.*;

import com.banking.utility.InputUtility;

public class Main {
    public static void main(String[] args) {

        Logger logger = LoggerFactory.getLogger("main");

        MenuOperations mo = MenuOperations.getInstance();
        mo.init();

        while (true) {
            System.out.println();
            mo.showMenu();
            System.out.println();
            int choice = InputUtility.getMenuOption(9);

            
            try {
                switch (choice) {
                    case 1: {
                        mo.createCustomer();
                        break;
                    }
                    case 2: {
                        mo.createAccount();
                        break;
                    }
                    case 3: {
                        mo.viewCustomer();
                        break;
                    }
                    case 4: {
                        mo.deposit();
                        break;
                    }
                    case 5: {
                        mo.withdraw();
                        break;
                    }
                    case 6: {
                        mo.viewBalance();
                        break;
                    }
                    case 7: {
                        mo.transfer();
                        break;
                    }
                    case 8: {
                        mo.viewTransactions();
                        break;
                    }
                    case 9: {
                        System.exit(0);
                    }
                }
            } catch (IOException e) {
                System.out.println("FAILED TO LOAD PASSWORD FILE! Aborting.");
                System.out.println("See log for more details.");
                logger.error(Arrays.toString(e.getStackTrace()));
                System.exit(1);
            } catch (SQLException e) {
                System.out.println("DATABASE ERROR! Aborting.");
                e.printStackTrace();
                System.out.println("See log for more details.");
                logger.error(Arrays.toString(e.getStackTrace()));
                System.exit(1);
            }

            System.out.println();
        }
    }
}
