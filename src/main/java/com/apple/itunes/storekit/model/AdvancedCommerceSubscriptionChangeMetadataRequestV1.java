// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionchangemetadatarequestv1">SubscriptionChangeMetadataRequestV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionChangeMetadataRequestV1 extends AdvancedCommerceRequest<AdvancedCommerceSubscriptionChangeMetadataRequestV1> {
    private static final String SERIALIZED_NAME_DESCRIPTORS = "descriptors";
    private static final String SERIALIZED_NAME_ITEMS = "items";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(SERIALIZED_NAME_DESCRIPTORS)
    private AdvancedCommerceSubscriptionChangeMetadataDescriptors descriptors;
    @JsonProperty(SERIALIZED_NAME_ITEMS)
    private List<AdvancedCommerceSubscriptionChangeMetadataItemV1> items;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;
    @JsonProperty(SERIALIZED_NAME_TAX_CODE)
    private String taxCode;

    protected AdvancedCommerceSubscriptionChangeMetadataRequestV1() {
        super();
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequestV1(AdvancedCommerceRequestInfo requestInfo) {
        super(requestInfo);
    }

    @Override
    protected AdvancedCommerceSubscriptionChangeMetadataRequestV1 self() {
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

    public AdvancedCommerceSubscriptionChangeMetadataRequestV1 descriptors(AdvancedCommerceSubscriptionChangeMetadataDescriptors descriptors) {
        this.descriptors = descriptors;
        return this;
    }

    /**
     * The subscription metadata to change, specifically the description and display name.
     *
     * @return descriptors
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionchangemetadatadescriptors">SubscriptionChangeMetadataDescriptors</a>
     **/
    public AdvancedCommerceSubscriptionChangeMetadataDescriptors getDescriptors() {
        return descriptors;
    }

    public void setDescriptors(AdvancedCommerceSubscriptionChangeMetadataDescriptors descriptors) {
        this.descriptors = descriptors;
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequestV1 items(List<AdvancedCommerceSubscriptionChangeMetadataItemV1> items) {
        validateItems(items);
        this.items = items != null ? new ArrayList<>(items) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequestV1 addItem(AdvancedCommerceSubscriptionChangeMetadataItemV1 item) {
        Objects.requireNonNull(item);
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        this.items.add(item);
        return this;
    }

    /**
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionchangemetadataitemv1">SubscriptionChangeMetadataItemV1</a>
     **/
    public List<AdvancedCommerceSubscriptionChangeMetadataItemV1> getItems() {
        return items != null ? Collections.unmodifiableList(items) : null;
    }

    public void setItems(List<AdvancedCommerceSubscriptionChangeMetadataItemV1> items) {
        validateItems(items);
        this.items = items != null ? new ArrayList<>(items) : null;
    }

    private void validateItems(List<AdvancedCommerceSubscriptionChangeMetadataItemV1> items) {
        if (items != null) {
            for (AdvancedCommerceSubscriptionChangeMetadataItemV1 item : items) {
                if (item == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequestV1 storefront(String storefront) {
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

    public AdvancedCommerceSubscriptionChangeMetadataRequestV1 taxCode(String taxCode) {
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
        if (!super.equals(o)) {
            return false;
        }
        AdvancedCommerceSubscriptionChangeMetadataRequestV1 advancedCommerceSubscriptionChangeMetadataRequestV1 = (AdvancedCommerceSubscriptionChangeMetadataRequestV1) o;
        return Objects.equals(this.descriptors, advancedCommerceSubscriptionChangeMetadataRequestV1.descriptors) &&
                Objects.equals(this.items, advancedCommerceSubscriptionChangeMetadataRequestV1.items) &&
                Objects.equals(this.storefront, advancedCommerceSubscriptionChangeMetadataRequestV1.storefront) &&
                Objects.equals(this.taxCode, advancedCommerceSubscriptionChangeMetadataRequestV1.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), descriptors, items, storefront, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionChangeMetadataRequestV1{" +
                "requestInfo=" + getRequestInfo() +
                ", descriptors=" + descriptors +
                ", items=" + items +
                ", storefront='" + storefront + '\'' +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
