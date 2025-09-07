import java.util.Scanner;

class Main{

    static String savedUserName = "admin";
    static String savedPassword = "123";

    static String [][] supplier = new String[1][2];
    static String [][] category = new String[1][2];
    static String [][] supplierItem = new String[1][6];

    public static void IncreaseSizeSupplier(){

        String [][] supplierTemp = new String[supplier.length+1][supplier[0].length];

        for(int i = 0; i<supplier.length; i++){
            for(int j = 0; j<supplier[i].length; j++){
                supplierTemp[i][j] = supplier[i][j];
            }
        }

        supplier = supplierTemp;
    }

    public static void IncreaseSizeCategory(){

        String [][] categoryTemp = new String[category.length+1][category[0].length];

        for(int i = 0; i<category.length; i++){
            for(int j = 0; j<category[i].length; j++){
                categoryTemp[i][j] = category[i][j];
            }
        }

        category = categoryTemp;
    }

    public static void IncreaseSizeSupplierItem(){

        String [][] supplierItemTemp = new String[supplierItem.length+1][supplierItem[0].length];

        for(int i = 0; i<supplierItem.length; i++){
            for(int j = 0; j<supplierItem[i].length; j++){
                supplierItemTemp[i][j] = supplierItem[i][j];
            }
        }

        supplierItem = supplierItemTemp;
    }

    public static void ExitTheSystem(){
        clear();
        System.exit(0);
    }

    public static void LogOut(){
        clear();
        login();
    }

    public static void StockManage(){

        Scanner input = new Scanner(System.in);

        clear();
        System.out.println("+-----------------------------------------------+");
        System.out.println("|\t\tStock Management\t\t|");
        System.out.println("+-----------------------------------------------+");

        System.out.println("");
        System.out.print("[1] Manage Item Categories");
        System.out.print("\t");
        System.out.println("[2] Add Item");
        System.out.print("[3] Get Items Supplier Wise");
        System.out.print("\t");
        System.out.println("[4] View Items");
        System.out.print("[5] Rank Items For Unit Price");
        System.out.print("\t");
        System.out.println("[6] Home Page");
        System.out.println("");

        System.out.print("Enter an Option to Continue : ");
        int option = input.nextInt();

        switch (option) {
            case 1:
                ManageItemCategories();
                break;
            
            case 2:
                AddItem();
                break;
            
            case 3:
                GetItemsSupplierWise();
                break;
        
            case 4:
                ViewItems();
                break;
             
            case 5:
                RankItemsForUnitPrice();
                break;
            
            case 6:
                clear();
                homePage();
                break;
            default:
                break;
        }
    }

