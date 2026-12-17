// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The data your app provides to change an item of an auto-renewable subscription.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifychangeitem">SubscriptionModifyChangeItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionModifyChangeItem {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_BUNDLE_ITEMS = "bundleItems";
    private static final String SERIALIZED_NAME_CURRENT_SKU = "currentSKU";
    private static final String SERIALIZED_NAME_DESCRIPTION = "description";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_FINAL_QUANTITY = "finalQuantity";
    private static final String SERIALIZED_NAME_OFFER = "offer";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";
    private static final String SERIALIZED_NAME_PERIOD = "period";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_SEAT_PRICE_TIERS = "seatPriceTiers";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";
    private static final String SERIALIZED_NAME_TRANSACTION_ID = "transactionId";

    @JsonProperty(SERIALIZED_NAME_SKU)
    private String sku;
    @JsonProperty(SERIALIZED_NAME_BUNDLE_ITEMS)
    private List<AdvancedCommerceModifyBundleItem> bundleItems;
    @JsonProperty(value = SERIALIZED_NAME_CURRENT_SKU, required = true)
    private String currentSku;
    @JsonProperty(value = SERIALIZED_NAME_DESCRIPTION, required = true)
    private String description;
    @JsonProperty(value = SERIALIZED_NAME_DISPLAY_NAME, required = true)
    private String displayName;
    @JsonProperty(SERIALIZED_NAME_FINAL_QUANTITY)
    private Integer finalQuantity;
    @JsonProperty(SERIALIZED_NAME_OFFER)
    private AdvancedCommerceOffer offer;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;
    @JsonProperty(value = SERIALIZED_NAME_PERIOD, required = true)
    private String period;
    @JsonProperty(SERIALIZED_NAME_PRICE)
    private Long price;
    @JsonProperty(SERIALIZED_NAME_SEAT_PRICE_TIERS)
    private List<AdvancedCommerceSeatPriceTier> seatPriceTiers;
    @JsonProperty(value = SERIALIZED_NAME_TAX_CODE, required = true)
    private String taxCode;
    @JsonProperty(SERIALIZED_NAME_TRANSACTION_ID)
    private String transactionId;

    private static final int MINIMUM_FINAL_QUANTITY = 1;
    private static final int MINIMUM_SEAT_PRICE_TIERS_COUNT = 1;
    private static final int MAXIMUM_SEAT_PRICE_TIERS_COUNT = 5;

    protected AdvancedCommerceSubscriptionModifyChangeItem() {
    }

    public AdvancedCommerceSubscriptionModifyChangeItem(
            String currentSku,
            String description,
            String displayName,
            AdvancedCommercePeriod period,
            String taxCode
    ) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        this.description = HelperValidationUtils.validateDescription(description);
        this.displayName = HelperValidationUtils.validateDisplayName(displayName);
        this.period = Objects.requireNonNull(period).getValue();
        this.taxCode = Objects.requireNonNull(taxCode);
    }

    public AdvancedCommerceSubscriptionModifyChangeItem(
            String currentSku,
            String description,
            String displayName,
            String rawPeriod,
            String taxCode
    ) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        this.description = HelperValidationUtils.validateDescription(description);
        this.displayName = HelperValidationUtils.validateDisplayName(displayName);
        this.period = Objects.requireNonNull(rawPeriod);
        this.taxCode = Objects.requireNonNull(taxCode);
    }

    public AdvancedCommerceSubscriptionModifyChangeItem sku(String sku) {
        this.sku = HelperValidationUtils.validateSku(sku);
        return this;
    }

    /**
     * A new SKU for the item.
     *
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = HelperValidationUtils.validateSku(sku);
    }

    public AdvancedCommerceSubscriptionModifyChangeItem bundleItems(List<AdvancedCommerceModifyBundleItem> bundleItems) {
        validateBundleItems(bundleItems);
        this.bundleItems = bundleItems != null ? new ArrayList<>(bundleItems) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionModifyChangeItem addBundleItem(AdvancedCommerceModifyBundleItem bundleItem) {
        Objects.requireNonNull(bundleItem);
        if (this.bundleItems == null) {
            this.bundleItems = new ArrayList<>();
        }
        this.bundleItems.add(bundleItem);
        return this;
    }

    /**
     * @return bundleItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/modifybundleitem">ModifyBundleItem</a>
     **/
    public List<AdvancedCommerceModifyBundleItem> getBundleItems() {
        return bundleItems != null ? Collections.unmodifiableList(bundleItems) : null;
    }

    public void setBundleItems(List<AdvancedCommerceModifyBundleItem> bundleItems) {
        validateBundleItems(bundleItems);
        this.bundleItems = bundleItems != null ? new ArrayList<>(bundleItems) : null;
    }

    private void validateBundleItems(List<AdvancedCommerceModifyBundleItem> bundleItems) {
        if (bundleItems != null) {
            for (AdvancedCommerceModifyBundleItem bundleItem : bundleItems) {
                if (bundleItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionModifyChangeItem currentSku(String currentSku) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        return this;
    }

    /**
     * The item’s current SKU.
     *
     * @return currentSKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    public String getCurrentSku() {
        return currentSku;
    }

    public void setCurrentSku(String currentSku) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
    }

    public AdvancedCommerceSubscriptionModifyChangeItem description(String description) {
        this.description = HelperValidationUtils.validateDescription(description);
        return this;
    }

    /**
     * A string you provide that describes a SKU.
     *
     * @return description
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/description">description</a>
     **/
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = HelperValidationUtils.validateDescription(description);
    }

    public AdvancedCommerceSubscriptionModifyChangeItem displayName(String displayName) {
        this.displayName = HelperValidationUtils.validateDisplayName(displayName);
        return this;
    }

    /**
     * A string with a product name that you can localize and is suitable for display to customers.
     *
     * @return displayName
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/displayname">displayName</a>
     **/
    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = HelperValidationUtils.validateDisplayName(displayName);
    }

    public AdvancedCommerceSubscriptionModifyChangeItem finalQuantity(Integer finalQuantity) {
        this.finalQuantity = validateFinalQuantity(finalQuantity);
        return this;
    }

    /**
     * The total number of seats for an item that a customer buys as a multiseat purchase, after the change.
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

    public AdvancedCommerceSubscriptionModifyChangeItem offer(AdvancedCommerceOffer offer) {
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

    public AdvancedCommerceSubscriptionModifyChangeItem partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionModifyChangeItem addPartner(AdvancedCommercePartner partner) {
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

    public AdvancedCommerceSubscriptionModifyChangeItem period(AdvancedCommercePeriod period) {
        this.period = Objects.requireNonNull(period).getValue();
        return this;
    }

    /**
     * The duration of a single cycle of an auto-renewable subscription.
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
        this.period = Objects.requireNonNull(period).getValue();
    }

    public void setRawPeriod(String rawPeriod) {
        this.period = Objects.requireNonNull(rawPeriod);
    }

    public AdvancedCommerceSubscriptionModifyChangeItem price(Long price) {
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

    public AdvancedCommerceSubscriptionModifyChangeItem seatPriceTiers(List<AdvancedCommerceSeatPriceTier> seatPriceTiers) {
        this.seatPriceTiers = seatPriceTiers != null ? new ArrayList<>(validateSeatPriceTiers(seatPriceTiers)) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionModifyChangeItem addSeatPriceTier(AdvancedCommerceSeatPriceTier seatPriceTier) {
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

    public AdvancedCommerceSubscriptionModifyChangeItem taxCode(String taxCode) {
        this.taxCode = Objects.requireNonNull(taxCode);
        return this;
    }

    /**
     * A tax code that applies to a SKU.
     *
     * @return taxCode
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/taxcode">taxCode</a>
     **/
    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = Objects.requireNonNull(taxCode);
    }

    public AdvancedCommerceSubscriptionModifyChangeItem transactionId(String transactionId) {
        this.transactionId = transactionId;
        return this;
    }

    /**
     * The transaction identifier of the subscription to change.
     *
     * @return transactionId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/transactionid">transactionId</a>
     **/
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdvancedCommerceSubscriptionModifyChangeItem advancedCommerceSubscriptionModifyChangeItem = (AdvancedCommerceSubscriptionModifyChangeItem) o;
        return Objects.equals(this.sku, advancedCommerceSubscriptionModifyChangeItem.sku) &&
                Objects.equals(this.bundleItems, advancedCommerceSubscriptionModifyChangeItem.bundleItems) &&
                Objects.equals(this.currentSku, advancedCommerceSubscriptionModifyChangeItem.currentSku) &&
                Objects.equals(this.description, advancedCommerceSubscriptionModifyChangeItem.description) &&
                Objects.equals(this.displayName, advancedCommerceSubscriptionModifyChangeItem.displayName) &&
                Objects.equals(this.finalQuantity, advancedCommerceSubscriptionModifyChangeItem.finalQuantity) &&
                Objects.equals(this.offer, advancedCommerceSubscriptionModifyChangeItem.offer) &&
                Objects.equals(this.partners, advancedCommerceSubscriptionModifyChangeItem.partners) &&
                Objects.equals(this.period, advancedCommerceSubscriptionModifyChangeItem.period) &&
                Objects.equals(this.price, advancedCommerceSubscriptionModifyChangeItem.price) &&
                Objects.equals(this.seatPriceTiers, advancedCommerceSubscriptionModifyChangeItem.seatPriceTiers) &&
                Objects.equals(this.taxCode, advancedCommerceSubscriptionModifyChangeItem.taxCode) &&
                Objects.equals(this.transactionId, advancedCommerceSubscriptionModifyChangeItem.transactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, bundleItems, currentSku, description, displayName, finalQuantity, offer, partners, period, price, seatPriceTiers, taxCode, transactionId);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionModifyChangeItem{" +
                "sku='" + sku + '\'' +
                ", bundleItems=" + bundleItems +
                ", currentSku='" + currentSku + '\'' +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", finalQuantity=" + finalQuantity +
                ", offer=" + offer +
                ", partners=" + partners +
                ", period='" + period + '\'' +
                ", price=" + price +
                ", seatPriceTiers=" + seatPriceTiers +
                ", taxCode='" + taxCode + '\'' +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }
}
