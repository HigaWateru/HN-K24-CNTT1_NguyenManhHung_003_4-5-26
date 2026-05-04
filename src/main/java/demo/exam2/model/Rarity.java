package demo.exam2.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Table(name = "rarities")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @Builder
public class Rarity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "drop_rate")
    private Double dropRate;

    @OneToMany(mappedBy = "rarity", fetch = FetchType.LAZY)
    private List<GameItem> gameItems;
}
