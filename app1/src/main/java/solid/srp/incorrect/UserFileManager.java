package solid.srp.incorrect;
import java.io.FileWriter;
import java.io.IOException;
public class UserFileManager {
    public void writeDataToFile(User user) throws IOException {
       FileWriter fileWriter=new FileWriter(user.getUserName()+".txt");
        fileWriter.write("\n name is "+user.getUserName());
        fileWriter.write("\n id is "+user.getUserId());
        fileWriter.write("\n name is "+user.getSalary());

    }
    }

