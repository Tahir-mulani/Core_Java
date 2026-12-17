interface MessageService
{
	void sendMessage();
}
class EmailService implements MessageService
{
	public void sendMessage()
	{
		System.out.println("email send successfully..!");
	}
}
class SMSService implements MessageService
{
	public void sendMessage()
	{
		System.out.println("SMS send successfully..!");
	}
}
class User 
{
	private MessageService service;
	
	User(MessageService service)
	{
		this.service = service;
	}
	
	public void notifyUser()
	{
		service.sendMessage();
	}
}
public class CouplingApp
{
	public static void main(String x[])
	{
		MessageService service = new EmailService();
		User user = new User(service); 
		user.notifyUser();
		User user2 = new User(new SMSService());
		user2.notifyUser();	
		
	}
}