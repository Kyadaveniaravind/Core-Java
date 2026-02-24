public class Test
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String args[])
	{
		ArrayList<Integer>a=new ArrayList<>();
		for(int i=0;i<5;i++)
		{
		a.add(sc.nextInt());
		}
		List<Integer> b=a.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(b);
	}
}