    public static void AddItem(){
        
        clear();
        Scanner input = new Scanner(System.in);

        System.out.println("+---------------------------------------+");
        System.out.println("|\t\tAdd Item\t\t|");
        System.out.println("+---------------------------------------+");

        boolean categoryrEmpty = true;
        boolean supplierEmpty = true;

        for(int i = 0; i<category.length; i++){
            if(category[i][0] != null){
                categoryrEmpty = false;
                break;
            }
        }

        if(categoryrEmpty){
            System.out.println("Opps. It's seem like you don't have any item categories in the System");
            System.out.print("Do you want to add a new item Category (Y/N) ");
            String option = input.nextLine();
                if(option.equals("Y")){
                    AddNewItemCategory();
                } else {
                   StockManage();
                }                        
        }

        for(int i = 0; i<supplier.length; i++){
                if(supplier[i][0] != null){
                    supplierEmpty = false;
                    break;
        }
        
        if(supplierEmpty){
            System.out.println("Opps. It's seem like you don't have any suppliers in the System");
            System.out.print("Do you want to add a new supplier (Y/N) ");
            String option = input.nextLine();
                if(option.equals("Y")){
                   addSupplier();
                } else {
                   StockManage();
                }
            }
        }

        System.out.println("");
        System.out.print("Item Code : ");
        String code = input.nextLine();

        System.out.println("");
        System.out.println("Suppliers List");
        System.out.println("+--------------------------------------------+");
        System.out.println("| #  | SUPPLIER ID     | SUPPLIER NAME       |");
        System.out.println("+--------------------------------------------+");

        for (int i = 0; i < supplier.length; i++) {
            if (supplier[i][0] != null) {
            System.out.printf("| %-2d | %-15s | %-20s |\n", i + 1, supplier[i][0], supplier[i][1]);
            }
        }

        System.out.println("+--------------------------------------------+");

        System.out.print("Enter the Supplier ID : ");
        String supId = input.nextLine();    

        System.out.println("");
        System.out.println("Item Categories");
        System.out.println("+--------------------------------------------+");
        System.out.println("| #  | CATEGORY ID     | CATEGORY NAME       |");
        System.out.println("+--------------------------------------------+");

        for (int i = 0; i < category.length; i++) {
            if (category[i][0] != null) {
            System.out.printf("| %-2d | %-15s | %-20s |\n", i + 1, category[i][0], category[i][1]);
            }
        }

        System.out.println("+--------------------------------------------+");

        System.out.print("Enter the Category Name : ");
        String catName = input.nextLine();

        System.out.print("Description : ");
        String description = input.nextLine();

        System.out.print("Unit Price : ");
        String price = input.nextLine();

        System.out.print("QTY On Hand : ");
        String qty = input.nextLine();

        boolean found = false;

        for(int i = 0; i<supplierItem.length; i++){
            if(supplierItem[i][0] != null && supplierItem[i][0].equals(code)){
                found = true;
                break;
            }
            
        }

        if (found) {
            System.out.println("");
            System.out.println("Item Code Already Exists. try again");
            System.out.println("");
            pause();
            AddItem();
        } else {
            for(int i = 0; i<supplierItem.length; i++){
                if(supplierItem[i][0] == null){
                   supplierItem[i][0] = code;
                   supplierItem[i][1] = supId;
                   supplierItem[i][2] = catName;
                   supplierItem[i][3] = description;
                   supplierItem[i][4] = price;
                   supplierItem[i][5] = qty;
                   break;
                }
                
            }
                
        }

        System.out.println("");
        System.out.println("Added Successfully !");
        System.out.println("");
        IncreaseSizeSupplierItem();

        System.out.print("Do you Want to Add Another Item ? (Y/N) ");
        String option = input.nextLine();

        if(option.equals("Y")){
            clear();
            AddItem();
        } else if (option.equals("N")){
            clear();
            StockManage();
        } else {
            System.out.println("Invalid Input");
            pause();
            AddItem();
        }

        }

    public static void GetItemsSupplierWise() {

    Scanner input = new Scanner(System.in);

    clear();
    System.out.println("+--------------------------------------------------+");
    System.out.println("|            VIEW ITEMS SUPPLIER WISE              |");
    System.out.println("+--------------------------------------------------+");

    System.out.println();
    System.out.print("Enter Supplier ID: ");
    String supId = input.nextLine();

    boolean supplierExists = false;
    for (int i = 0; i < supplier.length; i++) {
        if (supplier[i][0] != null && supplier[i][0].equals(supId)) {
            supplierExists = true;
            break;
        }
    }

    if (!supplierExists) {
        System.out.println("Invalid Supplier ID!");
        pause();
        GetItemsSupplierWise();
        return;
    }

    System.out.println();
    System.out.println("+----------+-------------+-------------+--------------+----------+");
    System.out.println("| ITEM CODE| DESCRIPTION | UNIT PRICE  | QTY ON HAND  | CATEGORY |");
    System.out.println("+----------+-------------+-------------+--------------+----------+");

    boolean found = false;
    for (int i = 0; i < supplierItem.length; i++) {
        if (supplierItem[i][1] != null && supplierItem[i][1].equals(supId)) {
            found = true;
            System.out.printf("| %-8s | %-11s | %-11s | %-12s | %-8s |\n",
                    supplierItem[i][0],
                    supplierItem[i][3],
                    supplierItem[i][4],
                    supplierItem[i][5],
                    supplierItem[i][2]);
        }
    }

    if (!found) {
        System.out.println("|                No items found for this supplier.              |");
    }

    System.out.println("+----------+-------------+-------------+--------------+----------+");
    System.out.println();
    System.out.print("Do you want to go to the Stock Manage Page? (Y/N): ");
    String option = input.nextLine();

    if (option.equalsIgnoreCase("Y")) {
        StockManage();
    } else {
        pause();
        GetItemsSupplierWise();
    }
}
    
