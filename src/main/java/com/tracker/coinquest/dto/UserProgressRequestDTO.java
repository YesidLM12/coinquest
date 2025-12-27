package com.tracker.coinquest.dto;

import java.math.BigDecimal;

public record UserProgressRequestDTO(
				BigDecimal xp,
				Long nivel,
				Long energia,
				BigDecimal monedasVirtuales
) {
}
