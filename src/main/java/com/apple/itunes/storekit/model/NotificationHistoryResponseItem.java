// Copyright (c) 2023 Apple Inc. Licensed under MIT License.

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
 * The App Store server notification history record, including the signed notification payload and the result of the server’s first send attempt.
 *
 * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/notificationhistoryresponseitem">notificationHistoryResponseItem</a>
 **/
public class NotificationHistoryResponseItem {
    private static final String SERIALIZED_NAME_SEND_ATTEMPTS = "sendAttempts";
    private static final String SERIALIZED_NAME_SIGNED_PAYLOAD = "signedPayload";

    @JsonProperty(SERIALIZED_NAME_SEND_ATTEMPTS)
    private List<SendAttemptItem> sendAttempts;
    @JsonProperty(SERIALIZED_NAME_SIGNED_PAYLOAD)
    private String signedPayload;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    public NotificationHistoryResponseItem() {
    }

    public NotificationHistoryResponseItem sendAttempts(List<SendAttemptItem> sendAttempts) {
        validateSendAttempts(sendAttempts);
        this.sendAttempts = sendAttempts != null ? new ArrayList<>(sendAttempts) : null;
        return this;
    }

    public NotificationHistoryResponseItem addSendAttempt(SendAttemptItem sendAttempt) {
        Objects.requireNonNull(sendAttempt);
        if (this.sendAttempts == null) {
            this.sendAttempts = new ArrayList<>();
        }
        this.sendAttempts.add(sendAttempt);
        return this;
    }

    /**
     * An array of information the App Store server records for its attempts to send a notification to your server.
     *
     * @return sendAttempts
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/sendattemptitem">sendAttemptItem</a>
     **/
    public List<SendAttemptItem> getSendAttempts() {
        return sendAttempts != null ? Collections.unmodifiableList(sendAttempts) : null;
    }

    @JsonSetter(SERIALIZED_NAME_SEND_ATTEMPTS)
    public void setSendAttempts(List<SendAttemptItem> sendAttempts) {
        validateSendAttempts(sendAttempts);
        this.sendAttempts = sendAttempts != null ? new ArrayList<>(sendAttempts) : null;
    }

    private void validateSendAttempts(List<SendAttemptItem> sendAttempts) {
        if (sendAttempts != null) {
            for (SendAttemptItem sendAttempt : sendAttempts) {
                if (sendAttempt == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public NotificationHistoryResponseItem signedPayload(String signedPayload) {
        this.signedPayload = signedPayload;
        return this;
    }

    /**
     * The cryptographically signed payload, in JSON Web Signature (JWS) format, containing the original response body of a version 2 notification.
     *
     * @return signedPayload
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/signedpayload">signedPayload</a>
     **/
    public String getSignedPayload() {
        return signedPayload;
    }

    public void setSignedPayload(String signedPayload) {
        this.signedPayload = signedPayload;
    }

    public NotificationHistoryResponseItem unknownFields(Map<String, Object> unknownFields) {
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
        NotificationHistoryResponseItem notificationHistoryResponseItem = (NotificationHistoryResponseItem) o;
        return Objects.equals(this.sendAttempts, notificationHistoryResponseItem.sendAttempts) &&
                Objects.equals(this.signedPayload, notificationHistoryResponseItem.signedPayload) &&
                Objects.equals(this.unknownFields, notificationHistoryResponseItem.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sendAttempts, signedPayload, unknownFields);
    }

    @Override
    public String toString() {
        return "NotificationHistoryResponseItem{" +
                "sendAttempts=" + sendAttempts +
                ", signedPayload='" + signedPayload + '\'' +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
