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
 * Information about the seats in a transaction for a subscription that a customer buys as a multiseat purchase.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/transactionmultiseatinfo">TransactionMultiSeatInfo</a>
 **/
public class TransactionMultiSeatInfo {
    private static final String SERIALIZED_NAME_INVITATION_MANAGEMENT = "invitationManagement";
    private static final String SERIALIZED_NAME_PRICE_TIERS = "priceTiers";
    private static final String SERIALIZED_NAME_REVOKED_SEAT_QUANTITY = "revokedSeatQuantity";

    @JsonProperty(SERIALIZED_NAME_INVITATION_MANAGEMENT)
    private String invitationManagement;
    @JsonProperty(SERIALIZED_NAME_PRICE_TIERS)
    private List<MultiSeatPriceTier> priceTiers;
    @JsonProperty(SERIALIZED_NAME_REVOKED_SEAT_QUANTITY)
    private Integer revokedSeatQuantity;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    public TransactionMultiSeatInfo() {
    }

    public TransactionMultiSeatInfo invitationManagement(InvitationManagement invitationManagement) {
        this.invitationManagement = invitationManagement != null ? invitationManagement.getValue() : null;
        return this;
    }

    /**
     * A value that indicates whether Apple or your app hosts the invitations to the seats of the purchase.
     *
     * @return invitationManagement
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/invitationmanagement">invitationManagement</a>
     **/
    public InvitationManagement getInvitationManagement() {
        return InvitationManagement.fromValue(invitationManagement);
    }

    /**
     * @see #getInvitationManagement()
     **/
    public String getRawInvitationManagement() {
        return invitationManagement;
    }

    public void setInvitationManagement(InvitationManagement invitationManagement) {
        this.invitationManagement = invitationManagement != null ? invitationManagement.getValue() : null;
    }

    public void setRawInvitationManagement(String rawInvitationManagement) {
        this.invitationManagement = rawInvitationManagement;
    }

    public TransactionMultiSeatInfo priceTiers(List<MultiSeatPriceTier> priceTiers) {
        validatePriceTiers(priceTiers);
        this.priceTiers = priceTiers != null ? new ArrayList<>(priceTiers) : null;
        return this;
    }

    public TransactionMultiSeatInfo addPriceTier(MultiSeatPriceTier priceTier) {
        Objects.requireNonNull(priceTier);
        if (this.priceTiers == null) {
            this.priceTiers = new ArrayList<>();
        }
        this.priceTiers.add(priceTier);
        return this;
    }

    /**
     * An array of price tiers, each containing a price per seat and the number of seats in this transaction at that price.
     *
     * @return priceTiers
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/multiseatpricetier">MultiSeatPriceTier</a>
     **/
    public List<MultiSeatPriceTier> getPriceTiers() {
        return priceTiers != null ? Collections.unmodifiableList(priceTiers) : null;
    }

    @JsonSetter(SERIALIZED_NAME_PRICE_TIERS)
    public void setPriceTiers(List<MultiSeatPriceTier> priceTiers) {
        validatePriceTiers(priceTiers);
        this.priceTiers = priceTiers != null ? new ArrayList<>(priceTiers) : null;
    }

    private void validatePriceTiers(List<MultiSeatPriceTier> priceTiers) {
        if (priceTiers != null) {
            for (MultiSeatPriceTier priceTier : priceTiers) {
                if (priceTier == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public TransactionMultiSeatInfo revokedSeatQuantity(Integer revokedSeatQuantity) {
        this.revokedSeatQuantity = revokedSeatQuantity;
        return this;
    }

    /**
     * The number of seats in this transaction that a seat-based refund revoked.
     *
     * @return revokedSeatQuantity
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/revokedseatquantity">revokedSeatQuantity</a>
     **/
    public Integer getRevokedSeatQuantity() {
        return revokedSeatQuantity;
    }

    public void setRevokedSeatQuantity(Integer revokedSeatQuantity) {
        this.revokedSeatQuantity = revokedSeatQuantity;
    }

    public TransactionMultiSeatInfo unknownFields(Map<String, Object> unknownFields) {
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
        TransactionMultiSeatInfo transactionMultiSeatInfo = (TransactionMultiSeatInfo) o;
        return Objects.equals(this.invitationManagement, transactionMultiSeatInfo.invitationManagement) &&
                Objects.equals(this.priceTiers, transactionMultiSeatInfo.priceTiers) &&
                Objects.equals(this.revokedSeatQuantity, transactionMultiSeatInfo.revokedSeatQuantity) &&
                Objects.equals(this.unknownFields, transactionMultiSeatInfo.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(invitationManagement, priceTiers, revokedSeatQuantity, unknownFields);
    }

    @Override
    public String toString() {
        return "TransactionMultiSeatInfo{" +
                "invitationManagement='" + invitationManagement + '\'' +
                ", priceTiers=" + priceTiers +
                ", revokedSeatQuantity=" + revokedSeatQuantity +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
