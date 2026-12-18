// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/requestrefundrequestv1">RequestRefundRequestV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceRequestRefundRequestV1 extends AdvancedCommerceRequest<AdvancedCommerceRequestRefundRequestV1> {
    private static final String SERIALIZED_NAME_CURRENCY = "currency";
    private static final String SERIALIZED_NAME_ITEMS = "items";
    private static final String SERIALIZED_NAME_REFUND_RISKING_PREFERENCE = "refundRiskingPreference";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";

    @JsonProperty(SERIALIZED_NAME_CURRENCY)
    private String currency;
    @JsonProperty(value = SERIALIZED_NAME_ITEMS, required = true)
    private List<AdvancedCommerceRequestRefundItem> items;
    @JsonProperty(value = SERIALIZED_NAME_REFUND_RISKING_PREFERENCE, required = true)
    private Boolean refundRiskingPreference;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;

    protected AdvancedCommerceRequestRefundRequestV1() {
        super();
    }

    public AdvancedCommerceRequestRefundRequestV1(
            AdvancedCommerceRequestInfo requestInfo,
            List<AdvancedCommerceRequestRefundItem> items,
            Boolean refundRiskingPreference
    ) {
        super(requestInfo);
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
        this.refundRiskingPreference = Objects.requireNonNull(refundRiskingPreference);
    }

    @Override
    protected AdvancedCommerceRequestRefundRequestV1 self() {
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

    public AdvancedCommerceRequestRefundRequestV1 currency(String currency) {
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

    public AdvancedCommerceRequestRefundRequestV1 items(List<AdvancedCommerceRequestRefundItem> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
        return this;
    }

    public AdvancedCommerceRequestRefundRequestV1 addItem(AdvancedCommerceRequestRefundItem item) {
        Objects.requireNonNull(item);
        this.items.add(item);
        return this;
    }

    /**
     * Information about the refund request for an item, such as its SKU, the refund amount, reason, and type.
     *
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/requestrefunditem">RequestRefundItem</a>
     **/
    public List<AdvancedCommerceRequestRefundItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<AdvancedCommerceRequestRefundItem> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
    }

    public AdvancedCommerceRequestRefundRequestV1 refundRiskingPreference(Boolean refundRiskingPreference) {
        this.refundRiskingPreference = Objects.requireNonNull(refundRiskingPreference);
        return this;
    }

    /**
     * A Boolean value that indicates whether the App Store asks you for consumption data to help inform the refund decision.
     *
     * @return refundRiskingPreference
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/refundriskingpreference">refundRiskingPreference</a>
     **/
    public Boolean getRefundRiskingPreference() {
        return refundRiskingPreference;
    }

    public void setRefundRiskingPreference(Boolean refundRiskingPreference) {
        this.refundRiskingPreference = Objects.requireNonNull(refundRiskingPreference);
    }

    public AdvancedCommerceRequestRefundRequestV1 storefront(String storefront) {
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
        AdvancedCommerceRequestRefundRequestV1 advancedCommerceRequestRefundRequestV1 = (AdvancedCommerceRequestRefundRequestV1) o;
        return Objects.equals(this.currency, advancedCommerceRequestRefundRequestV1.currency) &&
                Objects.equals(this.items, advancedCommerceRequestRefundRequestV1.items) &&
                Objects.equals(this.refundRiskingPreference, advancedCommerceRequestRefundRequestV1.refundRiskingPreference) &&
                Objects.equals(this.storefront, advancedCommerceRequestRefundRequestV1.storefront);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), currency, items, refundRiskingPreference, storefront);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceRequestRefundRequestV1{" +
                "requestInfo=" + getRequestInfo() +
                ", currency='" + currency + '\'' +
                ", items=" + items +
                ", refundRiskingPreference=" + refundRiskingPreference +
                ", storefront='" + storefront + '\'' +
                '}';
    }
}
