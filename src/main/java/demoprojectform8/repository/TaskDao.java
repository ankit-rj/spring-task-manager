package demoprojectform8.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import demoprojectform8.entity.TaskEntity;
import demoprojectform8.entity.UserEntity;

public interface TaskDao extends JpaRepository<TaskEntity, String> {
	List<TaskEntity> findByUserEntity(UserEntity userEntity);
}
