interface MessageService
{
	void sendMessage();
}
class EmailService implements MessageService
{
	public void sendMessage()
	{
		System.out.println("Email send Successfully...!");
	}
}
class SMSService implements MessageService
{
	public void sendMessage()
	{
		System.out.println("SMS Send Successfully..!");
	}
}
class OrderService
{
	private MessageService service;
	public OrderService(MessageService service)
	{
		this.service = service;
	}
	public  void notifyOrder()
	{
		service.sendMessage();
	}
}
public class OnlineShoppingApplication
{
	public static void main(String x[])
	{
		MessageService service = new EmailService();
		OrderService orderService = new OrderService(service);
		orderService.notifyOrder();
		
		OrderService orderService2 = new OrderService(new SMSService());
		orderService2.notifyOrder();
	}
}