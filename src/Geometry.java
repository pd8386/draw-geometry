import java.util.Scanner;

public class Geometry {

	public static void main(String[] args) {
		int chon = -1;
		
		System.out.println("MENU");
		System.out.println("1. Ve hinh vuong");
		System.out.println("2. Ve hinh tron");
		System.out.println("3. Ve hinh tam giac");
		System.out.println("4. Ve hinh chu nhat");
		System.out.println("0. Exit");
		
		while(chon != 0) {
			System.out.print("Nhap vao lua chon: ");
			Scanner sc = new Scanner(System.in);
			chon = sc.nextInt();
			
			switch (chon) {
			case 1: {
				System.out.println("hinh vuong");
				break;
			}
			case 2: {
				System.out.println("hinh tron");
				break;
			}
			case 3: {
				System.out.println("hinh tam giac");
				break;
			}
			case 4: {
				System.out.println("hinh chu nhat");
				break;
			}
			case 0: {
				System.exit(0);
			}
			default:
				System.out.println("Lua chon khong co trong menu");
			}
		}
	}

}
