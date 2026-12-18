// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigraterequestv1">SubscriptionMigrateRequestV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionMigrateRequestV1 extends AdvancedCommerceRequest<AdvancedCommerceSubscriptionMigrateRequestV1> {
    private static final String SERIALIZED_NAME_DESCRIPTORS = "descriptors";
    private static final String SERIALIZED_NAME_ITEMS = "items";
    private static final String SERIALIZED_NAME_RENEWAL_ITEMS = "renewalItems";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";
    private static final String SERIALIZED_NAME_TARGET_PRODUCT_ID = "targetProductId";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(value = SERIALIZED_NAME_DESCRIPTORS, required = true)
    private AdvancedCommerceSubscriptionMigrateDescriptors descriptors;
    @JsonProperty(value = SERIALIZED_NAME_ITEMS, required = true)
    private List<AdvancedCommerceSubscriptionMigrateItemV1> items;
    @JsonProperty(SERIALIZED_NAME_RENEWAL_ITEMS)
    private List<AdvancedCommerceSubscriptionMigrateRenewalItem> renewalItems;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;
    @JsonProperty(value = SERIALIZED_NAME_TARGET_PRODUCT_ID, required = true)
    private String targetProductId;
    @JsonProperty(value = SERIALIZED_NAME_TAX_CODE, required = true)
    private String taxCode;

    protected AdvancedCommerceSubscriptionMigrateRequestV1() {
        super();
    }

    public AdvancedCommerceSubscriptionMigrateRequestV1(
            AdvancedCommerceRequestInfo requestInfo,
            AdvancedCommerceSubscriptionMigrateDescriptors descriptors,
            List<AdvancedCommerceSubscriptionMigrateItemV1> items,
            String targetProductId,
            String taxCode
    ) {
        super(requestInfo);
        this.descriptors = Objects.requireNonNull(descriptors);
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
        this.targetProductId = Objects.requireNonNull(targetProductId);
        this.taxCode = Objects.requireNonNull(taxCode);
    }

    @Override
    protected AdvancedCommerceSubscriptionMigrateRequestV1 self() {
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

    public AdvancedCommerceSubscriptionMigrateRequestV1 descriptors(AdvancedCommerceSubscriptionMigrateDescriptors descriptors) {
        this.descriptors = Objects.requireNonNull(descriptors);
        return this;
    }

    /**
     * The description and display name of the subscription to migrate to that you manage.
     *
     * @return descriptors
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigratedescriptors">SubscriptionMigrateDescriptors</a>
     **/
    public AdvancedCommerceSubscriptionMigrateDescriptors getDescriptors() {
        return descriptors;
    }

    public void setDescriptors(AdvancedCommerceSubscriptionMigrateDescriptors descriptors) {
        this.descriptors = Objects.requireNonNull(descriptors);
    }

    public AdvancedCommerceSubscriptionMigrateRequestV1 items(List<AdvancedCommerceSubscriptionMigrateItemV1> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
        return this;
    }

    public AdvancedCommerceSubscriptionMigrateRequestV1 addItem(AdvancedCommerceSubscriptionMigrateItemV1 item) {
        Objects.requireNonNull(item);
        this.items.add(item);
        return this;
    }

    /**
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigrateitemv1">SubscriptionMigrateItemV1</a>
     **/
    public List<AdvancedCommerceSubscriptionMigrateItemV1> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<AdvancedCommerceSubscriptionMigrateItemV1> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
    }

    public AdvancedCommerceSubscriptionMigrateRequestV1 renewalItems(List<AdvancedCommerceSubscriptionMigrateRenewalItem> renewalItems) {
        validateRenewalItems(renewalItems);
        this.renewalItems = renewalItems != null ? new ArrayList<>(renewalItems) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionMigrateRequestV1 addRenewalItem(AdvancedCommerceSubscriptionMigrateRenewalItem renewalItem) {
        Objects.requireNonNull(renewalItem);
        if (this.renewalItems == null) {
            this.renewalItems = new ArrayList<>();
        }
        this.renewalItems.add(renewalItem);
        return this;
    }

    /**
     * The item information that replaces a migrated subscription item when the subscription renews.
     *
     * @return renewalItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigraterenewalitem">SubscriptionMigrateRenewalItem</a>
     **/
    public List<AdvancedCommerceSubscriptionMigrateRenewalItem> getRenewalItems() {
        return renewalItems != null ? Collections.unmodifiableList(renewalItems) : null;
    }

    public void setRenewalItems(List<AdvancedCommerceSubscriptionMigrateRenewalItem> renewalItems) {
        validateRenewalItems(renewalItems);
        this.renewalItems = renewalItems != null ? new ArrayList<>(renewalItems) : null;
    }

    private void validateRenewalItems(List<AdvancedCommerceSubscriptionMigrateRenewalItem> renewalItems) {
        if (renewalItems != null) {
            for (AdvancedCommerceSubscriptionMigrateRenewalItem renewalItem : renewalItems) {
                if (renewalItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionMigrateRequestV1 storefront(String storefront) {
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

    public AdvancedCommerceSubscriptionMigrateRequestV1 targetProductId(String targetProductId) {
        this.targetProductId = Objects.requireNonNull(targetProductId);
        return this;
    }

    /**
     * A generic product identifier that represents all Advanced Commerce API products to App Store Connect, which you use when you migrate a product.
     *
     * @return targetProductId
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/targetproductid">targetProductId</a>
     **/
    public String getTargetProductId() {
        return targetProductId;
    }

    public void setTargetProductId(String targetProductId) {
        this.targetProductId = Objects.requireNonNull(targetProductId);
    }

    public AdvancedCommerceSubscriptionMigrateRequestV1 taxCode(String taxCode) {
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
        AdvancedCommerceSubscriptionMigrateRequestV1 advancedCommerceSubscriptionMigrateRequestV1 = (AdvancedCommerceSubscriptionMigrateRequestV1) o;
        return Objects.equals(this.descriptors, advancedCommerceSubscriptionMigrateRequestV1.descriptors) &&
                Objects.equals(this.items, advancedCommerceSubscriptionMigrateRequestV1.items) &&
                Objects.equals(this.renewalItems, advancedCommerceSubscriptionMigrateRequestV1.renewalItems) &&
                Objects.equals(this.storefront, advancedCommerceSubscriptionMigrateRequestV1.storefront) &&
                Objects.equals(this.targetProductId, advancedCommerceSubscriptionMigrateRequestV1.targetProductId) &&
                Objects.equals(this.taxCode, advancedCommerceSubscriptionMigrateRequestV1.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), descriptors, items, renewalItems, storefront, targetProductId, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionMigrateRequestV1{" +
                "requestInfo=" + getRequestInfo() +
                ", descriptors=" + descriptors +
                ", items=" + items +
                ", renewalItems=" + renewalItems +
                ", storefront='" + storefront + '\'' +
                ", targetProductId='" + targetProductId + '\'' +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
