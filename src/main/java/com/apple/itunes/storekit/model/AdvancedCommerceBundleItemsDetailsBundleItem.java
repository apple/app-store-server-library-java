// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitemsdetailsbundleitem">BundleItemsDetailsBundleItem</a>
 **/
public class AdvancedCommerceBundleItemsDetailsBundleItem {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_APP_APPLE_ID = "appAppleId";
    private static final String SERIALIZED_NAME_APPLE_PRODUCT_ID = "appleProductId";
    private static final String SERIALIZED_NAME_DESCRIPTION = "description";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(value = SERIALIZED_NAME_SKU, required = true)
    private String sku;
    @JsonProperty(SERIALIZED_NAME_APP_APPLE_ID)
    private Long appAppleId;
    @JsonProperty(SERIALIZED_NAME_APPLE_PRODUCT_ID)
    private String appleProductId;
    @JsonProperty(value = SERIALIZED_NAME_DESCRIPTION, required = true)
    private String description;
    @JsonProperty(value = SERIALIZED_NAME_DISPLAY_NAME, required = true)
    private String displayName;
    @JsonProperty(value = SERIALIZED_NAME_PRICE, required = true)
    private Long price;
    @JsonProperty(value = SERIALIZED_NAME_TAX_CODE, required = true)
    private String taxCode;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    protected AdvancedCommerceBundleItemsDetailsBundleItem() {
    }

    @JsonCreator
    public AdvancedCommerceBundleItemsDetailsBundleItem(
            @JsonProperty(value = SERIALIZED_NAME_SKU, required = true) String sku,
            @JsonProperty(value = SERIALIZED_NAME_DESCRIPTION, required = true) String description,
            @JsonProperty(value = SERIALIZED_NAME_DISPLAY_NAME, required = true) String displayName,
            @JsonProperty(value = SERIALIZED_NAME_PRICE, required = true) Long price,
            @JsonProperty(value = SERIALIZED_NAME_TAX_CODE, required = true) String taxCode
    ) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
        this.description = HelperValidationUtils.validateDescription(description);
        this.displayName = HelperValidationUtils.validateDisplayName(displayName);
        this.price = Objects.requireNonNull(price);
        this.taxCode = Objects.requireNonNull(taxCode);
    }

    public AdvancedCommerceBundleItemsDetailsBundleItem sku(String sku) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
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
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
    }

    public AdvancedCommerceBundleItemsDetailsBundleItem appAppleId(Long appAppleId) {
        this.appAppleId = appAppleId;
        return this;
    }

    /**
     * @return appAppleId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitemsdetailsbundleitem">BundleItemsDetailsBundleItem</a>
     **/
    public Long getAppAppleId() {
        return appAppleId;
    }

    public void setAppAppleId(Long appAppleId) {
        this.appAppleId = appAppleId;
    }

    public AdvancedCommerceBundleItemsDetailsBundleItem appleProductId(String appleProductId) {
        this.appleProductId = appleProductId;
        return this;
    }

    /**
     * @return appleProductId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitemsdetailsbundleitem">BundleItemsDetailsBundleItem</a>
     **/
    public String getAppleProductId() {
        return appleProductId;
    }

    public void setAppleProductId(String appleProductId) {
        this.appleProductId = appleProductId;
    }

    public AdvancedCommerceBundleItemsDetailsBundleItem description(String description) {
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

    public AdvancedCommerceBundleItemsDetailsBundleItem displayName(String displayName) {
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

    public AdvancedCommerceBundleItemsDetailsBundleItem price(Long price) {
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

    public AdvancedCommerceBundleItemsDetailsBundleItem taxCode(String taxCode) {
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

    public AdvancedCommerceBundleItemsDetailsBundleItem unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommerceBundleItemsDetailsBundleItem advancedCommerceBundleItemsDetailsBundleItem = (AdvancedCommerceBundleItemsDetailsBundleItem) o;
        return Objects.equals(this.sku, advancedCommerceBundleItemsDetailsBundleItem.sku) &&
                Objects.equals(this.appAppleId, advancedCommerceBundleItemsDetailsBundleItem.appAppleId) &&
                Objects.equals(this.appleProductId, advancedCommerceBundleItemsDetailsBundleItem.appleProductId) &&
                Objects.equals(this.description, advancedCommerceBundleItemsDetailsBundleItem.description) &&
                Objects.equals(this.displayName, advancedCommerceBundleItemsDetailsBundleItem.displayName) &&
                Objects.equals(this.price, advancedCommerceBundleItemsDetailsBundleItem.price) &&
                Objects.equals(this.taxCode, advancedCommerceBundleItemsDetailsBundleItem.taxCode) &&
                Objects.equals(this.unknownFields, advancedCommerceBundleItemsDetailsBundleItem.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, appAppleId, appleProductId, description, displayName, price, taxCode, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceBundleItemsDetailsBundleItem{" +
                "sku='" + sku + '\'' +
                ", appAppleId=" + appAppleId +
                ", appleProductId='" + appleProductId + '\'' +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", price=" + price +
                ", taxCode='" + taxCode + '\'' +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
