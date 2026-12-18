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
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercerenewalitem">advancedCommerceRenewalItem</a>
 **/
public class AdvancedCommerceRenewalItem {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_BUNDLE_ITEM = "bundleItem";
    private static final String SERIALIZED_NAME_DESCRIPTION = "description";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_OFFER = "offer";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_PRICE_INCREASE_INFO = "priceIncreaseInfo";
    private static final String SERIALIZED_NAME_SEAT_RENEWAL_PRICE_TIERS = "seatRenewalPriceTiers";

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
    @JsonProperty(SERIALIZED_NAME_PRICE_INCREASE_INFO)
    private AdvancedCommercePriceIncreaseInfo priceIncreaseInfo;
    @JsonProperty(SERIALIZED_NAME_SEAT_RENEWAL_PRICE_TIERS)
    private List<AdvancedCommerceSeatPriceTier> seatRenewalPriceTiers;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    private static final int MAXIMUM_SEAT_RENEWAL_PRICE_TIERS_COUNT = 5;

    public AdvancedCommerceRenewalItem() {
    }

    public AdvancedCommerceRenewalItem sku(String sku) {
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

    public AdvancedCommerceRenewalItem bundleItem(AdvancedCommerceBundleItem bundleItem) {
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

    public AdvancedCommerceRenewalItem description(String description) {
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

    public AdvancedCommerceRenewalItem displayName(String displayName) {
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

    public AdvancedCommerceRenewalItem offer(AdvancedCommerceOffer offer) {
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

    public AdvancedCommerceRenewalItem partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceRenewalItem addPartner(AdvancedCommercePartner partner) {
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

    public AdvancedCommerceRenewalItem price(Long price) {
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

    public AdvancedCommerceRenewalItem priceIncreaseInfo(AdvancedCommercePriceIncreaseInfo priceIncreaseInfo) {
        this.priceIncreaseInfo = priceIncreaseInfo;
        return this;
    }

    /**
     * @return priceIncreaseInfo
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommercepriceincreaseinfo">advancedCommercePriceIncreaseInfo</a>
     **/
    public AdvancedCommercePriceIncreaseInfo getPriceIncreaseInfo() {
        return priceIncreaseInfo;
    }

    public void setPriceIncreaseInfo(AdvancedCommercePriceIncreaseInfo priceIncreaseInfo) {
        this.priceIncreaseInfo = priceIncreaseInfo;
    }

    public AdvancedCommerceRenewalItem seatRenewalPriceTiers(List<AdvancedCommerceSeatPriceTier> seatRenewalPriceTiers) {
        this.seatRenewalPriceTiers = seatRenewalPriceTiers != null ? new ArrayList<>(validateSeatRenewalPriceTiers(seatRenewalPriceTiers)) : null;
        return this;
    }

    public AdvancedCommerceRenewalItem addSeatRenewalPriceTier(AdvancedCommerceSeatPriceTier seatRenewalPriceTier) {
        Objects.requireNonNull(seatRenewalPriceTier);
        if (this.seatRenewalPriceTiers == null) {
            this.seatRenewalPriceTiers = new ArrayList<>();
        }
        if (this.seatRenewalPriceTiers.size() >= MAXIMUM_SEAT_RENEWAL_PRICE_TIERS_COUNT) {
            throw new IllegalArgumentException("seatRenewalPriceTiers count exceeds the maximum allowed");
        }
        this.seatRenewalPriceTiers.add(seatRenewalPriceTier);
        return this;
    }

    /**
     * The price tiers that your app provides for the seats of an Advanced Commerce subscription item.
     *
     * @return seatRenewalPriceTiers
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/advancedcommerceseatpricetiers">advancedCommerceSeatPriceTiers</a>
     **/
    public List<AdvancedCommerceSeatPriceTier> getSeatRenewalPriceTiers() {
        return seatRenewalPriceTiers != null ? Collections.unmodifiableList(seatRenewalPriceTiers) : null;
    }

    @JsonSetter(SERIALIZED_NAME_SEAT_RENEWAL_PRICE_TIERS)
    public void setSeatRenewalPriceTiers(List<AdvancedCommerceSeatPriceTier> seatRenewalPriceTiers) {
        this.seatRenewalPriceTiers = seatRenewalPriceTiers != null ? new ArrayList<>(validateSeatRenewalPriceTiers(seatRenewalPriceTiers)) : null;
    }

    private List<AdvancedCommerceSeatPriceTier> validateSeatRenewalPriceTiers(List<AdvancedCommerceSeatPriceTier> seatRenewalPriceTiers) {
        if (seatRenewalPriceTiers != null) {
            if (seatRenewalPriceTiers.size() > MAXIMUM_SEAT_RENEWAL_PRICE_TIERS_COUNT) {
                throw new IllegalArgumentException("seatRenewalPriceTiers count exceeds the maximum allowed");
            }
            for (AdvancedCommerceSeatPriceTier seatRenewalPriceTier : seatRenewalPriceTiers) {
                if (seatRenewalPriceTier == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
        return seatRenewalPriceTiers;
    }

    public AdvancedCommerceRenewalItem unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommerceRenewalItem advancedCommerceRenewalItem = (AdvancedCommerceRenewalItem) o;
        return Objects.equals(this.sku, advancedCommerceRenewalItem.sku) &&
                Objects.equals(this.bundleItem, advancedCommerceRenewalItem.bundleItem) &&
                Objects.equals(this.description, advancedCommerceRenewalItem.description) &&
                Objects.equals(this.displayName, advancedCommerceRenewalItem.displayName) &&
                Objects.equals(this.offer, advancedCommerceRenewalItem.offer) &&
                Objects.equals(this.partners, advancedCommerceRenewalItem.partners) &&
                Objects.equals(this.price, advancedCommerceRenewalItem.price) &&
                Objects.equals(this.priceIncreaseInfo, advancedCommerceRenewalItem.priceIncreaseInfo) &&
                Objects.equals(this.seatRenewalPriceTiers, advancedCommerceRenewalItem.seatRenewalPriceTiers) &&
                Objects.equals(this.unknownFields, advancedCommerceRenewalItem.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, bundleItem, description, displayName, offer, partners, price, priceIncreaseInfo, seatRenewalPriceTiers, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceRenewalItem{" +
                "sku='" + sku + '\'' +
                ", bundleItem=" + bundleItem +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", offer=" + offer +
                ", partners=" + partners +
                ", price=" + price +
                ", priceIncreaseInfo=" + priceIncreaseInfo +
                ", seatRenewalPriceTiers=" + seatRenewalPriceTiers +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
