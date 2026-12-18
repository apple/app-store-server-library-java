// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigrateitemv1">SubscriptionMigrateItemV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionMigrateItemV1 extends AbstractAdvancedCommerceItem {
    private static final String SERIALIZED_NAME_PARTNERS = "partners";

    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;

    protected AdvancedCommerceSubscriptionMigrateItemV1() {
        super();
    }

    public AdvancedCommerceSubscriptionMigrateItemV1(String sku, String description, String displayName) {
        super(sku, description, displayName);
    }

    @Override
    protected AdvancedCommerceSubscriptionMigrateItemV1 self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateItemV1 sku(String sku) {
        return (AdvancedCommerceSubscriptionMigrateItemV1) super.sku(sku);
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateItemV1 description(String description) {
        return (AdvancedCommerceSubscriptionMigrateItemV1) super.description(description);
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateItemV1 displayName(String displayName) {
        return (AdvancedCommerceSubscriptionMigrateItemV1) super.displayName(displayName);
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

    /**
     * A string you provide that describes a SKU.
     *
     * @return description
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/description">description</a>
     **/
    @Override
    public String getDescription() {
        return super.getDescription();
    }

    /**
     * A string with a product name that you can localize and is suitable for display to customers.
     *
     * @return displayName
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/displayname">displayName</a>
     **/
    @Override
    public String getDisplayName() {
        return super.getDisplayName();
    }

    public AdvancedCommerceSubscriptionMigrateItemV1 partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionMigrateItemV1 addPartner(AdvancedCommercePartner partner) {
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
        return partners != null ? Collections.unmodifiableList(partners) : null;
    }

    public void setPartners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
    }

    private void validatePartners(List<AdvancedCommercePartner> partners) {
        if (partners != null) {
            for (AdvancedCommercePartner partner : partners) {
                if (partner == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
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
        AdvancedCommerceSubscriptionMigrateItemV1 advancedCommerceSubscriptionMigrateItemV1 = (AdvancedCommerceSubscriptionMigrateItemV1) o;
        return Objects.equals(this.partners, advancedCommerceSubscriptionMigrateItemV1.partners);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), partners);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionMigrateItemV1{" +
                "sku='" + getSku() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", displayName='" + getDisplayName() + '\'' +
                ", partners=" + partners +
                '}';
    }
}
