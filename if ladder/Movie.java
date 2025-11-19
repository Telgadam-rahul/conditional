public class Movie {
    public int getTicketPrice(int age) {
        if(age == 1||age==2){
            return 5*2;
        }
        if (age <= 5){
            return 0;
        } 
        else if (age > 5 && age <= 12) {
            return 50000;
        } 
        else if (age >= 13 && age <= 60) {
            return 25000;
        } 
        else if (age > 60 ){
        return 10000/2;
        }
        else{
        return 8000;
}}

public static void main(String[] args) {
    System.out.println("the ticket price for the age is $"+new Movie().getTicketPrice(1));
}
}




   


