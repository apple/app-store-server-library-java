// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/migratebundleitem">MigrateBundleItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceMigrateBundleItem {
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
    @JsonProperty(SERIALIZED_NAME_TAX_CODE)
    private String taxCode;

    protected AdvancedCommerceMigrateBundleItem() {
    }

    public AdvancedCommerceMigrateBundleItem(String sku, String description, String displayName, Long price) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
        this.description = HelperValidationUtils.validateDescription(description);
        this.displayName = HelperValidationUtils.validateDisplayName(displayName);
        this.price = Objects.requireNonNull(price);
    }

    public AdvancedCommerceMigrateBundleItem sku(String sku) {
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

    public AdvancedCommerceMigrateBundleItem appAppleId(Long appAppleId) {
        this.appAppleId = appAppleId;
        return this;
    }

    /**
     * @return appAppleId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/migratebundleitem">MigrateBundleItem</a>
     **/
    public Long getAppAppleId() {
        return appAppleId;
    }

    public void setAppAppleId(Long appAppleId) {
        this.appAppleId = appAppleId;
    }

    public AdvancedCommerceMigrateBundleItem appleProductId(String appleProductId) {
        this.appleProductId = appleProductId;
        return this;
    }

    /**
     * @return appleProductId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/migratebundleitem">MigrateBundleItem</a>
     **/
    public String getAppleProductId() {
        return appleProductId;
    }

    public void setAppleProductId(String appleProductId) {
        this.appleProductId = appleProductId;
    }

    public AdvancedCommerceMigrateBundleItem description(String description) {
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

    public AdvancedCommerceMigrateBundleItem displayName(String displayName) {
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

    public AdvancedCommerceMigrateBundleItem price(Long price) {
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

    public AdvancedCommerceMigrateBundleItem taxCode(String taxCode) {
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
        AdvancedCommerceMigrateBundleItem advancedCommerceMigrateBundleItem = (AdvancedCommerceMigrateBundleItem) o;
        return Objects.equals(this.sku, advancedCommerceMigrateBundleItem.sku) &&
                Objects.equals(this.appAppleId, advancedCommerceMigrateBundleItem.appAppleId) &&
                Objects.equals(this.appleProductId, advancedCommerceMigrateBundleItem.appleProductId) &&
                Objects.equals(this.description, advancedCommerceMigrateBundleItem.description) &&
                Objects.equals(this.displayName, advancedCommerceMigrateBundleItem.displayName) &&
                Objects.equals(this.price, advancedCommerceMigrateBundleItem.price) &&
                Objects.equals(this.taxCode, advancedCommerceMigrateBundleItem.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, appAppleId, appleProductId, description, displayName, price, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceMigrateBundleItem{" +
                "sku='" + sku + '\'' +
                ", appAppleId=" + appAppleId +
                ", appleProductId='" + appleProductId + '\'' +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", price=" + price +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
