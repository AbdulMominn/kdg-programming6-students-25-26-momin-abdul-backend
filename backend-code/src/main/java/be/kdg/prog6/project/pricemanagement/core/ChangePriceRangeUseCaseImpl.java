package be.kdg.prog6.project.pricemanagement.core;

import be.kdg.prog6.project.pricemanagement.domain.PriceRange;
import be.kdg.prog6.project.pricemanagement.port.in.commands.ChangePriceRangeCommand;
import be.kdg.prog6.project.pricemanagement.port.in.usecases.ChangePriceRangeUseCase;
import be.kdg.prog6.project.pricemanagement.port.in.PriceEvolutionProjector;
import be.kdg.prog6.project.pricemanagement.port.out.SavePriceRangePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChangePriceRangeUseCaseImpl implements ChangePriceRangeUseCase {

    private static final Logger logger = LoggerFactory.getLogger(ChangePriceRangeUseCaseImpl.class);

    private final SavePriceRangePort savePriceRangePort;
    private final PriceEvolutionProjector projector;

    public ChangePriceRangeUseCaseImpl(SavePriceRangePort savePriceRangePort,
                                       PriceEvolutionProjector projector) {
        this.savePriceRangePort = savePriceRangePort;
        this.projector = projector;
    }

    @Override
    @Transactional
    public void changeRange(ChangePriceRangeCommand command) {
        PriceRange range = new PriceRange(
                command.effectiveFrom(),
                command.cheapMax(),
                command.regularMax(),
                command.expensiveMax(),
                command.premiumMin()
        );
        savePriceRangePort.save(range);
        logger.info("Price range criteria changed effective from: {}", command.effectiveFrom());
        projector.recalculateAllHistoricalCategories();
    }
}