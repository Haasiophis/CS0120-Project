import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.io.IOException;

public class Item {

    private String itemName;
    private int count;
    private int price;
    private String itemDesc;

    public static ArrayList<Item> myShopList = new ArrayList<>();

    //constructor
    public Item(String itemName, int count, int price, String itemDesc){
        this.itemName =itemName;
        this.count = count;
        this.price = price;
        this.itemDesc = itemDesc;
    }

    public static void main(String[] args) throws FileNotFoundException{
         FileReader file = new FileReader("project/Inventory.txt"); 
        Scanner fileReader = new Scanner (file);

        //scanning items into the array 
        while (fileReader.hasNextLine()) {
            String line = fileReader.nextLine();

                String[] parts = line.split(",");
                String inputName = parts[0];
                int inputCount = Integer.parseInt(parts[1]);
                int inputPrice = Integer.parseInt(parts[2]);
                String inputDesc = parts[3];

                myShopList.add(new Item(inputName, inputCount, inputPrice, inputDesc));
        }
        fileReader.close();


        String prompt = """
            Choose one option:
            1. List shop inventory
            2. View an item
            3. Sell an item
            4. Add an item
            5. Delete an item
            6. Exit
        """;
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println(prompt);
            int num = scanner.nextInt();
            if (num<1 || num>6) {
                continue;
            }
            if (num==1){
                //show all
                showAllItems();
            }else if (num==2){
                //show item description
                descItem();
            }else if (num==3){
                //decrease sell count of item
                sellItem();
            }else if (num==4){
                //add new item
                addItem();
            }else if (num==5){
                //delete item
                deleteItem();
            }else{
                System.out.println("Goodbye!");
                break;
            }
        }
        scanner.close(); 
    }
    //make a class called item listing name, price, count, and description
    private static void showAllItems(){
        //for every item in this array, list out the name, price, and count
        for (Item s:myShopList){
            System.out.println(s.itemName + ", Count: " + s.count + ", Price: " + s.price);
        }
    }
    //add a new item to the list
    private static void addItem(){
        Scanner scanner2 = new Scanner(System.in);
        //make a new list, and then turn that into an array and update the myShop array
        System.out.println("What is the item name?");
        String inputName = scanner2.nextLine();

        int inputCount = -1;
        int inputPrice = -1;
        while (inputCount <0){
            try{
                System.out.println("How many items in inventory?");
                //risk: inputting something that isnt an int
                inputCount = scanner2.nextInt();
                if (inputCount<0){ // catch negative number inputs
                    System.out.println("Invalid count.  Please enter a positive number.");
                inputPrice = -1;
                }
            }
            catch(InputMismatchException e){
                System.out.println("Not an integer. Enter a number");
                scanner2.nextLine(); // clear the input to retry
            }
        }
        while (inputPrice <0){
            try{
                System.out.println("How much does this item cost?");
                //risk: inputting a non int
                inputPrice = scanner2.nextInt();
                if (inputPrice<0){
                    System.out.println("Invalid price.  Please enter a positive number.");
                    inputPrice = -1;
                }
            }
            catch(InputMismatchException e){
                System.out.println("Not an integer. Enter a number");
                scanner2.nextLine();
            }
        }

        scanner2.nextLine(); //no newline given by nextInt, let this act as a buffer
        System.out.println("What is the item description?");
        String inputDesc = scanner2.nextLine(); // now this line is read in correctly
        System.out.println("Item Inputted");

        myShopList.add(new Item(inputName, inputCount, inputPrice, inputDesc));

        for (Item s:myShopList){
            System.out.println(s.itemName + ", Count: " + s.count + ", Price: " + s.price + ", Desc: " + s.itemDesc);
        }
        //now add a the new item into the file.
        try{
            Path filePath = Path.of("project/Inventory.txt");
            String contentToAppend = String.format("%n%s,%d,%d,%s",inputName,inputCount,inputPrice,inputDesc);
            Files.writeString(filePath, contentToAppend, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("file edited.");
        }
        catch (IOException e){
            System.out.println("IOException");
        }
    
    }
    private static void deleteItem(){
        //select index of array, remove it from arraylist
        System.out.println("Which item do you want to delete?  Enter its number:");
                //for every item in this array, list out the name, price, and count
        for (int i = 0;i<myShopList.size();i++){
            System.out.println(i+1 +" "+ myShopList.get(i).itemName);
        }

        Scanner scanner2 = new Scanner(System.in);
        int selection = -1;
        while (selection <0){
            try{
                selection = scanner2.nextInt();
                //risk: inputting something that isnt an int
                System.out.println(myShopList.get(selection-1).itemName + " has been deleted.");
                myShopList.remove(selection-1);
            }
            catch(InputMismatchException e){
                System.out.println("Not an integer. Enter a number");
                scanner2.nextLine(); // clear the input to retry
            }
            catch(IndexOutOfBoundsException e){
                System.out.println("Item at this index does not exist.");
                scanner2.nextLine();
            }
        }
        //also need to catch if the number goes beyond index of array. index out of bounds exception
        //writing it to file: delete whole file and just throw a new myShopList in
        try{
            Path filePath = Path.of("project/Inventory.txt");

            String replaceInventory = "";//iterate thru the array andprint it all in
            Files.write(filePath, new byte[0]);

            for (Item s:myShopList){
                replaceInventory = String.format("%n%s,%d,%d,%s",s.itemName,s.count,s.price,s.itemDesc);
                Files.writeString(filePath, replaceInventory, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            }
            System.out.println("File edited.");
        }
        catch (IOException e){
            System.out.println("IOException");
        }

    }

    private static void descItem(){
        //based on item name, pull out description 
        Scanner scanner2 = new Scanner(System.in);
        while (true){

                    System.out.println("Which item do you want to view?");
                        for (int i = 0;i<myShopList.size();i++){
                            System.out.println(i+1 +" "+ myShopList.get(i).itemName);
                        }
                        System.out.println((1+myShopList.size())+" Exit.");

            int num = scanner2.nextInt();
            if (num<1 || num>myShopList.size()+1) {
                continue;
            }
            if (num>=1 && num<= myShopList.size()){
               
                System.out.println(myShopList.get(num-1).itemName +" - "+ myShopList.get(num-1).itemDesc);
            
            }else if (num==myShopList.size()+1){
                System.out.println("Returning to main menu...");
                break;
            }
            else {
                System.out.println("Returning to main menu...");
                break;
            }
        }
        //2
        //scanner2.close(); if i close this then exiting from this method gives no such element exception
    }
    private static void sellItem(){
        //decrease inventory by 1
        Scanner scanner2 = new Scanner(System.in);
        while (true){

                    System.out.println("Which item do you want to sell?");
                        for (int i = 0;i<myShopList.size();i++){
                            System.out.println(i+1 +" "+ myShopList.get(i).itemName);
                        }
                        System.out.println((1+myShopList.size())+" Exit.");

            int num = scanner2.nextInt();
            if (num<1 || num>myShopList.size()+1) {
                continue;
            }
            if (num>=1 && num <= myShopList.size()){
                //sell item 1
                if (myShopList.get(num-1).count >0){
                    myShopList.get(num-1).count --;
                    System.out.println(myShopList.get(num-1).itemName +" has been sold.  New count: "+ myShopList.get(num-1).count);
                }
                else{
                    System.out.println(myShopList.get(num-1).itemName + " is sold out.");
                }
            }else if (num==myShopList.size()+1){
                System.out.println("Returning to main menu...");
                break;
            }
            else {
                System.out.println("Returning to main menu...");
                break;
            }
        }
        //scanner3.close(); if i close this then exiting from this method gives no such element exception
    }
}
