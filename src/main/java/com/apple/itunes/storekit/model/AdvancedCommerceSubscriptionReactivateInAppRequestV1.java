// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionreactivateinapprequestv1">SubscriptionReactivateInAppRequestV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionReactivateInAppRequestV1 extends AbstractAdvancedCommerceInAppRequest<AdvancedCommerceSubscriptionReactivateInAppRequestV1> {
    private static final String OPERATION = "REACTIVATE_SUBSCRIPTION";
    private static final String VERSION = "1";

    private static final String SERIALIZED_NAME_ITEMS = "items";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";
    private static final String SERIALIZED_NAME_TRANSACTION_ID = "transactionId";

    @JsonProperty(SERIALIZED_NAME_ITEMS)
    private List<AdvancedCommerceSubscriptionReactivateItem> items;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;
    @JsonProperty(value = SERIALIZED_NAME_TRANSACTION_ID, required = true)
    private String transactionId;

    protected AdvancedCommerceSubscriptionReactivateInAppRequestV1() {
        super(OPERATION, VERSION);
    }

    public AdvancedCommerceSubscriptionReactivateInAppRequestV1(
            AdvancedCommerceRequestInfo requestInfo,
            String transactionId
    ) {
        super(OPERATION, VERSION, requestInfo);
        this.transactionId = Objects.requireNonNull(transactionId);
    }

    @Override
    protected AdvancedCommerceSubscriptionReactivateInAppRequestV1 self() {
        return this;
    }

    /**
     * @return operation
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionreactivateinapprequestv1">SubscriptionReactivateInAppRequestV1</a>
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

    public AdvancedCommerceSubscriptionReactivateInAppRequestV1 items(List<AdvancedCommerceSubscriptionReactivateItem> items) {
        validateItems(items);
        this.items = items != null ? new ArrayList<>(items) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionReactivateInAppRequestV1 addItem(AdvancedCommerceSubscriptionReactivateItem item) {
        Objects.requireNonNull(item);
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        this.items.add(item);
        return this;
    }

    /**
     * An item in a subscription to reactivate.
     *
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionreactivateitem">SubscriptionReactivateItem</a>
     **/
    public List<AdvancedCommerceSubscriptionReactivateItem> getItems() {
        return items != null ? Collections.unmodifiableList(items) : null;
    }

    public void setItems(List<AdvancedCommerceSubscriptionReactivateItem> items) {
        validateItems(items);
        this.items = items != null ? new ArrayList<>(items) : null;
    }

    private void validateItems(List<AdvancedCommerceSubscriptionReactivateItem> items) {
        if (items != null) {
            for (AdvancedCommerceSubscriptionReactivateItem item : items) {
                if (item == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionReactivateInAppRequestV1 storefront(String storefront) {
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

    public AdvancedCommerceSubscriptionReactivateInAppRequestV1 transactionId(String transactionId) {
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
        AdvancedCommerceSubscriptionReactivateInAppRequestV1 advancedCommerceSubscriptionReactivateInAppRequestV1 = (AdvancedCommerceSubscriptionReactivateInAppRequestV1) o;
        return Objects.equals(this.items, advancedCommerceSubscriptionReactivateInAppRequestV1.items) &&
                Objects.equals(this.storefront, advancedCommerceSubscriptionReactivateInAppRequestV1.storefront) &&
                Objects.equals(this.transactionId, advancedCommerceSubscriptionReactivateInAppRequestV1.transactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), items, storefront, transactionId);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionReactivateInAppRequestV1{" +
                "operation='" + getOperation() + '\'' +
                ", version='" + getVersion() + '\'' +
                ", requestInfo=" + getRequestInfo() +
                ", items=" + items +
                ", storefront='" + storefront + '\'' +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }
}
