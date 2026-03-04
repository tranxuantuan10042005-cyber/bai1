package data;

import business.User;
import java.io.*;

public class UserDB {

    public static void insert(User user) {

        try {
            String filePath = "C:/path-to-project/web/WEB-INF/EmailList.txt";
            FileWriter fw = new FileWriter(filePath, true);
            PrintWriter out = new PrintWriter(fw);

            out.println(user.getEmail() + "|" +
                        user.getFirstName() + "|" +
                        user.getLastName() + "|" +
                        user.getMusic());

            out.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}