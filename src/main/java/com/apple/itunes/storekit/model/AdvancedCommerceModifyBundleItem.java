// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/modifybundleitem">ModifyBundleItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceModifyBundleItem {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_APP_APPLE_ID = "appAppleId";
    private static final String SERIALIZED_NAME_APPLE_PRODUCT_ID = "appleProductId";
    private static final String SERIALIZED_NAME_CURRENT_SKU = "currentSKU";
    private static final String SERIALIZED_NAME_DESCRIPTION = "description";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_PREVIOUS_TRANSACTION_ID = "previousTransactionId";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(SERIALIZED_NAME_SKU)
    private String sku;
    @JsonProperty(SERIALIZED_NAME_APP_APPLE_ID)
    private Long appAppleId;
    @JsonProperty(SERIALIZED_NAME_APPLE_PRODUCT_ID)
    private String appleProductId;
    @JsonProperty(value = SERIALIZED_NAME_CURRENT_SKU, required = true)
    private String currentSku;
    @JsonProperty(value = SERIALIZED_NAME_DESCRIPTION, required = true)
    private String description;
    @JsonProperty(value = SERIALIZED_NAME_DISPLAY_NAME, required = true)
    private String displayName;
    @JsonProperty(SERIALIZED_NAME_PREVIOUS_TRANSACTION_ID)
    private String previousTransactionId;
    @JsonProperty(value = SERIALIZED_NAME_PRICE, required = true)
    private Long price;
    @JsonProperty(SERIALIZED_NAME_TAX_CODE)
    private String taxCode;

    protected AdvancedCommerceModifyBundleItem() {
    }

    public AdvancedCommerceModifyBundleItem(String currentSku, String description, String displayName, Long price) {
        this.currentSku = HelperValidationUtils.validateSku(Objects.requireNonNull(currentSku));
        this.description = HelperValidationUtils.validateDescription(description);
        this.displayName = HelperValidationUtils.validateDisplayName(displayName);
        this.price = Objects.requireNonNull(price);
    }

    public AdvancedCommerceModifyBundleItem sku(String sku) {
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

    public AdvancedCommerceModifyBundleItem appAppleId(Long appAppleId) {
        this.appAppleId = appAppleId;
        return this;
    }

    /**
     * @return appAppleId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/modifybundleitem">ModifyBundleItem</a>
     **/
    public Long getAppAppleId() {
        return appAppleId;
    }

    public void setAppAppleId(Long appAppleId) {
        this.appAppleId = appAppleId;
    }

    public AdvancedCommerceModifyBundleItem appleProductId(String appleProductId) {
        this.appleProductId = appleProductId;
        return this;
    }

    /**
     * @return appleProductId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/modifybundleitem">ModifyBundleItem</a>
     **/
    public String getAppleProductId() {
        return appleProductId;
    }

    public void setAppleProductId(String appleProductId) {
        this.appleProductId = appleProductId;
    }

    public AdvancedCommerceModifyBundleItem currentSku(String currentSku) {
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

    public AdvancedCommerceModifyBundleItem description(String description) {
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

    public AdvancedCommerceModifyBundleItem displayName(String displayName) {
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

    public AdvancedCommerceModifyBundleItem previousTransactionId(String previousTransactionId) {
        this.previousTransactionId = previousTransactionId;
        return this;
    }

    /**
     * A unique identifier that the App Store generates for a transaction.
     *
     * @return previousTransactionId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/transactionid">transactionId</a>
     **/
    public String getPreviousTransactionId() {
        return previousTransactionId;
    }

    public void setPreviousTransactionId(String previousTransactionId) {
        this.previousTransactionId = previousTransactionId;
    }

    public AdvancedCommerceModifyBundleItem price(Long price) {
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

    public AdvancedCommerceModifyBundleItem taxCode(String taxCode) {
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
        AdvancedCommerceModifyBundleItem advancedCommerceModifyBundleItem = (AdvancedCommerceModifyBundleItem) o;
        return Objects.equals(this.sku, advancedCommerceModifyBundleItem.sku) &&
                Objects.equals(this.appAppleId, advancedCommerceModifyBundleItem.appAppleId) &&
                Objects.equals(this.appleProductId, advancedCommerceModifyBundleItem.appleProductId) &&
                Objects.equals(this.currentSku, advancedCommerceModifyBundleItem.currentSku) &&
                Objects.equals(this.description, advancedCommerceModifyBundleItem.description) &&
                Objects.equals(this.displayName, advancedCommerceModifyBundleItem.displayName) &&
                Objects.equals(this.previousTransactionId, advancedCommerceModifyBundleItem.previousTransactionId) &&
                Objects.equals(this.price, advancedCommerceModifyBundleItem.price) &&
                Objects.equals(this.taxCode, advancedCommerceModifyBundleItem.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, appAppleId, appleProductId, currentSku, description, displayName, previousTransactionId, price, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceModifyBundleItem{" +
                "sku='" + sku + '\'' +
                ", appAppleId=" + appAppleId +
                ", appleProductId='" + appleProductId + '\'' +
                ", currentSku='" + currentSku + '\'' +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", previousTransactionId='" + previousTransactionId + '\'' +
                ", price=" + price +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
