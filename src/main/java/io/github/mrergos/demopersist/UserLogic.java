package io.github.mrergos.demopersist;

import io.github.mrergos.demopersist.entity.Address;
import io.github.mrergos.demopersist.entity.User;
import io.github.mrergos.demopersist.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class UserLogic implements CommandLineRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserLogic.class);

    public static final String USER_NAME = "Arnold Schwarzenegger";
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        testCreateUserAndAddress();

        userRepository.findAll().forEach(System.out::println);

        removeTwoAddrs();

//        testFindUserByName();
//        testQueryUsersNameOnly();
//
//        LOGGER.info("Finding user by name: {}", USER_NAME);
//        User user = userService.findByName("Ivan Ivanov");
//        LOGGER.info("User has been found. User: {}", user);

        userRepository.findAll().forEach(System.out::println);

//        userService.findAllAndPrintTheirGroups();
    }

    @Transactional
    public void removeTwoAddrs() {
        User user = userRepository.findById(1L).get();

        user.getAddresses().remove(0);
        user.getAddresses().remove(0);

        //userRepository.save(user);

        //user.getAddresses().get(0).setAddressLine("New Address Line");

    }

    private User createTestUser() {
        User user = new User();
        user.setName(USER_NAME);
        user.setEmail("arni@gmail.com");

        Address address = new Address();
        address.setAddressLine("Hollywood Blvd");

        Address address2 = new Address();
        address2.setAddressLine("Hollywood Blvd2");

        Address address3 = new Address();
        address3.setAddressLine("Hollywood Blvd3");

        Address address4 = new Address();
        address4.setAddressLine("Hollywood Blvd4");

//        UserProfile profile = new UserProfile();
//        profile.setBio("Bio of Arni");
//        profile.setTelegramId("123123");
//        profile.setPhoneNumber("555-555-555");

        user.getAddresses().add(address);
        user.getAddresses().add(address2);
        user.getAddresses().add(address3);
        user.getAddresses().add(address4);

//        user.setProfile(profile);
        // TODO: test if the following line is necessary
        address.setOwner(user);
        address2.setOwner(user);
        address3.setOwner(user);
        address4.setOwner(user);

        return user;
    }

    private void testCreateUserAndAddress() {
        User user = createTestUser();

        LOGGER.info("Creating user: {}", user);
        user = userRepository.save(user);
        LOGGER.info("User has been created: {}", user);
    }
}
