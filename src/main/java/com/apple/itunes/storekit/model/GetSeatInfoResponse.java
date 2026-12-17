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
import java.util.UUID;

/**
 * A response that contains the seat counts and the seat claims of a group subscription that uses developer-hosted invitations.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/getseatinforesponse">GetSeatInfoResponse</a>
 **/
public class GetSeatInfoResponse {
    private static final String SERIALIZED_NAME_AVAILABLE_SEAT_COUNT = "availableSeatCount";
    private static final String SERIALIZED_NAME_TOTAL_SEAT_COUNT = "totalSeatCount";
    private static final String SERIALIZED_NAME_ASSIGNED_SEAT_CLAIM_IDS = "assignedSeatClaimIds";

    @JsonProperty(SERIALIZED_NAME_AVAILABLE_SEAT_COUNT)
    private Integer availableSeatCount;
    @JsonProperty(SERIALIZED_NAME_TOTAL_SEAT_COUNT)
    private Integer totalSeatCount;
    @JsonProperty(SERIALIZED_NAME_ASSIGNED_SEAT_CLAIM_IDS)
    private List<UUID> assignedSeatClaimIds;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    public GetSeatInfoResponse() {
    }

    public GetSeatInfoResponse availableSeatCount(Integer availableSeatCount) {
        this.availableSeatCount = availableSeatCount;
        return this;
    }

    /**
     * The number of seats that are available to claim.
     *
     * @return availableSeatCount
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/availableseatcount">availableSeatCount</a>
     **/
    public Integer getAvailableSeatCount() {
        return availableSeatCount;
    }

    public void setAvailableSeatCount(Integer availableSeatCount) {
        this.availableSeatCount = availableSeatCount;
    }

    public GetSeatInfoResponse totalSeatCount(Integer totalSeatCount) {
        this.totalSeatCount = totalSeatCount;
        return this;
    }

    /**
     * The total number of seats in the subscription.
     *
     * @return totalSeatCount
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/totalseatcount">totalSeatCount</a>
     **/
    public Integer getTotalSeatCount() {
        return totalSeatCount;
    }

    public void setTotalSeatCount(Integer totalSeatCount) {
        this.totalSeatCount = totalSeatCount;
    }

    public GetSeatInfoResponse assignedSeatClaimIds(List<UUID> assignedSeatClaimIds) {
        validateAssignedSeatClaimIds(assignedSeatClaimIds);
        this.assignedSeatClaimIds = assignedSeatClaimIds != null ? new ArrayList<>(assignedSeatClaimIds) : null;
        return this;
    }

    public GetSeatInfoResponse addAssignedSeatClaimId(UUID assignedSeatClaimId) {
        Objects.requireNonNull(assignedSeatClaimId);
        if (this.assignedSeatClaimIds == null) {
            this.assignedSeatClaimIds = new ArrayList<>();
        }
        this.assignedSeatClaimIds.add(assignedSeatClaimId);
        return this;
    }

    /**
     * An array of the identifiers of the active seat claims.
     *
     * @return assignedSeatClaimIds
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/seatclaimid">seatClaimId</a>
     **/
    public List<UUID> getAssignedSeatClaimIds() {
        return assignedSeatClaimIds != null ? Collections.unmodifiableList(assignedSeatClaimIds) : null;
    }

    @JsonSetter(SERIALIZED_NAME_ASSIGNED_SEAT_CLAIM_IDS)
    public void setAssignedSeatClaimIds(List<UUID> assignedSeatClaimIds) {
        validateAssignedSeatClaimIds(assignedSeatClaimIds);
        this.assignedSeatClaimIds = assignedSeatClaimIds != null ? new ArrayList<>(assignedSeatClaimIds) : null;
    }

    private void validateAssignedSeatClaimIds(List<UUID> assignedSeatClaimIds) {
        if (assignedSeatClaimIds != null) {
            for (UUID assignedSeatClaimId : assignedSeatClaimIds) {
                if (assignedSeatClaimId == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public GetSeatInfoResponse unknownFields(Map<String, Object> unknownFields) {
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
        GetSeatInfoResponse getSeatInfoResponse = (GetSeatInfoResponse) o;
        return Objects.equals(this.availableSeatCount, getSeatInfoResponse.availableSeatCount) &&
                Objects.equals(this.totalSeatCount, getSeatInfoResponse.totalSeatCount) &&
                Objects.equals(this.assignedSeatClaimIds, getSeatInfoResponse.assignedSeatClaimIds) &&
                Objects.equals(this.unknownFields, getSeatInfoResponse.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(availableSeatCount, totalSeatCount, assignedSeatClaimIds, unknownFields);
    }

    @Override
    public String toString() {
        return "GetSeatInfoResponse{" +
                "availableSeatCount=" + availableSeatCount +
                ", totalSeatCount=" + totalSeatCount +
                ", assignedSeatClaimIds=" + assignedSeatClaimIds +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
