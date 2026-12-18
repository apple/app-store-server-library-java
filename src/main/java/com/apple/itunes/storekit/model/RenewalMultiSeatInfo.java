// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Information about the seats in the next renewal of a subscription that renews as a multiseat purchase.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/renewalmultiseatinfo">RenewalMultiSeatInfo</a>
 **/
public class RenewalMultiSeatInfo {
    private static final String SERIALIZED_NAME_RENEWAL_PRICE_TIERS = "renewalPriceTiers";

    @JsonProperty(SERIALIZED_NAME_RENEWAL_PRICE_TIERS)
    private List<MultiSeatPriceTier> renewalPriceTiers;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    public RenewalMultiSeatInfo() {
    }

    public RenewalMultiSeatInfo renewalPriceTiers(List<MultiSeatPriceTier> renewalPriceTiers) {
        validateRenewalPriceTiers(renewalPriceTiers);
        this.renewalPriceTiers = renewalPriceTiers != null ? new ArrayList<>(renewalPriceTiers) : null;
        return this;
    }

    public RenewalMultiSeatInfo addRenewalPriceTier(MultiSeatPriceTier renewalPriceTier) {
        Objects.requireNonNull(renewalPriceTier);
        if (this.renewalPriceTiers == null) {
            this.renewalPriceTiers = new ArrayList<>();
        }
        this.renewalPriceTiers.add(renewalPriceTier);
        return this;
    }

    /**
     * An array of price tiers, each containing a price per seat and the number of seats at that price for the next renewal.
     *
     * @return renewalPriceTiers
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/multiseatpricetier">MultiSeatPriceTier</a>
     **/
    public List<MultiSeatPriceTier> getRenewalPriceTiers() {
        return renewalPriceTiers != null ? Collections.unmodifiableList(renewalPriceTiers) : null;
    }

    @JsonSetter(SERIALIZED_NAME_RENEWAL_PRICE_TIERS)
    public void setRenewalPriceTiers(List<MultiSeatPriceTier> renewalPriceTiers) {
        validateRenewalPriceTiers(renewalPriceTiers);
        this.renewalPriceTiers = renewalPriceTiers != null ? new ArrayList<>(renewalPriceTiers) : null;
    }

    private void validateRenewalPriceTiers(List<MultiSeatPriceTier> renewalPriceTiers) {
        if (renewalPriceTiers != null) {
            for (MultiSeatPriceTier renewalPriceTier : renewalPriceTiers) {
                if (renewalPriceTier == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public RenewalMultiSeatInfo unknownFields(Map<String, Object> unknownFields) {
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
        RenewalMultiSeatInfo renewalMultiSeatInfo = (RenewalMultiSeatInfo) o;
        return Objects.equals(this.renewalPriceTiers, renewalMultiSeatInfo.renewalPriceTiers) &&
                Objects.equals(this.unknownFields, renewalMultiSeatInfo.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(renewalPriceTiers, unknownFields);
    }

    @Override
    public String toString() {
        return "RenewalMultiSeatInfo{" +
                "renewalPriceTiers=" + renewalPriceTiers +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
