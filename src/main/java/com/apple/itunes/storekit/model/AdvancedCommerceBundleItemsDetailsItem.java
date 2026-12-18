// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitemsdetailsitem">BundleItemsDetailsItem</a>
 **/
public class AdvancedCommerceBundleItemsDetailsItem {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_BUNDLE_ITEMS = "bundleItems";
    private static final String SERIALIZED_NAME_IS_UNBUNDLEABLE = "isUnbundleable";

    @JsonProperty(value = SERIALIZED_NAME_SKU, required = true)
    private String sku;
    @JsonProperty(value = SERIALIZED_NAME_BUNDLE_ITEMS, required = true)
    private List<AdvancedCommerceBundleItemsDetailsBundleItem> bundleItems;
    @JsonProperty(value = SERIALIZED_NAME_IS_UNBUNDLEABLE, required = true)
    private Boolean isUnbundleable;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    protected AdvancedCommerceBundleItemsDetailsItem() {
    }

    @JsonCreator
    public AdvancedCommerceBundleItemsDetailsItem(
            @JsonProperty(value = SERIALIZED_NAME_SKU, required = true) String sku,
            @JsonProperty(value = SERIALIZED_NAME_BUNDLE_ITEMS, required = true) List<AdvancedCommerceBundleItemsDetailsBundleItem> bundleItems,
            @JsonProperty(value = SERIALIZED_NAME_IS_UNBUNDLEABLE, required = true) Boolean isUnbundleable
    ) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
        validateBundleItems(bundleItems);
        this.bundleItems = new ArrayList<>(Objects.requireNonNull(bundleItems));
        this.isUnbundleable = Objects.requireNonNull(isUnbundleable);
    }

    public AdvancedCommerceBundleItemsDetailsItem sku(String sku) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
        return this;
    }

    /**
     * The product identifier of an Apple In-App Purchase product you manage in your own system.
     *
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
    }

    public AdvancedCommerceBundleItemsDetailsItem bundleItems(List<AdvancedCommerceBundleItemsDetailsBundleItem> bundleItems) {
        validateBundleItems(bundleItems);
        this.bundleItems = new ArrayList<>(Objects.requireNonNull(bundleItems));
        return this;
    }

    public AdvancedCommerceBundleItemsDetailsItem addBundleItem(AdvancedCommerceBundleItemsDetailsBundleItem bundleItem) {
        Objects.requireNonNull(bundleItem);
        this.bundleItems.add(bundleItem);
        return this;
    }

    /**
     * @return bundleItems
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitemsdetailsbundleitem">BundleItemsDetailsBundleItem</a>
     **/
    public List<AdvancedCommerceBundleItemsDetailsBundleItem> getBundleItems() {
        return Collections.unmodifiableList(bundleItems);
    }

    public void setBundleItems(List<AdvancedCommerceBundleItemsDetailsBundleItem> bundleItems) {
        validateBundleItems(bundleItems);
        this.bundleItems = new ArrayList<>(Objects.requireNonNull(bundleItems));
    }

    private void validateBundleItems(List<AdvancedCommerceBundleItemsDetailsBundleItem> bundleItems) {
        if (bundleItems != null) {
            for (AdvancedCommerceBundleItemsDetailsBundleItem bundleItem : bundleItems) {
                if (bundleItem == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceBundleItemsDetailsItem isUnbundleable(Boolean isUnbundleable) {
        this.isUnbundleable = Objects.requireNonNull(isUnbundleable);
        return this;
    }

    /**
     * @return isUnbundleable
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitemsdetailsitem">BundleItemsDetailsItem</a>
     **/
    public Boolean getIsUnbundleable() {
        return isUnbundleable;
    }

    public void setIsUnbundleable(Boolean isUnbundleable) {
        this.isUnbundleable = Objects.requireNonNull(isUnbundleable);
    }

    public AdvancedCommerceBundleItemsDetailsItem unknownFields(Map<String, Object> unknownFields) {
        this.unknownFields = unknownFields;
        return this;
    }

    /**
     * Fields that are not recognized for this object
     *
     * @return A map of JSON keys to objects
     **/
    public Map<String, Object> getUnknownFields() {
        return unknownFields;
    }

    public void setUnknownFields(Map<String, Object> unknownFields) {
        this.unknownFields = unknownFields;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdvancedCommerceBundleItemsDetailsItem advancedCommerceBundleItemsDetailsItem = (AdvancedCommerceBundleItemsDetailsItem) o;
        return Objects.equals(this.sku, advancedCommerceBundleItemsDetailsItem.sku) &&
                Objects.equals(this.bundleItems, advancedCommerceBundleItemsDetailsItem.bundleItems) &&
                Objects.equals(this.isUnbundleable, advancedCommerceBundleItemsDetailsItem.isUnbundleable) &&
                Objects.equals(this.unknownFields, advancedCommerceBundleItemsDetailsItem.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, bundleItems, isUnbundleable, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceBundleItemsDetailsItem{" +
                "sku='" + sku + '\'' +
                ", bundleItems=" + bundleItems +
                ", isUnbundleable=" + isUnbundleable +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
