// Copyright (c) 2024 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.client;

import com.apple.itunes.storekit.model.AdvancedCommerceBundleItemsDetailsResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceRequestRefundRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceRequestRefundRequestV1;
import com.apple.itunes.storekit.model.AdvancedCommerceRequestRefundResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionCancelRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionCancelResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataRequestV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateRequestV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionPriceChangeRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionPriceChangeRequestV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionPriceChangeResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionRevokeRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionRevokeResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceTransactionsResponse;
import com.apple.itunes.storekit.model.AppTransactionInfoResponse;
import com.apple.itunes.storekit.model.AssociateSeatRequest;
import com.apple.itunes.storekit.model.CheckTestNotificationResponse;
import com.apple.itunes.storekit.model.ClaimSeatRequest;
import com.apple.itunes.storekit.model.ClaimSeatResponse;
import com.apple.itunes.storekit.model.ConsumptionRequest;
import com.apple.itunes.storekit.model.ConsumptionRequestV1;
import com.apple.itunes.storekit.model.DefaultConfigurationRequest;
import com.apple.itunes.storekit.model.DefaultConfigurationResponse;
import com.apple.itunes.storekit.model.Environment;
import com.apple.itunes.storekit.model.ErrorPayload;
import com.apple.itunes.storekit.model.ExtendRenewalDateRequest;
import com.apple.itunes.storekit.model.ExtendRenewalDateResponse;
import com.apple.itunes.storekit.model.GetCustomerGroupsResponse;
import com.apple.itunes.storekit.model.GetGroupMembersResponse;
import com.apple.itunes.storekit.model.GetImageListResponse;
import com.apple.itunes.storekit.model.GetMessageListResponse;
import com.apple.itunes.storekit.model.GetSeatInfoResponse;
import com.apple.itunes.storekit.model.HistoryResponse;
import com.apple.itunes.storekit.model.ImageSize;
import com.apple.itunes.storekit.model.MassExtendRenewalDateRequest;
import com.apple.itunes.storekit.model.MassExtendRenewalDateResponse;
import com.apple.itunes.storekit.model.MassExtendRenewalDateStatusResponse;
import com.apple.itunes.storekit.model.NotificationHistoryRequest;
import com.apple.itunes.storekit.model.NotificationHistoryResponse;
import com.apple.itunes.storekit.model.OrderLookupResponse;
import com.apple.itunes.storekit.model.PerformanceTestRequest;
import com.apple.itunes.storekit.model.PerformanceTestResponse;
import com.apple.itunes.storekit.model.PerformanceTestResultResponse;
import com.apple.itunes.storekit.model.RealtimeUrlRequest;
import com.apple.itunes.storekit.model.RealtimeUrlResponse;
import com.apple.itunes.storekit.model.RefundHistoryResponse;
import com.apple.itunes.storekit.model.SendTestNotificationResponse;
import com.apple.itunes.storekit.model.Status;
import com.apple.itunes.storekit.model.StatusResponse;
import com.apple.itunes.storekit.model.TransactionHistoryRequest;
import com.apple.itunes.storekit.model.TransactionInfoResponse;
import com.apple.itunes.storekit.model.UpdateAppAccountTokenRequest;
import com.apple.itunes.storekit.model.UploadMessageRequestBody;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * An abstract base class for an {@link AppStoreServerAPIClient} that allows replacing the underlying HTTP client
 */
public abstract class BaseAppStoreServerAPIClient {
    private static final String PRODUCTION_URL = "https://api.storekit.apple.com";
    private static final String SANDBOX_URL = "https://api.storekit-sandbox.apple.com";
    private static final String LOCAL_TESTING_URL = "https://local-testing-base-url";
    private static final String USER_AGENT = "app-store-server-library/java/5.2.0";
    private static final String JSON = "application/json; charset=utf-8";
    private static final String PNG = "image/png";

    private final BearerTokenAuthenticatorInterface bearerTokenAuthenticator;
    private final ObjectMapper objectMapper;

    protected final String url;

    public BaseAppStoreServerAPIClient(String signingKey, String keyId, String issuerId, String bundleId, Environment environment) {
       this(new BearerTokenAuthenticator(signingKey, keyId, issuerId, bundleId), environment);
    }

    public BaseAppStoreServerAPIClient(BearerTokenAuthenticatorInterface bearerTokenAuthenticator, Environment environment) {
        this.bearerTokenAuthenticator = bearerTokenAuthenticator;
        this.url = getUrlForEnvironment(environment);
        this.objectMapper = new ObjectMapper();
        objectMapper.setVisibility(objectMapper.getSerializationConfig().getDefaultVisibilityChecker()
                .withFieldVisibility(JsonAutoDetect.Visibility.ANY)
                .withGetterVisibility(JsonAutoDetect.Visibility.NONE)
                .withIsGetterVisibility(JsonAutoDetect.Visibility.NONE)
                .withSetterVisibility(JsonAutoDetect.Visibility.NONE)
                .withCreatorVisibility(JsonAutoDetect.Visibility.NONE));
    }

    protected String getUrlForEnvironment(Environment environment) {
        switch (environment) {
            case XCODE:
                throw new IllegalArgumentException("Xcode is not a supported environment for an AppStoreServerAPIClient");
            case PRODUCTION:
                return PRODUCTION_URL;
            case LOCAL_TESTING:
                return LOCAL_TESTING_URL;
            case SANDBOX:
                return SANDBOX_URL;
            default:
                // This switch statement is exhaustive
                throw new IllegalStateException();
        }
    }

