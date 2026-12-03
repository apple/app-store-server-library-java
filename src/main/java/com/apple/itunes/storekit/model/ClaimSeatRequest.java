// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * The request body that contains the information to claim a seat in a group subscription that uses developer-hosted invitations.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/claimseatrequest">ClaimSeatRequest</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClaimSeatRequest {
    private static final String SERIALIZED_NAME_REQUEST_IDENTIFIER = "requestIdentifier";
    private static final String SERIALIZED_NAME_APP_TRANSACTION_ID = "appTransactionId";

    @JsonProperty(value = SERIALIZED_NAME_REQUEST_IDENTIFIER, required = true)
    private String requestIdentifier;
    @JsonProperty(SERIALIZED_NAME_APP_TRANSACTION_ID)
    private String appTransactionId;

    private static final int MAXIMUM_REQUEST_IDENTIFIER_LENGTH = 128;

    protected ClaimSeatRequest() {
    }

    public ClaimSeatRequest(String requestIdentifier) {
        this.requestIdentifier = validateRequestIdentifier(requestIdentifier);
    }

    public ClaimSeatRequest requestIdentifier(String requestIdentifier) {
        this.requestIdentifier = validateRequestIdentifier(requestIdentifier);
        return this;
    }

    /**
     * A unique identifier you generate for the claim, which makes the request safe to repeat.
     *
     * @return requestIdentifier
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/requestidentifier">requestIdentifier</a>
     **/
    public String getRequestIdentifier() {
        return requestIdentifier;
    }

    public void setRequestIdentifier(String requestIdentifier) {
        this.requestIdentifier = validateRequestIdentifier(requestIdentifier);
    }

    private String validateRequestIdentifier(String requestIdentifier) {
        Objects.requireNonNull(requestIdentifier);
        if (requestIdentifier.length() > MAXIMUM_REQUEST_IDENTIFIER_LENGTH) {
            throw new IllegalArgumentException("requestIdentifier length longer than maximum allowed");
        }
        return requestIdentifier;
    }

    public ClaimSeatRequest appTransactionId(String appTransactionId) {
        this.appTransactionId = appTransactionId;
        return this;
    }

    /**
     * The app transaction identifier of the customer who occupies the seat.
     *
     * @return appTransactionId
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/apptransactionid">appTransactionId</a>
     **/
    public String getAppTransactionId() {
        return appTransactionId;
    }

    public void setAppTransactionId(String appTransactionId) {
        this.appTransactionId = appTransactionId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ClaimSeatRequest claimSeatRequest = (ClaimSeatRequest) o;
        return Objects.equals(this.requestIdentifier, claimSeatRequest.requestIdentifier) &&
                Objects.equals(this.appTransactionId, claimSeatRequest.appTransactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(requestIdentifier, appTransactionId);
    }

    @Override
    public String toString() {
        return "ClaimSeatRequest{" +
                "requestIdentifier='" + requestIdentifier + '\'' +
                ", appTransactionId='" + appTransactionId + '\'' +
                '}';
    }
}
