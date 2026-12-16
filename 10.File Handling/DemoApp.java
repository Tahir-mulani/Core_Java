import java.io.*;
public class DemoApp
{
	public static void  main(String x[])
	{
		File roots[] = File.listRoots();
		for(int i=0;i<roots.length;i++)
		{
			long totalspace = roots[i].getTotalSpace();
			long freespace =  roots[i].getFreeSpace();
			System.out.println(roots[i]+"\t"+(totalspace/1073741824)+" GB "+"\t"+(freespace/1073741824)+" GB " );
		}
	}
}
			