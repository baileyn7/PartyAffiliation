import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("Please enter the party you identify with: [D, R, I, O]");
        String party = in.nextLine();

        if(party.equals("D"))
        {
            System.out.println("You get a Democratic Donkey!");
        }

        else if(party.equals("R"))
        {
            System.out.println("You get a Republican Elephant!");
        }

        else if(party.equals("I")){
            System.out.println("You get an Independent Person!");
        }

        else {
            System.out.println("Your party is other!");
        }
    }
}