package indhirakumar;

public class ikPattern {

	public static void main(String[] args) {
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||j==(n+1)/2) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(j==1||j==n||j==i) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(i==1||j==1||i==n||j==n) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(j==1||j==n||i==(n+1)/2) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||j==(n+1)/2) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(i==1||j==1||i==(n+1)/2||(j==n&&3>i)||(i==j&&i>3) ){
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++) {
				if(j==1||i==(n+1)/2||j==2*i-1) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(j==1||(i==j&&3<=+i)||(i==1&&j==n)||(i==2&&j==n-1)) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(i==n||j==1||j==n) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(j==1||j==n||(i==j&&i<=3)||(i==2&&j==n-1)||(i==1&&j==n)) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			for(int j=1;j<2;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++) {
				if(j==1||i==(n+1)/2||j==2*i-1) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<=n+1-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n;j++) {
				if(i==1||j==1||i==(n+1)/2||(j==n&&3>i)||(i==j&&i>3) ){
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			
			System.out.println();
		}
	}

}
