package demo.exam2.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @Builder
public class GameItemDto {
    @NotBlank
    private String itemName;

    @NotBlank
    private String gameTitle;

    @NotNull
    private Double marketPrice;

    @NotNull
    private String dropDate;

    private String itemImage;

    @NotNull
    private Boolean isTradeable;

    private Long rarityId;
}
