package solid.srp.incorrect;
import java.io.IOException;
public class UserMain {
    public static void main(String[] args) {

       try {
           User u=new User(1001,"Kumari",12345.61f);
           // u.writeDataToFile(u);
           UserFileManager manager=new UserFileManager();
           manager.writeDataToFile(u);
           System.out.println("user data\n\t id " + u.getUserId() + "\n\t name " + u.getUserName()
                    + "\n\t salary " + u.getSalary());
            System.out.println("data written to the file");
        }
        catch (Exception e){//IOException
            System.out.println("error "+e.getMessage());
      }

    }
}
