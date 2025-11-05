package generic1;

public class Main {
    public static void main(String[] args) {
   
        Block<Book> bookBlock = new Block<>();
        Block<Phone> phoneBlock = new Block<>();
        Block<Food> foodBlock = new Block<>();
        
        Book javaBook = new Book("Hướng dẫn học Java", "ABC");
        Phone iphone = new Phone( "iPhone 15","(Apple)");
        Food noodles = new Food("Mì tôm Hảo Hảo", "31/12/2025");

    
        System.out.println("\n QUẢN LÝ BLOCK<T> ");
        bookBlock.addItem(javaBook);
        bookBlock.displayItemInfo();

 
        bookBlock.addItem(new Book("Lập trình hướng đối tượng", "DEF"));
        
   
        Book retrievedBook = bookBlock.getItem();
        if (retrievedBook != null) {
            System.out.println("Hàng đã lấy ra: " + retrievedBook);
        }
        bookBlock.displayItemInfo();


        // 
        System.out.println("\n Quản lý Block Phone ");
        phoneBlock.addItem(iphone);
        phoneBlock.displayItemInfo();
        
    
        System.out.println("\n Quản lý Block Food ");
        foodBlock.addItem(noodles);
        foodBlock.displayItemInfo();
    }
}