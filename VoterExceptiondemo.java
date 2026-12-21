import java.util.*;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class VoterValidator {
    public static void checkEligibility(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18");
        }
    }
}

public class VoterExceptiondemo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i=0; i<n; i++){
            int age = sc.nextInt();
            try{
                VoterValidator.checkEligibility(age);
                System.out.println("Valid Voter");
            }catch (InvalidAgeException e){
                System.out.println("Error: "+ e.getMessage());
            }
        }
    }
}