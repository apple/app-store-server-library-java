// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import java.util.Map;
import java.util.Objects;

/**
 * A volume price tier for a subscription item that a customer buys as a multiseat purchase.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommerceseatpricetier">advancedcommerceseatpricetier</a>
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/seatpricetier">SeatPriceTier</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSeatPriceTier {
    private static final String SERIALIZED_NAME_MAXIMUM_SEAT_QUANTITY = "maximumSeatQuantity";
    private static final String SERIALIZED_NAME_PRICE = "price";

    @JsonProperty(SERIALIZED_NAME_MAXIMUM_SEAT_QUANTITY)
    private Integer maximumSeatQuantity;
    @JsonProperty(value = SERIALIZED_NAME_PRICE, required = true)
    private Long price;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    private static final int MINIMUM_MAXIMUM_SEAT_QUANTITY = 1;

    protected AdvancedCommerceSeatPriceTier() {
    }

    @JsonCreator
    public AdvancedCommerceSeatPriceTier(@JsonProperty(value = SERIALIZED_NAME_PRICE, required = true) Long price) {
        this.price = Objects.requireNonNull(price);
    }

    public AdvancedCommerceSeatPriceTier maximumSeatQuantity(Integer maximumSeatQuantity) {
        this.maximumSeatQuantity = validateMaximumSeatQuantity(maximumSeatQuantity);
        return this;
    }

    /**
     * The number of seats in the tier.
     *
     * @return maximumSeatQuantity
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/seatpricetier">SeatPriceTier</a>
     **/
    public Integer getMaximumSeatQuantity() {
        return maximumSeatQuantity;
    }

    @JsonSetter(SERIALIZED_NAME_MAXIMUM_SEAT_QUANTITY)
    public void setMaximumSeatQuantity(Integer maximumSeatQuantity) {
        this.maximumSeatQuantity = validateMaximumSeatQuantity(maximumSeatQuantity);
    }

    private Integer validateMaximumSeatQuantity(Integer maximumSeatQuantity) {
        if (maximumSeatQuantity != null && maximumSeatQuantity < MINIMUM_MAXIMUM_SEAT_QUANTITY) {
            throw new IllegalArgumentException("maximumSeatQuantity must be at least " + MINIMUM_MAXIMUM_SEAT_QUANTITY);
        }
        return maximumSeatQuantity;
    }

    public AdvancedCommerceSeatPriceTier price(Long price) {
        this.price = Objects.requireNonNull(price);
        return this;
    }

    /**
     * The price per seat for the tier, in milliunits of the currency.
     *
     * @return price
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/price">price</a>
     **/
    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = Objects.requireNonNull(price);
    }

    public AdvancedCommerceSeatPriceTier unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommerceSeatPriceTier advancedCommerceSeatPriceTier = (AdvancedCommerceSeatPriceTier) o;
        return Objects.equals(this.maximumSeatQuantity, advancedCommerceSeatPriceTier.maximumSeatQuantity) &&
                Objects.equals(this.price, advancedCommerceSeatPriceTier.price) &&
                Objects.equals(this.unknownFields, advancedCommerceSeatPriceTier.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maximumSeatQuantity, price, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSeatPriceTier{" +
                "maximumSeatQuantity=" + maximumSeatQuantity +
                ", price=" + price +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
