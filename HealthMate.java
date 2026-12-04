
package healthmate;

public class HealthMate {

   
    public static void main(String[] args) {
User user1 = new User("MARYAM", 20, 1.65, 60, "Female","Moderately Active","Lose Weight");
Nutrition user2=new Nutrition("MARYAM", 20, 1.65, 60,"Female","Moderately Active","Lose Weight","Orange","Milk");
        System.out.println(user1);
        System.out.println(user2);
        System.out.println(user2.suggestMeal());
        System.out.println("user suggest meal : " + user2.suggestMeal());
        System.out.println("user suggest snack : "+ user2.suggestSnack());
        System.out.println("user2  "+ user2);

    }    }
    

