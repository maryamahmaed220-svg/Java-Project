
package healthmate;


public class Nutrition extends User {
   private String foodAllergy;
   private String dislikedFoods;
   public Nutrition(String name, int age, double height, double weight,
                     String gender, String activityLevel, String weightGoal,
                     String foodAllergy, String dislikedFoods) {
        super(name, age, height, weight, gender, activityLevel, weightGoal);
        setFoodAllergy(foodAllergy);
        setDislikedFoods(dislikedFoods);
    }


    public String getFoodAllergy() {
        return foodAllergy;
    }

    public String getDislikedFoods() {
        return dislikedFoods;
    }

    public void setFoodAllergy(String foodAllergy) {
       if(foodAllergy != null&&foodAllergy.length()>0){ this.foodAllergy = foodAllergy;
    }else{System.out.println("UNKNOWN");}}

    public void setDislikedFoods(String dislikedFoods) {
       if(dislikedFoods!=null&&dislikedFoods.length()>0) this.dislikedFoods = dislikedFoods;
    }
   public String suggestMeal(){
    String meal = "Oats with milk and a slice of banana";

    if (foodAllergy.equalsIgnoreCase("milk")
            || foodAllergy.equalsIgnoreCase("oats")
            || dislikedFoods.equalsIgnoreCase("milk")
            || dislikedFoods.equalsIgnoreCase("banana")) {
        meal = "chicken with rice and cooked vegetables";
    }

    return meal + " (General suggestion, not medical advice)";}

    public String suggestSnack() {
    String snack = "Apple slices with peanut butter";

    if (foodAllergy.equalsIgnoreCase("peanut")
            || foodAllergy.equalsIgnoreCase("apple")
            || dislikedFoods.equalsIgnoreCase("peanut")
            || dislikedFoods.equalsIgnoreCase("apple")) {
        snack = "Cucumber slices with low-fat cheese";
    }

    return snack + " (General suggestion, not medical advice)";
}


    @Override
    public String toString() {
        return super.toString()+"Nutrition{" + "foodAllergy=" + foodAllergy + ", dislikedFoods=" + dislikedFoods + '}';
    }

   
    
   
}
