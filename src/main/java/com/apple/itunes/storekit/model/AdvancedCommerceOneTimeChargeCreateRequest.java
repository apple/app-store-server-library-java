// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The request data your app provides when a customer purchases a one-time-charge product.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/onetimechargecreaterequest">OneTimeChargeCreateRequest</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceOneTimeChargeCreateRequest extends AbstractAdvancedCommerceInAppRequest<AdvancedCommerceOneTimeChargeCreateRequest> {
    private static final String OPERATION = "CREATE_ONE_TIME_CHARGE";
    private static final String VERSION = "2";

    private static final String SERIALIZED_NAME_CURRENCY = "currency";
    private static final String SERIALIZED_NAME_ITEMS = "items";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(value = SERIALIZED_NAME_CURRENCY, required = true)
    private String currency;
    @JsonProperty(value = SERIALIZED_NAME_ITEMS, required = true)
    private List<AdvancedCommerceOneTimeChargeItem> items;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;
    @JsonProperty(SERIALIZED_NAME_TAX_CODE)
    private String taxCode;

    protected AdvancedCommerceOneTimeChargeCreateRequest() {
        super(OPERATION, VERSION);
    }

    public AdvancedCommerceOneTimeChargeCreateRequest(
            AdvancedCommerceRequestInfo requestInfo,
            String currency,
            List<AdvancedCommerceOneTimeChargeItem> items
    ) {
        super(OPERATION, VERSION, requestInfo);
        this.currency = Objects.requireNonNull(currency);
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
    }

    @Override
    protected AdvancedCommerceOneTimeChargeCreateRequest self() {
        return this;
    }

    /**
     * The constant that represents the operation of this request.
     *
     * @return operation
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/onetimechargecreaterequest">OneTimeChargeCreateRequest</a>
     **/
    @Override
    public String getOperation() {
        return super.getOperation();
    }

    /**
     * The version number of the API.
     *
     * @return version
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/version">version</a>
     **/
    @Override
    public String getVersion() {
        return super.getVersion();
    }

    /**
     * The metadata of the request.
     *
     * @return requestInfo
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/requestinfo">RequestInfo</a>
     **/
    @Override
    public AdvancedCommerceRequestInfo getRequestInfo() {
        return super.getRequestInfo();
    }

    public AdvancedCommerceOneTimeChargeCreateRequest currency(String currency) {
        this.currency = Objects.requireNonNull(currency);
        return this;
    }

    /**
     * The currency of the price of the product.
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

    public AdvancedCommerceOneTimeChargeCreateRequest items(List<AdvancedCommerceOneTimeChargeItem> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
        return this;
    }

    public AdvancedCommerceOneTimeChargeCreateRequest addItem(AdvancedCommerceOneTimeChargeItem item) {
        Objects.requireNonNull(item);
        this.items.add(item);
        return this;
    }

    /**
     * The details of the products for purchase.
     *
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/onetimechargeitem">OneTimeChargeItem</a>
     **/
    public List<AdvancedCommerceOneTimeChargeItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<AdvancedCommerceOneTimeChargeItem> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
    }

    public AdvancedCommerceOneTimeChargeCreateRequest storefront(String storefront) {
        this.storefront = storefront;
        return this;
    }

    /**
     * The storefront for the transaction.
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

    public AdvancedCommerceOneTimeChargeCreateRequest taxCode(String taxCode) {
        this.taxCode = taxCode;
        return this;
    }

    /**
     * The tax code for the products.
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
        if (!super.equals(o)) {
            return false;
        }
        AdvancedCommerceOneTimeChargeCreateRequest advancedCommerceOneTimeChargeCreateRequest = (AdvancedCommerceOneTimeChargeCreateRequest) o;
        return Objects.equals(this.currency, advancedCommerceOneTimeChargeCreateRequest.currency) &&
                Objects.equals(this.items, advancedCommerceOneTimeChargeCreateRequest.items) &&
                Objects.equals(this.storefront, advancedCommerceOneTimeChargeCreateRequest.storefront) &&
                Objects.equals(this.taxCode, advancedCommerceOneTimeChargeCreateRequest.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), currency, items, storefront, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceOneTimeChargeCreateRequest{" +
                "operation='" + getOperation() + '\'' +
                ", version='" + getVersion() + '\'' +
                ", requestInfo=" + getRequestInfo() +
                ", currency='" + currency + '\'' +
                ", items=" + items +
                ", storefront='" + storefront + '\'' +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
