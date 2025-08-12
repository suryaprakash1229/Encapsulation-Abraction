public class Author {
    String name;
    String email;
    String gender;
    Author(String name,String email,String gender){
        this.name=name;
        this.email=email;
        this.gender=gender;
    }
    void display(){
        System.out.println("author name:    "+name);
        System.out.println("Email: "+email);
        System.out.println("Gender: "+gender);
    }
    public static void main(String args[]){
        Author ar=new Author("ranjith","abc@gmail.com","male");
        ar.display();
    }
}
