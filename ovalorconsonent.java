package myfirstproject;
import java.util.*;
public class ovalorconsonent {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the character:");
		char alpa = sc.next().charAt(0);
		if (alpa >='a' && alpa <= 'z'){
			
		if (alpa == 'a' || alpa == 'e' || alpa == 'i' || alpa == 'o' || alpa == 'u' ||
			    alpa == 'A' || alpa == 'E' || alpa == 'I' || alpa == 'O' || alpa == 'U') {
			System.out.println("Vowel");
		}else {
			System.out.println("Consonant");
		}
	}else {
		System.out.println("Enter a correct character");
	}
}

}