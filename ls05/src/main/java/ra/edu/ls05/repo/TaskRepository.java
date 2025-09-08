package ra.edu.ls05.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ls05.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
