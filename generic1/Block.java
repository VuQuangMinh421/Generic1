package generic1;

public class Block<T> {
	
	    private T item; 

	    public Block() {
	        this.item = null;
	    }

	  
	    public void addItem(T newItem) {
	        if (this.item == null) {
	            this.item = newItem;
	            System.out.println(" Đã thêm hàng vào Khối " + newItem.getClass().getSimpleName());
	        } else {
	            System.out.println(" Khối đã đầy" );
	        }
	    }

	    
	    public T getItem() {
	        if (this.item != null) {
	            T retrievedItem = this.item;
	            this.item = null; 
	            System.out.println(" Đã lấy hàng ");
	            return retrievedItem;
	        } else {
	            System.out.println(" Khối chứa đang trống.");
	            return null;
	        }
	    }

	    public void displayItemInfo() {
	        if (item != null) {

	            System.out.println("Chi tiết: " + item.toString());
	        } else {
	            System.out.println("Khối chứa hiện đang trống.");
	        }
	    }
	}
    
	class Book {
	    private String title;
	    private String author;

	    public Book(String title, String author) {
	        this.title = title;
	        this.author = author;
	    }

	    @Override
	    public String toString() {
	        return "Sách: " + title + " (Tác giả: " + author + ")";
	    }
	}

	class Phone {
	    private String brand;
	    private String model;

	    public Phone(String brand, String model) {
	        this.brand = brand;
	        this.model = model;
	    }

	    @Override
	    public String toString() {
	        return "Điện thoại: " + brand + " " + model;
	    }
	}

	class Food {
	    private String name;
	    private String expireDate;

	    public Food(String name, String expireDate) {
	        this.name = name;
	        this.expireDate = expireDate;
	    }

	    @Override
	    public String toString() {
	        return "Thực phẩm: " + name + " (HSD: " + expireDate + ")";
	    }
	}



