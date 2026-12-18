// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptioncreateitemv1">SubscriptionCreateItemV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionCreateItemV1 extends AbstractAdvancedCommerceItem {
    private static final String SERIALIZED_NAME_OFFER = "offer";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";
    private static final String SERIALIZED_NAME_PRICE = "price";

    @JsonProperty(SERIALIZED_NAME_OFFER)
    private AdvancedCommerceOfferV1 offer;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;
    @JsonProperty(SERIALIZED_NAME_PRICE)
    private Long price;

    protected AdvancedCommerceSubscriptionCreateItemV1() {
        super();
    }

    public AdvancedCommerceSubscriptionCreateItemV1(String sku, String description, String displayName) {
        super(sku, description, displayName);
    }

    @Override
    protected AdvancedCommerceSubscriptionCreateItemV1 self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionCreateItemV1 sku(String sku) {
        return (AdvancedCommerceSubscriptionCreateItemV1) super.sku(sku);
    }

    @Override
    public AdvancedCommerceSubscriptionCreateItemV1 description(String description) {
        return (AdvancedCommerceSubscriptionCreateItemV1) super.description(description);
    }

    @Override
    public AdvancedCommerceSubscriptionCreateItemV1 displayName(String displayName) {
        return (AdvancedCommerceSubscriptionCreateItemV1) super.displayName(displayName);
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

    public AdvancedCommerceSubscriptionCreateItemV1 offer(AdvancedCommerceOfferV1 offer) {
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

    public AdvancedCommerceSubscriptionCreateItemV1 partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionCreateItemV1 addPartner(AdvancedCommercePartner partner) {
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

    public AdvancedCommerceSubscriptionCreateItemV1 price(Long price) {
        this.price = price;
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
        this.price = price;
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
        AdvancedCommerceSubscriptionCreateItemV1 advancedCommerceSubscriptionCreateItemV1 = (AdvancedCommerceSubscriptionCreateItemV1) o;
        return Objects.equals(this.offer, advancedCommerceSubscriptionCreateItemV1.offer) &&
                Objects.equals(this.partners, advancedCommerceSubscriptionCreateItemV1.partners) &&
                Objects.equals(this.price, advancedCommerceSubscriptionCreateItemV1.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), offer, partners, price);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionCreateItemV1{" +
                "sku='" + getSku() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", displayName='" + getDisplayName() + '\'' +
                ", offer=" + offer +
                ", partners=" + partners +
                ", price=" + price +
                '}';
    }
}
