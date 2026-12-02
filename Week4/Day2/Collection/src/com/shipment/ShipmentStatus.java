package com.shipment;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;

public sealed interface ShipmentStatus {
    record Ordered(String orderId) implements ShipmentStatus {}

    record Shipped(String trackingNo, String carrier) implements ShipmentStatus {
        public Shipped {
            if (trackingNo == null || trackingNo.isBlank()) {
                throw new IllegalArgumentException("trackingNo must not be blank");
            }
            carrier = Objects.requireNonNull(carrier, "carrier").toUpperCase(Locale.ROOT);
        }
    }

    record Delivered(LocalDate date) implements ShipmentStatus {}

    record Cancelled(String reason) implements ShipmentStatus {
        public Cancelled {
            Objects.requireNonNull(reason, "reason");
        }
    }
}
