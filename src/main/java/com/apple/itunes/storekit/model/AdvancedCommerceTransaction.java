// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/transaction">Transaction</a>
 **/
public class AdvancedCommerceTransaction {
    private static final String SERIALIZED_NAME_SIGNED_RENEWAL_INFO = "signedRenewalInfo";
    private static final String SERIALIZED_NAME_SIGNED_TRANSACTION_INFO = "signedTransactionInfo";

    @JsonProperty(SERIALIZED_NAME_SIGNED_RENEWAL_INFO)
    private String signedRenewalInfo;
    @JsonProperty(value = SERIALIZED_NAME_SIGNED_TRANSACTION_INFO, required = true)
    private String signedTransactionInfo;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    protected AdvancedCommerceTransaction() {
    }

    @JsonCreator
    public AdvancedCommerceTransaction(
            @JsonProperty(value = SERIALIZED_NAME_SIGNED_TRANSACTION_INFO, required = true) String signedTransactionInfo
    ) {
        this.signedTransactionInfo = Objects.requireNonNull(signedTransactionInfo);
    }

    public AdvancedCommerceTransaction signedRenewalInfo(String signedRenewalInfo) {
        this.signedRenewalInfo = signedRenewalInfo;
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
        this.signedRenewalInfo = signedRenewalInfo;
    }

    public AdvancedCommerceTransaction signedTransactionInfo(String signedTransactionInfo) {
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

    public AdvancedCommerceTransaction unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommerceTransaction advancedCommerceTransaction = (AdvancedCommerceTransaction) o;
        return Objects.equals(this.signedRenewalInfo, advancedCommerceTransaction.signedRenewalInfo) &&
                Objects.equals(this.signedTransactionInfo, advancedCommerceTransaction.signedTransactionInfo) &&
                Objects.equals(this.unknownFields, advancedCommerceTransaction.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(signedRenewalInfo, signedTransactionInfo, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceTransaction{" +
                "signedRenewalInfo='" + signedRenewalInfo + '\'' +
                ", signedTransactionInfo='" + signedTransactionInfo + '\'' +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
