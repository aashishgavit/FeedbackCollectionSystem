package FeedbackRepo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import FeedbackEntity.Feedback;
import FeedbackUtility.Utility;

public class Operation 
{
	public void SubmitFeedback()
	{
		Feedback fb=new Feedback();
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter User Name");
		String name=scan.next();
		fb.setUserName(name);
		
		System.out.println("Enter E-mail");
		String email=scan.next();
		fb.setEmail(email);
		
		System.out.println("Give Rating In Between 1 - 5");
		int rating=scan.nextInt();
		fb.setRating(rating);
		
		System.out.println("Enter Comments");
		String comment=scan.next();
		fb.setComments(comment);
		
		SessionFactory factory=Utility.getFactorySessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		session.persist(fb);
		transaction.commit();
		session.close();
		System.out.println("********************* Id Added Sucessfull *********************");
	}
	
	public void ViewAllFeedback()
	{
		SessionFactory factory=Utility.getFactorySessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		List<Feedback> feb=session.createQuery("select v from Feedback v",Feedback.class ).getResultList();
		feb.stream().forEach(a -> System.out.println(a));
		
		transaction.commit();
		session.close();
		System.out.println("********************* Search Sucessfull *********************");
	}
	
	public void UpdateComments()
	{
		Scanner scan88=new Scanner(System.in);
		System.out.println("Enter Id");
		int id=scan88.nextInt();
		
		SessionFactory factory=Utility.getFactorySessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Feedback feb=session.createQuery("select v from Feedback v where id=:n",Feedback.class ).setParameter("n", id).getSingleResult();
		System.out.println("Enter New Comment");
		String news=scan88.next();
		feb.setComments(news);
		
		session.persist(news);
		transaction.commit();
		session.close();
		System.out.println("********************* Id Updateed Sucessfull *********************");
		
	}
	
	public void DeleteByEmail()
	{
		Scanner scan881=new Scanner(System.in);
		System.out.println("Enter Email");
		String email=scan881.next();
		
		SessionFactory factory=Utility.getFactorySessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Feedback feb=session.createQuery("select v from Feedback v where email=:n",Feedback.class ).setParameter("n", email).getSingleResult();
		
		
		session.remove(feb);
		transaction.commit();
		session.close();
		System.out.println("********************* Id Remove Sucessfull *********************");
	}


}
