// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The data your app provides to change a subscription price.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionpricechangeitem">SubscriptionPriceChangeItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionPriceChangeItem extends AbstractAdvancedCommerceBaseItem {
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_SEAT_PRICE_TIERS = "seatPriceTiers";

    @JsonProperty(SERIALIZED_NAME_PRICE)
    private Long price;
    @JsonProperty(SERIALIZED_NAME_SEAT_PRICE_TIERS)
    private List<AdvancedCommerceSeatPriceTier> seatPriceTiers;

    private static final int MINIMUM_SEAT_PRICE_TIERS_COUNT = 1;
    private static final int MAXIMUM_SEAT_PRICE_TIERS_COUNT = 5;

    protected AdvancedCommerceSubscriptionPriceChangeItem() {
        super();
    }

    public AdvancedCommerceSubscriptionPriceChangeItem(String sku) {
        super(sku);
    }

    @Override
    protected AdvancedCommerceSubscriptionPriceChangeItem self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionPriceChangeItem sku(String sku) {
        return (AdvancedCommerceSubscriptionPriceChangeItem) super.sku(sku);
    }

    /**
     * The product identifier of an Apple In-App Purchase product you manage in your own system.
     *
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    @Override
    public String getSku() {
        return super.getSku();
    }

    public AdvancedCommerceSubscriptionPriceChangeItem price(Long price) {
        this.price = price;
        return this;
    }

    /**
     * The new price of the item.
     *
     * @return price
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/price">price</a>
     **/
    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public AdvancedCommerceSubscriptionPriceChangeItem seatPriceTiers(List<AdvancedCommerceSeatPriceTier> seatPriceTiers) {
        this.seatPriceTiers = seatPriceTiers != null ? new ArrayList<>(validateSeatPriceTiers(seatPriceTiers)) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionPriceChangeItem addSeatPriceTier(AdvancedCommerceSeatPriceTier seatPriceTier) {
        Objects.requireNonNull(seatPriceTier);
        if (this.seatPriceTiers == null) {
            this.seatPriceTiers = new ArrayList<>();
        }
        if (this.seatPriceTiers.size() >= MAXIMUM_SEAT_PRICE_TIERS_COUNT) {
            throw new IllegalArgumentException("seatPriceTiers count exceeds the maximum allowed");
        }
        this.seatPriceTiers.add(seatPriceTier);
        return this;
    }

    /**
     * The new volume price tiers for an item that a customer buys as a multiseat purchase, from the most expensive tier to the least expensive.
     *
     * @return seatPriceTiers
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/seatpricetier">SeatPriceTier</a>
     **/
    public List<AdvancedCommerceSeatPriceTier> getSeatPriceTiers() {
        return seatPriceTiers != null ? Collections.unmodifiableList(seatPriceTiers) : null;
    }

    public void setSeatPriceTiers(List<AdvancedCommerceSeatPriceTier> seatPriceTiers) {
        this.seatPriceTiers = seatPriceTiers != null ? new ArrayList<>(validateSeatPriceTiers(seatPriceTiers)) : null;
    }

    private List<AdvancedCommerceSeatPriceTier> validateSeatPriceTiers(List<AdvancedCommerceSeatPriceTier> seatPriceTiers) {
        if (seatPriceTiers != null) {
            if (seatPriceTiers.size() < MINIMUM_SEAT_PRICE_TIERS_COUNT) {
                throw new IllegalArgumentException("seatPriceTiers count is below the minimum allowed");
            }
            if (seatPriceTiers.size() > MAXIMUM_SEAT_PRICE_TIERS_COUNT) {
                throw new IllegalArgumentException("seatPriceTiers count exceeds the maximum allowed");
            }
            for (AdvancedCommerceSeatPriceTier seatPriceTier : seatPriceTiers) {
                if (seatPriceTier == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
        return seatPriceTiers;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        AdvancedCommerceSubscriptionPriceChangeItem advancedCommerceSubscriptionPriceChangeItem = (AdvancedCommerceSubscriptionPriceChangeItem) o;
        return Objects.equals(this.price, advancedCommerceSubscriptionPriceChangeItem.price) &&
                Objects.equals(this.seatPriceTiers, advancedCommerceSubscriptionPriceChangeItem.seatPriceTiers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), price, seatPriceTiers);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionPriceChangeItem{" +
                "sku='" + getSku() + '\'' +
                ", price=" + price +
                ", seatPriceTiers=" + seatPriceTiers +
                '}';
    }
}
