// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/transactionsresponse">TransactionsResponse</a>
 **/
public class AdvancedCommerceTransactionsResponse {
    private static final String SERIALIZED_NAME_SIGNED_RENEWAL_INFO = "signedRenewalInfo";
    private static final String SERIALIZED_NAME_SIGNED_TRANSACTION_INFO = "signedTransactionInfo";
    private static final String SERIALIZED_NAME_TRANSACTIONS = "transactions";

    @JsonProperty(SERIALIZED_NAME_SIGNED_RENEWAL_INFO)
    private String signedRenewalInfo;
    @JsonProperty(SERIALIZED_NAME_SIGNED_TRANSACTION_INFO)
    private String signedTransactionInfo;
    @JsonProperty(value = SERIALIZED_NAME_TRANSACTIONS, required = true)
    private List<AdvancedCommerceTransaction> transactions;
    @JsonAnySetter
    private Map<String, Object> unknownFields;

    protected AdvancedCommerceTransactionsResponse() {
    }

    @JsonCreator
    public AdvancedCommerceTransactionsResponse(
            @JsonProperty(value = SERIALIZED_NAME_TRANSACTIONS, required = true) List<AdvancedCommerceTransaction> transactions
    ) {
        validateTransactions(transactions);
        this.transactions = new ArrayList<>(Objects.requireNonNull(transactions));
    }

    public AdvancedCommerceTransactionsResponse signedRenewalInfo(String signedRenewalInfo) {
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

    public AdvancedCommerceTransactionsResponse signedTransactionInfo(String signedTransactionInfo) {
        this.signedTransactionInfo = signedTransactionInfo;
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
        this.signedTransactionInfo = signedTransactionInfo;
    }

    public AdvancedCommerceTransactionsResponse transactions(List<AdvancedCommerceTransaction> transactions) {
        validateTransactions(transactions);
        this.transactions = new ArrayList<>(Objects.requireNonNull(transactions));
        return this;
    }

    public AdvancedCommerceTransactionsResponse addTransaction(AdvancedCommerceTransaction transaction) {
        Objects.requireNonNull(transaction);
        this.transactions.add(transaction);
        return this;
    }

    /**
     * @return transactions
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/transaction">Transaction</a>
     **/
    public List<AdvancedCommerceTransaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void setTransactions(List<AdvancedCommerceTransaction> transactions) {
        validateTransactions(transactions);
        this.transactions = new ArrayList<>(Objects.requireNonNull(transactions));
    }

    private void validateTransactions(List<AdvancedCommerceTransaction> transactions) {
        if (transactions != null) {
            for (AdvancedCommerceTransaction transaction : transactions) {
                if (transaction == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
    }

    public AdvancedCommerceTransactionsResponse unknownFields(Map<String, Object> unknownFields) {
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
        AdvancedCommerceTransactionsResponse advancedCommerceTransactionsResponse = (AdvancedCommerceTransactionsResponse) o;
        return Objects.equals(this.signedRenewalInfo, advancedCommerceTransactionsResponse.signedRenewalInfo) &&
                Objects.equals(this.signedTransactionInfo, advancedCommerceTransactionsResponse.signedTransactionInfo) &&
                Objects.equals(this.transactions, advancedCommerceTransactionsResponse.transactions) &&
                Objects.equals(this.unknownFields, advancedCommerceTransactionsResponse.unknownFields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(signedRenewalInfo, signedTransactionInfo, transactions, unknownFields);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceTransactionsResponse{" +
                "signedRenewalInfo='" + signedRenewalInfo + '\'' +
                ", signedTransactionInfo='" + signedTransactionInfo + '\'' +
                ", transactions=" + transactions +
                ", unknownFields=" + unknownFields +
                '}';
    }
}
