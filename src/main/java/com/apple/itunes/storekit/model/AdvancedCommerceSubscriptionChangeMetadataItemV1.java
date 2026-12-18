// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionchangemetadataitemv1">SubscriptionChangeMetadataItemV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionChangeMetadataItemV1 {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_CURRENT_SKU = "currentSKU";
    private static final String SERIALIZED_NAME_DESCRIPTION = "description";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_EFFECTIVE = "effective";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";

    @JsonProperty(SERIALIZED_NAME_SKU)
    private String sku;
    @JsonProperty(value = SERIALIZED_NAME_CURRENT_SKU, required = true)
    private String currentSku;
    @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
    private String description;
    @JsonProperty(SERIALIZED_NAME_DISPLAY_NAME)
    private String displayName;
    @JsonProperty(value = SERIALIZED_NAME_EFFECTIVE, required = true)
    private String effective;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;

    protected AdvancedCommerceSubscriptionChangeMetadataItemV1() {
    }

    public AdvancedCommerceSubscriptionChangeMetadataItemV1(String currentSku, AdvancedCommerceEffective effective) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        this.effective = Objects.requireNonNull(effective).getValue();
    }

    public AdvancedCommerceSubscriptionChangeMetadataItemV1(String currentSku, String rawEffective) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        this.effective = Objects.requireNonNull(rawEffective);
    }

    public AdvancedCommerceSubscriptionChangeMetadataItemV1 sku(String sku) {
        this.sku = HelperValidationUtils.validateSku(sku);
        return this;
    }

    /**
     * The product identifier of an Apple In-App Purchase product you manage in your own system.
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

    public AdvancedCommerceSubscriptionChangeMetadataItemV1 currentSku(String currentSku) {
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

    public AdvancedCommerceSubscriptionChangeMetadataItemV1 description(String description) {
        this.description = description == null ? null : HelperValidationUtils.validateDescription(description);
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
        this.description = description == null ? null : HelperValidationUtils.validateDescription(description);
    }

    public AdvancedCommerceSubscriptionChangeMetadataItemV1 displayName(String displayName) {
        this.displayName = displayName == null ? null : HelperValidationUtils.validateDisplayName(displayName);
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
        this.displayName = displayName == null ? null : HelperValidationUtils.validateDisplayName(displayName);
    }

    public AdvancedCommerceSubscriptionChangeMetadataItemV1 effective(AdvancedCommerceEffective effective) {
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

    public AdvancedCommerceSubscriptionChangeMetadataItemV1 partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionChangeMetadataItemV1 addPartner(AdvancedCommercePartner partner) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdvancedCommerceSubscriptionChangeMetadataItemV1 advancedCommerceSubscriptionChangeMetadataItemV1 = (AdvancedCommerceSubscriptionChangeMetadataItemV1) o;
        return Objects.equals(this.sku, advancedCommerceSubscriptionChangeMetadataItemV1.sku) &&
                Objects.equals(this.currentSku, advancedCommerceSubscriptionChangeMetadataItemV1.currentSku) &&
                Objects.equals(this.description, advancedCommerceSubscriptionChangeMetadataItemV1.description) &&
                Objects.equals(this.displayName, advancedCommerceSubscriptionChangeMetadataItemV1.displayName) &&
                Objects.equals(this.effective, advancedCommerceSubscriptionChangeMetadataItemV1.effective) &&
                Objects.equals(this.partners, advancedCommerceSubscriptionChangeMetadataItemV1.partners);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, currentSku, description, displayName, effective, partners);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionChangeMetadataItemV1{" +
                "sku='" + sku + '\'' +
                ", currentSku='" + currentSku + '\'' +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", effective='" + effective + '\'' +
                ", partners=" + partners +
                '}';
    }
}
