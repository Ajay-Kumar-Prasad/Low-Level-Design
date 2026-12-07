public class Main {

    public static void main(String[] args) {

        ChatMediator chatRoom = new ChatRoom();

        User ajay = new ChatUser(chatRoom, "Ajay");
        User rahul = new ChatUser(chatRoom, "Rahul");
        User aman = new ChatUser(chatRoom, "Aman");

        chatRoom.addUser(ajay);
        chatRoom.addUser(rahul);
        chatRoom.addUser(aman);

        ajay.sendMessage("Hello everyone!");

        System.out.println();

        rahul.sendMessage("Hello Ajay!");
    }
}