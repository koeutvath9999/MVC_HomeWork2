package model.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import mapper.UserMapper;
import model.User;
import model.UserDao;
import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor

public class UserserviceIml implements Userservice{

    //create object UserDao for process to database
    private final UserDao userDao = new UserDao();

    //create object UserMapper for map from CreateUserDto to user
    private final UserMapper userMapper = new UserMapper();

    //createUser and mapping from CreateUserDto to user
    @Override
    public UserResponseDto createUser(CreateUserDto createUserDto) {

        //create user and map from CreateUserDto to user
        User user = userMapper.fromCreateUserDatoToUser(createUserDto);
        userDao.save(user);

        //map from User to UserRespone
        UserResponseDto userResponseDto = userMapper.fromUserToUserResponseDto(user);
        return userResponseDto;
    }

    //getAllUsers
    @Override
    public List<UserResponseDto> getAllUsers() {
        //using map to converto object of user to UserresonseDto

//        List<User> users = userDao.findAll();
//        List<UserResponseDto> userResponseDtos = new ArrayList<>();
//        for(User user: users){
//            UserResponseDto userResponseDto =new UserResponseDto(
//                    user.getUuid(),user.getName(),user.getEmail(),user.getProfile()
//            );
//            userResponseDtos.add(userResponseDto);
//        }

        return userDao.findAll().stream()
                .map(userMapper::fromUserToUserResponseDto).toList();
    }

    //getUserByUuid
    @Override
    public UserResponseDto getUserByUuid(String uuid) {
        User user = userDao.findAll()
                .stream().filter(u->u.getUuid().equals(uuid))
                .findFirst().get();
        return userMapper.fromUserToUserResponseDto(user);
    }

    //updateUserByUuid
    @Override
    public UserResponseDto updateUserByUuid(String uuid, UpdateRequestDto updateRequestDto) {
        // Find the actual User object (not UserResponseDto)
        User user = userDao.findAll()
                .stream()
                .filter(u -> u.getUuid().equals(uuid))
                .findFirst()
                .get();
        // Update only non-empty fields
        if (!updateRequestDto.name().isEmpty()) {
            user.setName(updateRequestDto.name());
        }
        if (!updateRequestDto.email().isEmpty()) {
            user.setEmail(updateRequestDto.email());
        }
        if (!updateRequestDto.password().isEmpty()) {
            user.setPassword(updateRequestDto.password());
        }
        userDao.update(user);
        return userMapper.fromUserToUserResponseDto(user);
    }

    //deleteUserByUuid
    @Override
    public int deleteUserByUuid(String uuid) {
        User user = userDao.findAll()
                .stream()
                .filter(u->u.getUuid().equals(uuid))
                .findFirst().get();
        userDao.remove(user);
        return 1;
    }
    //searchUserByName
    @Override
    public List<UserResponseDto> searchUserByName(String name) {
        return userDao.findAll()
                .stream()
                .filter(u->u.getName().contains(name))
                .map(u->userMapper.fromUserToUserResponseDto(u))
                .collect(Collectors.toList());
    }
}
