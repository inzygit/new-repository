package  com.financialtracker.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.financialtracker.model.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
	
//	public Users findByname(String name);
	
	Optional<Users> findByEmail(String email);

	Optional<Users> findByName(String name);

	Optional<Users> findByNameOrEmailAndPassword(String name, String email, String password);

}