    /**
     * Make an HTTP request
     * @param path The path of the request
     * @param method The HTTP method of the request
     * @param queryParameters A map of query parameters for the request
     * @param headers A map of headers for the request
     * @param contentType The content type of the request, nullable
     * @param body The Java object representing the body, nullable
     * @return An {@link HttpResponseInterface} representing the status code and optional response body
     * @throws IOException If an exception was thrown while making the request
     */
    protected abstract HttpResponseInterface makeRequest(String path,
                                                         String method,
                                                         Map<String, List<String>> queryParameters,
                                                         Map<String, String> headers,
                                                         String contentType,
                                                         byte[] body) throws IOException;

    protected <T> T makeHttpCall(String path, String method, Map<String, List<String>> queryParameters, Object body, Class<T> clazz, String contentType) throws IOException, APIException {
        Map<String, String> headers = Map.of("User-Agent", USER_AGENT,
                                             "Authorization", "Bearer " + bearerTokenAuthenticator.generateToken(),
                                             "Accept", "application/json");
        byte[] encodedBody;
        if (body instanceof byte[]) {
            encodedBody = (byte[]) body;
        } else if (body != null) {
            encodedBody = objectMapper.writeValueAsString(body).getBytes(StandardCharsets.UTF_8);
        } else if (method.equals("POST")) {
            encodedBody = new byte[] {};
        } else {
            encodedBody = null;
        }
        try (var r = makeRequest(path, method, queryParameters, headers, contentType, encodedBody)) {
            var responseHeaders = r.headers();
            if (r.statusCode() >= 200 && r.statusCode() < 300) {
                if (clazz.equals(Void.class)) {
                    return null;
                }
                // Success
                var responseBody = r.body();
                if (responseBody == null) {
                    throw new RuntimeException("Response code was 2xx but no body returned");
                }
                try {
                    return objectMapper.readValue(responseBody, clazz);
                } catch (JsonProcessingException e) {
                    throw new APIException(r.statusCode(), e, responseHeaders);
                }
            } else {
                // Best effort to decode the body
                try {
                    var responseBody = r.body();
                    if (responseBody != null) {
                        ErrorPayload errorPayload;
                        try {
                            errorPayload = objectMapper.readValue(responseBody, ErrorPayload.class);
                        } catch (JsonProcessingException ignored) {
                            // If we cannot parse the body, then simply return the status code
                            throw new APIException(r.statusCode(), responseHeaders);
                        }
                        if (errorPayload == null) {
                            throw new APIException(r.statusCode(), responseHeaders);
                        }
                        throw new APIException(r.statusCode(), errorPayload.getErrorCode(), errorPayload.getErrorMessage(), responseHeaders);
                    }
                } catch (APIException e) {
                    throw e;
                } catch (Exception e) {
                    throw new APIException(r.statusCode(), e, responseHeaders);
                }
                throw new APIException(r.statusCode(), responseHeaders);
            }
        }
    }

    private static String path(String template, String... pathParameters) {
        String[] parts = template.split("\\{\\}", -1);
        if (parts.length != pathParameters.length + 1) {
            throw new IllegalArgumentException();
        }
        StringBuilder path = new StringBuilder(parts[0]);
        for (int i = 0; i < pathParameters.length; i++) {
            path.append(encodePathSegment(pathParameters[i])).append(parts[i + 1]);
        }
        return path.toString();
    }

    private static String encodePathSegment(String pathSegment) {
        String encoded = URLEncoder.encode(String.valueOf(pathSegment), StandardCharsets.UTF_8).replace("+", "%20");
        if (encoded.isEmpty() || encoded.equals(".") || encoded.equals("..")) {
            throw new IllegalArgumentException();
        }
        return encoded;
    }

    /**
     * Uses a subscription’s product identifier to extend the renewal date for all of its eligible active subscribers.
     *
     * @param massExtendRenewalDateRequest The request body for extending a subscription renewal date for all of its active subscribers.
     * @return A response that indicates the server successfully received the subscription-renewal-date extension request.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/extend-subscription-renewal-dates-for-all-active-subscribers">Extend Subscription Renewal Dates for All Active Subscribers</a>
     */
    public MassExtendRenewalDateResponse extendRenewalDateForAllActiveSubscribers(MassExtendRenewalDateRequest massExtendRenewalDateRequest) throws APIException, IOException {
        return makeHttpCall("/inApps/v1/subscriptions/extend/mass", "POST", Map.of(), massExtendRenewalDateRequest, MassExtendRenewalDateResponse.class, JSON);
    }

    /**
     * Extends the renewal date of a customer’s active subscription using the original transaction identifier.
     *
     * @param originalTransactionId    The original transaction identifier of the subscription receiving a renewal date extension.
     * @param extendRenewalDateRequest The request body containing subscription-renewal-extension data.
     * @return A response that indicates whether an individual renewal-date extension succeeded, and related details.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/extend-a-subscription-renewal-date">Extend a Subscription Renewal Date</a>
     */
    public ExtendRenewalDateResponse extendSubscriptionRenewalDate(String originalTransactionId, ExtendRenewalDateRequest extendRenewalDateRequest) throws APIException, IOException {
        return makeHttpCall(path("/inApps/v1/subscriptions/extend/{}", originalTransactionId), "PUT", Map.of(), extendRenewalDateRequest, ExtendRenewalDateResponse.class, JSON);
    }

