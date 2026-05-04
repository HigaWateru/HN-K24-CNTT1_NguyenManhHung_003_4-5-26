package demo.exam2.repository;

import demo.exam2.model.GameItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameItemRepository extends JpaRepository<GameItem, Long>, JpaSpecificationExecutor<GameItem> {
    Page<GameItem> findAll(Specification<GameItem> spec, Pageable pageable);
}
