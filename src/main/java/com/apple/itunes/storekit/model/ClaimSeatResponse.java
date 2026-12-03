// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * A response that contains the identifier of a seat claim.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/claimseatresponse">ClaimSeatResponse</a>
 **/
public class ClaimSeatResponse {
    private static final String SERIALIZED_NAME_SEAT_CLAIM_ID = "seatClaimId";

    @JsonProperty(SERIALIZED_NAME_SEAT_CLAIM_ID)
    private UUID seatClaimId;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    public ClaimSeatResponse() {
    }

    public ClaimSeatResponse seatClaimId(UUID seatClaimId) {
        this.seatClaimId = seatClaimId;
        return this;
    }

    /**
     * The identifier of the seat claim that the request created.
     *
     * @return seatClaimId
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/seatclaimid">seatClaimId</a>
     **/
    public UUID getSeatClaimId() {
        return seatClaimId;
    }

    public void setSeatClaimId(UUID seatClaimId) {
        this.seatClaimId = seatClaimId;
    }

    public ClaimSeatResponse unknownFields(Map<String, Object> unknownFields) {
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
        ClaimSeatResponse claimSeatResponse = (ClaimSeatResponse) o;
        return Objects.equals(this.seatClaimId, claimSeatResponse.seatClaimId) &&
                Objects.equals(this.unknownFields, claimSeatResponse.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seatClaimId, unknownFields);
    }

    @Override
    public String toString() {
        return "ClaimSeatResponse{" +
                "seatClaimId=" + seatClaimId +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
