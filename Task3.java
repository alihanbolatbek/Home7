import java.util.ArrayList;
import java.util.List;

interface Mediator {
    void sendMessage(String message, User sender);
    void sendPrivateMessage(String message, User sender, String receiverName);
    void addUser(User user);
}

class ChatRoom implements Mediator {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void sendMessage(String message, User sender) {
        for (User user : users) {
            if (user != sender) {
                user.receive(sender.name + ": " + message);
            }
        }
    }

    public void sendPrivateMessage(String message, User sender, String receiverName) {
        for (User user : users) {
            if (user.name.equalsIgnoreCase(receiverName)) {
                user.receive("(Личное от " + sender.name + "): " + message);
                return;
            }
        }
        System.out.println("Пользователь " + receiverName + " не найден.");
    }
}

abstract class User {
    protected Mediator mediator;
    protected String name;

    public User(Mediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    public abstract void send(String message);
    public abstract void sendPrivate(String message, String to);
    public abstract void receive(String message);
}

class ChatUser extends User {
    public ChatUser(Mediator mediator, String name) {
        super(mediator, name);
    }

    public void send(String message) {
        System.out.println(name + " отправил: " + message);
        mediator.sendMessage(message, this);
    }

    public void sendPrivate(String message, String to) {
        System.out.println(name + " отправил личное сообщение " + to + ": " + message);
        mediator.sendPrivateMessage(message, this, to);
    }

    public void receive(String message) {
        System.out.println(name + " получил: " + message);
    }
}

public class Task3 {
    public static void main(String[] args) {
        ChatRoom chat = new ChatRoom();

        User user1 = new ChatUser(chat, "Али");
        User user2 = new ChatUser(chat, "Бота");
        User user3 = new ChatUser(chat, "Дана");

        chat.addUser(user1);
        chat.addUser(user2);
        chat.addUser(user3);

        user1.send("Привет всем!");
        user2.sendPrivate("Как дела?", "Али");
        user3.sendPrivate("Ты где?", "Бота");
        user1.sendPrivate("Я в библиотеке", "Дана");
    }
}
