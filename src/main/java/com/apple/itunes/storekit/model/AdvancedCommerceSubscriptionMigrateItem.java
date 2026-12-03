// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The SKU, description, and display name to use for a migrated subscription item.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigrateitem">SubscriptionMigrateItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionMigrateItem extends AbstractAdvancedCommerceItem {
    private static final String SERIALIZED_NAME_BUNDLE_ITEMS = "bundleItems";
    private static final String SERIALIZED_NAME_PARTNERS = "partners";

    @JsonProperty(SERIALIZED_NAME_BUNDLE_ITEMS)
    private List<AdvancedCommerceMigrateBundleItem> bundleItems;
    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;

    private static final int MINIMUM_BUNDLE_ITEMS_COUNT = 2;
    private static final int MAXIMUM_BUNDLE_ITEMS_COUNT = 15;

    protected AdvancedCommerceSubscriptionMigrateItem() {
        super();
    }

    public AdvancedCommerceSubscriptionMigrateItem(String sku, String description, String displayName) {
        super(sku, description, displayName);
    }

    @Override
    protected AdvancedCommerceSubscriptionMigrateItem self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateItem sku(String sku) {
        return (AdvancedCommerceSubscriptionMigrateItem) super.sku(sku);
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateItem description(String description) {
        return (AdvancedCommerceSubscriptionMigrateItem) super.description(description);
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateItem displayName(String displayName) {
        return (AdvancedCommerceSubscriptionMigrateItem) super.displayName(displayName);
    }

    /**
     * The SKU to use for the migrated item.
     *
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    @Override
    public String getSku() {
        return super.getSku();
    }

    /**
     * The description of the SKU.
     *
     * @return description
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/description">description</a>
     **/
    @Override
    public String getDescription() {
        return super.getDescription();
    }

    /**
     * The display name of the SKU.
     *
     * @return displayName
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/displayname">displayName</a>
     **/
    @Override
    public String getDisplayName() {
        return super.getDisplayName();
    }

    public AdvancedCommerceSubscriptionMigrateItem bundleItems(List<AdvancedCommerceMigrateBundleItem> bundleItems) {
        this.bundleItems = bundleItems != null ? new ArrayList<>(validateBundleItems(HelperValidationUtils.validateItems(bundleItems))) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionMigrateItem addBundleItem(AdvancedCommerceMigrateBundleItem bundleItem) {
        Objects.requireNonNull(bundleItem);
        if (this.bundleItems == null) {
            this.bundleItems = new ArrayList<>();
        }
        if (this.bundleItems.size() >= MAXIMUM_BUNDLE_ITEMS_COUNT) {
            throw new IllegalArgumentException("bundleItems count exceeds the maximum allowed");
        }
        this.bundleItems.add(bundleItem);
        return this;
    }

    /**
     * @return bundleItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/migratebundleitem">MigrateBundleItem</a>
     **/
    public List<AdvancedCommerceMigrateBundleItem> getBundleItems() {
        return bundleItems;
    }

    public void setBundleItems(List<AdvancedCommerceMigrateBundleItem> bundleItems) {
        this.bundleItems = bundleItems != null ? new ArrayList<>(validateBundleItems(HelperValidationUtils.validateItems(bundleItems))) : null;
    }

    private List<AdvancedCommerceMigrateBundleItem> validateBundleItems(List<AdvancedCommerceMigrateBundleItem> bundleItems) {
        if (bundleItems != null) {
            if (bundleItems.size() < MINIMUM_BUNDLE_ITEMS_COUNT) {
                throw new IllegalArgumentException("bundleItems count is below the minimum allowed");
            }
            if (bundleItems.size() > MAXIMUM_BUNDLE_ITEMS_COUNT) {
                throw new IllegalArgumentException("bundleItems count exceeds the maximum allowed");
            }
        }
        return bundleItems;
    }

    public AdvancedCommerceSubscriptionMigrateItem partners(List<AdvancedCommercePartner> partners) {
        this.partners = partners != null ? new ArrayList<>(HelperValidationUtils.validateItems(partners)) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionMigrateItem addPartner(AdvancedCommercePartner partner) {
        Objects.requireNonNull(partner);
        if (this.partners == null) {
            this.partners = new ArrayList<>();
        }
        this.partners.add(partner);
        return this;
    }

    /**
     * The identifier and name of a mini app partner associated with a purchase.
     *
     * @return partners
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/partner">Partner</a>
     **/
    public List<AdvancedCommercePartner> getPartners() {
        return partners;
    }

    public void setPartners(List<AdvancedCommercePartner> partners) {
        this.partners = partners != null ? new ArrayList<>(HelperValidationUtils.validateItems(partners)) : null;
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
        AdvancedCommerceSubscriptionMigrateItem advancedCommerceSubscriptionMigrateItem = (AdvancedCommerceSubscriptionMigrateItem) o;
        return Objects.equals(this.bundleItems, advancedCommerceSubscriptionMigrateItem.bundleItems) &&
                Objects.equals(this.partners, advancedCommerceSubscriptionMigrateItem.partners);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), bundleItems, partners);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionMigrateItem{" +
                "sku='" + getSku() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", displayName='" + getDisplayName() + '\'' +
                ", bundleItems=" + bundleItems +
                ", partners=" + partners +
                '}';
    }
}
