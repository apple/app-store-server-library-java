// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The request data your app provides to make changes to an auto-renewable subscription.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifyinapprequest">SubscriptionModifyInAppRequest</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionModifyInAppRequest extends AbstractAdvancedCommerceInAppRequest<AdvancedCommerceSubscriptionModifyInAppRequest> {
    private static final String OPERATION = "MODIFY_SUBSCRIPTION";
    private static final String VERSION = "2";

    private static final String SERIALIZED_NAME_CHANGE_ITEMS = "changeItems";
    private static final String SERIALIZED_NAME_CURRENCY = "currency";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_EFFECTIVE = "effective";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";
    private static final String SERIALIZED_NAME_TRANSACTION_ID = "transactionId";

    @JsonProperty(value = SERIALIZED_NAME_CHANGE_ITEMS, required = true)
    private List<AdvancedCommerceSubscriptionModifyChangeItem> changeItems;
    @JsonProperty(value = SERIALIZED_NAME_CURRENCY, required = true)
    private String currency;
    @JsonProperty(SERIALIZED_NAME_DISPLAY_NAME)
    private String displayName;
    @JsonProperty(value = SERIALIZED_NAME_EFFECTIVE, required = true)
    private String effective;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;
    @JsonProperty(value = SERIALIZED_NAME_TRANSACTION_ID, required = true)
    private String transactionId;

    protected AdvancedCommerceSubscriptionModifyInAppRequest() {
        super(OPERATION, VERSION);
    }

    public AdvancedCommerceSubscriptionModifyInAppRequest(
            AdvancedCommerceRequestInfo requestInfo,
            List<AdvancedCommerceSubscriptionModifyChangeItem> changeItems,
            String currency,
            AdvancedCommerceEffective effective,
            String transactionId
    ) {
        super(OPERATION, VERSION, requestInfo);
        this.changeItems = new ArrayList<>(HelperValidationUtils.validateItems(changeItems));
        this.currency = Objects.requireNonNull(currency);
        this.effective = Objects.requireNonNull(effective).getValue();
        this.transactionId = Objects.requireNonNull(transactionId);
    }

    public AdvancedCommerceSubscriptionModifyInAppRequest(
            AdvancedCommerceRequestInfo requestInfo,
            List<AdvancedCommerceSubscriptionModifyChangeItem> changeItems,
            String currency,
            String rawEffective,
            String transactionId
    ) {
        super(OPERATION, VERSION, requestInfo);
        this.changeItems = new ArrayList<>(HelperValidationUtils.validateItems(changeItems));
        this.currency = Objects.requireNonNull(currency);
        this.effective = Objects.requireNonNull(rawEffective);
        this.transactionId = Objects.requireNonNull(transactionId);
    }

    @Override
    protected AdvancedCommerceSubscriptionModifyInAppRequest self() {
        return this;
    }

    /**
     * @return operation
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifyinapprequest">SubscriptionModifyInAppRequest</a>
     **/
    @Override
    public String getOperation() {
        return super.getOperation();
    }

    /**
     * A number that represents the version of the data structure or Advanced Commerce API.
     *
     * @return version
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/version">version</a>
     **/
    @Override
    public String getVersion() {
        return super.getVersion();
    }

    /**
     * The metadata to include in server requests.
     *
     * @return requestInfo
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/requestinfo">RequestInfo</a>
     **/
    @Override
    public AdvancedCommerceRequestInfo getRequestInfo() {
        return super.getRequestInfo();
    }

    public AdvancedCommerceSubscriptionModifyInAppRequest changeItems(List<AdvancedCommerceSubscriptionModifyChangeItem> changeItems) {
        this.changeItems = new ArrayList<>(HelperValidationUtils.validateItems(changeItems));
        return this;
    }

    public AdvancedCommerceSubscriptionModifyInAppRequest addChangeItem(AdvancedCommerceSubscriptionModifyChangeItem changeItem) {
        Objects.requireNonNull(changeItem);
        this.changeItems.add(changeItem);
        return this;
    }

    /**
     * The data your app provides to change an item of an auto-renewable subscription.
     *
     * @return changeItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifychangeitem">SubscriptionModifyChangeItem</a>
     **/
    public List<AdvancedCommerceSubscriptionModifyChangeItem> getChangeItems() {
        return Collections.unmodifiableList(changeItems);
    }

    public void setChangeItems(List<AdvancedCommerceSubscriptionModifyChangeItem> changeItems) {
        this.changeItems = new ArrayList<>(HelperValidationUtils.validateItems(changeItems));
    }

    public AdvancedCommerceSubscriptionModifyInAppRequest currency(String currency) {
        this.currency = Objects.requireNonNull(currency);
        return this;
    }

    /**
     * The three-letter ISO 4217 currency code for the price of a product.
     *
     * @return currency
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/currency">currency</a>
     **/
    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = Objects.requireNonNull(currency);
    }

    public AdvancedCommerceSubscriptionModifyInAppRequest displayName(String displayName) {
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

    public AdvancedCommerceSubscriptionModifyInAppRequest effective(AdvancedCommerceEffective effective) {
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

    public AdvancedCommerceSubscriptionModifyInAppRequest storefront(String storefront) {
        this.storefront = storefront;
        return this;
    }

    /**
     * A three-letter code that represents the country or region associated with the App Store storefront.
     *
     * @return storefront
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/storefront">storefront</a>
     **/
    public String getStorefront() {
        return storefront;
    }

    public void setStorefront(String storefront) {
        this.storefront = storefront;
    }

    public AdvancedCommerceSubscriptionModifyInAppRequest transactionId(String transactionId) {
        this.transactionId = Objects.requireNonNull(transactionId);
        return this;
    }

    /**
     * A unique identifier that the App Store generates for a transaction.
     *
     * @return transactionId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/transactionid">transactionId</a>
     **/
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = Objects.requireNonNull(transactionId);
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
        AdvancedCommerceSubscriptionModifyInAppRequest advancedCommerceSubscriptionModifyInAppRequest = (AdvancedCommerceSubscriptionModifyInAppRequest) o;
        return Objects.equals(this.changeItems, advancedCommerceSubscriptionModifyInAppRequest.changeItems) &&
                Objects.equals(this.currency, advancedCommerceSubscriptionModifyInAppRequest.currency) &&
                Objects.equals(this.displayName, advancedCommerceSubscriptionModifyInAppRequest.displayName) &&
                Objects.equals(this.effective, advancedCommerceSubscriptionModifyInAppRequest.effective) &&
                Objects.equals(this.storefront, advancedCommerceSubscriptionModifyInAppRequest.storefront) &&
                Objects.equals(this.transactionId, advancedCommerceSubscriptionModifyInAppRequest.transactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), changeItems, currency, displayName, effective, storefront, transactionId);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionModifyInAppRequest{" +
                "operation='" + getOperation() + '\'' +
                ", version='" + getVersion() + '\'' +
                ", requestInfo=" + getRequestInfo() +
                ", changeItems=" + changeItems +
                ", currency='" + currency + '\'' +
                ", displayName='" + displayName + '\'' +
                ", effective='" + effective + '\'' +
                ", storefront='" + storefront + '\'' +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }
}