    /**
     * Get the statuses for all of a customer’s auto-renewable subscriptions in your app.
     *
     * @param anyTransactionId Any transactionId, originalTransactionId, or appTransactionId that belongs to the customer for your app.
     * @param status An optional filter that indicates the status of subscriptions to include in the response. Your query may specify more than one status query parameter.
     * @return A response that contains status information for all of a customer’s auto-renewable subscriptions in your app.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-all-subscription-statuses">Get All Subscription Statuses</a>
     */
    public StatusResponse getAllSubscriptionStatuses(String anyTransactionId, Status[] status) throws APIException, IOException {
        Map<String, List<String>> queryParameters = new HashMap<>();
        if (status != null) {
            queryParameters.put("status", Arrays.stream(status).map(s -> s.getValue().toString()).collect(Collectors.toList()));
        }
        return makeHttpCall(path("/inApps/v1/subscriptions/{}", anyTransactionId), "GET", queryParameters, null, StatusResponse.class, null);
    }

    /**
     * Get a paginated list of all of a customer’s refunded in-app purchases for your app.
     *
     * @param anyTransactionId Any transactionId, originalTransactionId, or appTransactionId that belongs to the customer for your app.
     * @param revision              A token you provide to get the next set of up to 20 transactions. All responses include a revision token. Use the revision token from the previous RefundHistoryResponse.
     * @return A response that contains an array of signed JSON Web Signature (JWS) refunded transactions, and paging information.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-refund-history">Get Refund History</a>
     */
    public RefundHistoryResponse getRefundHistory(String anyTransactionId, String revision) throws APIException, IOException {
        Map<String, List<String>> queryParameters = new HashMap<>();
        if (revision != null) {
            queryParameters.put("revision", List.of(revision));
        }
        return makeHttpCall(path("/inApps/v2/refund/lookup/{}", anyTransactionId), "GET", queryParameters, null, RefundHistoryResponse.class, null);
    }

    /**
     * Checks whether a renewal date extension request completed, and provides the final count of successful or failed extensions.
     *
     * @param requestIdentifier The UUID that represents your request to the Extend Subscription Renewal Dates for All Active Subscribers endpoint.
     * @param productId         The product identifier of the auto-renewable subscription that you request a renewal-date extension for.
     * @return A response that indicates the current status of a request to extend the subscription renewal date to all eligible subscribers.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-status-of-subscription-renewal-date-extensions">Get Status of Subscription Renewal Date Extensions</a>
     */
    public MassExtendRenewalDateStatusResponse getStatusOfSubscriptionRenewalDateExtensions(String requestIdentifier, String productId) throws APIException, IOException {
        return makeHttpCall(path("/inApps/v1/subscriptions/extend/mass/{}/{}", productId, requestIdentifier), "GET", Map.of(), null, MassExtendRenewalDateStatusResponse.class, null);
    }

    /**
     * Check the status of the test App Store server notification sent to your server.
     *
     * @param testNotificationToken The test notification token received from the Request a Test Notification endpoint
     * @return A response that contains the contents of the test notification sent by the App Store server and the result from your server.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-test-notification-status">Get Test Notification Status</a>
     */
    public CheckTestNotificationResponse getTestNotificationStatus(String testNotificationToken) throws APIException, IOException {
        return makeHttpCall(path("/inApps/v1/notifications/test/{}", testNotificationToken), "GET", Map.of(), null, CheckTestNotificationResponse.class, null);
    }

    /**
     * Get a list of notifications that the App Store server attempted to send to your server.
     *
     * @param paginationToken An optional token you use to get the next set of up to 20 notification history records. All responses that have more records available include a paginationToken. Omit this parameter the first time you call this endpoint.
     * @param notificationHistoryRequest The request body that includes the start and end dates, and optional query constraints.
     * @return A response that contains the App Store Server Notifications history for your app.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-notification-history">Get Notification History</a>
     */
    public NotificationHistoryResponse getNotificationHistory(String paginationToken, NotificationHistoryRequest notificationHistoryRequest) throws APIException, IOException {
        Map<String, List<String>> queryParameters = new HashMap<>();
        if (paginationToken != null) {
            queryParameters.put("paginationToken", List.of(paginationToken));
        }
        return makeHttpCall("/inApps/v1/notifications/history", "POST", queryParameters, notificationHistoryRequest, NotificationHistoryResponse.class, JSON);
    }

    /**
     * @see #getTransactionHistory(String, String, TransactionHistoryRequest, GetTransactionHistoryVersion)
     * @deprecated Use {@link #getTransactionHistory(String, String, TransactionHistoryRequest, GetTransactionHistoryVersion)} instead
     */
    @Deprecated(since = "2.2.0")
    public HistoryResponse getTransactionHistory(String anyTransactionId, String revision, TransactionHistoryRequest transactionHistoryRequest) throws APIException, IOException {
        return this.getTransactionHistory(anyTransactionId, revision, transactionHistoryRequest, GetTransactionHistoryVersion.V1);
    }

