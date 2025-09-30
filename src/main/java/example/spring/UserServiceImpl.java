package example.spring;


import example.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import example.repository.UserJpaRepository;

import java.util.List;

@Transactional
@Service
public class UserServiceImpl implements UserService {

    private final UserJpaRepository userRepository;

    public UserServiceImpl(UserJpaRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public void saveUser(User user) {
        user.setId(null);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void updateUser(User user) {

        if (user.getId() == null) {
            throw new IllegalArgumentException("User ID cannot be null for update");
        }
        if (!userRepository.existsById(user.getId())) {
            throw new RuntimeException("User not found with id: " + user.getId());
        }
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
}