        public static void ViewItems() {

        Scanner input = new Scanner(System.in);

        clear();
        System.out.println("+--------------------------------------------------+");
        System.out.println("|                    VIEW ITEMS                    |");
        System.out.println("+--------------------------------------------------+");
        System.out.println();

        for (int s = 0; s < supplier.length; s++) {
            if (supplier[s][0] != null) {
                String sid = supplier[s][0];
                String sname = supplier[s][1];

                System.out.println("Supplier: " + sid + " - " + sname);
                System.out.println("+------+--------+-------------+----------+------+----------+");
                System.out.println("| SID  | CODE   | DESCRIPTION | PRICE    | QTY  | CATEGORY |");
                System.out.println("+------+--------+-------------+----------+------+----------+");

                boolean hasItems = false;

                for (int i = 0; i < supplierItem.length; i++) {
                    if (supplierItem[i][0] != null && supplierItem[i][1].equals(sid)) {
                        hasItems = true;
                        System.out.printf("| %-4s | %-6s | %-11s | %-8s | %-4s | %-8s |\n",
                                supplierItem[i][1],  
                                supplierItem[i][0],  
                                supplierItem[i][3],  
                                supplierItem[i][4],  
                                supplierItem[i][5],  
                                supplierItem[i][2]);
                    }
                }

                if (!hasItems) {
                    System.out.println("| No items found for this supplier.                |");
                }

                System.out.println("+------+--------+-------------+----------+------+----------+");
                System.out.println();
            }
        }

        System.out.print("Do you want to go to the Stock Manage Page ? (Y/N) ");
        String option = input.nextLine();

        if (option.equalsIgnoreCase("Y")) {
            StockManage();
        } else {
            pause();
            ViewItems();
        }
    }

    public static void RankItemsForUnitPrice() {

    Scanner input = new Scanner(System.in);

    clear();
    System.out.println("+--------------------------------------------------+");
    System.out.println("|               RANKED UNIT PRICE                  |");
    System.out.println("+--------------------------------------------------+");
    System.out.println();

    for (int i = 0; i < supplierItem.length - 1; i++) {
        for (int j = i + 1; j < supplierItem.length; j++) {
            if (supplierItem[i][4] != null && supplierItem[j][4] != null) {
                double price1 = Double.parseDouble(supplierItem[i][4]);
                double price2 = Double.parseDouble(supplierItem[j][4]);
                if (price1 > price2) { 
                    String[] temp = supplierItem[i];
                    supplierItem[i] = supplierItem[j];
                    supplierItem[j] = temp;
                }
            }
        }
    }

    System.out.println("+------+--------+----------+--------+------+----------+");
    System.out.println("| SID  | CODE   | DESC     | PRICE  | QTY  | CAT      |");
    System.out.println("+------+--------+----------+--------+------+----------+");

    for (int i = 0; i < supplierItem.length; i++) {
        if (supplierItem[i][0] != null) {
            System.out.printf("| %-4s | %-6s | %-8s | %-6s | %-4s | %-8s |\n",
                    supplierItem[i][1],
                    supplierItem[i][0],
                    supplierItem[i][3],
                    supplierItem[i][4],
                    supplierItem[i][5],
                    supplierItem[i][2]);
        }
    }

    System.out.println("+------+--------+----------+--------+------+----------+");
    System.out.println();
    System.out.print("Do you want to go to the Stock Manage Page ? (Y/N) ");
    String option = input.nextLine();

    if (option.equalsIgnoreCase("Y")) {
        StockManage();
    } else {
        pause();
        RankItemsForUnitPrice();
    }
}
       
