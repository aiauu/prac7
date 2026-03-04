import java.util.*;

public class прак7 {

    interface Command {
        void execute();
        void undo();
    }

    static class Light {
        void on(){ System.out.println("Light ON"); }
        void off(){ System.out.println("Light OFF"); }
    }

    static class LightOn implements Command {
        Light light;
        LightOn(Light l){ light = l; }
        public void execute(){ light.on(); }
        public void undo(){ light.off(); }
    }

    static class Remote {
        Stack<Command> history = new Stack<>();

        void press(Command c){
            c.execute();
            history.push(c);
        }

        void undo(){
            if(!history.isEmpty())
                history.pop().undo();
        }
    }

    static abstract class Report {

        public final void generate(){
            getData();
            format();
            save();
        }

        void getData(){
            System.out.println("Getting data...");
        }

        abstract void format();

        void save(){
            System.out.println("Saving report...");
        }
    }

    static class PdfReport extends Report {
        void format(){
            System.out.println("Formatting PDF");
        }
    }

    interface Mediator {
        void send(String msg, User sender);
        void addUser(User user);
    }

    static class ChatMediator implements Mediator {
        List<User> users = new ArrayList<>();

        public void addUser(User user){
            users.add(user);
        }

        public void send(String msg, User sender){
            for(User u : users)
                if(u != sender)
                    u.receive(msg);
        }
    }

    static abstract class User {
        Mediator mediator;
        String name;

        User(Mediator m, String n){
            mediator = m;
            name = n;
        }

        abstract void send(String msg);
        abstract void receive(String msg);
    }

    static class ChatUser extends User {

        ChatUser(Mediator m, String n){
            super(m,n);
        }

        void send(String msg){
            System.out.println(name + " sends: " + msg);
            mediator.send(msg,this);
        }

        void receive(String msg){
            System.out.println(name + " received: " + msg);
        }
    }

    public static void main(String[] args) {

        System.out.println("=== COMMAND ===");
        Light light = new Light();
        Command lightOn = new LightOn(light);
        Remote remote = new Remote();
        remote.press(lightOn);
        remote.undo();

        System.out.println("\n=== TEMPLATE METHOD ===");
        Report report = new PdfReport();
        report.generate();

        System.out.println("\n=== MEDIATOR ===");
        Mediator chat = new ChatMediator();
        User u1 = new ChatUser(chat,"Aruzhan");
        User u2 = new ChatUser(chat,"Aidoss");
        chat.addUser(u1);
        chat.addUser(u2);
        u1.send("Hello!");
    }
}