    /**
     * Get a customer’s in-app purchase transaction history for your app.
     *
     * @param anyTransactionId Any transactionId, originalTransactionId, or appTransactionId that belongs to the customer for your app.
     * @param revision A token you provide to get the next set of up to 20 transactions. All responses include a revision token. Note: For requests that use the revision token, include the same query parameters from the initial request. Use the revision token from the previous HistoryResponse.
     * @param version The version of the Get Transaction History endpoint to use. V2 is recommended.
     * @return A response that contains the customer’s transaction history for an app.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-transaction-history">Get Transaction History</a>
     */
    public HistoryResponse getTransactionHistory(String anyTransactionId, String revision, TransactionHistoryRequest transactionHistoryRequest, GetTransactionHistoryVersion version) throws APIException, IOException {
        Objects.requireNonNull(transactionHistoryRequest, "transactionHistoryRequest cannot be null");
        Map<String, List<String>> queryParameters = new HashMap<>();
        if (revision != null) {
            queryParameters.put("revision", List.of(revision));
        }
        if (transactionHistoryRequest.getStartDate() != null) {
            queryParameters.put("startDate", List.of(transactionHistoryRequest.getStartDate().toString()));
        }
        if (transactionHistoryRequest.getEndDate() != null) {
            queryParameters.put("endDate", List.of(transactionHistoryRequest.getEndDate().toString()));
        }
        if (transactionHistoryRequest.getProductIds() != null) {
            queryParameters.put("productId", transactionHistoryRequest.getProductIds());
        }
        if (transactionHistoryRequest.getProductTypes() != null) {
            queryParameters.put("productType", transactionHistoryRequest.getProductTypes().stream().map(Enum::name).collect(Collectors.toList()));
        }
        if (transactionHistoryRequest.getSort() != null) {
            queryParameters.put("sort", List.of(transactionHistoryRequest.getSort().name()));
        }
        if (transactionHistoryRequest.getSubscriptionGroupIdentifiers() != null) {
            queryParameters.put("subscriptionGroupIdentifier", transactionHistoryRequest.getSubscriptionGroupIdentifiers());
        }
        if (transactionHistoryRequest.getRawInAppOwnershipType() != null) {
            queryParameters.put("inAppOwnershipType", List.of(transactionHistoryRequest.getRawInAppOwnershipType()));
        }
        if (transactionHistoryRequest.getRevoked() != null) {
            queryParameters.put("revoked", List.of(transactionHistoryRequest.getRevoked().toString()));
        }
        return makeHttpCall(path("/inApps/{}/history/{}", version.getUrlVersion(), anyTransactionId), "GET", queryParameters, null, HistoryResponse.class, null);
    }

    /**
     * Get information about a single transaction for your app.
     * 
     * @param transactionId The identifier of a transaction that belongs to the customer, and which may be an original transaction identifier.
     * @return A response that contains signed transaction information for a single transaction.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-transaction-info">Get Transaction Info</a>
     */
    public TransactionInfoResponse getTransactionInfo(String transactionId) throws APIException, IOException {
        return makeHttpCall(path("/inApps/v1/transactions/{}", transactionId), "GET", Map.of(), null, TransactionInfoResponse.class, null);
    }

    /**
     * Get a customer’s in-app purchases from a receipt using the order ID.
     *
     * @param orderId The order ID for in-app purchases that belong to the customer.
     * @return A response that includes the order lookup status and an array of signed transactions for the in-app purchases in the order.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/look-up-order-id">Look Up Order ID</a>
     */
    public OrderLookupResponse lookUpOrderId(String orderId) throws APIException, IOException {
        return makeHttpCall(path("/inApps/v1/lookup/{}", orderId), "GET", Map.of(), null, OrderLookupResponse.class, null);
    }

    /**
     * Ask App Store Server Notifications to send a test notification to your server.
     *
     * @return A response that contains the test notification token.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/request-a-test-notification">Request a Test Notification</a>
     */
    public SendTestNotificationResponse requestTestNotification() throws APIException, IOException {
        return makeHttpCall("/inApps/v1/notifications/test", "POST", Map.of(), null, SendTestNotificationResponse.class, null);
    }

    /**
     * Send consumption information about a consumable in-app purchase to the App Store after your server receives a consumption request notification.
     *
     * @param transactionId The transaction identifier for which you’re providing consumption information. You receive this identifier in the CONSUMPTION_REQUEST notification the App Store sends to your server.
     * @param consumptionRequest    The request body containing consumption information.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/send-consumption-information-v1">Send Consumption Information V1</a>
     * @deprecated Use {@link #sendConsumptionInformation(String, ConsumptionRequest)} instead
     */
    @Deprecated
    public void sendConsumptionData(String transactionId, ConsumptionRequestV1 consumptionRequest) throws APIException, IOException {
        makeHttpCall(path("/inApps/v1/transactions/consumption/{}", transactionId), "PUT", Map.of(), consumptionRequest, Void.class, JSON);
    }

    /**
     * Send consumption information about an In-App Purchase to the App Store after your server receives a consumption request notification.
     *
     * @param transactionId The transaction identifier for which you’re providing consumption information. You receive this identifier in the CONSUMPTION_REQUEST notification the App Store sends to your server’s App Store Server Notifications V2 endpoint.
     * @param consumptionRequest    The request body containing consumption information.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/send-consumption-information">Send Consumption Information</a>
     */
    public void sendConsumptionInformation(String transactionId, ConsumptionRequest consumptionRequest) throws APIException, IOException {
        makeHttpCall(path("/inApps/v2/transactions/consumption/{}", transactionId), "PUT", Map.of(), consumptionRequest, Void.class, JSON);
    }


