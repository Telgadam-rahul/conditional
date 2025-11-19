public class BonusCaluculator {
    public double caluculateBonus(int experience,int rating,double salary){
        if(experience>5&&rating>=9){
            return salary*0.5;
        }
        else if(experience>=3 && experience<5&&   rating>=7 && rating<9){
            return salary*0.3;   
        }
        else if(experience>=1 && experience<3 &&  rating<7 && rating>=5){
            return salary*0.1;
        }
        else{
            return 0.0;
        }

    }
    public static void main(String[] args) {
        System.out.println(new BonusCaluculator().caluculateBonus(2,6,76000.0d));
    }
}
