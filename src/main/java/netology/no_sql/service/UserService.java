package netology.no_sql.service;

import lombok.RequiredArgsConstructor;
import netology.no_sql.model.User;
import netology.no_sql.repository.UserRepository;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final MongoTemplate mongoTemplate;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User getUser(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public User getUserName(String name) {
        return userRepository.findByName(name);
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public void updateUser(String name, int age) {
        Update update = new Update().set("age", age);
        mongoTemplate.updateFirst(query(where("name").is(name)), update, User.class);
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}
