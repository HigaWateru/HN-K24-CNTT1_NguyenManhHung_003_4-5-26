package demo.exam2.specification;

import demo.exam2.model.GameItem;
import demo.exam2.model.Rarity;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public class GameItemSpecification {

    public static Specification<GameItem> hasName(String name) {
        return (root, query, criteriaBuilder) -> {
            if (!StringUtils.hasText(name)) return null;
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("itemName")), "%" + name.toLowerCase() + "%");
        };
    }

    public static Specification<GameItem> hasRarity(Long rarityId) {
        return (root, query, criteriaBuilder) -> {
            if (rarityId == null) return null;
            Join<GameItem, Rarity> rarityJoin = root.join("rarity", JoinType.INNER);
            return criteriaBuilder.equal(rarityJoin.get("id"), rarityId);
        };
    }
}
