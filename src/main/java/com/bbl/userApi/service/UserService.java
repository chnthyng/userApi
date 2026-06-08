package com.bbl.userApi.service;

import com.bbl.userApi.dto.UserRequest;
import com.bbl.userApi.exception.DuplicatedUserException;
import com.bbl.userApi.exception.UserNotFoundException;
import com.bbl.userApi.model.User;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final Map<Long, User> userStore = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong();

    @PostConstruct
    void initial() {
        save(new User(null, "Leanne Graham", "Bret", "Sincere@april.biz",
                "1-770-736-8031 x56442", "hildegard.org"));
        save(new User(null, "Ervin Howell", "Antonette", "Shanna@melissa.tv",
                "010-692-6593 x09125", "anastasia.net"));
        save(new User(null, "Clementine Bauch", "Samantha", "Nathan@yesenia.net",
                "1-463-123-4447", "ramiro.info"));
    }

    public List<User> findAll() {
        return new ArrayList<>(userStore.values());
    }

    public User findById(Long id) {
        User user = userStore.get(id);
        if(userStore == null){
            throw new UserNotFoundException(id);
        }
        return user;
    }

    public User create(UserRequest request) {
        ensureUnique(request.getUsername(), request.getEmail(), null);
        User user = new User(
                null,
                request.getName(),
                request.getUsername(),
                request.getEmail(),
                request.getPhone(),
                request.getWebsite()
        );
        return save(user);
    }

    public User update(Long id, UserRequest request) {
        User existing = findById(id);
        ensureUnique(request.getUsername(), request.getEmail(), id);
        existing.setName(request.getName());
        existing.setUsername(request.getUsername());
        existing.setEmail(request.getEmail());
        existing.setPhone(request.getPhone());
        existing.setWebsite(request.getWebsite());
        userStore.put(id, existing);
        return existing;
    }

    public void delete(Long id) {
        if (userStore.remove(id) == null) {
            throw new UserNotFoundException(id);
        }
    }

    private void ensureUnique(String username, String email, Long excludeId) {
        for (User existing : userStore.values()) {
            if (excludeId != null && existing.getId().equals(excludeId)) {
                continue;
            }
            if (username != null && username.equalsIgnoreCase(existing.getUsername())) {
                throw new DuplicatedUserException(existing.getId(),"username");
            }
            if (email != null && email.equalsIgnoreCase(existing.getEmail())) {
                throw new DuplicatedUserException(existing.getId(), "email");
            }
        }
    }

    private User save(User user) {
        long id = idSequence.incrementAndGet();
        user.setId(id);
        userStore.put(id, user);
        return user;
    }


}
