package demo.exam2.repository.runner;

import demo.exam2.model.GameItem;
import demo.exam2.model.Rarity;
import demo.exam2.repository.GameItemRepository;
import demo.exam2.repository.RarityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RarityRepository rarityRepository;
    private final GameItemRepository gameItemRepository;

    @Override
    public void run(String... args) throws Exception {
        if (rarityRepository.count() == 0 && gameItemRepository.count() == 0) {
            Rarity immortal = Rarity.builder().name("Immortal").dropRate(0.6).build();
            Rarity legendary = Rarity.builder().name("Legendary").dropRate(11.0).build();
            Rarity covert = Rarity.builder().name("Covert").dropRate(50.0).build();

            rarityRepository.saveAll(Arrays.asList(immortal, legendary, covert));

            GameItem g1 = GameItem.builder().itemName("Áo Lửa").gameTitle("LoL").marketPrice(2150.0).dropDate(LocalDate.parse("2025-02-02")).itemImage("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSp0zKAXDIlUeJvk3X5Pmgi8XrZtmYvKoKDzw&s").isTradeable(true).rarity(immortal).build();
            GameItem g2 = GameItem.builder().itemName("Giáp máu").gameTitle("LoL").marketPrice(3150.0).dropDate(LocalDate.parse("2025-01-01")).itemImage("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSp0zKAXDIlUeJvk3X5Pmgi8XrZtmYvKoKDzw&s").isTradeable(true).rarity(legendary).build();
            GameItem g3 = GameItem.builder().itemName("Giáp vai").gameTitle("LoL").marketPrice(2330.0).dropDate(LocalDate.parse("2025-03-03")).itemImage("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSp0zKAXDIlUeJvk3X5Pmgi8XrZtmYvKoKDzw&s").isTradeable(true).rarity(covert).build();
            GameItem g4 = GameItem.builder().itemName("Vô cực").gameTitle("LoL").marketPrice(5150.0).dropDate(LocalDate.parse("2025-04-04")).itemImage("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSp0zKAXDIlUeJvk3X5Pmgi8XrZtmYvKoKDzw&s").isTradeable(true).rarity(immortal).build();
            GameItem g5 = GameItem.builder().itemName("Cuồng đao").gameTitle("LoL").marketPrice(2900.0).dropDate(LocalDate.parse("2025-05-05")).itemImage("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSp0zKAXDIlUeJvk3X5Pmgi8XrZtmYvKoKDzw&s").isTradeable(true).rarity(immortal).build();
            GameItem g6 = GameItem.builder().itemName("Bùa xanh").gameTitle("LoL").marketPrice(1350.0).dropDate(LocalDate.parse("2025-06-06")).itemImage("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSp0zKAXDIlUeJvk3X5Pmgi8XrZtmYvKoKDzw&s").isTradeable(true).rarity(immortal).build();

            gameItemRepository.saveAll(Arrays.asList(g1, g2, g3, g4, g5, g6));

            System.out.println("Data seeded successfully!");
        } else {
            System.out.println("Data already exists, skipping seeding.");
        }
    }
}
