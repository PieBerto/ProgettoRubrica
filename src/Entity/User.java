package Entity;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class User {
    private final String id;
    private final String password;
    private static final File file = new File("login_info.txt");
    private static final List<User> users = new ArrayList<>();

    static{
        load();
    }

    public User(String id, String password){
        this.id = id;
        this.password = password;
    }

    private static void load(){
        try(Scanner scanner = new Scanner(file)){
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] split = line.split(";");
                users.add(new User(split[0],split[1]));
            }
        }catch(java.io.FileNotFoundException e){
            System.out.println("File not found exception:" + e);
        }
    }

    public static boolean checkUser(String id, String pw){
        Optional<User> opt = users.stream().filter(u -> u.id.equals(id) && u.password.equals(pw)).findFirst();
        return opt.isPresent();
    }
}


