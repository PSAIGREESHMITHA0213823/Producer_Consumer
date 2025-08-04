
public class QueuePC {
	int data;
	public void put(int i)
	{
		data=i;
		System.out.println("Data added ,the value of data is "+data);
		
	}
	public void get(int i)
	{
		System.out.println("Data consumed ,the value of data is "+i);
	}

}
class producer extends Thread{
	QueuePC a;
	producer(QueuePC q)
	{
		a=q;
		
	}
	public void run() {
		int i=1;
		while(true)
		{
			a.put(i++);
		}
	}
}
class consumer extends Thread{
	QueuePC b;
	consumer(QueuePC q)
	{
		b=q;
		
	}
	public void run()
	{
		int i=1;
		while(true) {
			b.get(i++);
			
		}
	}
}
	

