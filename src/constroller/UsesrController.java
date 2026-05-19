package constroller;

import model.UserDao;
import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;
import model.service.Userservice;
import model.service.UserserviceIml;
import utils.APIResponseTemplate;

import java.time.LocalDate;
import java.util.List;

public class UsesrController {
    //create object userservice
    private final Userservice userservice = new UserserviceIml();
    static UserserviceIml userserviceIml = new UserserviceIml();
    private UserDao userDao =new UserDao();
    //createUser
    public APIResponseTemplate<UserResponseDto> createUser(CreateUserDto createUserDto) {
        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .message("Create user successfully 🤣😊")
                .data(userservice.createUser(createUserDto))
                .timeStamp(LocalDate.now())
                .build();
    }

    //getAllUsers
    public APIResponseTemplate<List<UserResponseDto>> getAllUsers(){
        return new APIResponseTemplate<>(
                200,
                "Get all successfully",
                LocalDate.now(),
                userservice.getAllUsers()
        );
    }
    //search
    public APIResponseTemplate<UserResponseDto> getUserByUuid(String uuid){
        return new APIResponseTemplate<>(
                200,
                "Search successfully",
                LocalDate.now(),
                userservice.getUserByUuid(uuid)
        );
    }

    public APIResponseTemplate<UserResponseDto> updateByUuid(String uuid, UpdateRequestDto updateRequestDto){
        return APIResponseTemplate.<UserResponseDto>builder()
                .status(200)
                .message("Update ")
                .data(userservice.updateUserByUuid(uuid,updateRequestDto))
                .timeStamp(LocalDate.now())
                .build();
    }
    public APIResponseTemplate<List<UserResponseDto>> searchUserByName(String name){
        return new APIResponseTemplate<>(
                200,
                "search by name successfully",
                LocalDate.now(),
                userservice.searchUserByName(name)
        );
    }

}
