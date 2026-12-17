// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The data that describes a subscription item.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptioncreateitem">SubscriptionCreateItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionCreateItem extends AbstractAdvancedCommerceItem {
    private static final String SERIALIZED_NAME_BUNDLE_ITEMS = "bundleItems";
    private static final String SERIALIZED_NAME_FINAL_QUANTITY = "finalQuantity";
    private static final String SERIALIZED_NAME_IS_UNBUNDLEABLE = "isUnbundleable";
    private static final String SERIALIZED_NAME_OFFER = "offer";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";
    private static final String SERIALIZED_NAME_PERIOD = "period";
    private static final String SERIALIZED_NAME_PREVIOUS_TRANSACTION_ID = "previousTransactionId";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_SEAT_PRICE_TIERS = "seatPriceTiers";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(SERIALIZED_NAME_BUNDLE_ITEMS)
    private List<AdvancedCommerceBundleItem> bundleItems;
    @JsonProperty(SERIALIZED_NAME_FINAL_QUANTITY)
    private Integer finalQuantity;
    @JsonProperty(SERIALIZED_NAME_IS_UNBUNDLEABLE)
    private Boolean isUnbundleable;
    @JsonProperty(SERIALIZED_NAME_OFFER)
    private AdvancedCommerceOffer offer;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;
    @JsonProperty(SERIALIZED_NAME_PERIOD)
    private String period;
    @JsonProperty(SERIALIZED_NAME_PREVIOUS_TRANSACTION_ID)
    private String previousTransactionId;
    @JsonProperty(SERIALIZED_NAME_PRICE)
    private Long price;
    @JsonProperty(SERIALIZED_NAME_SEAT_PRICE_TIERS)
    private List<AdvancedCommerceSeatPriceTier> seatPriceTiers;
    @JsonProperty(SERIALIZED_NAME_TAX_CODE)
    private String taxCode;

    private static final int MINIMUM_FINAL_QUANTITY = 1;
    private static final int MINIMUM_SEAT_PRICE_TIERS_COUNT = 1;
    private static final int MAXIMUM_SEAT_PRICE_TIERS_COUNT = 5;

    protected AdvancedCommerceSubscriptionCreateItem() {
        super();
    }

    public AdvancedCommerceSubscriptionCreateItem(String sku, String description, String displayName) {
        super(sku, description, displayName);
    }

    @Override
    protected AdvancedCommerceSubscriptionCreateItem self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionCreateItem sku(String sku) {
        return (AdvancedCommerceSubscriptionCreateItem) super.sku(sku);
    }

    @Override
    public AdvancedCommerceSubscriptionCreateItem description(String description) {
        return (AdvancedCommerceSubscriptionCreateItem) super.description(description);
    }

    @Override
    public AdvancedCommerceSubscriptionCreateItem displayName(String displayName) {
        return (AdvancedCommerceSubscriptionCreateItem) super.displayName(displayName);
    }

    /**
     * The item’s product identifier, which you define.
     *
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    @Override
    public String getSku() {
        return super.getSku();
    }

    /**
     * A string you provide that describes a SKU.
     *
     * @return description
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/description">description</a>
     **/
    @Override
    public String getDescription() {
        return super.getDescription();
    }

    /**
     * A string with a product name that you can localize and is suitable for display to customers.
     *
     * @return displayName
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/displayname">displayName</a>
     **/
    @Override
    public String getDisplayName() {
        return super.getDisplayName();
    }

    public AdvancedCommerceSubscriptionCreateItem bundleItems(List<AdvancedCommerceBundleItem> bundleItems) {
        validateBundleItems(bundleItems);
        this.bundleItems = bundleItems != null ? new ArrayList<>(bundleItems) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionCreateItem addBundleItem(AdvancedCommerceBundleItem bundleItem) {
        Objects.requireNonNull(bundleItem);
        if (this.bundleItems == null) {
            this.bundleItems = new ArrayList<>();
        }
        this.bundleItems.add(bundleItem);
        return this;
    }

    /**
     * @return bundleItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitem">BundleItem</a>
     **/
    public List<AdvancedCommerceBundleItem> getBundleItems() {
        return bundleItems != null ? Collections.unmodifiableList(bundleItems) : null;
    }

    public void setBundleItems(List<AdvancedCommerceBundleItem> bundleItems) {
        validateBundleItems(bundleItems);
        this.bundleItems = bundleItems != null ? new ArrayList<>(bundleItems) : null;
    }

    private void validateBundleItems(List<AdvancedCommerceBundleItem> bundleItems) {
        if (bundleItems != null) {
            for (AdvancedCommerceBundleItem bundleItem : bundleItems) {
                if (bundleItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionCreateItem finalQuantity(Integer finalQuantity) {
        this.finalQuantity = validateFinalQuantity(finalQuantity);
        return this;
    }

    /**
     * The number of seats for an item that a customer buys as a multiseat purchase.
     *
     * @return finalQuantity
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/finalquantity">finalQuantity</a>
     **/
    public Integer getFinalQuantity() {
        return finalQuantity;
    }

    public void setFinalQuantity(Integer finalQuantity) {
        this.finalQuantity = validateFinalQuantity(finalQuantity);
    }

    private Integer validateFinalQuantity(Integer finalQuantity) {
        if (finalQuantity != null && finalQuantity < MINIMUM_FINAL_QUANTITY) {
            throw new IllegalArgumentException("finalQuantity must be at least " + MINIMUM_FINAL_QUANTITY);
        }
        return finalQuantity;
    }

    public AdvancedCommerceSubscriptionCreateItem isUnbundleable(Boolean isUnbundleable) {
        this.isUnbundleable = isUnbundleable;
        return this;
    }

    /**
     * @return isUnbundleable
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptioncreateitem">SubscriptionCreateItem</a>
     **/
    public Boolean getIsUnbundleable() {
        return isUnbundleable;
    }

    public void setIsUnbundleable(Boolean isUnbundleable) {
        this.isUnbundleable = isUnbundleable;
    }

    public AdvancedCommerceSubscriptionCreateItem offer(AdvancedCommerceOffer offer) {
        this.offer = offer;
        return this;
    }

    /**
     * A discount offer for an auto-renewable subscription.
     *
     * @return offer
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/offer">Offer</a>
     **/
    public AdvancedCommerceOffer getOffer() {
        return offer;
    }

    public void setOffer(AdvancedCommerceOffer offer) {
        this.offer = offer;
    }

    public AdvancedCommerceSubscriptionCreateItem partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionCreateItem addPartner(AdvancedCommercePartner partner) {
        Objects.requireNonNull(partner);
        if (this.partners == null) {
            this.partners = new ArrayList<>();
        }
        this.partners.add(partner);
        return this;
    }

    /**
     * The identifier and name of a mini app partner associated with a purchase.
     *
     * @return partners
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/partner">Partner</a>
     **/
    public List<AdvancedCommercePartner> getPartners() {
        return partners != null ? Collections.unmodifiableList(partners) : null;
    }

    public void setPartners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
    }

    private void validatePartners(List<AdvancedCommercePartner> partners) {
        if (partners != null) {
            for (AdvancedCommercePartner partner : partners) {
                if (partner == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionCreateItem period(AdvancedCommercePeriod period) {
        this.period = period != null ? period.getValue() : null;
        return this;
    }

    /**
     * The renewal period of the item.
     *
     * @return period
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/period">period</a>
     **/
    public AdvancedCommercePeriod getPeriod() {
        return AdvancedCommercePeriod.fromValue(period);
    }

    /**
     * @see #getPeriod()
     **/
    public String getRawPeriod() {
        return period;
    }

    public void setPeriod(AdvancedCommercePeriod period) {
        this.period = period != null ? period.getValue() : null;
    }

    public void setRawPeriod(String rawPeriod) {
        this.period = rawPeriod;
    }

    public AdvancedCommerceSubscriptionCreateItem previousTransactionId(String previousTransactionId) {
        this.previousTransactionId = previousTransactionId;
        return this;
    }

    /**
     * A unique identifier that the App Store generates for a transaction.
     *
     * @return previousTransactionId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/transactionid">transactionId</a>
     **/
    public String getPreviousTransactionId() {
        return previousTransactionId;
    }

    public void setPreviousTransactionId(String previousTransactionId) {
        this.previousTransactionId = previousTransactionId;
    }

    public AdvancedCommerceSubscriptionCreateItem price(Long price) {
        this.price = price;
        return this;
    }

    /**
     * The price of the item.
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

    public AdvancedCommerceSubscriptionCreateItem seatPriceTiers(List<AdvancedCommerceSeatPriceTier> seatPriceTiers) {
        this.seatPriceTiers = seatPriceTiers != null ? new ArrayList<>(validateSeatPriceTiers(seatPriceTiers)) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionCreateItem addSeatPriceTier(AdvancedCommerceSeatPriceTier seatPriceTier) {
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
     * The volume price tiers for an item that a customer buys as a multiseat purchase, from the most expensive tier to the least expensive.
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

    public AdvancedCommerceSubscriptionCreateItem taxCode(String taxCode) {
        this.taxCode = taxCode;
        return this;
    }

    /**
     * The tax code for the item.
     *
     * @return taxCode
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/taxcode">taxCode</a>
     **/
    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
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
        AdvancedCommerceSubscriptionCreateItem advancedCommerceSubscriptionCreateItem = (AdvancedCommerceSubscriptionCreateItem) o;
        return Objects.equals(this.bundleItems, advancedCommerceSubscriptionCreateItem.bundleItems) &&
                Objects.equals(this.finalQuantity, advancedCommerceSubscriptionCreateItem.finalQuantity) &&
                Objects.equals(this.isUnbundleable, advancedCommerceSubscriptionCreateItem.isUnbundleable) &&
                Objects.equals(this.offer, advancedCommerceSubscriptionCreateItem.offer) &&
                Objects.equals(this.partners, advancedCommerceSubscriptionCreateItem.partners) &&
                Objects.equals(this.period, advancedCommerceSubscriptionCreateItem.period) &&
                Objects.equals(this.previousTransactionId, advancedCommerceSubscriptionCreateItem.previousTransactionId) &&
                Objects.equals(this.price, advancedCommerceSubscriptionCreateItem.price) &&
                Objects.equals(this.seatPriceTiers, advancedCommerceSubscriptionCreateItem.seatPriceTiers) &&
                Objects.equals(this.taxCode, advancedCommerceSubscriptionCreateItem.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), bundleItems, finalQuantity, isUnbundleable, offer, partners, period, previousTransactionId, price, seatPriceTiers, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionCreateItem{" +
                "sku='" + getSku() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", displayName='" + getDisplayName() + '\'' +
                ", bundleItems=" + bundleItems +
                ", finalQuantity=" + finalQuantity +
                ", isUnbundleable=" + isUnbundleable +
                ", offer=" + offer +
                ", partners=" + partners +
                ", period='" + period + '\'' +
                ", previousTransactionId='" + previousTransactionId + '\'' +
                ", price=" + price +
                ", seatPriceTiers=" + seatPriceTiers +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