    public static void ManageItemCategories(){

        clear();
        Scanner input = new Scanner(System.in);

        System.out.println("+-----------------------------------------------+");
        System.out.println("|\t\tManage Item Category\t\t|");
        System.out.println("+-----------------------------------------------+");

        System.out.println("");
        System.out.print("[1] Add New Item Category");
        System.out.print("\t");
        System.out.println("[2] Delete Item Category");
        System.out.print("[3] Update Item Category");
        System.out.print("\t");
        System.out.println("[4] Stock Management");
        System.out.println("");

        System.out.print("Enter an Option to Continue : ");
        int option = input.nextInt();

        switch (option) { 
            case 1 :
                AddNewItemCategory();
                break;
            case 2 :
                DeleteItemCategory();
                break;
            case 3:
                UpdateItemCategory();
                break;
            case 4:
                StockManage();
                break;               
            default:
                break;
        }

    }

    public static void AddNewItemCategory(){

        Scanner input = new Scanner(System.in);

        clear();
        System.out.println("+-----------------------------------------------+");
        System.out.println("|\t\tAdd Item Category\t\t|");
        System.out.println("+-----------------------------------------------+");

        System.out.println("");
        System.out.print("Category ID : ");
        String catId = input.nextLine();
        
        boolean found = false;

        for(int i = 0; i<category.length; i++){
            if(category[i][0] != null && category[i][0].equals(catId)){
                found = true;
                break;
            }
        }

        if(found){
            System.out.println("Item Category Already Exists. try again !");
            pause();
            AddNewItemCategory();
        } else {
            for(int i = 0; i<category.length; i++){
                if (category[i][0] == null){
                    category[i][0] = catId;

                    System.out.print("Enter New Item Category : ");
                    category[i][1] = input.nextLine();

                    System.out.println("");
                    System.out.println("Added Successfully !");
                    System.out.println("");
                    IncreaseSizeCategory();
                    break;
                }
            }
        }

        System.out.print("Do you Want to added Another Category ? (Y/N) ");
        String option = input.nextLine();

        if(option.equals("Y")){
            clear();
            AddNewItemCategory();
        } else if (option.equals("N")){
            clear();
            ManageItemCategories();
        } else {
            System.out.println("Invalid Input");
            pause();
            AddNewItemCategory();
        }
        
    }

    public static void DeleteItemCategory(){

        Scanner input = new Scanner(System.in);

        clear();
        System.out.println("+-----------------------------------------------+");
        System.out.println("|\t\tDelete Item Category\t\t|");
        System.out.println("+-----------------------------------------------+");

        System.out.println("");
        System.out.print("Category ID : ");
        String catID = input.nextLine();

        boolean found = false;

        for(int i = 0; i<category.length; i++){
            if(category[i][0] != null && category[i][0].equals(catID)){
            for(int j = 0; j<category[i].length; j++){
                
                category[i][j] = null;

                found = true;
                System.out.println("");
                System.out.println("Category Deleted !");
                System.out.println("");
                break;

            }              
            }
        }

        if(!found){
            System.out.println("");
            System.out.println("Item Id Can't Find. try again");
            pause();
            DeleteItemCategory();
        }

        System.out.print("Do you Want to Delete Another Category ? (Y/N) ");
        String option = input.nextLine();

        if(option.equals("Y")){
            clear();
            DeleteItemCategory();
        } else if (option.equals("N")){
            clear();
            ManageItemCategories();
        } else {
            System.out.println("Invalid Input");
            pause();
            DeleteItemCategory();
        }
    }

