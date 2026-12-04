
package healthmate;


public class User {
    private String name;
private int age;
private double height;
private double weight;
private String gender;
private String activityLevel;
private String weightGoal ;


    public String getName() {
        return name;
    }

    public void setName(String name) {
       if(name!=null&&name.length()>0){ this.name = name;
       }else{System.out.println("UNKNOWN");}
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
       if(age>0) {this.age = age;}
       else{System.out.println("UNKNOWN");}
    }

    public double getHeight() {
        return height;
    }

    public String getWeightGoal() {
        return weightGoal;
    }

    public void setWeightGoal(String weightGoal) {
       if(weightGoal.equalsIgnoreCase("Gain Weight")||weightGoal.equalsIgnoreCase("Maintain Weight")||weightGoal.equalsIgnoreCase("Lose Weight")){
       this.weightGoal = weightGoal;}else{System.out.println("UNKNOWN");}
    }
    
    public void setHeight(double height) {
if(height>0) {this.height = height;}
       else{System.out.println("UNKNOWN");}    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
if(weight>0) {this.weight = weight;}
       else{System.out.println("UNKNOWN");}    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
     if(gender.equalsIgnoreCase("Male")||gender.equalsIgnoreCase("Female") )
        this.gender = gender;
       else 
         System.out.println("UNKNOWN");
    }
public User(String name,int age,double height,double weight, String gender,String activityLevel,String weightGoal){
    setName(name);
    setAge(age);
    setHeight(height) ;
    setWeight(weight);
    setGender(gender) ;
    setActivityLevel(activityLevel); 
    setWeightGoal(weightGoal);
}

    public String getActivityLevel() {
        return activityLevel;
    }

    public void setActivityLevel(String activityLevel) {
            if (activityLevel.equalsIgnoreCase("Sedentary")
            || activityLevel.equalsIgnoreCase("Lightly Active")
            || activityLevel.equalsIgnoreCase("Moderately Active")
            || activityLevel.equalsIgnoreCase("Very Active")
            || activityLevel.equalsIgnoreCase("Extra Active")) {
        this.activityLevel = activityLevel;
    } else {
        System.out.println("UNKNOWN");
    }    }
public double calculateBMI() {
    return weight / (height * height);
}
public String getBMICategory() {
    double bmi = calculateBMI();
     if(bmi<18.5){return "Underweight";
    } else if (bmi < 25) {
        return "Normal weight";
    } else if (bmi < 30) {
        return "Overweight";
    } else {
        return "Obese";
    }
}

public double calculateBMR() {
    if (gender.equalsIgnoreCase("Male")) {
        return 10 * weight + 6.25 * (height * 100) - 5 * age + 5;
    } else if (gender.equalsIgnoreCase("Female")) {
        return 10 * weight + 6.25 * (height * 100) - 5 * age - 161;
    } else {
        return 0;
    }
}
public double getActivityFactor(){
    if(activityLevel.equalsIgnoreCase("Sedentary")){
        return 1.2;  
    }else if (activityLevel.equalsIgnoreCase("Lightly Active")){
        return 1.375;
    }else if (activityLevel.equalsIgnoreCase("Moderately Active")){
        return 1.55;
    }else if (activityLevel.equalsIgnoreCase("Very Active")){
        return 1.725; 
    }else if(activityLevel.equalsIgnoreCase("Extra Active")){
        return 1.9;
    }else{
        return 0;
    }
    
}

public double calculateTDEE() {
    double bmr= calculateBMR();
    double getactivityfactor=getActivityFactor();

    return bmr*getactivityfactor;
    
}
public double calculateDailyCalorieGoal(){
double TDEE =calculateTDEE();
if(weightGoal.equalsIgnoreCase("Lose Weight")){
 return TDEE-500;
}else if(weightGoal.equalsIgnoreCase("Maintain Weight")){
return TDEE;}else if(weightGoal.equalsIgnoreCase("Gain Weight")){
return TDEE+500;}else{return 0;}
}

    @Override
    public String toString() {
        return "User{" + "name=" + name + ", age=" + age + ", height=" + height + ", weight=" + weight + ", gender=" + gender + ", activityLevel=" + activityLevel + ", weightGoal=" + weightGoal + '}';
    }


}
