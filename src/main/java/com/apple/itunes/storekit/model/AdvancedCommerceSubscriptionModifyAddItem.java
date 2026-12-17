// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The data your app provides to add items when it makes changes to an auto-renewable subscription.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifyadditem">SubscriptionModifyAddItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionModifyAddItem extends AbstractAdvancedCommerceItem {
    private static final String SERIALIZED_NAME_OFFER = "offer";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_PRORATED_PRICE = "proratedPrice";

    @JsonProperty(SERIALIZED_NAME_OFFER)
    private AdvancedCommerceOfferV1 offer;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;
    @JsonProperty(value = SERIALIZED_NAME_PRICE, required = true)
    private Long price;
    @JsonProperty(SERIALIZED_NAME_PRORATED_PRICE)
    private Long proratedPrice;

    protected AdvancedCommerceSubscriptionModifyAddItem() {
        super();
    }

    public AdvancedCommerceSubscriptionModifyAddItem(String sku, String description, String displayName, Long price) {
        super(sku, description, displayName);
        this.price = Objects.requireNonNull(price);
    }

    @Override
    protected AdvancedCommerceSubscriptionModifyAddItem self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionModifyAddItem sku(String sku) {
        return (AdvancedCommerceSubscriptionModifyAddItem) super.sku(sku);
    }

    @Override
    public AdvancedCommerceSubscriptionModifyAddItem description(String description) {
        return (AdvancedCommerceSubscriptionModifyAddItem) super.description(description);
    }

    @Override
    public AdvancedCommerceSubscriptionModifyAddItem displayName(String displayName) {
        return (AdvancedCommerceSubscriptionModifyAddItem) super.displayName(displayName);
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

    public AdvancedCommerceSubscriptionModifyAddItem offer(AdvancedCommerceOfferV1 offer) {
        this.offer = offer;
        return this;
    }

    /**
     * @return offer
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/offerv1">OfferV1</a>
     **/
    public AdvancedCommerceOfferV1 getOffer() {
        return offer;
    }

    public void setOffer(AdvancedCommerceOfferV1 offer) {
        this.offer = offer;
    }

    public AdvancedCommerceSubscriptionModifyAddItem partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionModifyAddItem addPartner(AdvancedCommercePartner partner) {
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

    public AdvancedCommerceSubscriptionModifyAddItem price(Long price) {
        this.price = Objects.requireNonNull(price);
        return this;
    }

    /**
     * A price, in milliunits of a currency, for an Advanced Commerce API SKU.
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

    public AdvancedCommerceSubscriptionModifyAddItem proratedPrice(Long proratedPrice) {
        this.proratedPrice = proratedPrice;
        return this;
    }

    /**
     * A prorated price, in milliunits of a currency, for an Advanced Commerce API SKU.
     *
     * @return proratedPrice
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/proratedprice">proratedPrice</a>
     **/
    public Long getProratedPrice() {
        return proratedPrice;
    }

    public void setProratedPrice(Long proratedPrice) {
        this.proratedPrice = proratedPrice;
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
        AdvancedCommerceSubscriptionModifyAddItem advancedCommerceSubscriptionModifyAddItem = (AdvancedCommerceSubscriptionModifyAddItem) o;
        return Objects.equals(this.offer, advancedCommerceSubscriptionModifyAddItem.offer) &&
                Objects.equals(this.partners, advancedCommerceSubscriptionModifyAddItem.partners) &&
                Objects.equals(this.price, advancedCommerceSubscriptionModifyAddItem.price) &&
                Objects.equals(this.proratedPrice, advancedCommerceSubscriptionModifyAddItem.proratedPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), offer, partners, price, proratedPrice);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionModifyAddItem{" +
                "sku='" + getSku() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", displayName='" + getDisplayName() + '\'' +
                ", offer=" + offer +
                ", partners=" + partners +
                ", price=" + price +
                ", proratedPrice=" + proratedPrice +
                '}';
    }
}
