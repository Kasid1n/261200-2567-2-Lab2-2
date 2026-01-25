class Book{
    String title;
    String author;
    double price;
    public Book(){
        this.title= "Unknown";
        this.author= "Unknown";
        this.price = 0.0;

    }
    public Book(String title, String author, double price){
        this.title = title ;
        this.author= author;
        this.price = price;

    }
    public void displayDetails(){
        System.out.println("Title: "+title+" Author: "+author+" Price: "+price);
    }
    public void updatePrice(double newPrice){

        if(newPrice<0){
            this.price = -newPrice;
        }
        else{
            this.price = newPrice;
        }

    }
    public void applyDiscount(double disc){
        if(disc<=0||disc>=100){
            System.out.println("Sawarddeekrub Arjaan");
        }else{
            this.price= price-((price*disc)/100.0);
            System.out.println(price);
        }
    }






}
