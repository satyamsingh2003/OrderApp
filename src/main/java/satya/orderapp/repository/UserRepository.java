package satya.orderapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import satya.orderapp.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

}
