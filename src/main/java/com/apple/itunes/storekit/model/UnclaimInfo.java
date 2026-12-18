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
 * The payload data that identifies the seat claims the App Store unclaimed in a group subscription that uses developer-hosted invitations.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreservernotifications/unclaiminfo">unclaimInfo</a>
 **/
public class UnclaimInfo {
    private static final String SERIALIZED_NAME_APP_APPLE_ID = "appAppleId";
    private static final String SERIALIZED_NAME_BUNDLE_ID = "bundleId";
    private static final String SERIALIZED_NAME_ENVIRONMENT = "environment";
    private static final String SERIALIZED_NAME_ORIGINAL_TRANSACTION_ID = "originalTransactionId";
    private static final String SERIALIZED_NAME_UNCLAIM_SEAT_IDS = "unclaimSeatIds";

    @JsonProperty(SERIALIZED_NAME_APP_APPLE_ID)
    private Long appAppleId;
    @JsonProperty(SERIALIZED_NAME_BUNDLE_ID)
    private String bundleId;
    @JsonProperty(SERIALIZED_NAME_ENVIRONMENT)
    private String environment;
    @JsonProperty(SERIALIZED_NAME_ORIGINAL_TRANSACTION_ID)
    private String originalTransactionId;
    @JsonProperty(SERIALIZED_NAME_UNCLAIM_SEAT_IDS)
    private List<UUID> unclaimSeatIds;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    public UnclaimInfo() {
    }

    public UnclaimInfo appAppleId(Long appAppleId) {
        this.appAppleId = appAppleId;
        return this;
    }

    /**
     * The unique identifier of the app that the notification applies to.
     *
     * @return appAppleId
     * @see <a href="https://developer.apple.com/documentation/appstoreservernotifications/appappleid">appAppleId</a>
     **/
    public Long getAppAppleId() {
        return appAppleId;
    }

    public void setAppAppleId(Long appAppleId) {
        this.appAppleId = appAppleId;
    }

    public UnclaimInfo bundleId(String bundleId) {
        this.bundleId = bundleId;
        return this;
    }

    /**
     * The bundle identifier of the app.
     *
     * @return bundleId
     * @see <a href="https://developer.apple.com/documentation/appstoreservernotifications/bundleid">bundleId</a>
     **/
    public String getBundleId() {
        return bundleId;
    }

    public void setBundleId(String bundleId) {
        this.bundleId = bundleId;
    }

    public UnclaimInfo environment(Environment environment) {
        this.environment = environment != null ? environment.getValue() : null;
        return this;
    }

    /**
     * The server environment that the notification applies to, either sandbox or production.
     *
     * @return environment
     * @see <a href="https://developer.apple.com/documentation/appstoreservernotifications/environment">environment</a>
     **/
    public Environment getEnvironment() {
        return Environment.fromValue(environment);
    }

    /**
     * @see #getEnvironment()
     **/
    public String getRawEnvironment() {
        return environment;
    }

    public void setEnvironment(Environment environment) {
        this.environment = environment != null ? environment.getValue() : null;
    }

    public void setRawEnvironment(String rawEnvironment) {
        this.environment = rawEnvironment;
    }

    public UnclaimInfo originalTransactionId(String originalTransactionId) {
        this.originalTransactionId = originalTransactionId;
        return this;
    }

    /**
     * The original transaction identifier of the group purchaser’s subscription.
     *
     * @return originalTransactionId
     * @see <a href="https://developer.apple.com/documentation/appstoreservernotifications/originaltransactionid">originalTransactionId</a>
     **/
    public String getOriginalTransactionId() {
        return originalTransactionId;
    }

    public void setOriginalTransactionId(String originalTransactionId) {
        this.originalTransactionId = originalTransactionId;
    }

    public UnclaimInfo unclaimSeatIds(List<UUID> unclaimSeatIds) {
        validateUnclaimSeatIds(unclaimSeatIds);
        this.unclaimSeatIds = unclaimSeatIds != null ? new ArrayList<>(unclaimSeatIds) : null;
        return this;
    }

    public UnclaimInfo addUnclaimSeatId(UUID unclaimSeatId) {
        Objects.requireNonNull(unclaimSeatId);
        if (this.unclaimSeatIds == null) {
            this.unclaimSeatIds = new ArrayList<>();
        }
        this.unclaimSeatIds.add(unclaimSeatId);
        return this;
    }

    /**
     * An array of the identifiers of the seat claims that the App Store unclaimed.
     *
     * @return unclaimSeatIds
     * @see <a href="https://developer.apple.com/documentation/appstoreservernotifications/unclaimseatids">unclaimSeatIds</a>
     **/
    public List<UUID> getUnclaimSeatIds() {
        return unclaimSeatIds != null ? Collections.unmodifiableList(unclaimSeatIds) : null;
    }

    @JsonSetter(SERIALIZED_NAME_UNCLAIM_SEAT_IDS)
    public void setUnclaimSeatIds(List<UUID> unclaimSeatIds) {
        validateUnclaimSeatIds(unclaimSeatIds);
        this.unclaimSeatIds = unclaimSeatIds != null ? new ArrayList<>(unclaimSeatIds) : null;
    }

    private void validateUnclaimSeatIds(List<UUID> unclaimSeatIds) {
        if (unclaimSeatIds != null) {
            for (UUID unclaimSeatId : unclaimSeatIds) {
                if (unclaimSeatId == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public UnclaimInfo unknownFields(Map<String, Object> unknownFields) {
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
        UnclaimInfo unclaimInfo = (UnclaimInfo) o;
        return Objects.equals(this.appAppleId, unclaimInfo.appAppleId) &&
                Objects.equals(this.bundleId, unclaimInfo.bundleId) &&
                Objects.equals(this.environment, unclaimInfo.environment) &&
                Objects.equals(this.originalTransactionId, unclaimInfo.originalTransactionId) &&
                Objects.equals(this.unclaimSeatIds, unclaimInfo.unclaimSeatIds) &&
                Objects.equals(this.unknownFields, unclaimInfo.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appAppleId, bundleId, environment, originalTransactionId, unclaimSeatIds, unknownFields);
    }

    @Override
    public String toString() {
        return "UnclaimInfo{" +
                "appAppleId=" + appAppleId +
                ", bundleId='" + bundleId + '\'' +
                ", environment='" + environment + '\'' +
                ", originalTransactionId='" + originalTransactionId + '\'' +
                ", unclaimSeatIds=" + unclaimSeatIds +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
