package view;

import constroller.UsesrController;
import model.UserDao;
import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;
import model.service.UserserviceIml;
import utils.APIResponseTemplate;
import utils.UserNotFoundException;

import java.util.List;
import java.util.Scanner;

public class UI {
    private static final  UsesrController usesrController = new UsesrController();
    static UserserviceIml userserviceIml= new UserserviceIml();
    static UserDao userDao =new UserDao();
    private static final Scanner scanner = new Scanner(System.in);

    private static void thumbnail(){
        System.out.println("""
                ================ User management System ===============
                1. create User
                2. Search User by UUID
                3. Search User by name
                4. Delete User by UUID
                5. Update User by UUID
                6. List all Users
                0. Exit""");
    }
    private static int insertOption(){
        System.out.print("[+] Insert Your Option: ");
        return new Scanner(System.in).nextInt();
    }
    public static void getRendered() throws Exception{
        try{
            while (true){
                thumbnail();
                System.out.println("--");
                switch (insertOption()){
                    case 1->{
                        System.out.println("Create User");
                        System.out.print("Insert Name : ");
                        String name = new Scanner(System.in).nextLine();
                        System.out.print("Insert Email : ");
                        String email = new Scanner(System.in).nextLine();
                        System.out.print("Insert password : ");
                        String password = new Scanner(System.in).nextLine();

                        CreateUserDto createUserDto = new CreateUserDto(name,email,password);
                        APIResponseTemplate <UserResponseDto> createUser = usesrController.createUser(createUserDto);
                        System.out.println(createUser);
                    }
                    case 2 ->{
                        System.out.println("Search User by UUID");
                        System.out.print("Enter UUID: ");
                        String uuid = scanner.nextLine();
                        UserResponseDto user = userserviceIml.getUserByUuid(uuid);
                        System.out.println(user);
                    }
                    case 3 ->{
                        System.out.println("Search User By name");
                        System.out.println("Enter Name:");
                        String name = scanner.nextLine();
                        List<UserResponseDto> searchName = userserviceIml.searchUserByName(name);
                        System.out.println(searchName);
                    }
                    case 4 ->{
                        System.out.println("Delete User by UUID");
                        System.out.print("Enter UUID: ");
                        String uuid = scanner.nextLine();
                        userserviceIml.deleteUserByUuid(uuid);
                        System.out.println("Delete success"+uuid);
                    }
                    case 5 ->{
                        System.out.println("Update User by UUID");
                        System.out.print("Enter UUID of the User to update: ");
                        String uuid = scanner.nextLine();

                        System.out.println("Enter new name :");
                        String name = scanner.nextLine();
                        System.out.println("Enter new email :");
                        String email = scanner.nextLine();
                        System.out.println("Enter new password :");
                        String password = scanner.nextLine();

                        UpdateRequestDto updateRequestDto = new UpdateRequestDto(name, email, password);
                        APIResponseTemplate<UserResponseDto> response = usesrController.updateByUuid(uuid, updateRequestDto);
                        System.out.println(response);
                    }
                    case 6 ->{
                        System.out.println("List All of User 😘:");
//                    System.out.println(usesrController.getAllUsers());
                        TableView.display(userDao.findAll());
                    }
                    case 0 ->{
                        System.out.println("System closed...");
                        try{
                            Thread.sleep(200);
                            System.exit(0);
                        }catch (InterruptedException exception){
                            System.out.println(exception.getMessage());
                        }
                    }
                    default -> System.out.println("No Invalid Option");
                }
            }
        }catch (UserNotFoundException exception){
            throw new Exception("===== Please Input Option 1 to 6 and Option 0 for Exit program ======");
        }
    }

}