    public static void UpdateItemCategory(){
        
        Scanner input = new Scanner(System.in);

        clear();
        System.out.println("+-----------------------------------------------+");
        System.out.println("|\t\tDelete Item Category\t\t|");
        System.out.println("+-----------------------------------------------+");

        System.out.println("");
        System.out.print("Category ID : ");
        String catID = input.nextLine();

        boolean found = false;

        for(int i = 0; i<category.length; i++){
            if(category[i][0] != null && category[i][0].equals(catID)){
                found = true;

                category[i][0] = catID;
                
                System.out.print("Enter new Category Name : ");
                category[i][1] = input.nextLine();
                System.out.println("");
                System.out.println("Updated Successfully !");
                System.out.println("");
                break;
            }
        }

        if(!found){
            System.out.println("");
            System.out.println("Category Id Can't Find try Again.");
            pause();
            UpdateItemCategory();
        }

        System.out.print("Do you Want to Update Another Category ? (Y/N) ");
        String option = input.nextLine();

        if(option.equals("Y")){
            clear();
            UpdateItemCategory();
        } else if (option.equals("N")){
            clear();
            ManageItemCategories();
        } else {
            System.out.println("Invalid Input");
            pause();
            UpdateItemCategory();
        }

    }

    public static void SupplierManage(){

        Scanner input = new Scanner(System.in);
        
        clear();

        System.out.println("+---------------------------------------+");
        System.out.println("|\t\tSupplier Manage\t\t|");
        System.out.println("+---------------------------------------+");

        System.out.println("");
        System.out.print("[1] Add Supplier");
        System.out.print("\t");
        System.out.println("[2] Update Supplier");
        System.out.print("[3] Delete Supplier");
        System.out.print("\t");
        System.out.println("[4] View Suppliers");
        System.out.print("[5] Search Supplier");
        System.out.print("\t");
        System.out.println("[6] Home Page");
        System.out.println("");

        System.out.print("Enter an Option to Continue : ");
        int option = input.nextInt();

        switch (option) {
            case 1:
                addSupplier();
                break;
        
            case 2:
                updateSupplier();
                break;
                
            case 3:
                deleteSupplier();
                break;
                
            case 4:
                viewSuppliers();
                break;
                
            case 5:
                searchSuppler();
                break; 
                
            case 6:
                clear();
                homePage();
                break;    
            default:
                break;
        }
    }

public static void addSupplier() {

    Scanner input = new Scanner(System.in);

    clear();
    System.out.println("+---------------------------------------+");
    System.out.println("|\t\tAdd Supplier\t\t|");
    System.out.println("+---------------------------------------+");
    System.out.println();

    System.out.print("Supplier ID : ");
    String supId = input.nextLine();

    boolean found = false;
    for (int i = 0; i < supplier.length; i++) {
        if (supplier[i][0] != null && supplier[i][0].equals(supId)) {
            found = true;
            break;
        }
    }

    if (found) {
        System.out.println("Supplier ID already exists. Try Another Supplier!");
        pause();
        addSupplier();
    } else {
        for (int i = 0; i < supplier.length; i++) {
            if (supplier[i][0] == null) {
                supplier[i][0] = supId;

                System.out.print("Supplier Name : ");
                supplier[i][1] = input.nextLine();

                System.out.println();
                System.out.println("Added Successfully");
                System.out.println();
                IncreaseSizeSupplier();
                break;
            }
        }
    }

        System.out.print("Do You Want to Add another Supplier ? (Y/N) ");
        String option = input.nextLine();

            if(option.equals("Y")){
                clear();
                addSupplier();
            } else if (option.equals("N")){
                clear();
                SupplierManage();
            } else {
                System.out.println("Invalid Input");
                clear();
                SupplierManage();                   
            }
    
}