    /**
     * Sets the app account token value for a purchase the customer makes outside your app, or updates its value in an existing transaction.
     *
     * @param originalTransactionId The original transaction identifier of the transaction to receive the app account token update.
     * @param updateAppAccountTokenRequest The request body that contains a valid app account token value.
     * @throws APIException If a response was returned indicating the request could not be processed.
     * @throws IOException  If an exception was thrown while making the request.
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/set-app-account-token">Set App Account Token</a>
     */
    public void setAppAccountToken(String originalTransactionId, UpdateAppAccountTokenRequest updateAppAccountTokenRequest) throws APIException, IOException {
        makeHttpCall(path("/inApps/v1/transactions/{}/appAccountToken", originalTransactionId), "PUT", Map.of(), updateAppAccountTokenRequest, Void.class, JSON);
    }

    /**
     * Uploads an image to use for retention messaging.
     *
     * @param imageIdentifier A UUID you provide to uniquely identify the image you upload.
     * @param image The image file to upload.
     * @param imageSize The size of the image you upload.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/upload-image">Upload Image</a>
     */
    public void uploadImage(UUID imageIdentifier, byte[] image, ImageSize imageSize) throws APIException, IOException {
        HashMap<String, List<String>> queryParameters = new HashMap<>();
        if (imageSize != null) {
            queryParameters.put("imageSize", List.of(imageSize.name()));
        }
        makeHttpCall(path("/inApps/v1/messaging/image/{}", imageIdentifier.toString()), "PUT", queryParameters, image, Void.class, PNG);
    }

    /**
     * Delete a previously uploaded image.
     *
     * @param imageIdentifier The identifier of the image to delete.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/delete-image">Delete Image</a>
     */
    public void deleteImage(UUID imageIdentifier) throws APIException, IOException {
        makeHttpCall(path("/inApps/v1/messaging/image/{}", imageIdentifier.toString()), "DELETE", Map.of(), null, Void.class, null);
    }

    /**
     * Get the image identifier and state for all uploaded images.
     *
     * @return A response that contains status information for all images.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/get-image-list">Get Image List</a>
     */
    public GetImageListResponse getImageList() throws APIException, IOException {
        return makeHttpCall("/inApps/v1/messaging/image/list", "GET", Map.of(), null, GetImageListResponse.class, null);
    }

    /**
     * Upload a message to use for retention messaging.
     *
     * @param messageIdentifier A UUID you provide to uniquely identify the message you upload.
     * @param uploadMessageRequestBody The message text to upload.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/upload-message">Upload Message</a>
     */
    public void uploadMessage(UUID messageIdentifier, UploadMessageRequestBody uploadMessageRequestBody) throws APIException, IOException {
        makeHttpCall(path("/inApps/v1/messaging/message/{}", messageIdentifier.toString()), "PUT", Map.of(), uploadMessageRequestBody, Void.class, JSON);
    }

    /**
     * Delete a previously uploaded message.
     *
     * @param messageIdentifier The identifier of the message to delete.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/delete-message">Delete Message</a>
     */
    public void deleteMessage(UUID messageIdentifier) throws APIException, IOException {
        makeHttpCall(path("/inApps/v1/messaging/message/{}", messageIdentifier.toString()), "DELETE", Map.of(), null, Void.class, null);
    }

    /**
     * Get the message identifier and state of all uploaded messages.
     *
     * @return A response that contains status information for all messages.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/get-message-list">Get Message List</a>
     */
    public GetMessageListResponse getMessageList() throws APIException, IOException {
        return makeHttpCall("/inApps/v1/messaging/message/list", "GET", Map.of(), null, GetMessageListResponse.class, null);
    }

    /**
     * Configure a default message for a specific product in a specific locale.
     *
     * @param productId The product identifier for the default configuration.
     * @param locale The locale for the default configuration.
     * @param defaultConfigurationRequest The request body that includes the message identifier to configure as the default message.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/configure-default-message">Configure Default Message</a>
     */
    public void configureDefaultMessage(String productId, String locale, DefaultConfigurationRequest defaultConfigurationRequest) throws APIException, IOException {
        makeHttpCall(path("/inApps/v1/messaging/default/{}/{}", productId, locale), "PUT", Map.of(), defaultConfigurationRequest, Void.class, JSON);
    }

    /**
     * Delete a default message for a product in a locale.
     *
     * @param productId The product ID of the default message configuration.
     * @param locale The locale of the default message configuration.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/delete-default-message">Delete Default Message</a>
     */
    public void deleteDefaultMessage(String productId, String locale) throws APIException, IOException {
        makeHttpCall(path("/inApps/v1/messaging/default/{}/{}", productId, locale), "DELETE", Map.of(), null, Void.class, null);
    }

    /**
     * Gets the default message for a specific product in a specific locale, if it’s configured.
     *
     * @param productId The product identifier of the message.
     * @param locale The locale of the message.
     * @return The response body that contains the default configuration information.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/get-default-message">Get Default Message</a>
     */
    public DefaultConfigurationResponse getDefaultMessage(String productId, String locale) throws APIException, IOException {
        return makeHttpCall(path("/inApps/v1/messaging/default/{}/{}", productId, locale), "GET", Map.of(), null, DefaultConfigurationResponse.class, null);
    }

    /**
     * Configures the URL for your Get Retention Message endpoint in the sandbox and production environments.
     *
     * @param realtimeUrlRequest The request body that includes your endpoint’s URL.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/configure-realtime-url">Configure Realtime URL</a>
     */
    public void configureRealtimeURL(RealtimeUrlRequest realtimeUrlRequest) throws APIException, IOException {
        makeHttpCall("/inApps/v1/messaging/realtime/url", "PUT", Map.of(), realtimeUrlRequest, Void.class, JSON);
    }

