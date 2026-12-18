// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifyinapprequestv1">SubscriptionModifyInAppRequestV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionModifyInAppRequestV1 extends AbstractAdvancedCommerceInAppRequest<AdvancedCommerceSubscriptionModifyInAppRequestV1> {
    private static final String OPERATION = "MODIFY_SUBSCRIPTION";
    private static final String VERSION = "1";

    private static final String SERIALIZED_NAME_ADD_ITEMS = "addItems";
    private static final String SERIALIZED_NAME_CHANGE_ITEMS = "changeItems";
    private static final String SERIALIZED_NAME_CURRENCY = "currency";
    private static final String SERIALIZED_NAME_DESCRIPTORS = "descriptors";
    private static final String SERIALIZED_NAME_PERIOD_CHANGE = "periodChange";
    private static final String SERIALIZED_NAME_REMOVE_ITEMS = "removeItems";
    private static final String SERIALIZED_NAME_RETAIN_BILLING_CYCLE = "retainBillingCycle";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";
    private static final String SERIALIZED_NAME_TRANSACTION_ID = "transactionId";

    @JsonProperty(SERIALIZED_NAME_ADD_ITEMS)
    private List<AdvancedCommerceSubscriptionModifyAddItem> addItems;
    @JsonProperty(SERIALIZED_NAME_CHANGE_ITEMS)
    private List<AdvancedCommerceSubscriptionModifyChangeItemV1> changeItems;
    @JsonProperty(SERIALIZED_NAME_CURRENCY)
    private String currency;
    @JsonProperty(SERIALIZED_NAME_DESCRIPTORS)
    private AdvancedCommerceSubscriptionModifyDescriptors descriptors;
    @JsonProperty(SERIALIZED_NAME_PERIOD_CHANGE)
    private AdvancedCommerceSubscriptionModifyPeriodChange periodChange;
    @JsonProperty(SERIALIZED_NAME_REMOVE_ITEMS)
    private List<AdvancedCommerceSubscriptionModifyRemoveItem> removeItems;
    @JsonProperty(value = SERIALIZED_NAME_RETAIN_BILLING_CYCLE, required = true)
    private Boolean retainBillingCycle;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;
    @JsonProperty(SERIALIZED_NAME_TAX_CODE)
    private String taxCode;
    @JsonProperty(value = SERIALIZED_NAME_TRANSACTION_ID, required = true)
    private String transactionId;

    protected AdvancedCommerceSubscriptionModifyInAppRequestV1() {
        super(OPERATION, VERSION);
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1(
            AdvancedCommerceRequestInfo requestInfo,
            Boolean retainBillingCycle,
            String transactionId
    ) {
        super(OPERATION, VERSION, requestInfo);
        this.retainBillingCycle = Objects.requireNonNull(retainBillingCycle);
        this.transactionId = Objects.requireNonNull(transactionId);
    }

    @Override
    protected AdvancedCommerceSubscriptionModifyInAppRequestV1 self() {
        return this;
    }

    /**
     * @return operation
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifyinapprequestv1">SubscriptionModifyInAppRequestV1</a>
     **/
    @Override
    public String getOperation() {
        return super.getOperation();
    }

    /**
     * A number that represents the version of the data structure or Advanced Commerce API.
     *
     * @return version
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/versionv1">versionV1</a>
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

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 addItems(List<AdvancedCommerceSubscriptionModifyAddItem> addItems) {
        validateAddItems(addItems);
        this.addItems = addItems != null ? new ArrayList<>(addItems) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 addAddItem(AdvancedCommerceSubscriptionModifyAddItem addItem) {
        Objects.requireNonNull(addItem);
        if (this.addItems == null) {
            this.addItems = new ArrayList<>();
        }
        this.addItems.add(addItem);
        return this;
    }

    /**
     * The data your app provides to add items when it makes changes to an auto-renewable subscription.
     *
     * @return addItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifyadditem">SubscriptionModifyAddItem</a>
     **/
    public List<AdvancedCommerceSubscriptionModifyAddItem> getAddItems() {
        return addItems != null ? Collections.unmodifiableList(addItems) : null;
    }

    public void setAddItems(List<AdvancedCommerceSubscriptionModifyAddItem> addItems) {
        validateAddItems(addItems);
        this.addItems = addItems != null ? new ArrayList<>(addItems) : null;
    }

    private void validateAddItems(List<AdvancedCommerceSubscriptionModifyAddItem> addItems) {
        if (addItems != null) {
            for (AdvancedCommerceSubscriptionModifyAddItem addItem : addItems) {
                if (addItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 changeItems(List<AdvancedCommerceSubscriptionModifyChangeItemV1> changeItems) {
        validateChangeItems(changeItems);
        this.changeItems = changeItems != null ? new ArrayList<>(changeItems) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 addChangeItem(AdvancedCommerceSubscriptionModifyChangeItemV1 changeItem) {
        Objects.requireNonNull(changeItem);
        if (this.changeItems == null) {
            this.changeItems = new ArrayList<>();
        }
        this.changeItems.add(changeItem);
        return this;
    }

    /**
     * @return changeItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifychangeitemv1">SubscriptionModifyChangeItemV1</a>
     **/
    public List<AdvancedCommerceSubscriptionModifyChangeItemV1> getChangeItems() {
        return changeItems != null ? Collections.unmodifiableList(changeItems) : null;
    }

    public void setChangeItems(List<AdvancedCommerceSubscriptionModifyChangeItemV1> changeItems) {
        validateChangeItems(changeItems);
        this.changeItems = changeItems != null ? new ArrayList<>(changeItems) : null;
    }

    private void validateChangeItems(List<AdvancedCommerceSubscriptionModifyChangeItemV1> changeItems) {
        if (changeItems != null) {
            for (AdvancedCommerceSubscriptionModifyChangeItemV1 changeItem : changeItems) {
                if (changeItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 currency(String currency) {
        this.currency = currency;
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
        this.currency = currency;
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 descriptors(AdvancedCommerceSubscriptionModifyDescriptors descriptors) {
        this.descriptors = descriptors;
        return this;
    }

    /**
     * The data your app provides to change the description and display name of an auto-renewable subscription.
     *
     * @return descriptors
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifydescriptors">SubscriptionModifyDescriptors</a>
     **/
    public AdvancedCommerceSubscriptionModifyDescriptors getDescriptors() {
        return descriptors;
    }

    public void setDescriptors(AdvancedCommerceSubscriptionModifyDescriptors descriptors) {
        this.descriptors = descriptors;
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 periodChange(AdvancedCommerceSubscriptionModifyPeriodChange periodChange) {
        this.periodChange = periodChange;
        return this;
    }

    /**
     * The data your app provides to change the period of an auto-renewable subscription.
     *
     * @return periodChange
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifyperiodchange">SubscriptionModifyPeriodChange</a>
     **/
    public AdvancedCommerceSubscriptionModifyPeriodChange getPeriodChange() {
        return periodChange;
    }

    public void setPeriodChange(AdvancedCommerceSubscriptionModifyPeriodChange periodChange) {
        this.periodChange = periodChange;
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 removeItems(List<AdvancedCommerceSubscriptionModifyRemoveItem> removeItems) {
        validateRemoveItems(removeItems);
        this.removeItems = removeItems != null ? new ArrayList<>(removeItems) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 addRemoveItem(AdvancedCommerceSubscriptionModifyRemoveItem removeItem) {
        Objects.requireNonNull(removeItem);
        if (this.removeItems == null) {
            this.removeItems = new ArrayList<>();
        }
        this.removeItems.add(removeItem);
        return this;
    }

    /**
     * The data your app provides to remove an item from an auto-renewable subscription.
     *
     * @return removeItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmodifyremoveitem">SubscriptionModifyRemoveItem</a>
     **/
    public List<AdvancedCommerceSubscriptionModifyRemoveItem> getRemoveItems() {
        return removeItems != null ? Collections.unmodifiableList(removeItems) : null;
    }

    public void setRemoveItems(List<AdvancedCommerceSubscriptionModifyRemoveItem> removeItems) {
        validateRemoveItems(removeItems);
        this.removeItems = removeItems != null ? new ArrayList<>(removeItems) : null;
    }

    private void validateRemoveItems(List<AdvancedCommerceSubscriptionModifyRemoveItem> removeItems) {
        if (removeItems != null) {
            for (AdvancedCommerceSubscriptionModifyRemoveItem removeItem : removeItems) {
                if (removeItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 retainBillingCycle(Boolean retainBillingCycle) {
        this.retainBillingCycle = Objects.requireNonNull(retainBillingCycle);
        return this;
    }

    /**
     * A Boolean value that determines whether to keep the existing billing cycle with the change you request.
     *
     * @return retainBillingCycle
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/retainbillingcycle">retainBillingCycle</a>
     **/
    public Boolean getRetainBillingCycle() {
        return retainBillingCycle;
    }

    public void setRetainBillingCycle(Boolean retainBillingCycle) {
        this.retainBillingCycle = Objects.requireNonNull(retainBillingCycle);
    }

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 storefront(String storefront) {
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

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 taxCode(String taxCode) {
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

    public AdvancedCommerceSubscriptionModifyInAppRequestV1 transactionId(String transactionId) {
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
        AdvancedCommerceSubscriptionModifyInAppRequestV1 advancedCommerceSubscriptionModifyInAppRequestV1 = (AdvancedCommerceSubscriptionModifyInAppRequestV1) o;
        return Objects.equals(this.addItems, advancedCommerceSubscriptionModifyInAppRequestV1.addItems) &&
                Objects.equals(this.changeItems, advancedCommerceSubscriptionModifyInAppRequestV1.changeItems) &&
                Objects.equals(this.currency, advancedCommerceSubscriptionModifyInAppRequestV1.currency) &&
                Objects.equals(this.descriptors, advancedCommerceSubscriptionModifyInAppRequestV1.descriptors) &&
                Objects.equals(this.periodChange, advancedCommerceSubscriptionModifyInAppRequestV1.periodChange) &&
                Objects.equals(this.removeItems, advancedCommerceSubscriptionModifyInAppRequestV1.removeItems) &&
                Objects.equals(this.retainBillingCycle, advancedCommerceSubscriptionModifyInAppRequestV1.retainBillingCycle) &&
                Objects.equals(this.storefront, advancedCommerceSubscriptionModifyInAppRequestV1.storefront) &&
                Objects.equals(this.taxCode, advancedCommerceSubscriptionModifyInAppRequestV1.taxCode) &&
                Objects.equals(this.transactionId, advancedCommerceSubscriptionModifyInAppRequestV1.transactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), addItems, changeItems, currency, descriptors, periodChange, removeItems, retainBillingCycle, storefront, taxCode, transactionId);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionModifyInAppRequestV1{" +
                "operation='" + getOperation() + '\'' +
                ", version='" + getVersion() + '\'' +
                ", requestInfo=" + getRequestInfo() +
                ", addItems=" + addItems +
                ", changeItems=" + changeItems +
                ", currency='" + currency + '\'' +
                ", descriptors=" + descriptors +
                ", periodChange=" + periodChange +
                ", removeItems=" + removeItems +
                ", retainBillingCycle=" + retainBillingCycle +
                ", storefront='" + storefront + '\'' +
                ", taxCode='" + taxCode + '\'' +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }
}
