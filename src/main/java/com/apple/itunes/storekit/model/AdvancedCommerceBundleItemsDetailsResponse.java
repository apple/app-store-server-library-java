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
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitemsdetailsresponse">BundleItemsDetailsResponse</a>
 **/
public class AdvancedCommerceBundleItemsDetailsResponse {
    private static final String SERIALIZED_NAME_ITEMS = "items";

    @JsonProperty(value = SERIALIZED_NAME_ITEMS, required = true)
    private List<AdvancedCommerceBundleItemsDetailsItem> items;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    protected AdvancedCommerceBundleItemsDetailsResponse() {
    }

    @JsonCreator
    public AdvancedCommerceBundleItemsDetailsResponse(
            @JsonProperty(value = SERIALIZED_NAME_ITEMS, required = true) List<AdvancedCommerceBundleItemsDetailsItem> items
    ) {
        validateItems(items);
        this.items = new ArrayList<>(Objects.requireNonNull(items));
    }

    public AdvancedCommerceBundleItemsDetailsResponse items(List<AdvancedCommerceBundleItemsDetailsItem> items) {
        validateItems(items);
        this.items = new ArrayList<>(Objects.requireNonNull(items));
        return this;
    }

    public AdvancedCommerceBundleItemsDetailsResponse addItem(AdvancedCommerceBundleItemsDetailsItem item) {
        Objects.requireNonNull(item);
        this.items.add(item);
        return this;
    }

    /**
     * @return items
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundleitemsdetailsitem">BundleItemsDetailsItem</a>
     **/
    public List<AdvancedCommerceBundleItemsDetailsItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<AdvancedCommerceBundleItemsDetailsItem> items) {
        validateItems(items);
        this.items = new ArrayList<>(Objects.requireNonNull(items));
    }

    private void validateItems(List<AdvancedCommerceBundleItemsDetailsItem> items) {
        if (items != null) {
            for (AdvancedCommerceBundleItemsDetailsItem item : items) {
                if (item == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceBundleItemsDetailsResponse unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommerceBundleItemsDetailsResponse advancedCommerceBundleItemsDetailsResponse = (AdvancedCommerceBundleItemsDetailsResponse) o;
        return Objects.equals(this.items, advancedCommerceBundleItemsDetailsResponse.items) &&
                Objects.equals(this.unknownFields, advancedCommerceBundleItemsDetailsResponse.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceBundleItemsDetailsResponse{" +
                "items=" + items +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
