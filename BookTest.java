class Author {
    
    private String name;
    private String email;
    private char gender;
    
    
    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
        
    }




// Setter - Mutator Method

public void setEmail(String email) {
    
        this.email = email;
    }
    


    
// Getter - Accessor Method
public String getName() {
    
    return name;
}


public String getEmail() {
    
    return email;
}


public char getGender() {
    
    return gender;
}



@Override
public String toString() {
    
    return String.format("Author[name=%s, email=%s, gender=%s]", name, email, gender);

    }


}



class Book {
    
    private String name;
    private Author author;
    private double price;
    private int qty = 0;
        
    
    public Book(String name, Author author, double price, int qty) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qty = qty;    
        
    }
    
        
    public Book(String name, Author author, double price) {
        this.name = name;
        this.author = author;
        this.price = price;
        
    }
    
    
        
// Setter - Mutator Method

public void setPrice(double price) {
    
        this.price = price;
    }
    
    
    
public void setQty(int qty) {
    
        this.qty = qty;
    }
    

    
// Getter - Accessor Method

public String getName() {
    
    return name;
}  


public Author getAuthor() {
    
    return author;
}



// เริ่มดึงข้อมูลจาก class Author

public String getAuthorName() {
    
    return author.getName();
}


public String getAuthorEmail() {
    
    return author.getEmail();
}


public char getAuthorGender() {
    
    return author.getGender();
}
    
    
//-----จบการดึง-----



public double getPrice() {
    
    return price;
}


public int getQty() {
    
    return qty;
}



@Override
public String toString() {
    
    return String.format("Book[name=%s,\n%s, price=%f, qty=%d]", name, author.toString(), price, qty);
    
    }
    
}
    
    
    
public class BookTest {
    
public static void main (String [] args) {
    
    Author a = new Author("CK","oakabc@gmail.com",'M');
    
    System.out.println(a);
    
    Book b = new Book ("My name is CK", a, 100);
    
    System.out.println(b);    
    
    
    }
    
    
}