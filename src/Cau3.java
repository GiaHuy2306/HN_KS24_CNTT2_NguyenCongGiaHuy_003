import java.util.Scanner;
import java.util.Stack;

public class Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào một chuỗi dấu ngoặc: ");
        String input = sc.nextLine();

        if (input == "") {
            System.out.println("Chuỗi rỗng");
        }

        String[] inputs = input.split("");

        Stack<String> stack = new Stack<String>();

        for (int i = 0; i < inputs.length; i++) {
            stack.push(inputs[i]);
        }

        for (int i = 0; i < stack.size() / 2; i++) {
            for (int j = stack.size() / 2; j >= 0; j--) {
                if (stack.peek().equals(stack.peek())) {
                    stack.pop();
                }
            }
        }
        if (stack.isEmpty()) {
            System.out.println(true);
        }else {
            System.out.println(false);
        }

        // ({[]})
        // ([)]

    }
}
