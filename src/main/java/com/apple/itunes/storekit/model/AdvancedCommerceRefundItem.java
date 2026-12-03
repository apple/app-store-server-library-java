// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Information about the item to refund, such as its SKU, the type of refund, and whether to revoke entitlement.
 *
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/refunditem">RefundItem</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceRefundItem {
    private static final String SERIALIZED_NAME_SKU = "SKU";
    private static final String SERIALIZED_NAME_REFUND_AMOUNT = "refundAmount";
    private static final String SERIALIZED_NAME_REFUND_REASON = "refundReason";
    private static final String SERIALIZED_NAME_REFUND_TYPE = "refundType";
    private static final String SERIALIZED_NAME_REVOKE = "revoke";

    @JsonProperty(value = SERIALIZED_NAME_SKU, required = true)
    private String sku;
    @JsonProperty(SERIALIZED_NAME_REFUND_AMOUNT)
    private Long refundAmount;
    @JsonProperty(value = SERIALIZED_NAME_REFUND_REASON, required = true)
    private String refundReason;
    @JsonProperty(value = SERIALIZED_NAME_REFUND_TYPE, required = true)
    private String refundType;
    @JsonProperty(value = SERIALIZED_NAME_REVOKE, required = true)
    private Boolean revoke;

    protected AdvancedCommerceRefundItem() {
    }

    public AdvancedCommerceRefundItem(
            String sku,
            AdvancedCommerceRefundReason refundReason,
            AdvancedCommerceRefundType refundType,
            Boolean revoke
    ) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
        this.refundReason = Objects.requireNonNull(refundReason).getValue();
        this.refundType = Objects.requireNonNull(refundType).getValue();
        this.revoke = Objects.requireNonNull(revoke);
    }

    public AdvancedCommerceRefundItem(String sku, String rawRefundReason, String rawRefundType, Boolean revoke) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
        this.refundReason = Objects.requireNonNull(rawRefundReason);
        this.refundType = Objects.requireNonNull(rawRefundType);
        this.revoke = Objects.requireNonNull(revoke);
    }

    public AdvancedCommerceRefundItem sku(String sku) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
        return this;
    }

    /**
     * The product identifier of an Apple In-App Purchase product you manage in your own system.
     *
     * @return SKU
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/sku">SKU</a>
     **/
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = HelperValidationUtils.validateSku(Objects.requireNonNull(sku));
    }

    public AdvancedCommerceRefundItem refundAmount(Long refundAmount) {
        this.refundAmount = refundAmount;
        return this;
    }

    /**
     * A refund amount, in milliunits of the currency.
     *
     * @return refundAmount
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/refundamount">refundAmount</a>
     **/
    public Long getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(Long refundAmount) {
        this.refundAmount = refundAmount;
    }

    public AdvancedCommerceRefundItem refundReason(AdvancedCommerceRefundReason refundReason) {
        this.refundReason = Objects.requireNonNull(refundReason).getValue();
        return this;
    }

    /**
     * A reason to request a refund.
     *
     * @return refundReason
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/refundreason">refundReason</a>
     **/
    public AdvancedCommerceRefundReason getRefundReason() {
        return AdvancedCommerceRefundReason.fromValue(refundReason);
    }

    /**
     * @see #getRefundReason()
     **/
    public String getRawRefundReason() {
        return refundReason;
    }

    public void setRefundReason(AdvancedCommerceRefundReason refundReason) {
        this.refundReason = Objects.requireNonNull(refundReason).getValue();
    }

    public void setRawRefundReason(String rawRefundReason) {
        this.refundReason = Objects.requireNonNull(rawRefundReason);
    }

    public AdvancedCommerceRefundItem refundType(AdvancedCommerceRefundType refundType) {
        this.refundType = Objects.requireNonNull(refundType).getValue();
        return this;
    }

    /**
     * @return refundType
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/refunditem">RefundItem</a>
     **/
    public AdvancedCommerceRefundType getRefundType() {
        return AdvancedCommerceRefundType.fromValue(refundType);
    }

    /**
     * @see #getRefundType()
     **/
    public String getRawRefundType() {
        return refundType;
    }

    public void setRefundType(AdvancedCommerceRefundType refundType) {
        this.refundType = Objects.requireNonNull(refundType).getValue();
    }

    public void setRawRefundType(String rawRefundType) {
        this.refundType = Objects.requireNonNull(rawRefundType);
    }

    public AdvancedCommerceRefundItem revoke(Boolean revoke) {
        this.revoke = Objects.requireNonNull(revoke);
        return this;
    }

    /**
     * @return revoke
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/refunditem">RefundItem</a>
     **/
    public Boolean getRevoke() {
        return revoke;
    }

    public void setRevoke(Boolean revoke) {
        this.revoke = Objects.requireNonNull(revoke);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdvancedCommerceRefundItem advancedCommerceRefundItem = (AdvancedCommerceRefundItem) o;
        return Objects.equals(this.sku, advancedCommerceRefundItem.sku) &&
                Objects.equals(this.refundAmount, advancedCommerceRefundItem.refundAmount) &&
                Objects.equals(this.refundReason, advancedCommerceRefundItem.refundReason) &&
                Objects.equals(this.refundType, advancedCommerceRefundItem.refundType) &&
                Objects.equals(this.revoke, advancedCommerceRefundItem.revoke);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, refundAmount, refundReason, refundType, revoke);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceRefundItem{" +
                "sku='" + sku + '\'' +
                ", refundAmount=" + refundAmount +
                ", refundReason='" + refundReason + '\'' +
                ", refundType='" + refundType + '\'' +
                ", revoke=" + revoke +
                '}';
    }
}
