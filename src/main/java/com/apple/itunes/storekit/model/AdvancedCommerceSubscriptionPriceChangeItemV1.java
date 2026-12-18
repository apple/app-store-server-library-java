// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionpricechangeitemv1">SubscriptionPriceChangeItemV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionPriceChangeItemV1 extends AbstractAdvancedCommerceBaseItem {
    private static final String SERIALIZED_NAME_DEPENDENT_SKUS = "dependentSKUs";
    private static final String SERIALIZED_NAME_PRICE = "price";

    @JsonProperty(SERIALIZED_NAME_DEPENDENT_SKUS)
    private List<String> dependentSKUs;
    @JsonProperty(SERIALIZED_NAME_PRICE)
    private Long price;

    protected AdvancedCommerceSubscriptionPriceChangeItemV1() {
        super();
    }

    public AdvancedCommerceSubscriptionPriceChangeItemV1(String sku) {
        super(sku);
    }

    @Override
    protected AdvancedCommerceSubscriptionPriceChangeItemV1 self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionPriceChangeItemV1 sku(String sku) {
        return (AdvancedCommerceSubscriptionPriceChangeItemV1) super.sku(sku);
    }

    /**
     * The product identifier of an Apple In-App Purchase product you manage in your own system.
     *
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    @Override
    public String getSku() {
        return super.getSku();
    }

    public AdvancedCommerceSubscriptionPriceChangeItemV1 dependentSKUs(List<String> dependentSKUs) {
        validateDependentSKUs(dependentSKUs);
        this.dependentSKUs = dependentSKUs != null ? new ArrayList<>(dependentSKUs) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionPriceChangeItemV1 addDependentSKU(String dependentSKU) {
        Objects.requireNonNull(dependentSKU);
        HelperValidationUtils.validateSku(dependentSKU);
        if (this.dependentSKUs == null) {
            this.dependentSKUs = new ArrayList<>();
        }
        this.dependentSKUs.add(dependentSKU);
        return this;
    }

    /**
     * The product identifier of a dependent SKU in a subscription price change.
     *
     * @return dependentSKUs
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/dependentsku">dependentSKU</a>
     **/
    public List<String> getDependentSKUs() {
        return dependentSKUs != null ? Collections.unmodifiableList(dependentSKUs) : null;
    }

    public void setDependentSKUs(List<String> dependentSKUs) {
        validateDependentSKUs(dependentSKUs);
        this.dependentSKUs = dependentSKUs != null ? new ArrayList<>(dependentSKUs) : null;
    }

    private void validateDependentSKUs(List<String> dependentSKUs) {
        if (dependentSKUs != null) {
            for (String sku : dependentSKUs) {
                if (sku == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
                HelperValidationUtils.validateSku(sku);
            }
        }
    }

    public AdvancedCommerceSubscriptionPriceChangeItemV1 price(Long price) {
        this.price = price;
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
        this.price = price;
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
        AdvancedCommerceSubscriptionPriceChangeItemV1 advancedCommerceSubscriptionPriceChangeItemV1 = (AdvancedCommerceSubscriptionPriceChangeItemV1) o;
        return Objects.equals(this.dependentSKUs, advancedCommerceSubscriptionPriceChangeItemV1.dependentSKUs) &&
                Objects.equals(this.price, advancedCommerceSubscriptionPriceChangeItemV1.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), dependentSKUs, price);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionPriceChangeItemV1{" +
                "sku='" + getSku() + '\'' +
                ", dependentSKUs=" + dependentSKUs +
                ", price=" + price +
                '}';
    }
}