    public static void updateSupplier() {
        
        Scanner input = new Scanner(System.in);

        clear();
        System.out.println("+---------------------------------------+");
        System.out.println("|\t\tUpdate Supplier\t\t|");
        System.out.println("+---------------------------------------+");

        System.out.println("");
        System.out.print("Input Your Supplier ID : ");
        String supId = input.nextLine();

        boolean found = false;

        for(int i = 0; i<supplier.length; i++){
            if(supplier[i][0] != null && supplier[i][0].equals(supId)){
               found = true;

               supplier[i][0] = supId;

                System.out.print("Enter New Supplier Name : ");
                supplier[i][1] = input.nextLine();

                System.out.println("");
                System.out.println("Updated Successfully !");
                System.out.println("");                
                break;

            }
        }

            if(!found){
                System.out.println("Can't find Supplier Id. Please Try Again");
                pause();
                updateSupplier();
            }

            System.out.print("Do You Want to Update another Supplier ? (Y/N) ");
            String option = input.nextLine();

            if(option.equals("Y")){
                clear();
                updateSupplier();
            } else if (option.equals("N")){
                clear();
                SupplierManage();
            } else {
                System.out.println("Invalid Input");
                clear();
                SupplierManage();                   
            }
        
    }

    public static void deleteSupplier(){

        Scanner input = new Scanner(System.in);

        clear();
        System.out.println("+---------------------------------------+");
        System.out.println("|\t\tDelete Supplier\t\t|");
        System.out.println("+---------------------------------------+");

        System.out.println("");
        System.out.print("Supplier ID : ");
        String supID = input.nextLine();

        boolean found = false;

        for(int i = 0; i<supplier.length; i++){
            if(supplier[i][0] != null && supplier[i][0].equals(supID)){
            for(int j = 0; j<supplier[i].length; j++){
                               
                supplier[i][j] = null;
                
                found = true;
                System.out.println("");
                System.err.println("Deleted Successfully !");
                System.out.println("");
                break;

            }
            
            }
        }

        if(!found){
            System.out.println("Can't Find Supplier ID. Try Again ! ");
            pause();
            deleteSupplier();
        }

        System.out.print("Do You Want to Delete another Supplier ? (Y/N) ");
        String option = input.nextLine();

            if(option.equals("Y")){
                clear();
                deleteSupplier();
            } else if (option.equals("N")){
                clear();
                SupplierManage();
            } else {
                System.out.println("Invalid Input");
                clear();
                SupplierManage();                   
            }
      
    }

    public static void viewSuppliers() {
    
    Scanner input = new Scanner(System.in);

    clear(); 

    System.out.println("+---------------------------------------------------------------+");
    System.out.println("|\t\t\tView All Suppliers\t\t\t|");
    System.out.println("+---------------------------------------------------------------+");
    System.out.println();
    System.out.println("+---------------------------------------------------------------+");
    System.out.println("|\tSupplier ID\t|\tSupplier Name\t\t\t|");
    System.out.println("+---------------------------------------------------------------+");

    for (int i = 0; i < supplier.length; i++) {
        if (supplier[i][0] != null) {
            System.out.printf("|\t%-16s|\t%-24s\t|\n", supplier[i][0], supplier[i][1]);
        }
    }

    System.out.println("+---------------------------------------------------------------+");
    
    System.out.println("");
    System.out.print("Do you Want to go to the Supplier Manage : (Y/N) ");
    String option = input.nextLine();

    if(option.equals("Y")){
        clear();
        SupplierManage();
    } else if (option.equals("N")){
        clear();
        SupplierManage();
    } else {
        System.out.println("Invalid Input !");
        pause();
        viewSuppliers();
    }

    }

    public static void searchSuppler(){

        Scanner input = new Scanner(System.in);

        clear();
        System.out.println("+-------------------------------------------------------+");
        System.out.println("|\t\t\tSearch Supplier\t\t\t|");
        System.out.println("+-------------------------------------------------------+");
       
        System.out.println(""); 
        System.out.print("Supplier ID : ");
        String supId = input.nextLine();

        boolean found = false;
        
        for(int i = 0; i<supplier.length; i++){
            if(supplier[i][0] != null && supplier[i][0].equals(supId)){
                found = true;
                System.out.println("");
                System.out.println("Supplier ID : "+supplier[i][0]);
                System.out.println("Supplier Name : "+supplier[i][1]);
                System.out.println("");
                System.out.println("Added Successfully !");
                break;            
            }
        }

        if (!found) {
            System.out.println("Can't Find Supplier ID. Try Again !");
            pause();
            searchSuppler();
        }

        System.out.println("");
        System.out.print("Do you Want to Add Another Find ? (Y/N) ");
        String option = input.nextLine();

        if(option.equals("Y")){
            clear();
            searchSuppler();
        } else if (option.equals("N")){
            clear();
            SupplierManage();
        } else {
            System.out.println("Invalid Option !");
            pause();
            searchSuppler();
        }
        
    }

