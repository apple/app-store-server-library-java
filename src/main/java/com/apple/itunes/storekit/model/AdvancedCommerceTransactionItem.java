// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercetransactionitem">advancedCommerceTransactionItem</a>
 **/
public class AdvancedCommerceTransactionItem {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_BUNDLE_ITEM = "bundleItem";
    private static final String SERIALIZED_NAME_DESCRIPTION = "description";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_OFFER = "offer";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_REFUNDS = "refunds";
    private static final String SERIALIZED_NAME_REVOCATION_DATE = "revocationDate";
    private static final String SERIALIZED_NAME_SEAT_PRICE_TIERS = "seatPriceTiers";

    @JsonProperty(SERIALIZED_NAME_SKU)
    private String sku;
    @JsonProperty(SERIALIZED_NAME_BUNDLE_ITEM)
    private AdvancedCommerceBundleItem bundleItem;
    @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
    private String description;
    @JsonProperty(SERIALIZED_NAME_DISPLAY_NAME)
    private String displayName;
    @JsonProperty(SERIALIZED_NAME_OFFER)
    private AdvancedCommerceOffer offer;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;
    @JsonProperty(SERIALIZED_NAME_PRICE)
    private Long price;
    @JsonProperty(SERIALIZED_NAME_REFUNDS)
    private List<AdvancedCommerceRefund> refunds;
    @JsonProperty(SERIALIZED_NAME_REVOCATION_DATE)
    private Long revocationDate;
    @JsonProperty(SERIALIZED_NAME_SEAT_PRICE_TIERS)
    private List<AdvancedCommerceSeatPriceTier> seatPriceTiers;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    private static final int MAXIMUM_SEAT_PRICE_TIERS_COUNT = 5;

    public AdvancedCommerceTransactionItem() {
    }

    public AdvancedCommerceTransactionItem sku(String sku) {
        this.sku = sku;
        return this;
    }

    /**
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercesku">advancedCommerceSKU</a>
     **/
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public AdvancedCommerceTransactionItem bundleItem(AdvancedCommerceBundleItem bundleItem) {
        this.bundleItem = bundleItem;
        return this;
    }

    /**
     * @return bundleItem
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercebundleitem">advancedCommerceBundleItem</a>
     **/
    public AdvancedCommerceBundleItem getBundleItem() {
        return bundleItem;
    }

    public void setBundleItem(AdvancedCommerceBundleItem bundleItem) {
        this.bundleItem = bundleItem;
    }

    public AdvancedCommerceTransactionItem description(String description) {
        this.description = description;
        return this;
    }

    /**
     * @return description
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercedescription">advancedCommerceDescription</a>
     **/
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public AdvancedCommerceTransactionItem displayName(String displayName) {
        this.displayName = displayName;
        return this;
    }

    /**
     * @return displayName
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercedisplayname">advancedCommerceDisplayName</a>
     **/
    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public AdvancedCommerceTransactionItem offer(AdvancedCommerceOffer offer) {
        this.offer = offer;
        return this;
    }

    /**
     * @return offer
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommerceoffer">advancedCommerceOffer</a>
     **/
    public AdvancedCommerceOffer getOffer() {
        return offer;
    }

    public void setOffer(AdvancedCommerceOffer offer) {
        this.offer = offer;
    }

    public AdvancedCommerceTransactionItem partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceTransactionItem addPartner(AdvancedCommercePartner partner) {
        Objects.requireNonNull(partner);
        if (this.partners == null) {
            this.partners = new ArrayList<>();
        }
        this.partners.add(partner);
        return this;
    }

    /**
     * @return partners
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercepartners">advancedCommercePartners</a>
     **/
    public List<AdvancedCommercePartner> getPartners() {
        return partners != null ? Collections.unmodifiableList(partners) : null;
    }

    @JsonSetter(SERIALIZED_NAME_PARTNERS)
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

    public AdvancedCommerceTransactionItem price(Long price) {
        this.price = price;
        return this;
    }

    /**
     * @return price
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommerceprice">advancedCommercePrice</a>
     **/
    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public AdvancedCommerceTransactionItem refunds(List<AdvancedCommerceRefund> refunds) {
        validateRefunds(refunds);
        this.refunds = refunds != null ? new ArrayList<>(refunds) : null;
        return this;
    }

