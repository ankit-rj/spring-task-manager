package demoprojectform8.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import demoprojectform8.entity.UserEntity;

public interface UserDao extends JpaRepository<UserEntity, String> {
	UserEntity findByName( String username);
}
