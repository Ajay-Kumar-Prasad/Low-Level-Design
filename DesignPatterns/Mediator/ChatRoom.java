import java.util.ArrayList;
import java.util.List;

class ChatRoom implements ChatMediator {

    private List<User> users = new ArrayList<>();

    @Override
    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(String message, User sender) {

        for (User user : users) {

            // Don't send the message back to sender
            if (user != sender) {
                user.receiveMessage(message, sender.getName());
            }
        }
    }
}

// The ChatRoom maintains a list of users.