// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The request body you provide to change the metadata of a subscription.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionchangemetadatarequest">SubscriptionChangeMetadataRequest</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionChangeMetadataRequest extends AdvancedCommerceRequest<AdvancedCommerceSubscriptionChangeMetadataRequest> {
    private static final String SERIALIZED_NAME_DISPLAY_NAME = "displayName";
    private static final String SERIALIZED_NAME_EFFECTIVE = "effective";
    private static final String SERIALIZED_NAME_ITEMS = "items";
    private static final String SERIALIZED_NAME_STOREFRONT = "storefront";

    @JsonProperty(SERIALIZED_NAME_DISPLAY_NAME)
    private String displayName;
    @JsonProperty(value = SERIALIZED_NAME_EFFECTIVE, required = true)
    private String effective;
    @JsonProperty(SERIALIZED_NAME_ITEMS)
    private List<AdvancedCommerceSubscriptionChangeMetadataItem> items;
    @JsonProperty(SERIALIZED_NAME_STOREFRONT)
    private String storefront;

    protected AdvancedCommerceSubscriptionChangeMetadataRequest() {
        super();
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequest(
            AdvancedCommerceRequestInfo requestInfo,
            AdvancedCommerceEffective effective
    ) {
        super(requestInfo);
        this.effective = Objects.requireNonNull(effective).getValue();
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequest(
            AdvancedCommerceRequestInfo requestInfo,
            String rawEffective
    ) {
        super(requestInfo);
        this.effective = Objects.requireNonNull(rawEffective);
    }

    @Override
    protected AdvancedCommerceSubscriptionChangeMetadataRequest self() {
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

    public AdvancedCommerceSubscriptionChangeMetadataRequest displayName(String displayName) {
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

    public AdvancedCommerceSubscriptionChangeMetadataRequest effective(AdvancedCommerceEffective effective) {
        this.effective = Objects.requireNonNull(effective).getValue();
        return this;
    }

    /**
     * A string value that indicates when a requested change to an auto-renewable subscription goes into effect.
     *
     * @return effective
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/effective">effective</a>
     **/
    public AdvancedCommerceEffective getEffective() {
        return AdvancedCommerceEffective.fromValue(effective);
    }

    /**
     * @see #getEffective()
     **/
    public String getRawEffective() {
        return effective;
    }

    public void setEffective(AdvancedCommerceEffective effective) {
        this.effective = Objects.requireNonNull(effective).getValue();
    }

    public void setRawEffective(String rawEffective) {
        this.effective = Objects.requireNonNull(rawEffective);
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequest items(List<AdvancedCommerceSubscriptionChangeMetadataItem> items) {
        validateItems(items);
        this.items = items != null ? new ArrayList<>(items) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequest addItem(AdvancedCommerceSubscriptionChangeMetadataItem item) {
        Objects.requireNonNull(item);
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        this.items.add(item);
        return this;
    }

    /**
     * The metadata to change for an item, specifically its SKU, description, and display name.
     *
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionchangemetadataitem">SubscriptionChangeMetadataItem</a>
     **/
    public List<AdvancedCommerceSubscriptionChangeMetadataItem> getItems() {
        return items != null ? Collections.unmodifiableList(items) : null;
    }

    public void setItems(List<AdvancedCommerceSubscriptionChangeMetadataItem> items) {
        validateItems(items);
        this.items = items != null ? new ArrayList<>(items) : null;
    }

    private void validateItems(List<AdvancedCommerceSubscriptionChangeMetadataItem> items) {
        if (items != null) {
            for (AdvancedCommerceSubscriptionChangeMetadataItem item : items) {
                if (item == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceSubscriptionChangeMetadataRequest storefront(String storefront) {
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
        AdvancedCommerceSubscriptionChangeMetadataRequest advancedCommerceSubscriptionChangeMetadataRequest = (AdvancedCommerceSubscriptionChangeMetadataRequest) o;
        return Objects.equals(this.displayName, advancedCommerceSubscriptionChangeMetadataRequest.displayName) &&
                Objects.equals(this.effective, advancedCommerceSubscriptionChangeMetadataRequest.effective) &&
                Objects.equals(this.items, advancedCommerceSubscriptionChangeMetadataRequest.items) &&
                Objects.equals(this.storefront, advancedCommerceSubscriptionChangeMetadataRequest.storefront);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), displayName, effective, items, storefront);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionChangeMetadataRequest{" +
                "requestInfo=" + getRequestInfo() +
                ", displayName='" + displayName + '\'' +
                ", effective='" + effective + '\'' +
                ", items=" + items +
                ", storefront='" + storefront + '\'' +
                '}';
    }
}