    public static void ChangeTheCredentials(){
        
        clear();
        Scanner input = new Scanner(System.in);

        System.out.println("+===============================================+");
        System.out.println("|\t\tCredentials Manage\t\t|");
        System.out.println("+===============================================+");
        System.out.println("");

        System.out.print("Please Enter Your User Name to Verify It's You : ");
        String userName = input.nextLine();

        if(userName.equals("admin")){
            System.out.println("Hey "+userName+" ; ");
            System.out.print("Enter Your Current Password : ");
            String password = input.nextLine();

            if (password.equals(savedPassword)) {
                System.out.print("Enter you New Password : ");
                String newPassword = input.nextLine();
                savedPassword = newPassword;

                System.out.println("");
                System.out.println("Password Changed Successfully");
                System.out.println("");
                
                System.out.print("Do You Want to Go to the Home Page (Y): ");
                String navigate = input.nextLine();

                if(navigate.equals("Y")){
                    clear();
                    homePage();
                } else {
                    clear();
                    homePage();
                }
        } 

    }

    }

    public static void homePage(){

        Scanner input = new Scanner(System.in);

        System.out.println("+===============================================+");
        System.out.println("|\tWelcome to Stock Management System\t|");
        System.out.println("+===============================================+");

        System.out.println("");
        System.out.print("[1] Change the Credentials");
        System.err.print("\t");
        System.out.println("[2] Supplier Manage");
        System.out.print("[3] Stock Manage");
        System.out.print("\t\t");
        System.out.println("[4] Log Out");
        System.out.println("[5] Exit the System");

        System.out.println("");
        System.out.print("Enter Your Option to Continue > ");
        int option = input.nextInt();

        switch (option) {
            case 1:
                ChangeTheCredentials();
                break;

            case 2:
                SupplierManage();
                break;
                
            case 3:
                StockManage();
                break;
                
            case 4:
                LogOut();
                break;
                
            case 5:
                ExitTheSystem();
                break;    
        
            default:
                break;
        }
    }

    public static void login(){

        Scanner input = new Scanner(System.in);

        System.out.println("+=======================================+");
        System.out.println("|\t\tLogin Page\t\t|");
        System.out.println("+=======================================+");
        System.out.println("");

        System.out.print("User Name : ");
        String userName = input.nextLine();

        System.out.print("Password : ");
        String password = input.nextLine();
        
        System.out.println("");

        if(userName.equals(savedUserName) && password.equals(savedPassword)){
            clear();
            homePage();
        } else if (!userName.equals(savedUserName) && password.equals(savedPassword)){
            System.out.println("User Name is Invalid. Please Try Again.");
        } else if (userName.equals(savedUserName) && !password.equals(savedPassword)){
            System.out.println("Password is Incorrect. Please Try Again.");
        }else{
            System.out.println("Invalid User Name or Password");
          }
        }
    
    public static void pause() {
    
        System.out.print("\nPress Enter to continue...");
        new java.util.Scanner(System.in).nextLine();

    }
        
    private final static void clear() {

        final String os = System.getProperty("os.name");

            try {

                if (os.equals("Linux")) {
                    System.out.print("\033\143");
            } else if (os.equals("Windows")) {
                    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
            }

            } catch (final Exception e) {

            System.err.println(e.getMessage());
        }
    }    

    public static void main(String[] args) {
        clear();
        login();
    }
}
