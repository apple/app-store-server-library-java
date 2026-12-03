// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;
import java.util.Objects;

/**
 * The identifier and name of a mini app partner associated with a purchase.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/partner">Partner</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommercePartner {
    private static final String SERIALIZED_NAME_ID = "id";
    private static final String SERIALIZED_NAME_NAME = "name";

    @JsonProperty(value = SERIALIZED_NAME_ID, required = true)
    private String id;
    @JsonProperty(value = SERIALIZED_NAME_NAME, required = true)
    private String name;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    protected AdvancedCommercePartner() {
    }

    @JsonCreator
    public AdvancedCommercePartner(
            @JsonProperty(value = SERIALIZED_NAME_ID, required = true) String id,
            @JsonProperty(value = SERIALIZED_NAME_NAME, required = true) String name
    ) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
    }

    public AdvancedCommercePartner id(String id) {
        this.id = Objects.requireNonNull(id);
        return this;
    }

    /**
     * The unique identifier you set for the mini app partner.
     *
     * @return id
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/partner">Partner</a>
     **/
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = Objects.requireNonNull(id);
    }

    public AdvancedCommercePartner name(String name) {
        this.name = Objects.requireNonNull(name);
        return this;
    }

    /**
     * The name of the mini app partner.
     *
     * @return name
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/partner">Partner</a>
     **/
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public AdvancedCommercePartner unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommercePartner advancedCommercePartner = (AdvancedCommercePartner) o;
        return Objects.equals(this.id, advancedCommercePartner.id) &&
                Objects.equals(this.name, advancedCommercePartner.name) &&
                Objects.equals(this.unknownFields, advancedCommercePartner.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommercePartner{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
