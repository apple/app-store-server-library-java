// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundletransaction">BundleTransaction</a>
 **/
public class AdvancedCommerceBundleTransaction {
    private static final String SERIALIZED_NAME_SIGNED_RENEWAL_INFO = "signedRenewalInfo";
    private static final String SERIALIZED_NAME_SIGNED_TRANSACTION_INFO = "signedTransactionInfo";

    @JsonProperty(value = SERIALIZED_NAME_SIGNED_RENEWAL_INFO, required = true)
    private String signedRenewalInfo;
    @JsonProperty(value = SERIALIZED_NAME_SIGNED_TRANSACTION_INFO, required = true)
    private String signedTransactionInfo;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    protected AdvancedCommerceBundleTransaction() {
    }

    @JsonCreator
    public AdvancedCommerceBundleTransaction(
            @JsonProperty(value = SERIALIZED_NAME_SIGNED_RENEWAL_INFO, required = true) String signedRenewalInfo,
            @JsonProperty(value = SERIALIZED_NAME_SIGNED_TRANSACTION_INFO, required = true) String signedTransactionInfo
    ) {
        this.signedRenewalInfo = Objects.requireNonNull(signedRenewalInfo);
        this.signedTransactionInfo = Objects.requireNonNull(signedTransactionInfo);
    }

    public AdvancedCommerceBundleTransaction signedRenewalInfo(String signedRenewalInfo) {
        this.signedRenewalInfo = Objects.requireNonNull(signedRenewalInfo);
        return this;
    }

    /**
     * Subscription renewal information signed by the App Store, in JSON Web Signature (JWS) format.
     *
     * @return signedRenewalInfo
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/jwsrenewalinfo">JWSRenewalInfo</a>
     **/
    public String getSignedRenewalInfo() {
        return signedRenewalInfo;
    }

    public void setSignedRenewalInfo(String signedRenewalInfo) {
        this.signedRenewalInfo = Objects.requireNonNull(signedRenewalInfo);
    }

    public AdvancedCommerceBundleTransaction signedTransactionInfo(String signedTransactionInfo) {
        this.signedTransactionInfo = Objects.requireNonNull(signedTransactionInfo);
        return this;
    }

    /**
     * Transaction information signed by the App Store, in JSON Web Signature (JWS) Compact Serialization format.
     *
     * @return signedTransactionInfo
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/jwstransaction">JWSTransaction</a>
     **/
    public String getSignedTransactionInfo() {
        return signedTransactionInfo;
    }

    public void setSignedTransactionInfo(String signedTransactionInfo) {
        this.signedTransactionInfo = Objects.requireNonNull(signedTransactionInfo);
    }

    public AdvancedCommerceBundleTransaction unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommerceBundleTransaction advancedCommerceBundleTransaction = (AdvancedCommerceBundleTransaction) o;
        return Objects.equals(this.signedRenewalInfo, advancedCommerceBundleTransaction.signedRenewalInfo) &&
                Objects.equals(this.signedTransactionInfo, advancedCommerceBundleTransaction.signedTransactionInfo) &&
                Objects.equals(this.unknownFields, advancedCommerceBundleTransaction.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(signedRenewalInfo, signedTransactionInfo, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceBundleTransaction{" +
                "signedRenewalInfo='" + signedRenewalInfo + '\'' +
                ", signedTransactionInfo='" + signedTransactionInfo + '\'' +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
