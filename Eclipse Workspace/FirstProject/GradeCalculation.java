 /*
 *  Name: [George Bull]
 *  Class: CS1050 T/TH)
 *  Description: Guided Exploration 01      
 *  The program will calculate a final grade for this class based on the category weights 
 */

public class GradeCalculation
{
    public static void main(String[] args)
    // tell computer what each grade is equal to 
    { double classparticipation = 90.0;
        double guidedexplorations = 87.0;
        double quizzes = 56.0;
        double projects = 100.0;
        double finaldemonstration= 89.0;
        // lines above tell computer what each variable is equal to use double for decimals
        double finalgrade = (classparticipation*.15) + (guidedexplorations*.20) + (quizzes*.25) + (projects*.30) + (finaldemonstration*.20);
       //add each grade to weight 
       double Finalgrade=(finalgrade/5);
        //divide by amount to get average
        System.out.println(Finalgrade);
        //print out answer to user

    }
}

