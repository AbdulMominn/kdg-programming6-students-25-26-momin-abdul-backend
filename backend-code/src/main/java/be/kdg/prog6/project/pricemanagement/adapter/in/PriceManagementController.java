
package be.kdg.prog6.project.pricemanagement.adapter.in;

import be.kdg.prog6.project.pricemanagement.domain.PriceHistory;
import be.kdg.prog6.project.pricemanagement.port.in.commands.ChangePriceRangeCommand;
import be.kdg.prog6.project.pricemanagement.port.in.usecases.ChangePriceRangeUseCase;
import be.kdg.prog6.project.pricemanagement.port.in.usecases.GetPriceEvolutionUseCase;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pricing")
public class PriceManagementController {

    private final ChangePriceRangeUseCase changePriceRangeUseCase;
    private final GetPriceEvolutionUseCase getPriceEvolutionUseCase;

    public PriceManagementController(ChangePriceRangeUseCase changePriceRangeUseCase,
                                     GetPriceEvolutionUseCase getPriceEvolutionUseCase) {
        this.changePriceRangeUseCase = changePriceRangeUseCase;
        this.getPriceEvolutionUseCase = getPriceEvolutionUseCase;
    }

    @PostMapping("/criteria")
    public ResponseEntity<Void> changeCriteria(@Valid @RequestBody ChangePriceRangeRequest request) {
        ChangePriceRangeCommand command = new ChangePriceRangeCommand(
                request.effectiveFrom(),
                request.cheapMax(),
                request.regularMax(),
                request.expensiveMax(),
                request.premiumMin()
        );
        changePriceRangeUseCase.changeRange(command);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/restaurants/{restaurantId}/evolution")
    public ResponseEntity<List<PriceEvolutionDto>> getEvolution(@PathVariable UUID restaurantId) {
        List<PriceHistory> history = getPriceEvolutionUseCase.getEvolution(restaurantId);
        List<PriceEvolutionDto> dtos = history.stream()
                .map(h -> new PriceEvolutionDto(
                        h.getRecordedAt(),
                        h.getAverageMenuPrice(),
                        h.getCategory().name(),
                        h.getCategory().getSymbol()
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    public record ChangePriceRangeRequest(
            @NotNull LocalDateTime effectiveFrom,
            @NotNull BigDecimal cheapMax,
            @NotNull BigDecimal regularMax,
            @NotNull BigDecimal expensiveMax,
            @NotNull BigDecimal premiumMin
    ) {}

    public record PriceEvolutionDto(
            LocalDateTime recordedAt,
            BigDecimal averageMenuPrice,
            String priceRange,
            String priceRangeSymbol
    ) {}
}
