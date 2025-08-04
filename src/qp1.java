

public class qp1 {
	public static void main(String args[])
	{
		QueuePC q=new QueuePC();
		producer p=new producer(q);
		consumer c=new consumer(q);
		p.start();
		c.start();
	}

}
