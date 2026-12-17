// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifychangeitemv1">SubscriptionModifyChangeItemV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionModifyChangeItemV1 extends AbstractAdvancedCommerceItem {
    private static final String SERIALIZED_NAME_CURRENT_SKU = "currentSKU";
    private static final String SERIALIZED_NAME_EFFECTIVE = "effective";
    private static final String SERIALIZED_NAME_OFFER = "offer";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_PRORATED_PRICE = "proratedPrice";
    private static final String SERIALIZED_NAME_REASON = "reason";

    @JsonProperty(value = SERIALIZED_NAME_CURRENT_SKU, required = true)
    private String currentSku;
    @JsonProperty(value = SERIALIZED_NAME_EFFECTIVE, required = true)
    private String effective;
    @JsonProperty(SERIALIZED_NAME_OFFER)
    private AdvancedCommerceOfferV1 offer;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;
    @JsonProperty(SERIALIZED_NAME_PRICE)
    private Long price;
    @JsonProperty(SERIALIZED_NAME_PRORATED_PRICE)
    private Long proratedPrice;
    @JsonProperty(value = SERIALIZED_NAME_REASON, required = true)
    private String reason;

    protected AdvancedCommerceSubscriptionModifyChangeItemV1() {
        super();
    }

    public AdvancedCommerceSubscriptionModifyChangeItemV1(
            String sku,
            String description,
            String displayName,
            String currentSku,
            AdvancedCommerceEffective effective,
            AdvancedCommerceReason reason
    ) {
        super(sku, description, displayName);
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        this.effective = Objects.requireNonNull(effective).getValue();
        this.reason = Objects.requireNonNull(reason).getValue();
    }

    public AdvancedCommerceSubscriptionModifyChangeItemV1(
            String sku,
            String description,
            String displayName,
            String currentSku,
            String rawEffective,
            String rawReason
    ) {
        super(sku, description, displayName);
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        this.effective = Objects.requireNonNull(rawEffective);
        this.reason = Objects.requireNonNull(rawReason);
    }

    @Override
    protected AdvancedCommerceSubscriptionModifyChangeItemV1 self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionModifyChangeItemV1 sku(String sku) {
        return (AdvancedCommerceSubscriptionModifyChangeItemV1) super.sku(sku);
    }

    @Override
    public AdvancedCommerceSubscriptionModifyChangeItemV1 description(String description) {
        return (AdvancedCommerceSubscriptionModifyChangeItemV1) super.description(description);
    }

    @Override
    public AdvancedCommerceSubscriptionModifyChangeItemV1 displayName(String displayName) {
        return (AdvancedCommerceSubscriptionModifyChangeItemV1) super.displayName(displayName);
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

    public AdvancedCommerceSubscriptionModifyChangeItemV1 currentSku(String currentSku) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        return this;
    }

    /**
     * The product identifier of an Apple In-App Purchase product you manage in your own system.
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

    public AdvancedCommerceSubscriptionModifyChangeItemV1 effective(AdvancedCommerceEffective effective) {
        this.effective = Objects.requireNonNull(effective).getValue();
        return this;
    }

    /**
     * A string value that indicates when a requested change to an auto-renewable subscription goes into effect.
     *
     * @return effective
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/effective">effective</a>
     **/
    public AdvancedCommerceEffective getEffective() {
        return AdvancedCommerceEffective.fromValue(effective);
    }

    /**
     * @see #getEffective()
     **/
    public String getRawEffective() {
        return effective;
    }

    public void setEffective(AdvancedCommerceEffective effective) {
        this.effective = Objects.requireNonNull(effective).getValue();
    }

    public void setRawEffective(String rawEffective) {
        this.effective = Objects.requireNonNull(rawEffective);
    }

    public AdvancedCommerceSubscriptionModifyChangeItemV1 offer(AdvancedCommerceOfferV1 offer) {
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

    public AdvancedCommerceSubscriptionModifyChangeItemV1 partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionModifyChangeItemV1 addPartner(AdvancedCommercePartner partner) {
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

    public AdvancedCommerceSubscriptionModifyChangeItemV1 price(Long price) {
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

    public AdvancedCommerceSubscriptionModifyChangeItemV1 proratedPrice(Long proratedPrice) {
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

    public AdvancedCommerceSubscriptionModifyChangeItemV1 reason(AdvancedCommerceReason reason) {
        this.reason = Objects.requireNonNull(reason).getValue();
        return this;
    }

    /**
     * @return reason
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifychangeitemv1">SubscriptionModifyChangeItemV1</a>
     **/
    public AdvancedCommerceReason getReason() {
        return AdvancedCommerceReason.fromValue(reason);
    }

    /**
     * @see #getReason()
     **/
    public String getRawReason() {
        return reason;
    }

    public void setReason(AdvancedCommerceReason reason) {
        this.reason = Objects.requireNonNull(reason).getValue();
    }

    public void setRawReason(String rawReason) {
        this.reason = Objects.requireNonNull(rawReason);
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
        AdvancedCommerceSubscriptionModifyChangeItemV1 advancedCommerceSubscriptionModifyChangeItemV1 = (AdvancedCommerceSubscriptionModifyChangeItemV1) o;
        return Objects.equals(this.currentSku, advancedCommerceSubscriptionModifyChangeItemV1.currentSku) &&
                Objects.equals(this.effective, advancedCommerceSubscriptionModifyChangeItemV1.effective) &&
                Objects.equals(this.offer, advancedCommerceSubscriptionModifyChangeItemV1.offer) &&
                Objects.equals(this.partners, advancedCommerceSubscriptionModifyChangeItemV1.partners) &&
                Objects.equals(this.price, advancedCommerceSubscriptionModifyChangeItemV1.price) &&
                Objects.equals(this.proratedPrice, advancedCommerceSubscriptionModifyChangeItemV1.proratedPrice) &&
                Objects.equals(this.reason, advancedCommerceSubscriptionModifyChangeItemV1.reason);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), currentSku, effective, offer, partners, price, proratedPrice, reason);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionModifyChangeItemV1{" +
                "sku='" + getSku() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", displayName='" + getDisplayName() + '\'' +
                ", currentSku='" + currentSku + '\'' +
                ", effective='" + effective + '\'' +
                ", offer=" + offer +
                ", partners=" + partners +
                ", price=" + price +
                ", proratedPrice=" + proratedPrice +
                ", reason='" + reason + '\'' +
                '}';
    }
}
