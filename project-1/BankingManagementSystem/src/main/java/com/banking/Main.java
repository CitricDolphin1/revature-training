package com.banking;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;
import com.banking.database.*;

import com.banking.utility.*;
import com.banking.model.*;

public class Main {
    public static void main(String[] args) throws IOException, SQLException {
    	
    	BankOperations bo = new BankOperations();
    	bo.init();

        while (true) {
            System.out.println();
            bo.showMenu();
            int selection = InputUtility.getMenuOption(9);

            switch (selection) {
                case 1: {
                    bo.createCustomer();
                    break;
                }
                case 2: {
                    bo.createAccount();
                    break;
                }
                case 3: {
                	bo.viewCustomer();
                	break;
                }
                case 4: {
                	bo.deposit();
                	break;
                }
                case 5: {
                	bo.withdraw();
                	break;
                }
                case 6: {
                	bo.viewBalance();
                	break;
                }
                case 7: {
                	bo.transfer();
                	break;
                }
                case 8: {
                	bo.viewHistory();
                	break;
                }
                case 9: {
                	System.exit(0);
                }
            }
        }
    }
}
