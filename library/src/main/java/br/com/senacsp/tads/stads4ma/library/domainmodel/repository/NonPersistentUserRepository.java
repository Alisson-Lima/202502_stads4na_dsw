package br.com.senacsp.tads.stads4ma.library.domainmodel.repository;

import br.com.senacsp.tads.stads4ma.library.domainmodel.User;
import com.github.javafaker.Faker;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class NonPersistentUserRepository implements UserRepositoryOld<User, UUID> {

    private final Set<User> interalData = new HashSet<>();

    public NonPersistentUserRepository(){
        Faker faker = new Faker();
        for( int i = 0; i < 10; i++ ){
            User user = new User(
                    UUID.randomUUID(),
                    faker.name().fullName(),
                    faker.internet().emailAddress(),
                    faker.internet().password()
            );
            System.out.println(user);
            this.interalData.add(user);
        }
    }

    @Override
    public List<User> findAll() {
        return this.interalData.stream().toList();
    }

    @Override
    public User findById(UUID id) {
        System.out.println("verificando " + id);
        System.out.println(this.interalData);

        return this.interalData.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean removeById(UUID id) {
//        return false;
        if(this.existsById(id)){
            User u = this.findById(id);
            this.interalData.remove(u);
        }
        return false;
    }

    @Override
    public User create(User user) {
        this.interalData.add(user);
        return user;
    }

    @Override
    public User update(User databaseUser) {
        this.interalData.add(databaseUser);
        return databaseUser;
    }

    public boolean existsById(UUID id) {
        return this.interalData.contains(id);
    }
}
