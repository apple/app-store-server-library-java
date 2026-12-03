// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/onetimechargecreaterequestv1">OneTimeChargeCreateRequestV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceOneTimeChargeCreateRequestV1 extends AbstractAdvancedCommerceInAppRequest<AdvancedCommerceOneTimeChargeCreateRequestV1> {
    private static final String OPERATION = "CREATE_ONE_TIME_CHARGE";
    private static final String VERSION = "1";

    private static final String SERIALIZED_NAME_CURRENCY = "currency";
    private static final String SERIALIZED_NAME_ITEM = "item";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(value = SERIALIZED_NAME_CURRENCY, required = true)
    private String currency;
    @JsonProperty(value = SERIALIZED_NAME_ITEM, required = true)
    private AdvancedCommerceOneTimeChargeItemV1 item;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;
    @JsonProperty(value = SERIALIZED_NAME_TAX_CODE, required = true)
    private String taxCode;

    protected AdvancedCommerceOneTimeChargeCreateRequestV1() {
        super(OPERATION, VERSION);
    }

    public AdvancedCommerceOneTimeChargeCreateRequestV1(
            AdvancedCommerceRequestInfo requestInfo,
            String currency,
            AdvancedCommerceOneTimeChargeItemV1 item,
            String taxCode
    ) {
        super(OPERATION, VERSION, requestInfo);
        this.currency = Objects.requireNonNull(currency);
        this.item = Objects.requireNonNull(item);
        this.taxCode = Objects.requireNonNull(taxCode);
    }

    @Override
    protected AdvancedCommerceOneTimeChargeCreateRequestV1 self() {
        return this;
    }

    /**
     * @return operation
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/onetimechargecreaterequestv1">OneTimeChargeCreateRequestV1</a>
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

    public AdvancedCommerceOneTimeChargeCreateRequestV1 currency(String currency) {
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

    public AdvancedCommerceOneTimeChargeCreateRequestV1 item(AdvancedCommerceOneTimeChargeItemV1 item) {
        this.item = Objects.requireNonNull(item);
        return this;
    }

    /**
     * @return item
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/onetimechargeitemv1">OneTimeChargeItemV1</a>
     **/
    public AdvancedCommerceOneTimeChargeItemV1 getItem() {
        return item;
    }

    public void setItem(AdvancedCommerceOneTimeChargeItemV1 item) {
        this.item = Objects.requireNonNull(item);
    }

    public AdvancedCommerceOneTimeChargeCreateRequestV1 storefront(String storefront) {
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

    public AdvancedCommerceOneTimeChargeCreateRequestV1 taxCode(String taxCode) {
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
        AdvancedCommerceOneTimeChargeCreateRequestV1 advancedCommerceOneTimeChargeCreateRequestV1 = (AdvancedCommerceOneTimeChargeCreateRequestV1) o;
        return Objects.equals(this.currency, advancedCommerceOneTimeChargeCreateRequestV1.currency) &&
                Objects.equals(this.item, advancedCommerceOneTimeChargeCreateRequestV1.item) &&
                Objects.equals(this.storefront, advancedCommerceOneTimeChargeCreateRequestV1.storefront) &&
                Objects.equals(this.taxCode, advancedCommerceOneTimeChargeCreateRequestV1.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), currency, item, storefront, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceOneTimeChargeCreateRequestV1{" +
                "operation='" + getOperation() + '\'' +
                ", version='" + getVersion() + '\'' +
                ", requestInfo=" + getRequestInfo() +
                ", currency='" + currency + '\'' +
                ", item=" + item +
                ", storefront='" + storefront + '\'' +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
