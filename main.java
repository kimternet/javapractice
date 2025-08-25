
import java.util.Arrays;
import java.util.Scanner;

/*
 * 
 */

 public class main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        System.out.println("북마크 관리 프로그램");

        while (true) {
            System.out.println("메뉴) 1)샘플 생성/출력 0)종료"); 
            System.out.println("> ");
            
            String sel = sc.nextLine().trim();

            if (sel.equals("0")) {
                System.out.println("프로그램을 종료합니다.");
                return;
            } else if (sel.equals("1")) {
                demoCreateAndPrint();
            } else {
                System.out.println("입력: " + sel);
        }
    }
}

private static void demoCreateAndPrint(){
    Bookmark b1 = new Bookmark (
        1,
        "GitHub",
        "https://github.com",
        Arrays.asList("code", "repo")
    );
    Bookmark b2 = new Bookmark(
        2,
        "Java Docs",
        "https://docs.oracle.com/javase/",
        Arrays.asList("java", "reference")
    );

    System.out.println("생성된 북마크:");
    System.out.println(b1);
    System.out.println(b2);
}
}