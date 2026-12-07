class ChatUser extends User {

    public ChatUser(ChatMediator mediator, String name) {
        super(mediator, name);
    }

    @Override
    public void sendMessage(String message) {

        System.out.println(name + " sends: " + message);

        mediator.sendMessage(message, this);
    }

    @Override
    public void receiveMessage(String message, String sender) {

        System.out.println(
            name + " received from " + sender + ": " + message
        );
    }
}
// It delegates communication to the mediator.