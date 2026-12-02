package com.shipment;

import java.time.LocalDate;
import java.util.List;

public class ShipmentStatusDemo {
    // Previous instanceof-pattern version:
    /*
    static String describe(ShipmentStatus status) {
        if (status instanceof ShipmentStatus.Ordered(String orderId)) {
            return "Order " + orderId + " was placed.";
        } else if (status instanceof ShipmentStatus.Shipped(String trackingNo, String carrier)) {
            return "Shipment " + trackingNo + " is with " + carrier + ".";
        } else if (status instanceof ShipmentStatus.Delivered(LocalDate date)) {
            return "Shipment was delivered on " + date + ".";
        } else if (status instanceof ShipmentStatus.Cancelled(String reason)) {
            return "Shipment was cancelled: " + reason + ".";
        }
        return "Unknown shipment status.";
    }
    */

    static String describe(ShipmentStatus status) {
        return switch (status) {
            case ShipmentStatus.Ordered(String orderId) ->
                    "Order " + orderId + " was placed.";
            case ShipmentStatus.Shipped(String trackingNo, String carrier) ->
                    "Shipment " + trackingNo + " is with " + carrier + ".";
            case ShipmentStatus.Delivered(LocalDate date) ->
                    "Shipment was delivered on " + date + ".";
            case ShipmentStatus.Cancelled(String reason) ->
                    "Shipment was cancelled: " + reason + ".";
        };
    }

    public static void main(String[] args) {
        List<ShipmentStatus> statuses = List.of(
                new ShipmentStatus.Ordered("ORD-1001"),
                new ShipmentStatus.Shipped("TRACK-2002", "Parcel Post"),
                new ShipmentStatus.Delivered(LocalDate.of(2026, 12, 1)),
                new ShipmentStatus.Cancelled("Customer changed their mind")
        );

        for (ShipmentStatus status : statuses) {
            System.out.println(describe(status));
        }
    }
}