    public AdvancedCommerceTransactionItem addRefund(AdvancedCommerceRefund refund) {
        Objects.requireNonNull(refund);
        if (this.refunds == null) {
            this.refunds = new ArrayList<>();
        }
        this.refunds.add(refund);
        return this;
    }

    /**
     * @return refunds
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercerefunds">advancedCommerceRefunds</a>
     **/
    public List<AdvancedCommerceRefund> getRefunds() {
        return refunds != null ? Collections.unmodifiableList(refunds) : null;
    }

    @JsonSetter(SERIALIZED_NAME_REFUNDS)
    public void setRefunds(List<AdvancedCommerceRefund> refunds) {
        validateRefunds(refunds);
        this.refunds = refunds != null ? new ArrayList<>(refunds) : null;
    }

    private void validateRefunds(List<AdvancedCommerceRefund> refunds) {
        if (refunds != null) {
            for (AdvancedCommerceRefund refund : refunds) {
                if (refund == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceTransactionItem revocationDate(Long revocationDate) {
        this.revocationDate = revocationDate;
        return this;
    }

    /**
     * The UNIX time, in milliseconds, that the App Store refunded the transaction or revoked it from Family Sharing.
     *
     * @return revocationDate
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/revocationdate">revocationDate</a>
     **/
    public Long getRevocationDate() {
        return revocationDate;
    }

    public void setRevocationDate(Long revocationDate) {
        this.revocationDate = revocationDate;
    }

    public AdvancedCommerceTransactionItem seatPriceTiers(List<AdvancedCommerceSeatPriceTier> seatPriceTiers) {
        this.seatPriceTiers = seatPriceTiers != null ? new ArrayList<>(validateSeatPriceTiers(seatPriceTiers)) : null;
        return this;
    }

    public AdvancedCommerceTransactionItem addSeatPriceTier(AdvancedCommerceSeatPriceTier seatPriceTier) {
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
     * The price tiers that your app provides for the seats of an Advanced Commerce subscription item.
     *
     * @return seatPriceTiers
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommerceseatpricetiers">advancedCommerceSeatPriceTiers</a>
     **/
    public List<AdvancedCommerceSeatPriceTier> getSeatPriceTiers() {
        return seatPriceTiers != null ? Collections.unmodifiableList(seatPriceTiers) : null;
    }

    @JsonSetter(SERIALIZED_NAME_SEAT_PRICE_TIERS)
    public void setSeatPriceTiers(List<AdvancedCommerceSeatPriceTier> seatPriceTiers) {
        this.seatPriceTiers = seatPriceTiers != null ? new ArrayList<>(validateSeatPriceTiers(seatPriceTiers)) : null;
    }

    private List<AdvancedCommerceSeatPriceTier> validateSeatPriceTiers(List<AdvancedCommerceSeatPriceTier> seatPriceTiers) {
        if (seatPriceTiers != null) {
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

    public AdvancedCommerceTransactionItem unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommerceTransactionItem advancedCommerceTransactionItem = (AdvancedCommerceTransactionItem) o;
        return Objects.equals(this.sku, advancedCommerceTransactionItem.sku) &&
                Objects.equals(this.bundleItem, advancedCommerceTransactionItem.bundleItem) &&
                Objects.equals(this.description, advancedCommerceTransactionItem.description) &&
                Objects.equals(this.displayName, advancedCommerceTransactionItem.displayName) &&
                Objects.equals(this.offer, advancedCommerceTransactionItem.offer) &&
                Objects.equals(this.partners, advancedCommerceTransactionItem.partners) &&
                Objects.equals(this.price, advancedCommerceTransactionItem.price) &&
                Objects.equals(this.refunds, advancedCommerceTransactionItem.refunds) &&
                Objects.equals(this.revocationDate, advancedCommerceTransactionItem.revocationDate) &&
                Objects.equals(this.seatPriceTiers, advancedCommerceTransactionItem.seatPriceTiers) &&
                Objects.equals(this.unknownFields, advancedCommerceTransactionItem.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, bundleItem, description, displayName, offer, partners, price, refunds, revocationDate, seatPriceTiers, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceTransactionItem{" +
                "sku='" + sku + '\'' +
                ", bundleItem=" + bundleItem +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", offer=" + offer +
                ", partners=" + partners +
                ", price=" + price +
                ", refunds=" + refunds +
                ", revocationDate=" + revocationDate +
                ", seatPriceTiers=" + seatPriceTiers +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
