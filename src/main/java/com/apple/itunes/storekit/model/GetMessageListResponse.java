// Copyright (c) 2025 Apple Inc. Licensed under MIT License.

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
 * A response that contains status information for all messages.
 *
 * @see <a href="https://developer.apple.com/documentation/retentionmessaging/getmessagelistresponse">GetMessageListResponse</a>
 **/
public class GetMessageListResponse {
    private static final String SERIALIZED_NAME_MESSAGE_IDENTIFIERS = "messageIdentifiers";

    @JsonProperty(SERIALIZED_NAME_MESSAGE_IDENTIFIERS)
    private List<GetMessageListResponseItem> messageIdentifiers;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    public GetMessageListResponse() {
    }

    public GetMessageListResponse messageIdentifiers(List<GetMessageListResponseItem> messageIdentifiers) {
        validateMessageIdentifiers(messageIdentifiers);
        this.messageIdentifiers = messageIdentifiers != null ? new ArrayList<>(messageIdentifiers) : null;
        return this;
    }

    public GetMessageListResponse addMessageIdentifier(GetMessageListResponseItem messageIdentifier) {
        Objects.requireNonNull(messageIdentifier);
        if (this.messageIdentifiers == null) {
            this.messageIdentifiers = new ArrayList<>();
        }
        this.messageIdentifiers.add(messageIdentifier);
        return this;
    }

    /**
     * An array of all message identifiers and their message states.
     *
     * @return messageIdentifiers
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/getmessagelistresponseitem">GetMessageListResponseItem</a>
     **/
    public List<GetMessageListResponseItem> getMessageIdentifiers() {
        return messageIdentifiers != null ? Collections.unmodifiableList(messageIdentifiers) : null;
    }

    @JsonSetter(SERIALIZED_NAME_MESSAGE_IDENTIFIERS)
    public void setMessageIdentifiers(List<GetMessageListResponseItem> messageIdentifiers) {
        validateMessageIdentifiers(messageIdentifiers);
        this.messageIdentifiers = messageIdentifiers != null ? new ArrayList<>(messageIdentifiers) : null;
    }

    private void validateMessageIdentifiers(List<GetMessageListResponseItem> messageIdentifiers) {
        if (messageIdentifiers != null) {
            for (GetMessageListResponseItem messageIdentifier : messageIdentifiers) {
                if (messageIdentifier == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public GetMessageListResponse unknownFields(Map<String, Object> unknownFields) {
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
        GetMessageListResponse getMessageListResponse = (GetMessageListResponse) o;
        return Objects.equals(this.messageIdentifiers, getMessageListResponse.messageIdentifiers) &&
                Objects.equals(this.unknownFields, getMessageListResponse.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(messageIdentifiers, unknownFields);
    }

    @Override
    public String toString() {
        return "GetMessageListResponse{" +
                "messageIdentifiers=" + messageIdentifiers +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
