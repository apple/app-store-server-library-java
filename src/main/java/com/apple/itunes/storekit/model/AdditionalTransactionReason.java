// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * The reason that more than one transaction represents a subscription period.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/additionaltransactionreason">additionalTransactionReason</a>
 **/
public enum AdditionalTransactionReason {

    /**
     * The group purchaser added seats to the subscription during the period.
     **/
    SEAT_ADDITION("SEAT_ADDITION");

    private final String value;

    AdditionalTransactionReason(String value) {
        this.value = value;
    }

    public static AdditionalTransactionReason fromValue(String value) {
        for (AdditionalTransactionReason b : AdditionalTransactionReason.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        return null;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