    /**
     * Deletes the URL for your Get Retention Message endpoint, in the sandbox or production environments.
     *
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/delete-realtime-url">Delete Realtime URL</a>
     */
    public void deleteRealtimeURL() throws APIException, IOException {
        makeHttpCall("/inApps/v1/messaging/realtime/url", "DELETE", Map.of(), null, Void.class, null);
    }

    /**
     * Gets the URL for real-time messages that points to your Get Retention Message endpoint, which you previously configured.
     *
     * @return The response body that contains the URL for your Get Retention Message endpoint.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/get-realtime-url">Get Realtime URL</a>
     */
    public RealtimeUrlResponse getRealtimeURL() throws APIException, IOException {
        return makeHttpCall("/inApps/v1/messaging/realtime/url", "GET", Map.of(), null, RealtimeUrlResponse.class, null);
    }

    /**
     * Initiates a performance test of your Get Retention Message endpoint in the sandbox environment.
     *
     * @param performanceTestRequest The request body which specifies a transaction identifier of an In-App Purchase to use for this test.
     * @return The performance test response object.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/initiate-performance-test">Initiate Performance Test</a>
     */
    public PerformanceTestResponse initiatePerformanceTest(PerformanceTestRequest performanceTestRequest) throws APIException, IOException {
        return makeHttpCall("/inApps/v1/messaging/performanceTest", "POST", Map.of(), performanceTestRequest, PerformanceTestResponse.class, JSON);
    }

    /**
     * Gets the results of the performance test for the specified identifier.
     *
     * @param requestId The ID of the performance test to return, which you receive in the PerformanceTestResponse when you call Initiate Performance Test.
     * @return An object the API returns that describes the performance test results.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/retentionmessaging/get-performance-test-results">Get Performance Test Results</a>
     */
    public PerformanceTestResultResponse getPerformanceTestResults(UUID requestId) throws APIException, IOException {
        return makeHttpCall(path("/inApps/v1/messaging/performanceTest/result/{}", requestId.toString()), "GET", Map.of(), null, PerformanceTestResultResponse.class, null);
    }

    /**
      * Get a customer’s app transaction information for your app.
      *
      * @param anyTransactionId Any transactionId, originalTransactionId, or appTransactionId that belongs to the customer for your app.
      * @return A response that contains signed app transaction information for a customer.
      * @throws APIException If a response was returned indicating the request could not be processed.
      * @throws IOException  If an exception was thrown while making the request.
      * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-app-transaction-info">Get App Transaction Info</a>
      */
     public AppTransactionInfoResponse getAppTransactionInfo(String anyTransactionId) throws APIException, IOException {
         return makeHttpCall(path("/inApps/v1/transactions/appTransactions/{}", anyTransactionId), "GET", Map.of(), null, AppTransactionInfoResponse.class, null);
     }

    /**
     * Notifies the App Store server that your system has finished processing the customer’s transaction.
     *
     * @param transactionId The transaction identifier of the transaction to mark as finished.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/finish-transaction">Finish Transaction</a>
     */
    public void finishTransaction(String transactionId) throws APIException, IOException {
        makeHttpCall(path("/inApps/v1/transactions/{}/finish", transactionId), "POST", Map.of(), null, Void.class, null);
    }

    /**
     * Increase or decrease the price of an auto-renewable subscription, a bundle, or individual items within a subscription at the next renewal.
     *
     * @param transactionId A transaction identifier of the auto-renewable subscription that is subject to the price change.
     * @param subscriptionPriceChangeRequest The request body that contains the details of the price change.
     * @return A response that contains signed JWS renewal and JWS transaction information after a subscription price change request.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/change-subscription-price-v1">Change Subscription Price V1</a>
     */
    public AdvancedCommerceSubscriptionPriceChangeResponse changeSubscriptionPriceV1(String transactionId, AdvancedCommerceSubscriptionPriceChangeRequestV1 subscriptionPriceChangeRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v1/subscription/changePrice/{}", transactionId), "POST", Map.of(), subscriptionPriceChangeRequest, AdvancedCommerceSubscriptionPriceChangeResponse.class, JSON);
    }

    /**
     * Increase or decrease the price of an auto-renewable subscription at the next renewal.
     *
     * @param transactionId A transaction identifier of the auto-renewable subscription that is subject to the price change.
     * @param subscriptionPriceChangeRequest The request body that contains the details of the price change.
     * @return A response that contains the signed transaction information of the transactions the request affects.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/change-subscription-price">Change Subscription Price</a>
     */
    public AdvancedCommerceTransactionsResponse changeSubscriptionPrice(String transactionId, AdvancedCommerceSubscriptionPriceChangeRequest subscriptionPriceChangeRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v2/subscription/changePrice/{}", transactionId), "POST", Map.of(), subscriptionPriceChangeRequest, AdvancedCommerceTransactionsResponse.class, JSON);
    }

    /**
     * Turn off automatic renewal to cancel a customer’s auto-renewable subscription.
     *
     * @param transactionId The transaction identifier of the auto-renewable subscription to cancel.
     * @param subscriptionCancelRequest The request body that includes information about the subscription to cancel.
     * @return The response body for a successful subscription cancellation.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/cancel-a-subscription">Cancel a Subscription</a>
     */
    public AdvancedCommerceSubscriptionCancelResponse cancelSubscription(String transactionId, AdvancedCommerceSubscriptionCancelRequest subscriptionCancelRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v1/subscription/cancel/{}", transactionId), "POST", Map.of(), subscriptionCancelRequest, AdvancedCommerceSubscriptionCancelResponse.class, JSON);
    }

