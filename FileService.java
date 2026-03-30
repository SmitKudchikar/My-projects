package PasswordManager;

import java.io.*;
import java.util.ArrayList;

public class FileService {

    private static final String FILE_NAME = "credentials.dat";

    public static void saveCredentials(ArrayList<Credential> list) throws Exception {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
        oos.writeObject(list);
        oos.close();
    }

    public static ArrayList<Credential> loadCredentials() throws Exception {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME));
        ArrayList<Credential> list = (ArrayList<Credential>) ois.readObject();
        ois.close();

        return list;
    }
}