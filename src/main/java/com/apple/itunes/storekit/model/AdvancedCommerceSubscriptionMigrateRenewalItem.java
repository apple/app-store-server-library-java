// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The item information that replaces a migrated subscription item when the subscription renews.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/subscriptionmigraterenewalitem">SubscriptionMigrateRenewalItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceSubscriptionMigrateRenewalItem extends AbstractAdvancedCommerceItem {
    private static final String SERIALIZED_NAME_PARTNERS = "partners";

    @JsonProperty(SERIALIZED_NAME_PARTNERS)
    private List<AdvancedCommercePartner> partners;

    protected AdvancedCommerceSubscriptionMigrateRenewalItem() {
        super();
    }

    public AdvancedCommerceSubscriptionMigrateRenewalItem(String sku, String description, String displayName) {
        super(sku, description, displayName);
    }

    @Override
    protected AdvancedCommerceSubscriptionMigrateRenewalItem self() {
        return this;
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateRenewalItem sku(String sku) {
        return (AdvancedCommerceSubscriptionMigrateRenewalItem) super.sku(sku);
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateRenewalItem description(String description) {
        return (AdvancedCommerceSubscriptionMigrateRenewalItem) super.description(description);
    }

    @Override
    public AdvancedCommerceSubscriptionMigrateRenewalItem displayName(String displayName) {
        return (AdvancedCommerceSubscriptionMigrateRenewalItem) super.displayName(displayName);
    }

    /**
     * The SKU that the subscription item renews to at the next renewal period.
     *
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    @Override
    public String getSku() {
        return super.getSku();
    }

    /**
     * The description of the renewing SKU.
     *
     * @return description
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/description">description</a>
     **/
    @Override
    public String getDescription() {
        return super.getDescription();
    }

    /**
     * The display name of the renewing SKU.
     *
     * @return displayName
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/displayname">displayName</a>
     **/
    @Override
    public String getDisplayName() {
        return super.getDisplayName();
    }

    public AdvancedCommerceSubscriptionMigrateRenewalItem partners(List<AdvancedCommercePartner> partners) {
        validatePartners(partners);
        this.partners = partners != null ? new ArrayList<>(partners) : null;
        return this;
    }

    public AdvancedCommerceSubscriptionMigrateRenewalItem addPartner(AdvancedCommercePartner partner) {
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
        AdvancedCommerceSubscriptionMigrateRenewalItem advancedCommerceSubscriptionMigrateRenewalItem = (AdvancedCommerceSubscriptionMigrateRenewalItem) o;
        return Objects.equals(this.partners, advancedCommerceSubscriptionMigrateRenewalItem.partners);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), partners);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceSubscriptionMigrateRenewalItem{" +
                "sku='" + getSku() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", displayName='" + getDisplayName() + '\'' +
                ", partners=" + partners +
                '}';
    }
}