    /**
     * Immediately cancel a customer’s subscription and all the items that are included in the subscription, and request a full or prorated refund.
     *
     * @param transactionId The transaction identifier of the auto-renewable subscription to revoke.
     * @param subscriptionRevokeRequest The request body you provide to terminate a subscription and all its items immediately.
     * @return The response body for a successful revoke-subscription request.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/revoke-subscription">Revoke Subscription</a>
     */
    public AdvancedCommerceSubscriptionRevokeResponse revokeSubscription(String transactionId, AdvancedCommerceSubscriptionRevokeRequest subscriptionRevokeRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v1/subscription/revoke/{}", transactionId), "POST", Map.of(), subscriptionRevokeRequest, AdvancedCommerceSubscriptionRevokeResponse.class, JSON);
    }

    /**
     * Request a refund for a one-time charge or subscription transaction.
     *
     * @param transactionId The transaction identifier for which you request a refund.
     * @param requestRefundRequest The request body for requesting a refund for a transaction.
     * @return The response body for a transaction refund request.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/request-transaction-refund-v1">Request Transaction Refund V1</a>
     */
    public AdvancedCommerceRequestRefundResponse requestTransactionRefundV1(String transactionId, AdvancedCommerceRequestRefundRequestV1 requestRefundRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v1/transaction/requestRefund/{}", transactionId), "POST", Map.of(), requestRefundRequest, AdvancedCommerceRequestRefundResponse.class, JSON);
    }

    /**
     * Request a refund for a one-time charge or subscription transaction.
     *
     * @param transactionId The transaction identifier for which you request a refund.
     * @param requestRefundRequest The request body for requesting a refund for a transaction.
     * @return A response that contains the signed transaction information of the transactions the request affects.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/request-transaction-refund">Request Transaction Refund</a>
     */
    public AdvancedCommerceTransactionsResponse requestTransactionRefund(String transactionId, AdvancedCommerceRequestRefundRequest requestRefundRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v2/transaction/requestRefund/{}", transactionId), "POST", Map.of(), requestRefundRequest, AdvancedCommerceTransactionsResponse.class, JSON);
    }

    /**
     * Update the SKU, display name, and description associated with a subscription, without affecting the subscription’s billing or its service.
     *
     * @param transactionId The transaction identifier of the auto-renewable subscription to get changes to its metadata.
     * @param subscriptionChangeMetadataRequest The request body that contains the metadata changes.
     * @return The response body for a successful subscription metadata change.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/change-subscription-metadata-v1">Change Subscription Metadata V1</a>
     */
    public AdvancedCommerceSubscriptionChangeMetadataResponse changeSubscriptionMetadataV1(String transactionId, AdvancedCommerceSubscriptionChangeMetadataRequestV1 subscriptionChangeMetadataRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v1/subscription/changeMetadata/{}", transactionId), "POST", Map.of(), subscriptionChangeMetadataRequest, AdvancedCommerceSubscriptionChangeMetadataResponse.class, JSON);
    }

    /**
     * Update the SKU, display name, and description associated with a subscription, without affecting the subscription’s billing or its service.
     *
     * @param transactionId The transaction identifier of the auto-renewable subscription to get changes to its metadata.
     * @param subscriptionChangeMetadataRequest The request body that contains the metadata changes.
     * @return A response that contains the signed transaction information of the transactions the request affects.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/change-subscription-metadata">Change Subscription Metadata</a>
     */
    public AdvancedCommerceTransactionsResponse changeSubscriptionMetadata(String transactionId, AdvancedCommerceSubscriptionChangeMetadataRequest subscriptionChangeMetadataRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v2/subscription/changeMetadata/{}", transactionId), "POST", Map.of(), subscriptionChangeMetadataRequest, AdvancedCommerceTransactionsResponse.class, JSON);
    }

    /**
     * Migrate a subscription that a customer purchased through Apple In-App Purchase to a subscription you manage using the Advanced Commerce API.
     *
     * @param transactionId The transaction identifier of the auto-renewable subscription to migrate.
     * @param subscriptionMigrateRequest The request body that contains the details for the migration.
     * @return A response that contains signed renewal and transaction information after a subscription successfully migrates to the Advanced Commerce API.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/migrate-subscription-to-advanced-commerce-api-v1">Migrate Subscription to Advanced Commerce API V1</a>
     */
    public AdvancedCommerceSubscriptionMigrateResponse migrateSubscriptionToAdvancedCommerceAPIV1(String transactionId, AdvancedCommerceSubscriptionMigrateRequestV1 subscriptionMigrateRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v1/subscription/migrate/{}", transactionId), "POST", Map.of(), subscriptionMigrateRequest, AdvancedCommerceSubscriptionMigrateResponse.class, JSON);
    }

