
import model.UserDao;
import view.TableView;
import view.UI;

public class Main {
    private static final UserDao userDao = new UserDao();
   public static void main() throws Exception {
        UI.getRendered();
       TableView.display(userDao.findAll());

       //test connection
//       String username = "postgres";
//       String password = "1234";
//       String url ="jdbc:postgresql://localhost:5432/user_db";
//       try(Connection connection=DriverManager.getConnection(
//               url,
//               username,
//               password
//       )){
//           String sql = "SELECT * FROM users";
//
//           System.out.println("Connection database succesfully :");
//       }catch (Exception exception){
//           System.out.println("connecttion fail");
//       }
    }
}
