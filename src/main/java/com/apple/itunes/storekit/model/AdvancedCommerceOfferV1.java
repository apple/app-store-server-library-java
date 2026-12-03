// Copyright (c) 2026 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/offerv1">OfferV1</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdvancedCommerceOfferV1 {
    private static final String SERIALIZED_NAME_PERIOD = "period";
    private static final String SERIALIZED_NAME_PERIOD_COUNT = "periodCount";
    private static final String SERIALIZED_NAME_PRICE = "price";
    private static final String SERIALIZED_NAME_REASON = "reason";

    @JsonProperty(value = SERIALIZED_NAME_PERIOD, required = true)
    private String period;
    @JsonProperty(value = SERIALIZED_NAME_PERIOD_COUNT, required = true)
    private Integer periodCount;
    @JsonProperty(value = SERIALIZED_NAME_PRICE, required = true)
    private Long price;
    @JsonProperty(value = SERIALIZED_NAME_REASON, required = true)
    private String reason;

    protected AdvancedCommerceOfferV1() {
    }

    public AdvancedCommerceOfferV1(
            AdvancedCommerceOfferPeriod period,
            Integer periodCount,
            Long price,
            AdvancedCommerceOfferReason reason
    ) {
        this.period = Objects.requireNonNull(period).getValue();
        this.periodCount = HelperValidationUtils.validatePeriodCount(periodCount);
        this.price = Objects.requireNonNull(price);
        this.reason = Objects.requireNonNull(reason).getValue();
    }

    public AdvancedCommerceOfferV1(String rawPeriod, Integer periodCount, Long price, String rawReason) {
        this.period = Objects.requireNonNull(rawPeriod);
        this.periodCount = HelperValidationUtils.validatePeriodCount(periodCount);
        this.price = Objects.requireNonNull(price);
        this.reason = Objects.requireNonNull(rawReason);
    }

    public AdvancedCommerceOfferV1 period(AdvancedCommerceOfferPeriod period) {
        this.period = Objects.requireNonNull(period).getValue();
        return this;
    }

    /**
     * @return period
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/offerv1">OfferV1</a>
     **/
    public AdvancedCommerceOfferPeriod getPeriod() {
        return AdvancedCommerceOfferPeriod.fromValue(period);
    }

    /**
     * @see #getPeriod()
     **/
    public String getRawPeriod() {
        return period;
    }

    public void setPeriod(AdvancedCommerceOfferPeriod period) {
        this.period = Objects.requireNonNull(period).getValue();
    }

    public void setRawPeriod(String rawPeriod) {
        this.period = Objects.requireNonNull(rawPeriod);
    }

    public AdvancedCommerceOfferV1 periodCount(Integer periodCount) {
        this.periodCount = HelperValidationUtils.validatePeriodCount(periodCount);
        return this;
    }

    /**
     * @return periodCount
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/offerv1">OfferV1</a>
     **/
    public Integer getPeriodCount() {
        return periodCount;
    }

    public void setPeriodCount(Integer periodCount) {
        this.periodCount = HelperValidationUtils.validatePeriodCount(periodCount);
    }

    public AdvancedCommerceOfferV1 price(Long price) {
        this.price = Objects.requireNonNull(price);
        return this;
    }

    /**
     * A price, in milliunits of a currency, for an Advanced Commerce API SKU.
     *
     * @return price
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/price">price</a>
     **/
    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = Objects.requireNonNull(price);
    }

    public AdvancedCommerceOfferV1 reason(AdvancedCommerceOfferReason reason) {
        this.reason = Objects.requireNonNull(reason).getValue();
        return this;
    }

    /**
     * @return reason
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/offerv1">OfferV1</a>
     **/
    public AdvancedCommerceOfferReason getReason() {
        return AdvancedCommerceOfferReason.fromValue(reason);
    }

    /**
     * @see #getReason()
     **/
    public String getRawReason() {
        return reason;
    }

    public void setReason(AdvancedCommerceOfferReason reason) {
        this.reason = Objects.requireNonNull(reason).getValue();
    }

    public void setRawReason(String rawReason) {
        this.reason = Objects.requireNonNull(rawReason);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdvancedCommerceOfferV1 advancedCommerceOfferV1 = (AdvancedCommerceOfferV1) o;
        return Objects.equals(this.period, advancedCommerceOfferV1.period) &&
                Objects.equals(this.periodCount, advancedCommerceOfferV1.periodCount) &&
                Objects.equals(this.price, advancedCommerceOfferV1.price) &&
                Objects.equals(this.reason, advancedCommerceOfferV1.reason);
    }

    @Override
    public int hashCode() {
        return Objects.hash(period, periodCount, price, reason);
    }

    @Override
    public String toString() {
        return "AdvancedCommerceOfferV1{" +
                "period='" + period + '\'' +
                ", periodCount=" + periodCount +
                ", price=" + price +
                ", reason='" + reason + '\'' +
                '}';
    }
}
