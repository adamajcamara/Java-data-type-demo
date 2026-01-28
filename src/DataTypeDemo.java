
public class DataTypeDemo{
    public static void main(String[] args) {

     final   String name = "Adama"; // variable becomes constant and the assign value will not change
     int age = 20;
     final boolean female = true; // Value cannot be changed because of final key word
     final String country = "The Gambia";
     country = "Senegal"; // this will print an error because country is final

        System.out.println("Name: " + name + "\n" + "Age: " + age + "\n" + "Female: " + female);

    }
}