import java.util.HashMap;
import java.util.Scanner;
import java.util.Random;

class ChatBot {
    String botName;
    HashMap<String, String> responses;
    HashMap<String, String[]> keywordResponses;
    Random random;
    String[] defaultResponses;
    String[] greetings;
    String[] farewells;

    ChatBot(String botName) {
        this.botName = botName;
        this.responses = new HashMap<>();
        this.keywordResponses = new HashMap<>();
        this.random = new Random();
        initializeResponses();
    }

    void initializeResponses() {
        responses.put("hello", "Hello there! How can I help you today?");
        responses.put("hi", "Hi! Nice to meet you. What can I do for you?");
        responses.put("how are you", "I'm just a bot, but I'm functioning at 100%! How about you?");
        responses.put("what is your name", "My name is " + botName + ", your virtual assistant.");
        responses.put("who made you", "I was built using Java by a talented developer!");
        responses.put("what can you do", "I can answer questions, chat with you, tell jokes, and help with basic info!");
        responses.put("help", "Sure! You can ask me about: my name, time, jokes, weather, or just chat.");
        responses.put("time", "I don't have a real-time clock, but you can check your system time!");
        responses.put("date", "I can't check the live date, but your device knows it!");
        responses.put("thank you", "You're very welcome! Happy to help.");
        responses.put("thanks", "No problem at all!");
        responses.put("bye", "Goodbye! Have a wonderful day!");

        keywordResponses.put("joke", new String[]{
            "Why do Java developers wear glasses? Because they don't C#!",
            "I told my computer I needed a break, and now it won't stop sending me Kit-Kats.",
            "Why do programmers prefer dark mode? Because light attracts bugs!",
            "A SQL query walks into a bar, walks up to two tables and asks... 'Can I join you?'"
        });

        keywordResponses.put("weather", new String[]{
            "I can't check live weather, but I hope it's sunny where you are!",
            "You might want to check a weather app for accurate forecasts!",
            "Whatever the weather, I hope you're having a great day!"
        });

        keywordResponses.put("java", new String[]{
            "Java is a powerful, object-oriented programming language!",
            "Write once, run anywhere - that's the Java motto!",
            "Java is used in Android, web, enterprise, and so much more."
        });

        keywordResponses.put("code", new String[]{
            "Coding is like magic - you write spells (code) and machines obey!",
            "Keep coding! Practice makes perfect.",
            "Debugging is like being a detective in a crime movie where you are also the murderer."
        });

        keywordResponses.put("love", new String[]{
            "Love is a beautiful thing! Even bots appreciate kindness.",
            "Spread love and positivity wherever you go!",
            "All you need is love... and maybe some good code!"
        });

        defaultResponses = new String[]{
            "I'm not sure I understand. Could you rephrase that?",
            "Interesting! Tell me more about that.",
            "Hmm, I don't have an answer for that yet. Try asking about jokes, Java, or help!",
            "I'm still learning! Can you ask something else?",
            "That's beyond my current knowledge. Want to talk about something else?"
        };

        greetings = new String[]{"Hello!", "Hi there!", "Hey! Welcome!", "Greetings!"};
        farewells = new String[]{"Goodbye!", "See you later!", "Take care!", "Bye! Come back soon!"};
    }

    String processInput(String input) {
        input = input.toLowerCase().trim();

        if (responses.containsKey(input)) {
            return responses.get(input);
        }

        if (input.contains("bye") || input.contains("goodbye") || input.contains("see you")) {
            return farewells[random.nextInt(farewells.length)];
        }

        if (input.contains("hello") || input.contains("hi ") || input.equals("hi") || input.contains("hey")) {
            return greetings[random.nextInt(greetings.length)];
        }

        for (String keyword : keywordResponses.keySet()) {
            if (input.contains(keyword)) {
                String[] possible = keywordResponses.get(keyword);
                return possible[random.nextInt(possible.length)];
            }
        }

        return defaultResponses[random.nextInt(defaultResponses.length)];
    }
}

public class AIChatbot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ChatBot bot = new ChatBot("AlphaBot");

        System.out.println("========================================");
        System.out.println("  Welcome to AlphaBot - AI Chatbot");
        System.out.println("========================================");
        System.out.println("Type 'bye' or 'exit' to end the conversation.");
        System.out.println("Bot: Hello! I'm AlphaBot. How can I assist you today?");

        while (true) {
            System.out.print("\\nYou: ");
            String userInput = sc.nextLine();

            if (userInput.equalsIgnoreCase("exit") || userInput.equalsIgnoreCase("quit")) {
                System.out.println("Bot: " + bot.processInput("bye"));
                break;
            }

            String response = bot.processInput(userInput);
            System.out.println("Bot: " + response);

            if (userInput.toLowerCase().contains("bye") || userInput.toLowerCase().contains("goodbye")) {
                break;
            }
        }

        System.out.println("\\n=== Chat Ended ===");
        sc.close();
    }
}