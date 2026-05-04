package demo.exam2.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "game_items")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @Builder
public class GameItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "item_name")
    private String itemName;

    @Column(name = "game_title")
    private String gameTitle;

    @Column(name = "market_price")
    private Double marketPrice;

    @Column(name = "drop_date")
    private LocalDate dropDate;

    @Column(name = "item_image")
    private String itemImage;

    @Column(name = "is_tradeable")
    private Boolean isTradeable;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rarity_id")
    private Rarity rarity;
}