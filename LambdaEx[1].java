interface Test
{
	void add(int x, int y);
}

class subclass implements Test
{
	public void add(int x, int y)
	{
		int r = x+y;
		System.out.println("result is:"+r);
	}
}

	
class LambdaEx
{
	public static void main(String ar[])
	{
		subclass ob = new subclass();
		ob.add(10,20);
	}
} 