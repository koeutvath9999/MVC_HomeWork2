package mapper;

import model.User;
import model.dto.CreateUserDto;
import model.dto.UserResponseDto;

import java.util.Random;
import java.util.UUID;

public class UserMapper {

    //convert from createUserdata to User
    public User fromCreateUserDatoToUser(CreateUserDto createUserDto){
        return new User(new Random().nextInt(99999),
                UUID.randomUUID().toString(),
                createUserDto.name(), createUserDto.email(),
                createUserDto.password(),"https://img.magnific.com/free-vector/blue-circle-with-white-user_78370-4707.jpg?semt=ais_hybrid&w=740&q=80");
    }

    //convert from User to UserResponseDto
    public UserResponseDto fromUserToUserResponseDto(User user){
        return new UserResponseDto(user.getUuid(),
                user.getName(),
                user.getEmail(),
                user.getProfile());
    }
}