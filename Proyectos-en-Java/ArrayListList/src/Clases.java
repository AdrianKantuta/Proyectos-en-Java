import java.util.ArrayList;

public class Clases {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> ns = new ArrayList<>();
		ns.add(7);
		ns.add(1);
		int s = 0;
		for (Integer n : ns) {
			s += n;
		}
		System.out.println(s);

	}

}
