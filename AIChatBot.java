import java.util.Scanner;

public class AIChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input;

        System.out.println("===== Simple AI Assistant =====");
        System.out.println("Type 'bye' to exit.");
        
        while (true) {
            System.out.print("You: ");
            input = sc.nextLine().toLowerCase();

            if (input.contains("hello") || input.contains("hi")) {
                System.out.println("Assistant: Hello! How can I help you?");
            } else if (input.contains("how are you")) {
                System.out.println("Assistant: I'm doing great, thanks for asking! How about you?");
            } else if (input.contains("time")) {
                System.out.println("Assistant: Sorry, I can't tell the exact time now, but I can chat with you!");
            } else if (input.contains("name")) {
                System.out.println("Assistant: I am your friendly assistant.");
            } else if (input.contains("weather")) {
                System.out.println("Assistant: I can’t check live weather, but I hope it’s sunny where you are!");
            } else if (input.contains("joke")) {
                System.out.println("Assistant: Why don’t scientists trust atoms? Because they make up everything! 😄");
            } else if (input.contains("thanks") || input.contains("thank you")) {
                System.out.println("Assistant: You're welcome! Happy to help anytime.");
            } else if (input.contains("help")) {
                System.out.println("Assistant: Sure! You can ask me about greetings, my name, jokes, weather, or just chat casually.");
            } else if (input.equals("bye")) {
                System.out.println("Assistant: Goodbye! Have a nice day!");
                break;
            } else {
                System.out.println("Assistant: Sorry, I don't understand that.");
            }
        }
        sc.close();
    }
}
