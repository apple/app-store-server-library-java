// Copyright (c) 2023 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * The reason for a revoked transaction.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/revocationreason">revocationReason</a>
 **/
public enum RevocationReason {

    /**
     * The App Store refunded the transaction for other reasons, for example, an accidental purchase.
     **/
    REFUNDED_FOR_OTHER_REASON(0),
    /**
     * The App Store refunded the transaction due to an actual or perceived issue within your app.
     **/
    REFUNDED_DUE_TO_ISSUE(1),
    /**
     * The App Store refunded the transaction because the customer upgraded to a subscription bundle that includes this product.
     **/
    REFUNDED_DUE_TO_BUNDLE_UPGRADE(2);

    private final Integer value;

    RevocationReason(Integer value) {
        this.value = value;
    }

    public static RevocationReason fromValue(Integer value) {
        for (RevocationReason b : RevocationReason.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        return null;
    }

    @JsonValue
    public Integer getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
