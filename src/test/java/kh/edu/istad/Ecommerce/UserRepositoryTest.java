
package kh.edu.istad.Ecommerce;

import kh.edu.istad.Ecommerce.model.User;
import kh.edu.istad.Ecommerce.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByFullNameStartsWith() {

        String search = "c";

        List<User> users =
                userRepository.findByFullNameStartsWithIgnoreCase(search);

        users.forEach(user -> {
            System.out.println("Found user: " + user.getFullName());
            System.out.println("----------------------------------");
        });
    }

    @Test
    void testFindByFullNameContains() {

        String search = "e";

        List<User> users =
                userRepository.findByFullNameContainsIgnoreCase(search);

        users.forEach(user -> {
            System.out.println("Found user: " + user.getFullName());
            System.out.println("----------------------------------");
        });
    }
}
