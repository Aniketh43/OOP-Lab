package Strings;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept student's email address
        System.out.print("Enter student email address: ");
        String rawEmail = sc.nextLine();

        // Trimmed version used for accurate extraction and domain checks
        String email = rawEmail.trim();

        // Validate presence of '@' before extracting username/domain
        int atIndex = email.indexOf('@');
        if (atIndex == -1 || atIndex == 0 || atIndex == email.length() - 1) {
            System.out.println("Invalid email format! Must contain '@' with username and domain.");
            sc.close();
            return;
        }

        System.out.println("\n================ STRING OPERATIONS ================");

        // 1. Determine and display the length of the email address
        System.out.println("1. Length of entered email : " + rawEmail.length());

        // 2. Extract and display the username (before @)
        String username = email.substring(0, atIndex);
        System.out.println("2. Extracted Username      : " + username);

        // 3. Extract domain (after @) and compare with "bmsce.ac.in"
        String domain = email.substring(atIndex + 1);
        System.out.println("3. Extracted Domain        : " + domain);
        if (domain.equalsIgnoreCase("bmsce.ac.in")) {
            System.out.println("   Institution Verification: Valid BMSCE email address.");
        } else {
            System.out.println("   Institution Verification: Does NOT belong to bmsce.ac.in.");
        }

        // 4. Convert complete email address to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("4. Lowercase Email         : " + lowerEmail);

        // 5. Check whether the email starts with a given prefix
        System.out.print("\nEnter a prefix to check (e.g., registration/USN prefix): ");
        String prefix = sc.nextLine();
        if (email.startsWith(prefix)) {
            System.out.println("5. Prefix Check            : Yes, email starts with \"" + prefix + "\".");
        } else {
            System.out.println("5. Prefix Check            : No, email does not start with \"" + prefix + "\".");
        }

        // 6. Check whether the email ends with "bmsce.ac.in"
        boolean endsWithValidDomain = lowerEmail.endsWith("bmsce.ac.in");
        System.out.println("6. Ends with 'bmsce.ac.in' : " + endsWithValidDomain);

        // 7. Replace "bmsce.ac.in" with "cse.bmsce.ac.in"
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. Updated Department Email: " + updatedEmail);

        // 8. Check whether the email contains a specific character or sequence
        System.out.print("\nEnter a character or sequence to search (e.g., cse, 2025): ");
        String sequence = sc.nextLine();
        boolean containsSeq = email.contains(sequence);
        System.out.println("8. Contains \"" + sequence + "\"         : " + containsSeq);

        // 9. Remove leading or trailing spaces using trim()
        String trimmedEmail = rawEmail.trim();
        System.out.println(
                "9. Trimmed Email           : \"" + trimmedEmail + "\" (Length: " + trimmedEmail.length() + ")");

        // 10. Compare two email addresses ignoring case differences
        System.out.print("\nEnter second email address to compare: ");
        String secondEmail = sc.nextLine().trim();
        if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Email Comparison       : Both email addresses are IDENTICAL (ignoring case).");
        } else {
            System.out.println("10. Email Comparison       : The email addresses are DIFFERENT.");
        }

        sc.close();
    }
}