    /**
     * Migrate a subscription that a customer purchased through Apple In-App Purchase to a subscription you manage using the Advanced Commerce API.
     *
     * @param transactionId The transaction identifier of the auto-renewable subscription to migrate.
     * @param subscriptionMigrateRequest The request body that contains the details for the migration.
     * @return A response that contains the signed transaction information of the transactions the request affects.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/migrate-subscription-to-advanced-commerce-api">Migrate a Subscription to Advanced Commerce API</a>
     */
    public AdvancedCommerceTransactionsResponse migrateSubscriptionToAdvancedCommerceAPI(String transactionId, AdvancedCommerceSubscriptionMigrateRequest subscriptionMigrateRequest) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v2/subscription/migrate/{}", transactionId), "POST", Map.of(), subscriptionMigrateRequest, AdvancedCommerceTransactionsResponse.class, JSON);
    }

    /**
     * @param transactionId The transaction identifier of the bundle.
     * @return The response body that contains the items of the bundle.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/advancedcommerceapi/bundle-items-details">Bundle Items Details</a>
     */
    public AdvancedCommerceBundleItemsDetailsResponse getBundleItemsDetails(String transactionId) throws APIException, IOException {
        return makeHttpCall(path("/advancedCommerce/v2/bundleItems/details/{}", transactionId), "GET", Map.of(), null, AdvancedCommerceBundleItemsDetailsResponse.class, null);
    }

    /**
     * Get the groups that a customer belongs to, and their role in each group.
     *
     * @param anyTransactionId Any originalTransactionId, transactionId, or appTransactionId that belongs to the customer for your app.
     * @return A response that contains the groups a customer belongs to, and their role in each group.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-customer-groups">Get Customer Groups</a>
     */
    public GetCustomerGroupsResponse getCustomerGroups(String anyTransactionId) throws APIException, IOException {
        return makeHttpCall(path("/groups/v1/currentGroups/{}", anyTransactionId), "GET", Map.of(), null, GetCustomerGroupsResponse.class, null);
    }

    /**
     * Get a paginated list of the customers that belong to a group.
     *
     * @param groupId The identifier of a group in your app, which the Get Customer Groups endpoint returns.
     * @param paginationToken An optional token you use to get the next set of members. Responses that have more members available include a paginationToken. Omit this parameter the first time you call this endpoint.
     * @param limit An optional maximum number of members to return in a single response.
     * @return A response that contains a page of the customers that belong to a group.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-group-members">Get Group Members</a>
     */
    public GetGroupMembersResponse getGroupMembers(String groupId, String paginationToken, Integer limit) throws APIException, IOException {
        Map<String, List<String>> queryParameters = new HashMap<>();
        if (paginationToken != null) {
            queryParameters.put("paginationToken", List.of(paginationToken));
        }
        if (limit != null) {
            queryParameters.put("limit", List.of(limit.toString()));
        }
        return makeHttpCall(path("/groups/v1/group/{}", groupId), "GET", queryParameters, null, GetGroupMembersResponse.class, null);
    }

    /**
     * Get the seat counts and the seat claims of a group subscription that uses developer-hosted invitations.
     *
     * @param originalTransactionId The original transaction identifier of the group purchaser's subscription.
     * @return A response that contains the seat counts and the identifiers of the active seat claims.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/get-seat-info">Get Seat Info</a>
     */
    public GetSeatInfoResponse getSeatInfo(String originalTransactionId) throws APIException, IOException {
        return makeHttpCall(path("/groups/v1/transactions/{}/seats", originalTransactionId), "GET", Map.of(), null, GetSeatInfoResponse.class, null);
    }

    /**
     * Claim a seat for a customer in a group subscription that uses developer-hosted invitations.
     *
     * @param originalTransactionId The original transaction identifier of the group purchaser's subscription.
     * @param claimSeatRequest The request body that contains a request identifier, and optionally, the app transaction identifier of the customer who occupies the seat.
     * @return A response that contains the identifier of the seat claim.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/claim-seat">Claim Seat</a>
     */
    public ClaimSeatResponse claimSeat(String originalTransactionId, ClaimSeatRequest claimSeatRequest) throws APIException, IOException {
        return makeHttpCall(path("/groups/v1/transactions/{}/seats", originalTransactionId), "POST", Map.of(), claimSeatRequest, ClaimSeatResponse.class, JSON);
    }

    /**
     * Release a claimed seat in a group subscription that uses developer-hosted invitations.
     *
     * @param originalTransactionId The original transaction identifier of the group purchaser's subscription.
     * @param seatClaimId The identifier of the seat claim, which the Claim Seat endpoint returns.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/unclaim-seat">Unclaim Seat</a>
     */
    public void unclaimSeat(String originalTransactionId, UUID seatClaimId) throws APIException, IOException {
        makeHttpCall(path("/groups/v1/transactions/{}/seats/{}", originalTransactionId, seatClaimId.toString()), "DELETE", Map.of(), null, Void.class, null);
    }

    /**
     * Associate a customer with a claimed seat in a group subscription that uses developer-hosted invitations.
     *
     * @param originalTransactionId The original transaction identifier of the group purchaser's subscription.
     * @param seatClaimId The identifier of the seat claim, which the Claim Seat endpoint returns.
     * @param associateSeatRequest The request body that contains the app transaction identifier of the customer who occupies the seat.
     * @throws APIException If a response was returned indicating the request could not be processed
     * @throws IOException  If an exception was thrown while making the request
     * @see <a href="https://developer.apple.com/documentation/appstoreserverapi/associate-seat">Associate Seat</a>
     */
    public void associateSeat(String originalTransactionId, UUID seatClaimId, AssociateSeatRequest associateSeatRequest) throws APIException, IOException {
        makeHttpCall(path("/groups/v1/transactions/{}/seats/{}/associate", originalTransactionId, seatClaimId.toString()), "POST", Map.of(), associateSeatRequest, Void.class, JSON);
    }

    protected interface HttpResponseInterface extends Closeable {
        /**
         * @return The HTTP status code of the response
         */
        int statusCode();
        /**
         * A nullable {@link Reader} containing the response body
         * @return The response body, if it exists
         */
        Reader body();
        /**
         * @return The headers of the response, keyed by lowercased header name
         */
        Map<String, List<String>> headers();
    }
}
