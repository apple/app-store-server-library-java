// Copyright (c) 2025 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The request body for uploading a retention message, which includes the message text and an optional image reference and bullet points.
 *
 * @see <a href="https://developer.apple.com/documentation/retentionmessaging/uploadmessagerequestbody">UploadMessageRequestBody</a>
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UploadMessageRequestBody {
    private static final String SERIALIZED_NAME_HEADER = "header";
    private static final String SERIALIZED_NAME_BODY = "body";
    private static final String SERIALIZED_NAME_IMAGE = "image";
    private static final String SERIALIZED_NAME_BULLET_POINTS = "bulletPoints";
    private static final String SERIALIZED_NAME_HEADER_POSITION = "headerPosition";

    @JsonProperty(value = SERIALIZED_NAME_HEADER, required = true)
    private String header;
    @JsonProperty(value = SERIALIZED_NAME_BODY, required = true)
    private String body;
    @JsonProperty(SERIALIZED_NAME_IMAGE)
    private UploadMessageImage image;
    @JsonProperty(SERIALIZED_NAME_BULLET_POINTS)
    private List<BulletPoint> bulletPoints;
    @JsonProperty(SERIALIZED_NAME_HEADER_POSITION)
    private String headerPosition;

    private static final int MAXIMUM_HEADER_LENGTH = 66;
    private static final int MAXIMUM_BODY_LENGTH = 144;
    private static final int MAXIMUM_BULLET_POINTS_COUNT = 5;

    protected UploadMessageRequestBody() {
    }

    public UploadMessageRequestBody(String header, String body) {
        this.header = validateHeader(header);
        this.body = validateBody(body);
    }

    public UploadMessageRequestBody header(String header) {
        this.header = validateHeader(header);
        return this;
    }

    /**
     * The header text of the retention message that the system displays to customers.
     *
     * @return header
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/header">header</a>
     **/
    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = validateHeader(header);
    }

    private String validateHeader(String header) {
        Objects.requireNonNull(header);
        if (header.length() > MAXIMUM_HEADER_LENGTH) {
            throw new IllegalArgumentException("header length longer than maximum allowed");
        }
        return header;
    }

    public UploadMessageRequestBody body(String body) {
        this.body = validateBody(body);
        return this;
    }

    /**
     * The body text of the retention message that the system displays to customers.
     *
     * @return body
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/body">body</a>
     **/
    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = validateBody(body);
    }

    private String validateBody(String body) {
        Objects.requireNonNull(body);
        if (body.length() > MAXIMUM_BODY_LENGTH) {
            throw new IllegalArgumentException("body length longer than maximum allowed");
        }
        return body;
    }

    public UploadMessageRequestBody image(UploadMessageImage image) {
        this.image = image;
        return this;
    }

    /**
     * The optional image identifier and its alternative text to appear as part of a text-based message with an image.
     *
     * @return image
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/uploadmessageimage">UploadMessageImage</a>
     **/
    public UploadMessageImage getImage() {
        return image;
    }

    public void setImage(UploadMessageImage image) {
        this.image = image;
    }

    public UploadMessageRequestBody bulletPoints(List<BulletPoint> bulletPoints) {
        this.bulletPoints = bulletPoints != null ? new ArrayList<>(validateBulletPoints(bulletPoints)) : null;
        return this;
    }

    public UploadMessageRequestBody addBulletPoint(BulletPoint bulletPoint) {
        Objects.requireNonNull(bulletPoint);
        if (this.bulletPoints == null) {
            this.bulletPoints = new ArrayList<>();
        }
        if (this.bulletPoints.size() >= MAXIMUM_BULLET_POINTS_COUNT) {
            throw new IllegalArgumentException("bulletPoints count exceeds the maximum allowed");
        }
        this.bulletPoints.add(bulletPoint);
        return this;
    }

    /**
     * An optional array of up to five bullet points.
     *
     * @return bulletPoints
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/bulletpoint">BulletPoint</a>
     **/
    public List<BulletPoint> getBulletPoints() {
        return bulletPoints != null ? Collections.unmodifiableList(bulletPoints) : null;
    }

    public void setBulletPoints(List<BulletPoint> bulletPoints) {
        this.bulletPoints = bulletPoints != null ? new ArrayList<>(validateBulletPoints(bulletPoints)) : null;
    }

    private List<BulletPoint> validateBulletPoints(List<BulletPoint> bulletPoints) {
        if (bulletPoints != null) {
            if (bulletPoints.size() > MAXIMUM_BULLET_POINTS_COUNT) {
                throw new IllegalArgumentException("bulletPoints count exceeds the maximum allowed");
            }
            for (BulletPoint bulletPoint : bulletPoints) {
                if (bulletPoint == null) {
                    throw new IllegalArgumentException("Item in the list cannot be null");
                }
            }
        }
        return bulletPoints;
    }

    public UploadMessageRequestBody headerPosition(HeaderPosition headerPosition) {
        this.headerPosition = headerPosition != null ? headerPosition.getValue() : null;
        return this;
    }

    /**
     * The position of header text, which defaults to placing header text above the body.
     *
     * @return headerPosition
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/headerposition">headerPosition</a>
     **/
    public HeaderPosition getHeaderPosition() {
        return HeaderPosition.fromValue(headerPosition);
    }

    /**
     * @see #getHeaderPosition()
     **/
    public String getRawHeaderPosition() {
        return headerPosition;
    }

    public void setHeaderPosition(HeaderPosition headerPosition) {
        this.headerPosition = headerPosition != null ? headerPosition.getValue() : null;
    }

    public void setRawHeaderPosition(String rawHeaderPosition) {
        this.headerPosition = rawHeaderPosition;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UploadMessageRequestBody uploadMessageRequestBody = (UploadMessageRequestBody) o;
        return Objects.equals(this.header, uploadMessageRequestBody.header) &&
                Objects.equals(this.body, uploadMessageRequestBody.body) &&
                Objects.equals(this.image, uploadMessageRequestBody.image) &&
                Objects.equals(this.bulletPoints, uploadMessageRequestBody.bulletPoints) &&
                Objects.equals(this.headerPosition, uploadMessageRequestBody.headerPosition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(header, body, image, bulletPoints, headerPosition);
    }

    @Override
    public String toString() {
        return "UploadMessageRequestBody{" +
                "header='" + header + '\'' +
                ", body='" + body + '\'' +
                ", image=" + image +
                ", bulletPoints=" + bulletPoints +
                ", headerPosition='" + headerPosition + '\'' +
                '}';
    }
}
