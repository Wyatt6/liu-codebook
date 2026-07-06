package top.liuweiming.codebook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import top.liuweiming.codebook.entity.Code;

/**
 * @author WyattLau
 */
public interface CodeRepository extends JpaRepository<Code, Long> {
}
