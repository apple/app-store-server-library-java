// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * A value that indicates whether Apple or your app hosts the invitations to the seats of a multiseat purchase.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/invitationmanagement">invitationManagement</a>
 **/
public enum InvitationManagement {

    /**
     * The subscription uses invitations that Apple hosts.
     **/
    APPLE("APPLE"),
    /**
     * The subscription uses invitations that your app hosts.
     **/
    DEVELOPER("DEVELOPER");

    private final String value;

    InvitationManagement(String value) {
        this.value = value;
    }

    public static InvitationManagement fromValue(String value) {
        for (InvitationManagement b : InvitationManagement.values()) {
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
