public class UniversityAdmission {
    public String evaluateAdmission(int marks,boolean sportsAchievement){
        if(marks>=95){
            return "admitted with Scholoship";
        }
        else if(marks>=85&&marks<95){
            return "admitted without Scholorship";
        }
        else if(marks<=84&&marks>=70&& sportsAchievement==true){
            return "admitted under sports quota";
        }
        else if(marks<=69&&marks>=60){
            return "interview required";
        }
        else{
            return "admission rejected";
        }
        }
        public static void main(String[] args) {
            System.out.println(new UniversityAdmission().evaluateAdmission(90,true));
        }
    }
    

