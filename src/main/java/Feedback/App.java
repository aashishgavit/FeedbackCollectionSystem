package Feedback;

import java.util.Scanner;

import FeedbackEntity.Feedback;
import FeedbackRepo.Operation;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       Feedback feed=new Feedback();
       Operation opp=new Operation();
       
       Scanner scan=new Scanner(System.in);
       System.out.println("1.Submit feedback 2.View all feedback 3.Update comments 4.Delete by email ");
       int select=scan.nextInt();
       
       switch (select) {
	case 1:
	{
		opp.SubmitFeedback();
		break;
	}
	case 2:
	{
		opp.ViewAllFeedback();
		break;
	}
	case 3:
	{
		opp.UpdateComments();
		break;
	}
	case 4:
	{
		opp.DeleteByEmail();
		break;
	}
		

	default:
		break;
	}
       
    
    }
}
