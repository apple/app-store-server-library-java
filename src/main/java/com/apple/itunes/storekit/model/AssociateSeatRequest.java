// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * The request body that contains the app transaction identifier of the customer who occupies a claimed seat.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/associateseatrequest">AssociateSeatRequest</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssociateSeatRequest {
    private static final String SERIALIZED_NAME_APP_TRANSACTION_ID = "appTransactionId";

    @JsonProperty(value = SERIALIZED_NAME_APP_TRANSACTION_ID, required = true)
    private String appTransactionId;

    protected AssociateSeatRequest() {
    }

    public AssociateSeatRequest(String appTransactionId) {
        this.appTransactionId = Objects.requireNonNull(appTransactionId);
    }

    public AssociateSeatRequest appTransactionId(String appTransactionId) {
        this.appTransactionId = Objects.requireNonNull(appTransactionId);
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
        this.appTransactionId = Objects.requireNonNull(appTransactionId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AssociateSeatRequest associateSeatRequest = (AssociateSeatRequest) o;
        return Objects.equals(this.appTransactionId, associateSeatRequest.appTransactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appTransactionId);
    }

    @Override
    public String toString() {
        return "AssociateSeatRequest{" +
                "appTransactionId='" + appTransactionId + '\'' +
                '}';
    }
}
