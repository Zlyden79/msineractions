package ru.netology.userservice.repository;

import org.springframework.stereotype.Repository;
import ru.netology.userservice.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UsersRepository {
    private final Map<Integer, User> userRepository = new ConcurrentHashMap<>();

    public UsersRepository() {
        repoInit();
    }

    public Optional<User> getUserById(int id) {
        return Optional.ofNullable(userRepository.get(id));
    }

    public List<User> getAllUsers(){
        return new ArrayList<>(userRepository.values());
    }

    private void repoInit() {
        User user1 = new User(1, "Григорий", "Панин", "г.Уфа, ул.Ленина 114", "+79173498765", "g.panin@xuyandex.org");
        User user2 = new User(2, "Александр", "Хмелевский", "г.Уфа, ул.Ленина 114", "+79173498764", "a.xmelefsky@xuyandex.org");
        User user3 = new User(3, "Артём", "Набиев", "г.Уфа, ул.Ленина 114", "+79173498762", "a.nabiyev@xuyandex.org");
        userRepository.put(1, user1);
        userRepository.put(2, user2);
        userRepository.put(3, user3);

    }
}

