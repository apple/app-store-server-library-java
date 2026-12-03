// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;
import java.util.Objects;

/**
 * A price per seat, and the number of seats at that price, in a subscription that a customer buys as a multiseat purchase.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/multiseatpricetier">MultiSeatPriceTier</a>
 **/
public class MultiSeatPriceTier {
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_QUANTITY = "quantity";

    @JsonProperty(SERIALIZED_NAME_PRICE)
    private Long price;
    @JsonProperty(SERIALIZED_NAME_QUANTITY)
    private Integer quantity;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    public MultiSeatPriceTier() {
    }

    public MultiSeatPriceTier price(Long price) {
        this.price = price;
        return this;
    }

    /**
     * The price per seat, in milliunits of the currency, for this tier.
     *
     * @return price
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/tierprice">tierPrice</a>
     **/
    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public MultiSeatPriceTier quantity(Integer quantity) {
        this.quantity = quantity;
        return this;
    }

    /**
     * The number of seats at this tier’s price.
     *
     * @return quantity
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/tierquantity">tierQuantity</a>
     **/
    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public MultiSeatPriceTier unknownFields(Map<String, Object> unknownFields) {
        this.unknownFields = unknownFields;
        return this;
    }

    /**
     * Fields that are not recognized for this object
     *
     * @return A map of JSON keys to objects
     **/
    public Map<String, Object> getUnknownFields() {
        return unknownFields;
    }

    public void setUnknownFields(Map<String, Object> unknownFields) {
        this.unknownFields = unknownFields;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MultiSeatPriceTier multiSeatPriceTier = (MultiSeatPriceTier) o;
        return Objects.equals(this.price, multiSeatPriceTier.price) &&
                Objects.equals(this.quantity, multiSeatPriceTier.quantity) &&
                Objects.equals(this.unknownFields, multiSeatPriceTier.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, quantity, unknownFields);
    }

    @Override
    public String toString() {
        return "MultiSeatPriceTier{" +
                "price=" + price +
                ", quantity=" + quantity +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
