package be.kdg.prog6.project.ordermanagement.adapter.in.request;

import jakarta.validation.constraints.NotBlank;

public record RejectOrderRequest(
        @NotBlank String reason
) {
}
