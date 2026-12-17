// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionpricechangerequestv1">SubscriptionPriceChangeRequestV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionPriceChangeRequestV1 extends AdvancedCommerceRequest<AdvancedCommerceSubscriptionPriceChangeRequestV1> {
    private static final String SERIALIZED_NAME_CURRENCY = "currency";
    private static final String SERIALIZED_NAME_ITEMS = "items";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";

    @JsonProperty(SERIALIZED_NAME_CURRENCY)
    private String currency;
    @JsonProperty(value = SERIALIZED_NAME_ITEMS, required = true)
    private List<AdvancedCommerceSubscriptionPriceChangeItemV1> items;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;

    protected AdvancedCommerceSubscriptionPriceChangeRequestV1() {
        super();
    }

    public AdvancedCommerceSubscriptionPriceChangeRequestV1(
            AdvancedCommerceRequestInfo requestInfo,
            List<AdvancedCommerceSubscriptionPriceChangeItemV1> items
    ) {
        super(requestInfo);
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
    }

    @Override
    protected AdvancedCommerceSubscriptionPriceChangeRequestV1 self() {
        return this;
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

    public AdvancedCommerceSubscriptionPriceChangeRequestV1 currency(String currency) {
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

    public AdvancedCommerceSubscriptionPriceChangeRequestV1 items(List<AdvancedCommerceSubscriptionPriceChangeItemV1> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
        return this;
    }

    public AdvancedCommerceSubscriptionPriceChangeRequestV1 addItem(AdvancedCommerceSubscriptionPriceChangeItemV1 item) {
        Objects.requireNonNull(item);
        this.items.add(item);
        return this;
    }

    /**
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionpricechangeitemv1">SubscriptionPriceChangeItemV1</a>
     **/
    public List<AdvancedCommerceSubscriptionPriceChangeItemV1> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<AdvancedCommerceSubscriptionPriceChangeItemV1> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
    }

    public AdvancedCommerceSubscriptionPriceChangeRequestV1 storefront(String storefront) {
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
        AdvancedCommerceSubscriptionPriceChangeRequestV1 advancedCommerceSubscriptionPriceChangeRequestV1 = (AdvancedCommerceSubscriptionPriceChangeRequestV1) o;
        return Objects.equals(this.currency, advancedCommerceSubscriptionPriceChangeRequestV1.currency) &&
                Objects.equals(this.items, advancedCommerceSubscriptionPriceChangeRequestV1.items) &&
                Objects.equals(this.storefront, advancedCommerceSubscriptionPriceChangeRequestV1.storefront);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), currency, items, storefront);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionPriceChangeRequestV1{" +
                "requestInfo=" + getRequestInfo() +
                ", currency='" + currency + '\'' +
                ", items=" + items +
                ", storefront='" + storefront + '\'' +
                '}';
    }
}
