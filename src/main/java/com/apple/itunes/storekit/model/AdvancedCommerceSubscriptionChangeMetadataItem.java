// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The metadata to change for an item, specifically its SKU, description, and display name.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionchangemetadataitem">SubscriptionChangeMetadataItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionChangeMetadataItem {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_BUNDLE_ITEMS = "bundleItems";
    private static final String SERIALIZED_NAME_CURRENT_SKU = "currentSKU";
    private static final String SERIALIZED_NAME_DESCRIPTION = "description";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(SERIALIZED_NAME_SKU)
    private String sku;
    @JsonProperty(SERIALIZED_NAME_BUNDLE_ITEMS)
    private List<AdvancedCommerceChangeMetadataBundleItem> bundleItems;
    @JsonProperty(value = SERIALIZED_NAME_CURRENT_SKU, required = true)
    private String currentSku;
    @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
    private String description;
    @JsonProperty(SERIALIZED_NAME_DISPLAY_NAME)
    private String displayName;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;
    @JsonProperty(SERIALIZED_NAME_TAX_CODE)
    private String taxCode;

    protected AdvancedCommerceSubscriptionChangeMetadataItem() {
    }

    public AdvancedCommerceSubscriptionChangeMetadataItem(String currentSku) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
    }

    public AdvancedCommerceSubscriptionChangeMetadataItem sku(String sku) {
        this.sku = HelperValidationUtils.validateSku(sku);
        return this;
    }

    /**
     * The new SKU of the item.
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

    public AdvancedCommerceSubscriptionChangeMetadataItem bundleItems(List<AdvancedCommerceChangeMetadataBundleItem> bundleItems) {
        validateBundleItems(bundleItems);
        this.bundleItems = bundleItems != null ? new ArrayList<>(bundleItems) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionChangeMetadataItem addBundleItem(AdvancedCommerceChangeMetadataBundleItem bundleItem) {
        Objects.requireNonNull(bundleItem);
        if (this.bundleItems == null) {
            this.bundleItems = new ArrayList<>();
        }
        this.bundleItems.add(bundleItem);
        return this;
    }

    /**
     * @return bundleItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/changemetadatabundleitem">ChangeMetadataBundleItem</a>
     **/
    public List<AdvancedCommerceChangeMetadataBundleItem> getBundleItems() {
        return bundleItems != null ? Collections.unmodifiableList(bundleItems) : null;
    }

    public void setBundleItems(List<AdvancedCommerceChangeMetadataBundleItem> bundleItems) {
        validateBundleItems(bundleItems);
        this.bundleItems = bundleItems != null ? new ArrayList<>(bundleItems) : null;
    }

    private void validateBundleItems(List<AdvancedCommerceChangeMetadataBundleItem> bundleItems) {
        if (bundleItems != null) {
            for (AdvancedCommerceChangeMetadataBundleItem bundleItem : bundleItems) {
                if (bundleItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionChangeMetadataItem currentSku(String currentSku) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        return this;
    }

    /**
     * The original SKU of the item.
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

    public AdvancedCommerceSubscriptionChangeMetadataItem description(String description) {
        this.description = description == null ? null : HelperValidationUtils.validateDescription(description);
        return this;
    }

    /**
     * The new description for the item.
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

    public AdvancedCommerceSubscriptionChangeMetadataItem displayName(String displayName) {
        this.displayName = displayName == null ? null : HelperValidationUtils.validateDisplayName(displayName);
        return this;
    }

    /**
     * The new display name for the item.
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

    public AdvancedCommerceSubscriptionChangeMetadataItem partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionChangeMetadataItem addPartner(AdvancedCommercePartner partner) {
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

    public AdvancedCommerceSubscriptionChangeMetadataItem taxCode(String taxCode) {
        this.taxCode = taxCode;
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
        AdvancedCommerceSubscriptionChangeMetadataItem advancedCommerceSubscriptionChangeMetadataItem = (AdvancedCommerceSubscriptionChangeMetadataItem) o;
        return Objects.equals(this.sku, advancedCommerceSubscriptionChangeMetadataItem.sku) &&
                Objects.equals(this.bundleItems, advancedCommerceSubscriptionChangeMetadataItem.bundleItems) &&
                Objects.equals(this.currentSku, advancedCommerceSubscriptionChangeMetadataItem.currentSku) &&
                Objects.equals(this.description, advancedCommerceSubscriptionChangeMetadataItem.description) &&
                Objects.equals(this.displayName, advancedCommerceSubscriptionChangeMetadataItem.displayName) &&
                Objects.equals(this.partners, advancedCommerceSubscriptionChangeMetadataItem.partners) &&
                Objects.equals(this.taxCode, advancedCommerceSubscriptionChangeMetadataItem.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, bundleItems, currentSku, description, displayName, partners, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionChangeMetadataItem{" +
                "sku='" + sku + '\'' +
                ", bundleItems=" + bundleItems +
                ", currentSku='" + currentSku + '\'' +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", partners=" + partners +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
