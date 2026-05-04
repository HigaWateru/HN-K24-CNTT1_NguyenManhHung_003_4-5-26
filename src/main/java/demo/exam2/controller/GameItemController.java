package demo.exam2.controller;

import demo.exam2.dto.GameItemDto;
import demo.exam2.model.GameItem;
import demo.exam2.model.Rarity;
import demo.exam2.repository.GameItemRepository;
import demo.exam2.repository.RarityRepository;
import demo.exam2.service.UploadService;
import demo.exam2.specification.GameItemSpecification;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/game-items")
@RequiredArgsConstructor
public class GameItemController {

    private final RarityRepository rarityRepository;
    private final GameItemRepository gameItemRepository;
    private final UploadService uploadService;

    @ModelAttribute("rarities")
    public List<Rarity> getRarities() {
        return rarityRepository.findAll();
    }

    @GetMapping
    public String listItems(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "5") int size,
                            @RequestParam(required = false) String keyword,
                            @RequestParam(required = false) Long rarityId,
                            Model model) {
        if (page < 0) page = 0;
        if (size <= 0) size = 5;

        Pageable pageable = PageRequest.of(page, size);
        Specification<GameItem> spec = Specification.where(GameItemSpecification.hasName(keyword))
                .and(GameItemSpecification.hasRarity(rarityId));
        Page<GameItem> gameItemPage = gameItemRepository.findAll(spec, pageable);

        if (page >= gameItemPage.getTotalPages() && gameItemPage.getTotalPages() > 0) {
            return "redirect:/game-items?page=" + (gameItemPage.getTotalPages() - 1)
                    + "&size=" + size
                    + "&keyword=" + (keyword != null ? keyword : "")
                    + "&rarityId=" + (rarityId != null ? rarityId : "");
        }

        model.addAttribute("gameitems", gameItemPage.getContent());
        model.addAttribute("gameItemPage", gameItemPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", gameItemPage.getTotalPages());
        model.addAttribute("totalItems", gameItemPage.getTotalElements());
        model.addAttribute("size", size);
        model.addAttribute("keyword", keyword);
        model.addAttribute("rarityId", rarityId);

        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("gameItemDto", new GameItemDto());
        return "form";
    }

    @PostMapping("/add")
    public String addItem(@Valid @ModelAttribute("gameItemDto") GameItemDto gameItemDto,
                          BindingResult result,
                          @RequestParam("file") MultipartFile file) {
        if (result.hasErrors()) return "form";

        Rarity rarity = findRarity(gameItemDto.getRarityId());
        String imageUrl = file != null && !file.isEmpty() ? uploadService.upload(file) : gameItemDto.getItemImage();

        GameItem gameItem = GameItem.builder()
                .itemName(gameItemDto.getItemName())
                .gameTitle(gameItemDto.getGameTitle())
                .marketPrice(gameItemDto.getMarketPrice())
                .dropDate(LocalDate.parse(gameItemDto.getDropDate()))
                .itemImage(imageUrl)
                .isTradeable(gameItemDto.getIsTradeable())
                .rarity(rarity)
                .build();

        gameItemRepository.save(gameItem);
        return "redirect:/game-items";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        GameItem gameItem = gameItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid game item id: " + id));
        GameItemDto gameItemDto = GameItemDto.builder()
                .itemName(gameItem.getItemName())
                .gameTitle(gameItem.getGameTitle())
                .marketPrice(gameItem.getMarketPrice())
                .dropDate(String.valueOf(gameItem.getDropDate()))
                .itemImage(gameItem.getItemImage())
                .isTradeable(gameItem.getIsTradeable())
                .rarityId(gameItem.getRarity() != null ? gameItem.getRarity().getId() : null)
                .build();

        model.addAttribute("gameItemDto", gameItemDto);
        model.addAttribute("gameItemId", id);
        return "form";
    }

    @PostMapping("/edit/{id}")
    public String editItem(@PathVariable Long id,
                           @Valid @ModelAttribute("gameItemDto") GameItemDto gameItemDto,
                           BindingResult result,
                           @RequestParam("file") MultipartFile file,
                           Model model) {
        if (result.hasErrors()) {
            model.addAttribute("gameItemId", id);
            return "form";
        }

        GameItem gameItem = gameItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid game item id: " + id));
        Rarity rarity = findRarity(gameItemDto.getRarityId());
        String imageUrl = file != null && !file.isEmpty() ? uploadService.upload(file) : gameItemDto.getItemImage();

        gameItem.setItemName(gameItemDto.getItemName());
        gameItem.setGameTitle(gameItemDto.getGameTitle());
        gameItem.setMarketPrice(gameItemDto.getMarketPrice());
        gameItem.setDropDate(LocalDate.parse(gameItemDto.getDropDate()));
        gameItem.setItemImage(imageUrl);
        gameItem.setIsTradeable(gameItemDto.getIsTradeable());
        gameItem.setRarity(rarity);

        gameItemRepository.save(gameItem);
        return "redirect:/game-items";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            gameItemRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Đã xóa vật phẩm thành công.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi khi xóa vật phẩm: " + e.getMessage());
        }
        return "redirect:/game-items";
    }

    private Rarity findRarity(Long rarityId) {
        if (rarityId == null) return null;
        return rarityRepository.findById(rarityId).orElse(null);
    }
}
