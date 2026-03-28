import java.util.Scanner;

public class TestBinaryConverter {

    public static int bin2Dec(String binaryString) throws BinaryFormatException {
        int decimal = 0;

        for (int i = 0; i < binaryString.length(); i++) {
            char ch = binaryString.charAt(i);

            if (ch != '0' && ch != '1') {
                throw new BinaryFormatException("Invalid binary string: " + binaryString);
            }

            decimal = decimal * 2 + (ch - '0');
        }

        return decimal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        String binaryString = input.nextLine();

        try {
            int result = bin2Dec(binaryString);
            System.out.println("Decimal value: " + result);
        } catch (BinaryFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }

        input.close();
    }
}
