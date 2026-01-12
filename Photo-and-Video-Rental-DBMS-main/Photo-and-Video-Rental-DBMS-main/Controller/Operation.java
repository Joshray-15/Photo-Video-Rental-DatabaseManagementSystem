package Controller;

import java.util.Scanner;
import Model.Database;
import Model.User;

public interface Operation {
    public void operation(Database database, Scanner s, User user);
}
