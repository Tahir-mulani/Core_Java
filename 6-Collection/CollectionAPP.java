import java.util.*;
public class CollectionAPP
{
	public static void main(String x[])
	{
		List list = new ArrayList();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		System.out.println("get() : "+list.get(0));
		System.out.println("indexOf() : "+list.indexOf(30));
		System.out.println("lastIndexOf() : "+list.lastIndexOf());
		System.out.println("remove() : "+list.remove(40));
	}
}