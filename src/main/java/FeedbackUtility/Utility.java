package FeedbackUtility;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Utility 
{
	private static SessionFactory factory;
	
	public static SessionFactory getFactorySessionFactory()
	{
		if(factory==null)
		{
			factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		}
		
		return factory;
		
	}
	

}
