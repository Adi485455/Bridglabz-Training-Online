import java.util.Scanner;

public class AccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Permission Code: ");
        int code = sc.nextInt();

        boolean canView = (code & 1) != 0;
        boolean canEdit = (code & 2) != 0;
        boolean canDelete = (code & 4) != 0;

        System.out.println("Code " + code + " -> View: " + (canView ? "Yes" : "No")
                + " | Edit: " + (canEdit ? "Yes" : "No")
                + " | Delete: " + (canDelete ? "Yes" : "No"));

        sc.close();
    }
}