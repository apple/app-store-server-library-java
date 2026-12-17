// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The subscription details you provide to migrate a subscription from Apple In-App Purchase to the Advanced Commerce API, such as descriptors, items, storefront, and more.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigraterequest">SubscriptionMigrateRequest</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionMigrateRequest extends AdvancedCommerceRequest<AdvancedCommerceSubscriptionMigrateRequest> {
    private static final String SERIALIZED_NAME_DESCRIPTION = "description";
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_ITEMS = "items";
    private static final String SERIALIZED_NAME_RENEWAL_ITEMS = "renewalItems";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";
    private static final String SERIALIZED_NAME_TARGET_PRODUCT_ID = "targetProductId";
    private static final String SERIALIZED_NAME_TAX_CODE = "taxCode";

    @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
    private String description;
    @JsonProperty(SERIALIZED_NAME_DISPLAY_NAME)
    private String displayName;
    @JsonProperty(value = SERIALIZED_NAME_ITEMS, required = true)
    private List<AdvancedCommerceSubscriptionMigrateItem> items;
    @JsonProperty(SERIALIZED_NAME_RENEWAL_ITEMS)
    private List<AdvancedCommerceSubscriptionMigrateItem> renewalItems;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;
    @JsonProperty(value = SERIALIZED_NAME_TARGET_PRODUCT_ID, required = true)
    private String targetProductId;
    @JsonProperty(value = SERIALIZED_NAME_TAX_CODE, required = true)
    private String taxCode;

    protected AdvancedCommerceSubscriptionMigrateRequest() {
        super();
    }

    public AdvancedCommerceSubscriptionMigrateRequest(
            AdvancedCommerceRequestInfo requestInfo,
            List<AdvancedCommerceSubscriptionMigrateItem> items,
            String targetProductId,
            String taxCode
    ) {
        super(requestInfo);
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
        this.targetProductId = Objects.requireNonNull(targetProductId);
        this.taxCode = Objects.requireNonNull(taxCode);
    }

    @Override
    protected AdvancedCommerceSubscriptionMigrateRequest self() {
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

    public AdvancedCommerceSubscriptionMigrateRequest description(String description) {
        this.description = description == null ? null : HelperValidationUtils.validateDescription(description);
        return this;
    }

    /**
     * A string you provide that describes a SKU.
     *
     * @return description
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/description">description</a>
     **/
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? null : HelperValidationUtils.validateDescription(description);
    }

    public AdvancedCommerceSubscriptionMigrateRequest displayName(String displayName) {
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

    public AdvancedCommerceSubscriptionMigrateRequest items(List<AdvancedCommerceSubscriptionMigrateItem> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
        return this;
    }

    public AdvancedCommerceSubscriptionMigrateRequest addItem(AdvancedCommerceSubscriptionMigrateItem item) {
        Objects.requireNonNull(item);
        this.items.add(item);
        return this;
    }

    /**
     * An array of one or more SKUs, along with descriptions and display names, that are included in the subscription.
     *
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigrateitem">SubscriptionMigrateItem</a>
     **/
    public List<AdvancedCommerceSubscriptionMigrateItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<AdvancedCommerceSubscriptionMigrateItem> items) {
        this.items = new ArrayList<>(HelperValidationUtils.validateItems(items));
    }

    public AdvancedCommerceSubscriptionMigrateRequest renewalItems(List<AdvancedCommerceSubscriptionMigrateItem> renewalItems) {
        validateRenewalItems(renewalItems);
        this.renewalItems = renewalItems != null ? new ArrayList<>(renewalItems) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionMigrateRequest addRenewalItem(AdvancedCommerceSubscriptionMigrateItem renewalItem) {
        Objects.requireNonNull(renewalItem);
        if (this.renewalItems == null) {
            this.renewalItems = new ArrayList<>();
        }
        this.renewalItems.add(renewalItem);
        return this;
    }

    /**
     * An optional array of subscription items that represents the items that renew at the next renewal period, if they differ from items.
     *
     * @return renewalItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigrateitem">SubscriptionMigrateItem</a>
     **/
    public List<AdvancedCommerceSubscriptionMigrateItem> getRenewalItems() {
        return renewalItems != null ? Collections.unmodifiableList(renewalItems) : null;
    }

    public void setRenewalItems(List<AdvancedCommerceSubscriptionMigrateItem> renewalItems) {
        validateRenewalItems(renewalItems);
        this.renewalItems = renewalItems != null ? new ArrayList<>(renewalItems) : null;
    }

    private void validateRenewalItems(List<AdvancedCommerceSubscriptionMigrateItem> renewalItems) {
        if (renewalItems != null) {
            for (AdvancedCommerceSubscriptionMigrateItem renewalItem : renewalItems) {
                if (renewalItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionMigrateRequest storefront(String storefront) {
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

    public AdvancedCommerceSubscriptionMigrateRequest targetProductId(String targetProductId) {
        this.targetProductId = Objects.requireNonNull(targetProductId);
        return this;
    }

    /**
     * Your generic product ID for an auto-renewable subscription.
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

    public AdvancedCommerceSubscriptionMigrateRequest taxCode(String taxCode) {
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
        AdvancedCommerceSubscriptionMigrateRequest advancedCommerceSubscriptionMigrateRequest = (AdvancedCommerceSubscriptionMigrateRequest) o;
        return Objects.equals(this.description, advancedCommerceSubscriptionMigrateRequest.description) &&
                Objects.equals(this.displayName, advancedCommerceSubscriptionMigrateRequest.displayName) &&
                Objects.equals(this.items, advancedCommerceSubscriptionMigrateRequest.items) &&
                Objects.equals(this.renewalItems, advancedCommerceSubscriptionMigrateRequest.renewalItems) &&
                Objects.equals(this.storefront, advancedCommerceSubscriptionMigrateRequest.storefront) &&
                Objects.equals(this.targetProductId, advancedCommerceSubscriptionMigrateRequest.targetProductId) &&
                Objects.equals(this.taxCode, advancedCommerceSubscriptionMigrateRequest.taxCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), description, displayName, items, renewalItems, storefront, targetProductId, taxCode);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionMigrateRequest{" +
                "requestInfo=" + getRequestInfo() +
                ", description='" + description + '\'' +
                ", displayName='" + displayName + '\'' +
                ", items=" + items +
                ", renewalItems=" + renewalItems +
                ", storefront='" + storefront + '\'' +
                ", targetProductId='" + targetProductId + '\'' +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }
}
