// Copyright (c) 2023 Apple Inc. Licensed under MIT License.

package com.apple.itunes.storekit.client;

import com.apple.itunes.storekit.model.AccountTenure;
import com.apple.itunes.storekit.model.AdvancedCommerceBundleItemsDetailsBundleItem;
import com.apple.itunes.storekit.model.AdvancedCommerceBundleItemsDetailsItem;
import com.apple.itunes.storekit.model.AdvancedCommerceBundleItemsDetailsResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceChangeMetadataBundleItem;
import com.apple.itunes.storekit.model.AdvancedCommerceEffective;
import com.apple.itunes.storekit.model.AdvancedCommerceMigrateBundleItem;
import com.apple.itunes.storekit.model.AdvancedCommercePartner;
import com.apple.itunes.storekit.model.AdvancedCommerceRefundItem;
import com.apple.itunes.storekit.model.AdvancedCommerceRefundReason;
import com.apple.itunes.storekit.model.AdvancedCommerceRefundType;
import com.apple.itunes.storekit.model.AdvancedCommerceRequestInfo;
import com.apple.itunes.storekit.model.AdvancedCommerceRequestRefundItem;
import com.apple.itunes.storekit.model.AdvancedCommerceRequestRefundRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceRequestRefundRequestV1;
import com.apple.itunes.storekit.model.AdvancedCommerceRequestRefundResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSeatPriceTier;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionCancelRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionCancelResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataDescriptors;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataItem;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataItemV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataRequestV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionChangeMetadataResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateDescriptors;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateItem;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateItemV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateRequestV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionMigrateResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionPriceChangeItem;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionPriceChangeItemV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionPriceChangeRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionPriceChangeRequestV1;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionPriceChangeResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionRevokeRequest;
import com.apple.itunes.storekit.model.AdvancedCommerceSubscriptionRevokeResponse;
import com.apple.itunes.storekit.model.AdvancedCommerceTransactionsResponse;
import com.apple.itunes.storekit.model.AppTransactionInfoResponse;
import com.apple.itunes.storekit.model.AssociateSeatRequest;
import com.apple.itunes.storekit.model.BulletPoint;
import com.apple.itunes.storekit.model.CheckTestNotificationResponse;
import com.apple.itunes.storekit.model.ClaimSeatRequest;
import com.apple.itunes.storekit.model.ClaimSeatResponse;
import com.apple.itunes.storekit.model.ConsumptionRequest;
import com.apple.itunes.storekit.model.ConsumptionRequestV1;
import com.apple.itunes.storekit.model.ConsumptionStatus;
import com.apple.itunes.storekit.model.DefaultConfigurationRequest;
import com.apple.itunes.storekit.model.DefaultConfigurationResponse;
import com.apple.itunes.storekit.model.DeliveryStatus;
import com.apple.itunes.storekit.model.DeliveryStatusV1;
import com.apple.itunes.storekit.model.Environment;
import com.apple.itunes.storekit.model.ExtendReasonCode;
import com.apple.itunes.storekit.model.ExtendRenewalDateRequest;
import com.apple.itunes.storekit.model.ExtendRenewalDateResponse;
import com.apple.itunes.storekit.model.GetCustomerGroupsResponse;
import com.apple.itunes.storekit.model.GetGroupMembersResponse;
import com.apple.itunes.storekit.model.GetImageListResponse;
import com.apple.itunes.storekit.model.GetMessageListResponse;
import com.apple.itunes.storekit.model.GetSeatInfoResponse;
import com.apple.itunes.storekit.model.GroupEntry;
import com.apple.itunes.storekit.model.GroupMemberEntry;
import com.apple.itunes.storekit.model.GroupType;
import com.apple.itunes.storekit.model.HeaderPosition;
import com.apple.itunes.storekit.model.HistoryResponse;
import com.apple.itunes.storekit.model.ImageSize;
import com.apple.itunes.storekit.model.ImageState;
import com.apple.itunes.storekit.model.InAppOwnershipType;
import com.apple.itunes.storekit.model.LastTransactionsItem;
import com.apple.itunes.storekit.model.LifetimeDollarsPurchased;
import com.apple.itunes.storekit.model.LifetimeDollarsRefunded;
import com.apple.itunes.storekit.model.MassExtendRenewalDateRequest;
import com.apple.itunes.storekit.model.MassExtendRenewalDateResponse;
import com.apple.itunes.storekit.model.MassExtendRenewalDateStatusResponse;
import com.apple.itunes.storekit.model.MessageState;
import com.apple.itunes.storekit.model.NotificationHistoryRequest;
import com.apple.itunes.storekit.model.NotificationHistoryResponse;
import com.apple.itunes.storekit.model.NotificationHistoryResponseItem;
import com.apple.itunes.storekit.model.NotificationTypeV2;
import com.apple.itunes.storekit.model.OrderLookupResponse;
import com.apple.itunes.storekit.model.OrderLookupStatus;
import com.apple.itunes.storekit.model.PerformanceTestConfig;
import com.apple.itunes.storekit.model.PerformanceTestRequest;
import com.apple.itunes.storekit.model.PerformanceTestResponse;
import com.apple.itunes.storekit.model.PerformanceTestResponseTimes;
import com.apple.itunes.storekit.model.PerformanceTestResultResponse;
import com.apple.itunes.storekit.model.PerformanceTestStatus;
import com.apple.itunes.storekit.model.Platform;
import com.apple.itunes.storekit.model.PlayTime;
import com.apple.itunes.storekit.model.RealtimeUrlRequest;
import com.apple.itunes.storekit.model.RealtimeUrlResponse;
import com.apple.itunes.storekit.model.RefundHistoryResponse;
import com.apple.itunes.storekit.model.RefundPreference;
import com.apple.itunes.storekit.model.RefundPreferenceV1;
import com.apple.itunes.storekit.model.Role;
import com.apple.itunes.storekit.model.RoleEntry;
import com.apple.itunes.storekit.model.SendAttemptItem;
import com.apple.itunes.storekit.model.SendAttemptResult;
import com.apple.itunes.storekit.model.SendTestNotificationResponse;
import com.apple.itunes.storekit.model.Status;
import com.apple.itunes.storekit.model.StatusResponse;
import com.apple.itunes.storekit.model.SubscriptionGroupIdentifierItem;
import com.apple.itunes.storekit.model.Subtype;
import com.apple.itunes.storekit.model.TransactionHistoryRequest;
import com.apple.itunes.storekit.model.TransactionInfoResponse;
import com.apple.itunes.storekit.model.UpdateAppAccountTokenRequest;
import com.apple.itunes.storekit.model.UploadMessageImage;
import com.apple.itunes.storekit.model.UploadMessageRequestBody;
import com.apple.itunes.storekit.model.UserStatus;
import com.apple.itunes.storekit.util.TestingUtility;
import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

public class AppStoreServerAPIClientTest {

    private final MediaType expectedMediaType = MediaType.parse("application/json; charset=utf-8");

    @Test
    public void testExtendRenewalDateForAllActiveSubscribers() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/extendRenewalDateForAllActiveSubscribersResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/inApps/v1/subscriptions/extend/mass", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals(45, ((Number) root.get("extendByDays")).intValue());
            Assertions.assertEquals(1, ((Number) root.get("extendReasonCode")).intValue());
            Assertions.assertEquals("fdf964a4-233b-486c-aac1-97d8d52688ac", root.get("requestIdentifier"));
            Assertions.assertEquals(List.of("USA", "MEX"), root.get("storefrontCountryCodes"));
            Assertions.assertEquals("com.example.productId", root.get("productId"));
        });

        MassExtendRenewalDateRequest extendRenewalDateRequest = new MassExtendRenewalDateRequest(
                "fdf964a4-233b-486c-aac1-97d8d52688ac",
                45,
                ExtendReasonCode.CUSTOMER_SATISFACTION,
                "com.example.productId")
                .storefrontCountryCodes(List.of("USA", "MEX"));

        MassExtendRenewalDateResponse massExtendRenewalDateResponse = client.extendRenewalDateForAllActiveSubscribers(extendRenewalDateRequest);

        Assertions.assertNotNull(massExtendRenewalDateResponse);
        Assertions.assertEquals("758883e8-151b-47b7-abd0-60c4d804c2f5", massExtendRenewalDateResponse.getRequestIdentifier());
    }

    @Test
    public void testExtendSubscriptionRenewalDate() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/extendSubscriptionRenewalDateResponse.json", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/subscriptions/extend/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals(45, ((Number) root.get("extendByDays")).intValue());
            Assertions.assertEquals(1, ((Number) root.get("extendReasonCode")).intValue());
            Assertions.assertEquals("fdf964a4-233b-486c-aac1-97d8d52688ac", root.get("requestIdentifier"));
        });

        ExtendRenewalDateRequest extendRenewalDateRequest = new ExtendRenewalDateRequest(
                45,
                ExtendReasonCode.CUSTOMER_SATISFACTION,
                "fdf964a4-233b-486c-aac1-97d8d52688ac");

        ExtendRenewalDateResponse extendRenewalDateResponse = client.extendSubscriptionRenewalDate("4124214", extendRenewalDateRequest);

        Assertions.assertNotNull(extendRenewalDateResponse);
        Assertions.assertEquals("2312412", extendRenewalDateResponse.getOriginalTransactionId());
        Assertions.assertEquals("9993", extendRenewalDateResponse.getWebOrderLineItemId());
        Assertions.assertTrue(extendRenewalDateResponse.getSuccess());
        Assertions.assertEquals(1698148900000L, extendRenewalDateResponse.getEffectiveDate());
    }

    @Test
    public void testGetAllSubscriptionStatuses() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getAllSubscriptionStatusesResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/subscriptions/4321", request.url().encodedPath());
            Assertions.assertEquals(List.of("2", "1"), request.url().queryParameterValues("status"));
            Assertions.assertNull(request.body());
        });

        StatusResponse statusResponse = client.getAllSubscriptionStatuses("4321", new Status[] {Status.EXPIRED, Status.ACTIVE});

        Assertions.assertNotNull(statusResponse);
        Assertions.assertEquals(Environment.LOCAL_TESTING, statusResponse.getEnvironment());
        Assertions.assertEquals("LocalTesting", statusResponse.getRawEnvironment());
        Assertions.assertEquals("com.example", statusResponse.getBundleId());
        Assertions.assertEquals(5454545L, statusResponse.getAppAppleId());

        SubscriptionGroupIdentifierItem item = new SubscriptionGroupIdentifierItem()
                .subscriptionGroupIdentifier("sub_group_one")
                .lastTransactions(List.of(
                        new LastTransactionsItem()
                                .status(Status.ACTIVE)
                                .originalTransactionId("3749183")
                                .signedTransactionInfo("signed_transaction_one")
                                .signedRenewalInfo("signed_renewal_one"),
                        new LastTransactionsItem()
                                .status(Status.REVOKED)
                                .originalTransactionId("5314314134")
                                .signedTransactionInfo("signed_transaction_two")
                                .signedRenewalInfo("signed_renewal_two")
                ));
        SubscriptionGroupIdentifierItem secondItem = new SubscriptionGroupIdentifierItem()
                .subscriptionGroupIdentifier("sub_group_two")
                .lastTransactions(List.of(
                        new LastTransactionsItem()
                                .status(Status.EXPIRED)
                                .originalTransactionId("3413453")
                                .signedTransactionInfo("signed_transaction_three")
                                .signedRenewalInfo("signed_renewal_three")
                ));
        Assertions.assertEquals(List.of(item, secondItem), statusResponse.getData());
    }

    @Test
    public void testGetRefundHistory() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getRefundHistoryResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v2/refund/lookup/555555", request.url().encodedPath());
            Assertions.assertEquals("revision_input", request.url().queryParameter("revision"));
            Assertions.assertNull(request.body());
        });

        RefundHistoryResponse refundHistoryResponse = client.getRefundHistory("555555", "revision_input");

        Assertions.assertNotNull(refundHistoryResponse);
        Assertions.assertEquals(List.of("signed_transaction_one", "signed_transaction_two"), refundHistoryResponse.getSignedTransactions());
        Assertions.assertEquals("revision_output", refundHistoryResponse.getRevision());
        Assertions.assertTrue(refundHistoryResponse.getHasMore());
    }

    @Test
    public void testGetStatusOfSubscriptionRenewalDateExtensions() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getStatusOfSubscriptionRenewalDateExtensionsResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/subscriptions/extend/mass/com.example.product/20fba8a0-2b80-4a7d-a17f-85c1854727f8", request.url().encodedPath());
            Assertions.assertNull(request.body());
        });

        MassExtendRenewalDateStatusResponse massExtendRenewalDateStatusResponse = client.getStatusOfSubscriptionRenewalDateExtensions("20fba8a0-2b80-4a7d-a17f-85c1854727f8", "com.example.product");

        Assertions.assertNotNull(massExtendRenewalDateStatusResponse);
        Assertions.assertEquals("20fba8a0-2b80-4a7d-a17f-85c1854727f8", massExtendRenewalDateStatusResponse.getRequestIdentifier());
        Assertions.assertTrue(massExtendRenewalDateStatusResponse.getComplete());
        Assertions.assertEquals(1698148900000L, massExtendRenewalDateStatusResponse.getCompleteDate());
        Assertions.assertEquals(30, massExtendRenewalDateStatusResponse.getSucceededCount());
        Assertions.assertEquals(2, massExtendRenewalDateStatusResponse.getFailedCount());
    }

    @Test
    public void testGetTestNotificationStatus() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getTestNotificationStatusResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/notifications/test/8cd2974c-f905-492a-bf9a-b2f47c791d19", request.url().encodedPath());
            Assertions.assertNull(request.body());
        });

        CheckTestNotificationResponse checkTestNotificationResponse = client.getTestNotificationStatus("8cd2974c-f905-492a-bf9a-b2f47c791d19");

        Assertions.assertNotNull(checkTestNotificationResponse);
        Assertions.assertEquals("signed_payload", checkTestNotificationResponse.getSignedPayload());
        List<SendAttemptItem> sendAttemptItems = List.of(
                new SendAttemptItem()
                        .attemptDate(1698148900000L)
                        .sendAttemptResult(SendAttemptResult.NO_RESPONSE),
                new SendAttemptItem()
                        .attemptDate(1698148950000L)
                        .sendAttemptResult(SendAttemptResult.SUCCESS)
        );
        Assertions.assertEquals(sendAttemptItems, checkTestNotificationResponse.getSendAttempts());
    }

    @Test
    public void testGetNotificationHistory() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getNotificationHistoryResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/inApps/v1/notifications/history", request.url().encodedPath());
            Assertions.assertEquals("a036bc0e-52b8-4bee-82fc-8c24cb6715d6", request.url().queryParameter("paginationToken"));
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals(1698148900000L, ((Number) root.get("startDate")).longValue());
            Assertions.assertEquals(1698148950000L, ((Number) root.get("endDate")).longValue());
            Assertions.assertEquals("SUBSCRIBED", root.get("notificationType"));
            Assertions.assertEquals("INITIAL_BUY", root.get("notificationSubtype"));
            Assertions.assertEquals("999733843", root.get("transactionId"));
            Assertions.assertTrue((Boolean) root.get("onlyFailures"));
        });

        NotificationHistoryRequest notificationHistoryRequest = new NotificationHistoryRequest(1698148900000L, 1698148950000L)
                .notificationType(NotificationTypeV2.SUBSCRIBED)
                .notificationSubtype(Subtype.INITIAL_BUY)
                .transactionId("999733843")
                .onlyFailures(true);

        NotificationHistoryResponse notificationHistoryResponse = client.getNotificationHistory("a036bc0e-52b8-4bee-82fc-8c24cb6715d6", notificationHistoryRequest);

        Assertions.assertNotNull(notificationHistoryResponse);
        Assertions.assertEquals("57715481-805a-4283-8499-1c19b5d6b20a", notificationHistoryResponse.getPaginationToken());
        Assertions.assertTrue(notificationHistoryResponse.getHasMore());
        List<NotificationHistoryResponseItem> expectedNotificationHistory = List.of(
                new NotificationHistoryResponseItem()
                        .sendAttempts(List.of(
                                new SendAttemptItem()
                                        .attemptDate(1698148900000L)
                                        .sendAttemptResult(SendAttemptResult.NO_RESPONSE),
                                new SendAttemptItem()
                                        .attemptDate(1698148950000L)
                                        .sendAttemptResult(SendAttemptResult.SUCCESS)
                        ))
                        .signedPayload("signed_payload_one"),
                new NotificationHistoryResponseItem()
                        .sendAttempts(List.of(
                                new SendAttemptItem()
                                        .attemptDate(1698148800000L)
                                        .sendAttemptResult(SendAttemptResult.CIRCULAR_REDIRECT)
                        ))
                        .signedPayload("signed_payload_two")
        );
        Assertions.assertEquals(expectedNotificationHistory, notificationHistoryResponse.getNotificationHistory());
    }

    @Test
    public void testGetTransactionHistoryV1() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/transactionHistoryResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/history/1234", request.url().encodedPath());
            Assertions.assertEquals("revision_input", request.url().queryParameter("revision"));
            Assertions.assertEquals("123455", request.url().queryParameter("startDate"));
            Assertions.assertEquals("123456", request.url().queryParameter("endDate"));
            Assertions.assertEquals(List.of("com.example.1", "com.example.2"), request.url().queryParameterValues("productId"));
            Assertions.assertEquals(List.of("CONSUMABLE", "AUTO_RENEWABLE"), request.url().queryParameterValues("productType"));
            Assertions.assertEquals("ASCENDING", request.url().queryParameter("sort"));
            Assertions.assertEquals(List.of("sub_group_id", "sub_group_id_2"), request.url().queryParameterValues("subscriptionGroupIdentifier"));
            Assertions.assertEquals("FAMILY_SHARED", request.url().queryParameter("inAppOwnershipType"));
            Assertions.assertEquals("false", request.url().queryParameter("revoked"));
            Assertions.assertNull(request.body());
        });

        TransactionHistoryRequest request = new TransactionHistoryRequest()
                .sort(TransactionHistoryRequest.Order.ASCENDING)
                .productTypes(List.of(TransactionHistoryRequest.ProductType.CONSUMABLE, TransactionHistoryRequest.ProductType.AUTO_RENEWABLE))
                .endDate(123456L)
                .startDate(123455L)
                .revoked(false)
                .inAppOwnershipType(InAppOwnershipType.FAMILY_SHARED)
                .productIds(List.of("com.example.1", "com.example.2"))
                .subscriptionGroupIdentifiers(List.of("sub_group_id", "sub_group_id_2"));

        HistoryResponse historyResponse = client.getTransactionHistory("1234", "revision_input", request, GetTransactionHistoryVersion.V1);

        Assertions.assertNotNull(historyResponse);
        Assertions.assertEquals("revision_output", historyResponse.getRevision());
        Assertions.assertTrue(historyResponse.getHasMore());
        Assertions.assertEquals("com.example", historyResponse.getBundleId());
        Assertions.assertEquals(323232L, historyResponse.getAppAppleId());
        Assertions.assertEquals(Environment.LOCAL_TESTING, historyResponse.getEnvironment());
        Assertions.assertEquals("LocalTesting", historyResponse.getRawEnvironment());
        Assertions.assertEquals(List.of("signed_transaction_value", "signed_transaction_value2"), historyResponse.getSignedTransactions());
    }

    @Test
    public void testGetTransactionHistoryV2() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/transactionHistoryResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v2/history/1234", request.url().encodedPath());
            Assertions.assertEquals("revision_input", request.url().queryParameter("revision"));
            Assertions.assertEquals("123455", request.url().queryParameter("startDate"));
            Assertions.assertEquals("123456", request.url().queryParameter("endDate"));
            Assertions.assertEquals(List.of("com.example.1", "com.example.2"), request.url().queryParameterValues("productId"));
            Assertions.assertEquals(List.of("CONSUMABLE", "AUTO_RENEWABLE"), request.url().queryParameterValues("productType"));
            Assertions.assertEquals("ASCENDING", request.url().queryParameter("sort"));
            Assertions.assertEquals(List.of("sub_group_id", "sub_group_id_2"), request.url().queryParameterValues("subscriptionGroupIdentifier"));
            Assertions.assertEquals("FAMILY_SHARED", request.url().queryParameter("inAppOwnershipType"));
            Assertions.assertEquals("false", request.url().queryParameter("revoked"));
            Assertions.assertNull(request.body());
        });

        TransactionHistoryRequest request = new TransactionHistoryRequest()
                .sort(TransactionHistoryRequest.Order.ASCENDING)
                .productTypes(List.of(TransactionHistoryRequest.ProductType.CONSUMABLE, TransactionHistoryRequest.ProductType.AUTO_RENEWABLE))
                .endDate(123456L)
                .startDate(123455L)
                .revoked(false)
                .inAppOwnershipType(InAppOwnershipType.FAMILY_SHARED)
                .productIds(List.of("com.example.1", "com.example.2"))
                .subscriptionGroupIdentifiers(List.of("sub_group_id", "sub_group_id_2"));

        HistoryResponse historyResponse = client.getTransactionHistory("1234", "revision_input", request, GetTransactionHistoryVersion.V2);

        Assertions.assertNotNull(historyResponse);
        Assertions.assertEquals("revision_output", historyResponse.getRevision());
        Assertions.assertTrue(historyResponse.getHasMore());
        Assertions.assertEquals("com.example", historyResponse.getBundleId());
        Assertions.assertEquals(323232L, historyResponse.getAppAppleId());
        Assertions.assertEquals(Environment.LOCAL_TESTING, historyResponse.getEnvironment());
        Assertions.assertEquals("LocalTesting", historyResponse.getRawEnvironment());
        Assertions.assertEquals(List.of("signed_transaction_value", "signed_transaction_value2"), historyResponse.getSignedTransactions());
    }

    @Test
    public void testGetTransactionInfo() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/transactionInfoResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/transactions/1234", request.url().encodedPath());
            Assertions.assertNull(request.body());
        });

        TransactionInfoResponse transactionInfoResponse = client.getTransactionInfo("1234");

        Assertions.assertNotNull(transactionInfoResponse);
        Assertions.assertEquals("signed_transaction_info_value", transactionInfoResponse.getSignedTransactionInfo());
    }

    @Test
    public void testLookUpOrderId() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/lookupOrderIdResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/lookup/W002182", request.url().encodedPath());
            Assertions.assertNull(request.body());
        });

        OrderLookupResponse orderLookupResponse = client.lookUpOrderId("W002182");

        Assertions.assertNotNull(orderLookupResponse);
        Assertions.assertEquals(OrderLookupStatus.INVALID, orderLookupResponse.getStatus());
        Assertions.assertEquals(1, orderLookupResponse.getRawStatus());
        Assertions.assertEquals(List.of("signed_transaction_one", "signed_transaction_two"), orderLookupResponse.getSignedTransactions());
    }

    @Test
    public void testRequestTestNotification() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/requestTestNotificationResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/inApps/v1/notifications/test", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertNull(body.contentType());
            try {
                Assertions.assertEquals(0, body.contentLength());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        SendTestNotificationResponse sendTestNotificationResponse = client.requestTestNotification();

        Assertions.assertNotNull(sendTestNotificationResponse);
        Assertions.assertEquals("ce3af791-365e-4c60-841b-1674b43c1609", sendTestNotificationResponse.getTestNotificationToken());
    }

    @Test
    public void testSendConsumptionData() throws APIException, IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/transactions/consumption/49571273", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertTrue((Boolean) root.get("customerConsented"));
            Assertions.assertEquals(1, ((Number) root.get("consumptionStatus")).intValue());
            Assertions.assertEquals(2, ((Number) root.get("platform")).intValue());
            Assertions.assertFalse((Boolean) root.get("sampleContentProvided"));
            Assertions.assertEquals(3, ((Number) root.get("deliveryStatus")).intValue());
            Assertions.assertEquals("7389a31a-fb6d-4569-a2a6-db7d85d84813", root.get("appAccountToken"));
            Assertions.assertEquals(4, ((Number) root.get("accountTenure")).intValue());
            Assertions.assertEquals(5, ((Number) root.get("playTime")).intValue());
            Assertions.assertEquals(6, ((Number) root.get("lifetimeDollarsRefunded")).intValue());
            Assertions.assertEquals(7, ((Number) root.get("lifetimeDollarsPurchased")).intValue());
            Assertions.assertEquals(4, ((Number) root.get("userStatus")).intValue());
            Assertions.assertEquals(3, ((Number) root.get("refundPreference")).intValue());
        });

        ConsumptionRequestV1 consumptionRequest = new ConsumptionRequestV1(
                AccountTenure.THIRTY_DAYS_TO_NINETY_DAYS,
                UUID.fromString("7389a31a-fb6d-4569-a2a6-db7d85d84813"),
                ConsumptionStatus.NOT_CONSUMED,
                true,
                DeliveryStatusV1.DID_NOT_DELIVER_DUE_TO_SERVER_OUTAGE,
                LifetimeDollarsPurchased.TWO_THOUSAND_DOLLARS_OR_GREATER,
                LifetimeDollarsRefunded.ONE_THOUSAND_DOLLARS_TO_ONE_THOUSAND_NINE_HUNDRED_NINETY_NINE_DOLLARS_AND_NINETY_NINE_CENTS,
                Platform.NON_APPLE,
                PlayTime.ONE_DAY_TO_FOUR_DAYS,
                false,
                UserStatus.LIMITED_ACCESS)
                .refundPreference(RefundPreferenceV1.NO_PREFERENCE);

        client.sendConsumptionData("49571273", consumptionRequest);
    }

    @Test
    public void testSendConsumptionDataWithNullAppAccountToken() throws APIException, IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/transactions/consumption/49571273", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertTrue((Boolean) root.get("customerConsented"));
            Assertions.assertEquals(1, ((Number) root.get("consumptionStatus")).intValue());
            Assertions.assertEquals(2, ((Number) root.get("platform")).intValue());
            Assertions.assertFalse((Boolean) root.get("sampleContentProvided"));
            Assertions.assertEquals(3, ((Number) root.get("deliveryStatus")).intValue());
            Assertions.assertEquals("", root.get("appAccountToken"));
            Assertions.assertEquals(4, ((Number) root.get("accountTenure")).intValue());
            Assertions.assertEquals(5, ((Number) root.get("playTime")).intValue());
            Assertions.assertEquals(6, ((Number) root.get("lifetimeDollarsRefunded")).intValue());
            Assertions.assertEquals(7, ((Number) root.get("lifetimeDollarsPurchased")).intValue());
            Assertions.assertEquals(4, ((Number) root.get("userStatus")).intValue());
            Assertions.assertEquals(3, ((Number) root.get("refundPreference")).intValue());
        });

        ConsumptionRequestV1 consumptionRequest = new ConsumptionRequestV1(
                AccountTenure.THIRTY_DAYS_TO_NINETY_DAYS,
                null,
                ConsumptionStatus.NOT_CONSUMED,
                true,
                DeliveryStatusV1.DID_NOT_DELIVER_DUE_TO_SERVER_OUTAGE,
                LifetimeDollarsPurchased.TWO_THOUSAND_DOLLARS_OR_GREATER,
                LifetimeDollarsRefunded.ONE_THOUSAND_DOLLARS_TO_ONE_THOUSAND_NINE_HUNDRED_NINETY_NINE_DOLLARS_AND_NINETY_NINE_CENTS,
                Platform.NON_APPLE,
                PlayTime.ONE_DAY_TO_FOUR_DAYS,
                false,
                UserStatus.LIMITED_ACCESS)
                .refundPreference(RefundPreferenceV1.NO_PREFERENCE);

        client.sendConsumptionData("49571273", consumptionRequest);
    }

    @Test
    public void testUploadImage() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/image/a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(MediaType.parse("image/png"), body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            byte[] bytes = buffer.readByteArray();
            Assertions.assertArrayEquals(new byte[]{1, 2, 3}, bytes);
        });

        client.uploadImage(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"), new byte[]{1, 2, 3}, null);
    }

    @Test
    public void testDeleteImage() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("DELETE", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/image/a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890", request.url().encodedPath());
        });

        client.deleteImage(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"));
    }

    @Test
    public void testGetImageList() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/getImageListResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/image/list", request.url().encodedPath());
        });

        GetImageListResponse response = client.getImageList();
        Assertions.assertEquals(1, response.getImageIdentifiers().size());
        Assertions.assertEquals(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"), response.getImageIdentifiers().get(0).getImageIdentifier());
        Assertions.assertEquals(ImageState.APPROVED, response.getImageIdentifiers().get(0).getImageState());
        Assertions.assertEquals(ImageSize.FULL_SIZE, response.getImageIdentifiers().get(0).getImageSize());
    }

    @Test
    public void testUploadMessage() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/message/a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("Header text", root.get("header"));
            Assertions.assertEquals("Body text", root.get("body"));
        });

        UploadMessageRequestBody uploadMessageRequestBody = new UploadMessageRequestBody("Header text", "Body text");
        client.uploadMessage(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"), uploadMessageRequestBody);
    }

    @Test
    public void testUploadMessageWithImage() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/message/a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("Header text", root.get("header"));
            Assertions.assertEquals("Body text", root.get("body"));
            Map<String, Object> image = (Map<String, Object>) root.get("image");
            Assertions.assertEquals("b2c3d4e5-f6a7-8901-b2c3-d4e5f6a78901", image.get("imageIdentifier"));
            Assertions.assertEquals("Alt text", image.get("altText"));
        });

        UploadMessageImage image = new UploadMessageImage(UUID.fromString("b2c3d4e5-f6a7-8901-b2c3-d4e5f6a78901"), "Alt text");
        UploadMessageRequestBody uploadMessageRequestBody = new UploadMessageRequestBody("Header text", "Body text")
                .image(image);
        client.uploadMessage(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"), uploadMessageRequestBody);
    }

    @Test
    public void testDeleteMessage() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("DELETE", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/message/a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890", request.url().encodedPath());
        });

        client.deleteMessage(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"));
    }

    @Test
    public void testGetMessageList() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/getMessageListResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/message/list", request.url().encodedPath());
        });

        GetMessageListResponse response = client.getMessageList();
        Assertions.assertEquals(1, response.getMessageIdentifiers().size());
        Assertions.assertEquals(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"), response.getMessageIdentifiers().get(0).getMessageIdentifier());
        Assertions.assertEquals(MessageState.APPROVED, response.getMessageIdentifiers().get(0).getMessageState());
    }

    @Test
    public void testConfigureDefaultMessage() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/default/com.example.product/en-US", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890", root.get("messageIdentifier"));
        });

        DefaultConfigurationRequest defaultConfigurationRequest = new DefaultConfigurationRequest(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"));
        client.configureDefaultMessage("com.example.product", "en-US", defaultConfigurationRequest);
    }

    @Test
    public void testDeleteDefaultMessage() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("DELETE", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/default/com.example.product/en-US", request.url().encodedPath());
        });

        client.deleteDefaultMessage("com.example.product", "en-US");
    }

    @Test
    public void testGetDefaultMessage() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/getDefaultMessageResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/default/com.example.product/en-US", request.url().encodedPath());
        });

        DefaultConfigurationResponse response = client.getDefaultMessage("com.example.product", "en-US");
        Assertions.assertEquals(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"), response.getMessageIdentifier());
    }

    @Test
    public void testUploadImageWithImageSize() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/image/a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890", request.url().encodedPath());
            Assertions.assertEquals("FULL_SIZE", request.url().queryParameter("imageSize"));
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(MediaType.parse("image/png"), body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            byte[] bytes = buffer.readByteArray();
            Assertions.assertArrayEquals(new byte[]{1, 2, 3}, bytes);
        });

        client.uploadImage(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"), new byte[]{1, 2, 3}, ImageSize.FULL_SIZE);
    }

    @Test
    public void testConfigureRealtimeURL() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/realtime/url", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("https://example.com/realtime", root.get("realtimeURL"));
        });

        RealtimeUrlRequest realtimeUrlRequest = new RealtimeUrlRequest("https://example.com/realtime");
        client.configureRealtimeURL(realtimeUrlRequest);
    }

    @Test
    public void testDeleteRealtimeURL() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("DELETE", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/realtime/url", request.url().encodedPath());
        });

        client.deleteRealtimeURL();
    }

    @Test
    public void testGetRealtimeURL() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/getRealtimeUrlResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/realtime/url", request.url().encodedPath());
        });

        RealtimeUrlResponse response = client.getRealtimeURL();
        Assertions.assertEquals("https://example.com/realtime", response.getRealtimeURL());
    }

    @SuppressWarnings("unchecked")
    @Test
    public void testUploadMessageWithBulletPoints() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/message/a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("Header text", root.get("header"));
            Assertions.assertEquals("Body text", root.get("body"));
            Assertions.assertEquals("ABOVE_IMAGE", root.get("headerPosition"));
            Map<String, Object> image = (Map<String, Object>) root.get("image");
            Assertions.assertEquals("b2c3d4e5-f6a7-8901-b2c3-d4e5f6a78901", image.get("imageIdentifier"));
            Assertions.assertEquals("Image alt text", image.get("altText"));
            List<Map<String, Object>> bulletPoints = (List<Map<String, Object>>) root.get("bulletPoints");
            Assertions.assertEquals(2, bulletPoints.size());
            Assertions.assertEquals("Point 1", bulletPoints.get(0).get("text"));
            Assertions.assertEquals("c3d4e5f6-a7b8-9012-c3d4-e5f6a7b89012", bulletPoints.get(0).get("imageIdentifier"));
            Assertions.assertEquals("Alt 1", bulletPoints.get(0).get("altText"));
            Assertions.assertEquals("Point 2", bulletPoints.get(1).get("text"));
            Assertions.assertEquals("d4e5f6a7-b8c9-0123-d4e5-f6a7b8c90123", bulletPoints.get(1).get("imageIdentifier"));
            Assertions.assertEquals("Alt 2", bulletPoints.get(1).get("altText"));
        });

        UploadMessageImage image = new UploadMessageImage(UUID.fromString("b2c3d4e5-f6a7-8901-b2c3-d4e5f6a78901"), "Image alt text");
        UploadMessageRequestBody uploadMessageRequestBody = new UploadMessageRequestBody("Header text", "Body text")
                .image(image)
                .headerPosition(HeaderPosition.ABOVE_IMAGE)
                .bulletPoints(List.of(
                        new BulletPoint("Point 1", UUID.fromString("c3d4e5f6-a7b8-9012-c3d4-e5f6a7b89012"), "Alt 1"),
                        new BulletPoint("Point 2", UUID.fromString("d4e5f6a7-b8c9-0123-d4e5-f6a7b8c90123"), "Alt 2")
                ));
        client.uploadMessage(UUID.fromString("a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890"), uploadMessageRequestBody);
    }

    @Test
    public void testHeaders() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/transactionInfoResponse.json", request -> {
            Assertions.assertTrue(request.header("User-Agent").startsWith("app-store-server-library/java"));
            Assertions.assertEquals("application/json", request.header("Accept"));
            String authorization = request.header("Authorization");
            Assertions.assertTrue(authorization.startsWith("Bearer "));
            DecodedJWT token = JWT.decode(authorization.substring(7));
            Assertions.assertEquals(List.of("appstoreconnect-v1"), token.getAudience());
            Assertions.assertEquals("issuerId", token.getIssuer());
            Assertions.assertEquals("keyId", token.getKeyId());
            Assertions.assertEquals("com.example", token.getClaim("bid").asString());
            Assertions.assertEquals("ES256", token.getAlgorithm());
            Assertions.assertNotNull(token.getIssuedAtAsInstant());
            Assertions.assertTrue(token.getExpiresAtAsInstant().isAfter(token.getIssuedAtAsInstant()));
        });

        client.getTransactionInfo("1234");
    }

    @Test
    public void testAPIError() throws IOException {
        String body = TestingUtility.readFile("models/apiException.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 500);
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(500, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.GENERAL_INTERNAL, e.getApiError());
            Assertions.assertEquals(5000000L, e.getRawApiError());
            Assertions.assertEquals("An unknown error occurred.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAPITooManyRequests() throws IOException {
        String body = TestingUtility.readFile("models/apiTooManyRequestsException.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 429);
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(429, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.RATE_LIMIT_EXCEEDED, e.getApiError());
            Assertions.assertEquals(4290000L, e.getRawApiError());
            Assertions.assertEquals("Rate limit exceeded.", e.getApiErrorMessage());
            Assertions.assertNull(e.getRetryAfter());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAPITooManyRequestsWithRetryAfter() throws IOException {
        String body = TestingUtility.readFile("models/apiTooManyRequestsException.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 429, Map.of("Retry-After", "1698148900000"));
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(429, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.RATE_LIMIT_EXCEEDED, e.getApiError());
            Assertions.assertEquals(1698148900000L, e.getRetryAfter());
            Assertions.assertEquals(List.of("1698148900000"), e.getHeaders().get("retry-after"));
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAPITooManyRequestsWithMalformedRetryAfter() throws IOException {
        String body = TestingUtility.readFile("models/apiTooManyRequestsException.json");
        List<String> rawRetryAfterValues = List.of("", " ", "not-a-number", "1698148900000.0", "+1698148900000",
                "-1698148900000", "1698148900000abc", "99999999999999999999", "Wed, 21 Oct 2015 07:28:00 GMT");
        for (String rawRetryAfter : rawRetryAfterValues) {
            AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 429, Map.of("Retry-After", rawRetryAfter));
            try {
                client.getTransactionInfo("1234");
                Assertions.fail();
            } catch (APIException e) {
                Assertions.assertEquals(429, e.getHttpStatusCode());
                Assertions.assertNull(e.getRetryAfter(), "Expected no retryAfter for raw value \"" + rawRetryAfter + "\"");
            }
        }
    }

    @Test
    public void testAPIUnknownError() throws IOException {
        String body = TestingUtility.readFile("models/apiUnknownError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertNull(e.getApiError());
            Assertions.assertEquals(9990000L, e.getRawApiError());
            Assertions.assertEquals("Testing error.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testExceptionWithMalformedJson() throws IOException {
        String body = "<html><body>I'm not a JSON error</body></html>";
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertNull(e.getApiError());
            Assertions.assertNull(e.getRawApiError());
            Assertions.assertNull(e.getApiErrorMessage());
            Assertions.assertNull(e.getCause());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testDecodingWithUnknownEnumValue() throws IOException, APIException {
        String body = TestingUtility.readFile("models/transactionHistoryResponseWithMalformedEnvironment.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 200);

        TransactionHistoryRequest request = new TransactionHistoryRequest()
                .sort(TransactionHistoryRequest.Order.ASCENDING)
                .productTypes(List.of(TransactionHistoryRequest.ProductType.CONSUMABLE, TransactionHistoryRequest.ProductType.AUTO_RENEWABLE))
                .endDate(123456L)
                .startDate(123455L)
                .revoked(false)
                .inAppOwnershipType(InAppOwnershipType.FAMILY_SHARED)
                .productIds(List.of("com.example.1", "com.example.2"))
                .subscriptionGroupIdentifiers(List.of("sub_group_id", "sub_group_id_2"));

        HistoryResponse historyResponse = client.getTransactionHistory("1234", "revision_input", request, GetTransactionHistoryVersion.V2);

        Assertions.assertNull(historyResponse.getEnvironment());
        Assertions.assertEquals("LocalTestingxxx", historyResponse.getRawEnvironment());
    }

    @Test
    public void testDecodingWithMalformedJson() throws IOException {
        String body = TestingUtility.readFile("models/transactionHistoryResponseWithMalformedAppAppleId.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 200);

        TransactionHistoryRequest request = new TransactionHistoryRequest()
                .sort(TransactionHistoryRequest.Order.ASCENDING)
                .productTypes(List.of(TransactionHistoryRequest.ProductType.CONSUMABLE, TransactionHistoryRequest.ProductType.AUTO_RENEWABLE))
                .endDate(123456L)
                .startDate(123455L)
                .revoked(false)
                .inAppOwnershipType(InAppOwnershipType.FAMILY_SHARED)
                .productIds(List.of("com.example.1", "com.example.2"))
                .subscriptionGroupIdentifiers(List.of("sub_group_id", "sub_group_id_2"));

        try {
            client.getTransactionHistory("1234", "revision_input", request);
        } catch (APIException e) {
            Assertions.assertNull(e.getApiErrorMessage());
            Assertions.assertNull(e.getApiError());
            Assertions.assertNull(e.getRawApiError());
            Assertions.assertEquals(200, e.getHttpStatusCode());
            Assertions.assertNotNull(e.getCause());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testXcodeEnvironmentNotSupportedError() throws IOException {
        try (InputStream key = this.getClass().getClassLoader().getResourceAsStream("certs/testSigningKey.p8")) {
            new AppStoreServerAPIClient(new String(key.readAllBytes()), "keyId", "issuerId", "com.example", Environment.XCODE);
        } catch (IllegalArgumentException e) {
            Assertions.assertEquals("Xcode is not a supported environment for an AppStoreServerAPIClient", e.getMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testSetAppAccountToken() throws IOException, APIException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v1/transactions/49571273/appAccountToken", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("7389a31a-fb6d-4569-a2a6-db7d85d84813", root.get("appAccountToken"));
        });

        UpdateAppAccountTokenRequest updateAppAccountTokenRequest = new UpdateAppAccountTokenRequest(UUID.fromString("7389a31a-fb6d-4569-a2a6-db7d85d84813"));

        client.setAppAccountToken("49571273", updateAppAccountTokenRequest);
    }

    @Test
    public void testFamilyTransactionNotSupportedError() throws IOException {
        String body = TestingUtility.readFile("models/familyTransactionNotSupportedError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            UpdateAppAccountTokenRequest updateAppAccountTokenRequest = new UpdateAppAccountTokenRequest(UUID.fromString("7389a31a-fb6d-4569-a2a6-db7d85d84813"));
            client.setAppAccountToken("1234", updateAppAccountTokenRequest);
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.FAMILY_TRANSACTION_NOT_SUPPORTED, e.getApiError());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testTransactionIdNotOriginalTransactionId() throws IOException {
        String body = TestingUtility.readFile("models/transactionIdNotOriginalTransactionId.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            UpdateAppAccountTokenRequest updateAppAccountTokenRequest = new UpdateAppAccountTokenRequest(UUID.fromString("7389a31a-fb6d-4569-a2a6-db7d85d84813"));
            client.setAppAccountToken("1234", updateAppAccountTokenRequest);
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.TRANSACTION_ID_IS_NOT_ORIGINAL_TRANSACTION_ID, e.getApiError());
            return;
        }
        Assertions.fail();
    }

    @Test
     public void testGetAppTransactionInfo() throws APIException, IOException {
         AppStoreServerAPIClient client = getClientWithBody("models/appTransactionInfoResponse.json", request -> {
             Assertions.assertEquals("GET", request.method());
             Assertions.assertEquals("/inApps/v1/transactions/appTransactions/1234", request.url().encodedPath());
             Assertions.assertNull(request.body());
         });

         AppTransactionInfoResponse appTransactionInfoResponse = client.getAppTransactionInfo("1234");

         Assertions.assertNotNull(appTransactionInfoResponse);
         Assertions.assertEquals("signed_app_transaction_info_value", appTransactionInfoResponse.getSignedAppTransactionInfo());
     }

     @Test
     public void testGetAppTransactionInfoInvalidTransactionIdError() throws IOException {
         String body = TestingUtility.readFile("models/invalidTransactionIdError.json");
         AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
         try {
             client.getAppTransactionInfo("invalid_transaction_id");
         } catch (APIException e) {
             Assertions.assertEquals(400, e.getHttpStatusCode());
             Assertions.assertEquals(APIError.INVALID_TRANSACTION_ID, e.getApiError());
             Assertions.assertEquals(4000006L, e.getRawApiError());
             Assertions.assertEquals("Invalid transaction id.", e.getApiErrorMessage());
             return;
         }
         Assertions.fail();
     }

     @Test
     public void testGetAppTransactionInfoAppTransactionDoesNotExistError() throws IOException {
         String body = TestingUtility.readFile("models/appTransactionDoesNotExistError.json");
         AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 404);
         try {
             client.getAppTransactionInfo("nonexistent_transaction_id");
         } catch (APIException e) {
             Assertions.assertEquals(404, e.getHttpStatusCode());
             Assertions.assertEquals(APIError.APP_TRANSACTION_DOES_NOT_EXIST, e.getApiError());
             Assertions.assertEquals(4040019L, e.getRawApiError());
             Assertions.assertEquals("No AppTransaction exists for the customer.", e.getApiErrorMessage());
             return;
         }
         Assertions.fail();
     }

     @Test
     public void testGetAppTransactionInfoTransactionIdNotFoundError() throws IOException {
         String body = TestingUtility.readFile("models/transactionIdNotFoundError.json");
         AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 404);
         try {
             client.getAppTransactionInfo("not_found_transaction_id");
         } catch (APIException e) {
             Assertions.assertEquals(404, e.getHttpStatusCode());
             Assertions.assertEquals(APIError.TRANSACTION_ID_NOT_FOUND, e.getApiError());
             Assertions.assertEquals(4040010L, e.getRawApiError());
             Assertions.assertEquals("Transaction id not found.", e.getApiErrorMessage());
             return;
         }
         Assertions.fail();
     }

    @Test
    public void testFinishTransaction() throws APIException, IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/inApps/v1/transactions/1234/finish", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertNull(body.contentType());
            try {
                Assertions.assertEquals(0, body.contentLength());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        client.finishTransaction("1234");
    }

    @Test
    public void testSendConsumptionInformation() throws APIException, IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v2/transactions/consumption/49571273", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertTrue((Boolean) root.get("customerConsented"));
            Assertions.assertEquals(50000, ((Number) root.get("consumptionPercentage")).intValue());
            Assertions.assertEquals("DELIVERED", root.get("deliveryStatus"));
            Assertions.assertEquals("GRANT_FULL", root.get("refundPreference"));
            Assertions.assertFalse((Boolean) root.get("sampleContentProvided"));
        });

        ConsumptionRequest consumptionRequest = new ConsumptionRequest(true, DeliveryStatus.DELIVERED, false)
                .consumptionPercentage(50000)  // 50% in milliunits
                .refundPreference(RefundPreference.GRANT_FULL);

        client.sendConsumptionInformation("49571273", consumptionRequest);
    }

    @Test
    public void testSendConsumptionInformationWithoutOptionalFields() throws APIException, IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("PUT", request.method());
            Assertions.assertEquals("/inApps/v2/transactions/consumption/49571273", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertTrue((Boolean) root.get("customerConsented"));
            Assertions.assertEquals("UNDELIVERED_QUALITY_ISSUE", root.get("deliveryStatus"));
            Assertions.assertTrue((Boolean) root.get("sampleContentProvided"));
            // consumptionPercentage and refundPreference should be null/absent
            Assertions.assertNull(root.get("consumptionPercentage"));
            Assertions.assertNull(root.get("refundPreference"));
        });

        ConsumptionRequest consumptionRequest = new ConsumptionRequest(true, DeliveryStatus.UNDELIVERED_QUALITY_ISSUE, true);

        client.sendConsumptionInformation("49571273", consumptionRequest);
    }

    @Test
    public void testInitiatePerformanceTest() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/performanceTestResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/performanceTest", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("70000500092808", root.get("originalTransactionId"));
        });

        PerformanceTestRequest performanceTestRequest = new PerformanceTestRequest("70000500092808");

        PerformanceTestResponse response = client.initiatePerformanceTest(performanceTestRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals(UUID.fromString("c4b87a1d-2e3f-4a5b-9c6d-7e8f9a0b1c2d"), response.getRequestId());
        PerformanceTestConfig config = response.getConfig();
        Assertions.assertNotNull(config);
        Assertions.assertEquals(10L, config.getMaxConcurrentRequests());
        Assertions.assertEquals(100L, config.getTotalRequests());
        Assertions.assertEquals(60000L, config.getTotalDuration());
        Assertions.assertEquals(500L, config.getResponseTimeThreshold());
        Assertions.assertEquals(95, config.getSuccessRateThreshold());
    }

    @Test
    public void testGetPerformanceTestResults() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/performanceTestResultResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/performanceTest/result/c4b87a1d-2e3f-4a5b-9c6d-7e8f9a0b1c2d", request.url().encodedPath());
            Assertions.assertNull(request.body());
        });

        PerformanceTestResultResponse response = client.getPerformanceTestResults(UUID.fromString("C4B87A1D-2E3F-4A5B-9C6D-7E8F9A0B1C2D"));

        Assertions.assertNotNull(response);
        PerformanceTestConfig config = response.getConfig();
        Assertions.assertNotNull(config);
        Assertions.assertEquals(10L, config.getMaxConcurrentRequests());
        Assertions.assertEquals(100L, config.getTotalRequests());
        Assertions.assertEquals(60000L, config.getTotalDuration());
        Assertions.assertEquals(500L, config.getResponseTimeThreshold());
        Assertions.assertEquals(95, config.getSuccessRateThreshold());
        Assertions.assertEquals("https://example.com/retention", response.getTarget());
        Assertions.assertEquals(PerformanceTestStatus.PASS, response.getResult());
        Assertions.assertEquals("PASS", response.getRawResult());
        Assertions.assertEquals(98, response.getSuccessRate());
        Assertions.assertEquals(0, response.getNumPending());
        PerformanceTestResponseTimes responseTimes = response.getResponseTimes();
        Assertions.assertNotNull(responseTimes);
        Assertions.assertEquals(120L, responseTimes.getAverage());
        Assertions.assertEquals(100L, responseTimes.getP50());
        Assertions.assertEquals(200L, responseTimes.getP90());
        Assertions.assertEquals(250L, responseTimes.getP95());
        Assertions.assertEquals(400L, responseTimes.getP99());
        Assertions.assertEquals(Map.of(SendAttemptResult.TIMED_OUT, 1, SendAttemptResult.NO_RESPONSE, 1), response.getFailures());
        Assertions.assertEquals(Map.of("TIMED_OUT", 1, "NO_RESPONSE", 1), response.getRawFailures());
    }

    @Test
    public void testGetPerformanceTestResultsWithMissingRequiredField() throws IOException {
        ObjectNode body = (ObjectNode) new ObjectMapper().readTree(TestingUtility.readFile("models/performanceTestResultResponse.json"));
        body.remove("target");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body.toString(), request -> {});

        APIException e = Assertions.assertThrows(APIException.class, () -> client.getPerformanceTestResults(UUID.fromString("c4b87a1d-2e3f-4a5b-9c6d-7e8f9a0b1c2d")));

        Assertions.assertEquals(200, e.getHttpStatusCode());
        Assertions.assertInstanceOf(MismatchedInputException.class, e.getCause());
        Assertions.assertTrue(e.getCause().getMessage().contains("'target'"), e.getCause().getMessage());
    }

    @Test
    public void testGetDefaultMessageWithMissingRequiredField() throws IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("{}", request -> {});

        APIException e = Assertions.assertThrows(APIException.class, () -> client.getDefaultMessage("com.example.product", "en-US"));

        Assertions.assertEquals(200, e.getHttpStatusCode());
        Assertions.assertInstanceOf(MismatchedInputException.class, e.getCause());
    }

    @Test
    public void testCancelSubscriptionWithMissingRequiredField() throws IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("{\"signedTransactionInfo\": \"signed_transaction_info\"}", request -> {});
        AdvancedCommerceSubscriptionCancelRequest cancelRequest = new AdvancedCommerceSubscriptionCancelRequest(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")));

        APIException e = Assertions.assertThrows(APIException.class, () -> client.cancelSubscription("4124214", cancelRequest));

        Assertions.assertEquals(200, e.getHttpStatusCode());
        Assertions.assertInstanceOf(MismatchedInputException.class, e.getCause());
        Assertions.assertTrue(e.getCause().getMessage().contains("'signedRenewalInfo'"), e.getCause().getMessage());
    }

    @Test
    public void testChangeSubscriptionPriceV1() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceSubscriptionPriceChangeResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v1/subscription/changePrice/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("7c80bb86-f892-4b21-a919-1357811d6c4f", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("USD", root.get("currency"));
            Assertions.assertEquals("USA", root.get("storefront"));
            Map<?, ?> item = (Map<?, ?>) ((List<?>) root.get("items")).get(0);
            Assertions.assertEquals("AD_FREE_1M", item.get("SKU"));
            Assertions.assertEquals(12990, ((Number) item.get("price")).intValue());
            Assertions.assertEquals(List.of("ADVANCED_FEATURES_1M"), item.get("dependentSKUs"));
        });

        AdvancedCommerceSubscriptionPriceChangeRequestV1 priceChangeRequest = new AdvancedCommerceSubscriptionPriceChangeRequestV1(
                new AdvancedCommerceRequestInfo(UUID.fromString("7c80bb86-f892-4b21-a919-1357811d6c4f")),
                List.of(new AdvancedCommerceSubscriptionPriceChangeItemV1("AD_FREE_1M").price(12990L)
                        .dependentSKUs(List.of("ADVANCED_FEATURES_1M"))))
                .currency("USD")
                .storefront("USA");

        AdvancedCommerceSubscriptionPriceChangeResponse response = client.changeSubscriptionPriceV1("4124214", priceChangeRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info", response.getSignedTransactionInfo());
    }

    @Test
    public void testCancelSubscription() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceSubscriptionCancelResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v1/subscription/cancel/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("932c6903-0ab8-4469-9f21-015f6fab013c", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("USA", root.get("storefront"));
        });

        AdvancedCommerceSubscriptionCancelRequest cancelRequest = new AdvancedCommerceSubscriptionCancelRequest(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")))
                .storefront("USA");

        AdvancedCommerceSubscriptionCancelResponse response = client.cancelSubscription("4124214", cancelRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info", response.getSignedTransactionInfo());
    }

    @Test
    public void testRevokeSubscription() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceSubscriptionRevokeResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v1/subscription/revoke/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("932c6903-0ab8-4469-9f21-015f6fab013c", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("UNINTENDED_PURCHASE", root.get("refundReason"));
            Assertions.assertEquals("PRORATED", root.get("refundType"));
            Assertions.assertTrue((Boolean) root.get("refundRiskingPreference"));
            Assertions.assertEquals("USA", root.get("storefront"));
        });

        AdvancedCommerceSubscriptionRevokeRequest revokeRequest = new AdvancedCommerceSubscriptionRevokeRequest(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")),
                AdvancedCommerceRefundReason.UNINTENDED_PURCHASE,
                true,
                AdvancedCommerceRefundType.PRORATED)
                .storefront("USA");

        AdvancedCommerceSubscriptionRevokeResponse response = client.revokeSubscription("4124214", revokeRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info", response.getSignedTransactionInfo());
    }

    @Test
    public void testRequestTransactionRefundV1() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceRequestRefundResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v1/transaction/requestRefund/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("932c6903-0ab8-4469-9f21-015f6fab013c", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("USD", root.get("currency"));
            Assertions.assertEquals("USA", root.get("storefront"));
            Assertions.assertTrue((Boolean) root.get("refundRiskingPreference"));
            Map<?, ?> item = (Map<?, ?>) ((List<?>) root.get("items")).get(0);
            Assertions.assertEquals("AD_FREE_1M", item.get("SKU"));
            Assertions.assertEquals("UNSATISFIED_WITH_PURCHASE", item.get("refundReason"));
            Assertions.assertEquals("FULL", item.get("refundType"));
            Assertions.assertTrue((Boolean) item.get("revoke"));
        });

        AdvancedCommerceRequestRefundRequestV1 requestRefundRequest = new AdvancedCommerceRequestRefundRequestV1(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")),
                List.of(new AdvancedCommerceRequestRefundItem("AD_FREE_1M", AdvancedCommerceRefundReason.UNSATISFIED_WITH_PURCHASE, AdvancedCommerceRefundType.FULL, true)),
                true)
                .currency("USD")
                .storefront("USA");

        AdvancedCommerceRequestRefundResponse response = client.requestTransactionRefundV1("4124214", requestRefundRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_transaction_info_value", response.getSignedTransactionInfo());
    }

    @Test
    public void testChangeSubscriptionMetadataV1() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceSubscriptionChangeMetadataResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v1/subscription/changeMetadata/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("932c6903-0ab8-4469-9f21-015f6fab013c", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("USA", root.get("storefront"));
            Assertions.assertEquals("C003-00-1", root.get("taxCode"));
            Map<?, ?> descriptors = (Map<?, ?>) root.get("descriptors");
            Assertions.assertEquals("NEXT_BILL_CYCLE", descriptors.get("effective"));
            Assertions.assertEquals("Remove ads and unlock advanced features.", descriptors.get("description"));
            Assertions.assertEquals("Ad-free package", descriptors.get("displayName"));
            Map<?, ?> item = (Map<?, ?>) ((List<?>) root.get("items")).get(0);
            Assertions.assertEquals("AD_FREE_1M", item.get("currentSKU"));
            Assertions.assertEquals("NEXT_BILL_CYCLE", item.get("effective"));
            Assertions.assertEquals("AD_FREE_1M_V2", item.get("SKU"));
        });

        AdvancedCommerceSubscriptionChangeMetadataRequestV1 changeMetadataRequest = new AdvancedCommerceSubscriptionChangeMetadataRequestV1(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")))
                .descriptors(new AdvancedCommerceSubscriptionChangeMetadataDescriptors(AdvancedCommerceEffective.NEXT_BILL_CYCLE)
                        .description("Remove ads and unlock advanced features.")
                        .displayName("Ad-free package"))
                .items(List.of(new AdvancedCommerceSubscriptionChangeMetadataItemV1("AD_FREE_1M", AdvancedCommerceEffective.NEXT_BILL_CYCLE)
                        .sku("AD_FREE_1M_V2")))
                .storefront("USA")
                .taxCode("C003-00-1");

        AdvancedCommerceSubscriptionChangeMetadataResponse response = client.changeSubscriptionMetadataV1("4124214", changeMetadataRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info", response.getSignedTransactionInfo());
    }

    @Test
    public void testMigrateSubscriptionToAdvancedCommerceAPIV1() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceSubscriptionMigrateResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v1/subscription/migrate/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("932c6903-0ab8-4469-9f21-015f6fab013c", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("com.example.base", root.get("targetProductId"));
            Assertions.assertEquals("C003-00-1", root.get("taxCode"));
            Assertions.assertEquals("USA", root.get("storefront"));
            Map<?, ?> descriptors = (Map<?, ?>) root.get("descriptors");
            Assertions.assertEquals("Remove ads and unlock advanced features.", descriptors.get("description"));
            Assertions.assertEquals("Ad-free package", descriptors.get("displayName"));
            Map<?, ?> item = (Map<?, ?>) ((List<?>) root.get("items")).get(0);
            Assertions.assertEquals("AD_FREE_1M", item.get("SKU"));
            Assertions.assertEquals("Remove ads for the service.", item.get("description"));
            Assertions.assertEquals("Ad-free monthly plan", item.get("displayName"));
        });

        AdvancedCommerceSubscriptionMigrateRequestV1 migrateRequest = new AdvancedCommerceSubscriptionMigrateRequestV1(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")),
                new AdvancedCommerceSubscriptionMigrateDescriptors("Remove ads and unlock advanced features.", "Ad-free package"),
                List.of(new AdvancedCommerceSubscriptionMigrateItemV1("AD_FREE_1M", "Remove ads for the service.", "Ad-free monthly plan")),
                "com.example.base",
                "C003-00-1")
                .storefront("USA");

        AdvancedCommerceSubscriptionMigrateResponse response = client.migrateSubscriptionToAdvancedCommerceAPIV1("4124214", migrateRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info_value", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_value", response.getSignedTransactionInfo());
    }

    @Test
    public void testChangeSubscriptionPrice() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceTransactionsResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v2/subscription/changePrice/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("7c80bb86-f892-4b21-a919-1357811d6c4f", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("USD", root.get("currency"));
            Assertions.assertEquals("USA", root.get("storefront"));
            List<?> items = (List<?>) root.get("items");
            Assertions.assertEquals(1, items.size());
            Map<?, ?> item = (Map<?, ?>) items.get(0);
            Assertions.assertEquals("TEAM_1M", item.get("SKU"));
            Assertions.assertFalse(item.containsKey("price"));
            List<?> tiers = (List<?>) item.get("seatPriceTiers");
            Assertions.assertEquals(2, tiers.size());
            Assertions.assertEquals(5, ((Number) ((Map<?, ?>) tiers.get(0)).get("maximumSeatQuantity")).intValue());
            Assertions.assertEquals(9990, ((Number) ((Map<?, ?>) tiers.get(0)).get("price")).intValue());
            Assertions.assertFalse(((Map<?, ?>) tiers.get(1)).containsKey("maximumSeatQuantity"));
            Assertions.assertEquals(7990, ((Number) ((Map<?, ?>) tiers.get(1)).get("price")).intValue());
        });

        AdvancedCommerceSubscriptionPriceChangeRequest priceChangeRequest = new AdvancedCommerceSubscriptionPriceChangeRequest(
                new AdvancedCommerceRequestInfo(UUID.fromString("7c80bb86-f892-4b21-a919-1357811d6c4f")),
                List.of(new AdvancedCommerceSubscriptionPriceChangeItem("TEAM_1M")
                        .seatPriceTiers(List.of(
                                new AdvancedCommerceSeatPriceTier(9990L).maximumSeatQuantity(5),
                                new AdvancedCommerceSeatPriceTier(7990L)))))
                .currency("USD")
                .storefront("USA");

        AdvancedCommerceTransactionsResponse response = client.changeSubscriptionPrice("4124214", priceChangeRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info", response.getSignedTransactionInfo());
        Assertions.assertEquals(2, response.getTransactions().size());
        Assertions.assertEquals("signed_renewal_info_1", response.getTransactions().get(0).getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_1", response.getTransactions().get(0).getSignedTransactionInfo());
        Assertions.assertNull(response.getTransactions().get(1).getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_2", response.getTransactions().get(1).getSignedTransactionInfo());
    }

    @Test
    public void testRequestTransactionRefund() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceTransactionsResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v2/transaction/requestRefund/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("932c6903-0ab8-4469-9f21-015f6fab013c", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("USD", root.get("currency"));
            Assertions.assertEquals("USA", root.get("storefront"));
            Assertions.assertTrue((Boolean) root.get("refundRiskingPreference"));
            Assertions.assertFalse(root.containsKey("items"));
            Map<?, ?> refundItem = (Map<?, ?>) root.get("refundItem");
            Assertions.assertEquals("AD_FREE_1M", refundItem.get("SKU"));
            Assertions.assertEquals("UNSATISFIED_WITH_PURCHASE", refundItem.get("refundReason"));
            Assertions.assertEquals("CUSTOM", refundItem.get("refundType"));
            Assertions.assertFalse((Boolean) refundItem.get("revoke"));
            Assertions.assertEquals(500, ((Number) refundItem.get("refundAmount")).intValue());
        });

        AdvancedCommerceRequestRefundRequest requestRefundRequest = new AdvancedCommerceRequestRefundRequest(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")),
                new AdvancedCommerceRefundItem("AD_FREE_1M", AdvancedCommerceRefundReason.UNSATISFIED_WITH_PURCHASE, AdvancedCommerceRefundType.CUSTOM, false)
                        .refundAmount(500L))
                .currency("USD")
                .refundRiskingPreference(true)
                .storefront("USA");

        AdvancedCommerceTransactionsResponse response = client.requestTransactionRefund("4124214", requestRefundRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info", response.getSignedTransactionInfo());
        Assertions.assertEquals(2, response.getTransactions().size());
        Assertions.assertEquals("signed_renewal_info_1", response.getTransactions().get(0).getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_1", response.getTransactions().get(0).getSignedTransactionInfo());
        Assertions.assertNull(response.getTransactions().get(1).getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_2", response.getTransactions().get(1).getSignedTransactionInfo());
    }

    @Test
    public void testChangeSubscriptionMetadata() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceTransactionsResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v2/subscription/changeMetadata/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("932c6903-0ab8-4469-9f21-015f6fab013c", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("USA", root.get("storefront"));
            Assertions.assertEquals("NEXT_BILL_CYCLE", root.get("effective"));
            Assertions.assertEquals("Ad-free package", root.get("displayName"));
            Assertions.assertFalse(root.containsKey("descriptors"));
            Assertions.assertFalse(root.containsKey("taxCode"));
            Map<?, ?> item = (Map<?, ?>) ((List<?>) root.get("items")).get(0);
            Assertions.assertEquals("BUNDLE_1M", item.get("currentSKU"));
            Assertions.assertEquals("BUNDLE_1M_V2", item.get("SKU"));
            Assertions.assertEquals("Bundle", item.get("displayName"));
            Assertions.assertEquals("News and sports.", item.get("description"));
            Assertions.assertEquals("C003-00-1", item.get("taxCode"));
            Assertions.assertFalse(item.containsKey("effective"));
            Map<?, ?> bundleItem = (Map<?, ?>) ((List<?>) item.get("bundleItems")).get(0);
            Assertions.assertEquals("NEWS_1M", bundleItem.get("currentSKU"));
            Assertions.assertEquals("NEWS_1M_V2", bundleItem.get("SKU"));
            Assertions.assertEquals("News", bundleItem.get("displayName"));
            Assertions.assertEquals("Daily news coverage.", bundleItem.get("description"));
            Map<?, ?> partner = (Map<?, ?>) ((List<?>) item.get("partners")).get(0);
            Assertions.assertEquals("partner-1", partner.get("id"));
            Assertions.assertEquals("Example Partner", partner.get("name"));
        });

        AdvancedCommerceSubscriptionChangeMetadataRequest changeMetadataRequest = new AdvancedCommerceSubscriptionChangeMetadataRequest(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")),
                AdvancedCommerceEffective.NEXT_BILL_CYCLE)
                .displayName("Ad-free package")
                .items(List.of(new AdvancedCommerceSubscriptionChangeMetadataItem("BUNDLE_1M")
                        .sku("BUNDLE_1M_V2")
                        .displayName("Bundle")
                        .description("News and sports.")
                        .taxCode("C003-00-1")
                        .bundleItems(List.of(new AdvancedCommerceChangeMetadataBundleItem("NEWS_1M")
                                .sku("NEWS_1M_V2")
                                .displayName("News")
                                .description("Daily news coverage.")))
                        .partners(List.of(new AdvancedCommercePartner("partner-1", "Example Partner")))))
                .storefront("USA");

        AdvancedCommerceTransactionsResponse response = client.changeSubscriptionMetadata("4124214", changeMetadataRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info", response.getSignedTransactionInfo());
        Assertions.assertEquals(2, response.getTransactions().size());
        Assertions.assertEquals("signed_renewal_info_1", response.getTransactions().get(0).getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_1", response.getTransactions().get(0).getSignedTransactionInfo());
        Assertions.assertNull(response.getTransactions().get(1).getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_2", response.getTransactions().get(1).getSignedTransactionInfo());
    }

    @Test
    public void testMigrateSubscriptionToAdvancedCommerceAPI() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceTransactionsResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/advancedCommerce/v2/subscription/migrate/4124214", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals("932c6903-0ab8-4469-9f21-015f6fab013c", ((Map<?, ?>) root.get("requestInfo")).get("requestReferenceId"));
            Assertions.assertEquals("com.example.base", root.get("targetProductId"));
            Assertions.assertEquals("C003-00-1", root.get("taxCode"));
            Assertions.assertEquals("USA", root.get("storefront"));
            Assertions.assertEquals("Ad-free package", root.get("displayName"));
            Assertions.assertEquals("Remove ads and unlock advanced features.", root.get("description"));
            Assertions.assertFalse(root.containsKey("descriptors"));
            Map<?, ?> item = (Map<?, ?>) ((List<?>) root.get("items")).get(0);
            Assertions.assertEquals("BUNDLE_1M", item.get("SKU"));
            Assertions.assertEquals("News and sports.", item.get("description"));
            Assertions.assertEquals("Bundle", item.get("displayName"));
            List<?> bundleItems = (List<?>) item.get("bundleItems");
            Assertions.assertEquals(2, bundleItems.size());
            Map<?, ?> bundleItem = (Map<?, ?>) bundleItems.get(0);
            Assertions.assertEquals("NEWS_1M", bundleItem.get("SKU"));
            Assertions.assertEquals("News", bundleItem.get("displayName"));
            Assertions.assertEquals("Daily news coverage.", bundleItem.get("description"));
            Assertions.assertEquals(4990, ((Number) bundleItem.get("price")).intValue());
            Assertions.assertEquals("C003-00-1", bundleItem.get("taxCode"));
            Assertions.assertEquals(1234567890L, ((Number) bundleItem.get("appAppleId")).longValue());
            Assertions.assertEquals("com.example.news", bundleItem.get("appleProductId"));
            Map<?, ?> renewalItem = (Map<?, ?>) ((List<?>) root.get("renewalItems")).get(0);
            Assertions.assertEquals("AD_FREE_1M", renewalItem.get("SKU"));
        });

        AdvancedCommerceSubscriptionMigrateRequest migrateRequest = new AdvancedCommerceSubscriptionMigrateRequest(
                new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")),
                List.of(new AdvancedCommerceSubscriptionMigrateItem("BUNDLE_1M", "News and sports.", "Bundle")
                        .bundleItems(List.of(
                                new AdvancedCommerceMigrateBundleItem("NEWS_1M", "Daily news coverage.", "News", 4990L)
                                        .taxCode("C003-00-1")
                                        .appAppleId(1234567890L)
                                        .appleProductId("com.example.news"),
                                new AdvancedCommerceMigrateBundleItem("SPORTS_1M", "Live sports coverage.", "Sports", 5990L)))),
                "com.example.base",
                "C003-00-1")
                .displayName("Ad-free package")
                .description("Remove ads and unlock advanced features.")
                .renewalItems(List.of(new AdvancedCommerceSubscriptionMigrateItem("AD_FREE_1M", "Remove ads for the service.", "Ad-free monthly plan")))
                .storefront("USA");

        AdvancedCommerceTransactionsResponse response = client.migrateSubscriptionToAdvancedCommerceAPI("4124214", migrateRequest);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("signed_renewal_info", response.getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info", response.getSignedTransactionInfo());
        Assertions.assertEquals(2, response.getTransactions().size());
        Assertions.assertEquals("signed_renewal_info_1", response.getTransactions().get(0).getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_1", response.getTransactions().get(0).getSignedTransactionInfo());
        Assertions.assertNull(response.getTransactions().get(1).getSignedRenewalInfo());
        Assertions.assertEquals("signed_transaction_info_2", response.getTransactions().get(1).getSignedTransactionInfo());
    }

    @Test
    public void testGetBundleItemsDetails() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/advancedCommerceBundleItemsDetailsResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/advancedCommerce/v2/bundleItems/details/4124214", request.url().encodedPath());
            Assertions.assertNull(request.body());
        });

        AdvancedCommerceBundleItemsDetailsResponse response = client.getBundleItemsDetails("4124214");

        Assertions.assertNotNull(response);
        Assertions.assertEquals(1, response.getItems().size());
        AdvancedCommerceBundleItemsDetailsItem item = response.getItems().get(0);
        Assertions.assertEquals("BUNDLE_1M", item.getSku());
        Assertions.assertTrue(item.getIsUnbundleable());
        Assertions.assertEquals(2, item.getBundleItems().size());
        AdvancedCommerceBundleItemsDetailsBundleItem news = item.getBundleItems().get(0);
        Assertions.assertEquals("NEWS_1M", news.getSku());
        Assertions.assertEquals("News", news.getDisplayName());
        Assertions.assertEquals("Daily news coverage.", news.getDescription());
        Assertions.assertEquals(4990L, news.getPrice());
        Assertions.assertEquals("C003-00-1", news.getTaxCode());
        Assertions.assertEquals(1234567890L, news.getAppAppleId());
        Assertions.assertEquals("com.example.news", news.getAppleProductId());
        AdvancedCommerceBundleItemsDetailsBundleItem sports = item.getBundleItems().get(1);
        Assertions.assertEquals("SPORTS_1M", sports.getSku());
        Assertions.assertEquals(5990L, sports.getPrice());
        Assertions.assertNull(sports.getAppAppleId());
        Assertions.assertNull(sports.getAppleProductId());
    }

    @Test
    public void testPathParametersArePercentEncoded() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/transactionInfoResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/transactions/..%2F..%2Fv1%2Fnotifications%2Ftest%3Ffoo%3Dbar%23fragment", request.url().encodedPath());
            Assertions.assertNull(request.url().query());
            Assertions.assertNull(request.url().fragment());
        });

        client.getTransactionInfo("../../v1/notifications/test?foo=bar#fragment");
    }

    @Test
    public void testDotAndEmptyPathParametersAreRejected() throws IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/transactionInfoResponse.json", request -> Assertions.fail());

        for (String pathParameter : List.of("..", ".", "")) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> client.getTransactionInfo(pathParameter));
            Assertions.assertThrows(IllegalArgumentException.class, () -> client.getDefaultMessage("com.example", pathParameter));
        }
    }

    @Test
    public void testMultiplePathParametersArePercentEncoded() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/getDefaultMessageResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/inApps/v1/messaging/default/com.example%2Fproduct/en%20US", request.url().encodedPath());
        });

        client.getDefaultMessage("com.example/product", "en US");
    }

    @Test
    public void testGetTransactionHistoryWithNullRequest() throws IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/transactionHistoryResponse.json", request -> Assertions.fail());

        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> client.getTransactionHistory("1234", null, null, GetTransactionHistoryVersion.V2));
        Assertions.assertEquals("transactionHistoryRequest cannot be null", exception.getMessage());
    }

    @Test
    public void testAPIErrorWithUnknownFields() throws IOException {
        String body = "{\"errorCode\": 4040010, \"errorMessage\": \"Transaction id not found.\", \"newField\": {\"key\": \"value\"}}";
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 404);
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(404, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.TRANSACTION_ID_NOT_FOUND, e.getApiError());
            Assertions.assertEquals(4040010L, e.getRawApiError());
            Assertions.assertEquals("Transaction id not found.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAPIErrorWithoutErrorCode() throws IOException {
        String body = "{\"errorMessage\": \"Testing error.\"}";
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertNull(e.getApiError());
            Assertions.assertNull(e.getRawApiError());
            Assertions.assertEquals("Testing error.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAPIErrorWithEmptyBody() throws IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {}, 500);
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(500, e.getHttpStatusCode());
            Assertions.assertNull(e.getApiError());
            Assertions.assertNull(e.getRawApiError());
            Assertions.assertNull(e.getApiErrorMessage());
            Assertions.assertNull(e.getCause());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAPIErrorWithNullBody() throws IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("null", request -> {}, 500);
        try {
            client.getTransactionInfo("1234");
        } catch (APIException e) {
            Assertions.assertEquals(500, e.getHttpStatusCode());
            Assertions.assertNull(e.getApiError());
            Assertions.assertNull(e.getRawApiError());
            Assertions.assertNull(e.getApiErrorMessage());
            Assertions.assertNull(e.getCause());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testConsumptionPercentageOutOfRangeError() throws IOException {
        String body = TestingUtility.readFile("models/consumptionPercentageOutOfRangeError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            ConsumptionRequest consumptionRequest = new ConsumptionRequest(true, DeliveryStatus.DELIVERED, false)
                    .consumptionPercentage(100000);
            client.sendConsumptionInformation("49571273", consumptionRequest);
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.CONSUMPTION_PERCENTAGE_OUT_OF_RANGE, e.getApiError());
            Assertions.assertEquals(4000207L, e.getRawApiError());
            Assertions.assertEquals("Invalid request. The consumption percentage is outside the valid range.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAdvancedCommerceSubscriptionDoesNotExistError() throws IOException {
        String body = TestingUtility.readFile("models/subscriptionDoesNotExistError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {
            Assertions.assertEquals("/advancedCommerce/v1/subscription/cancel/4124214", request.url().encodedPath());
        }, 403);
        try {
            AdvancedCommerceSubscriptionCancelRequest cancelRequest = new AdvancedCommerceSubscriptionCancelRequest(
                    new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")));
            client.cancelSubscription("4124214", cancelRequest);
        } catch (APIException e) {
            Assertions.assertEquals(403, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.SUBSCRIPTION_DOES_NOT_EXIST, e.getApiError());
            Assertions.assertEquals(4030008L, e.getRawApiError());
            Assertions.assertEquals("The subscription doesn't exist.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAdvancedCommerceRepeatedRequestReferenceIdError() throws IOException {
        String body = "{\"errorCode\": 4000097, \"errorMessage\": \"The requestReferenceId was repeated.\"}";
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {
            Assertions.assertEquals("/advancedCommerce/v1/subscription/revoke/4124214", request.url().encodedPath());
        }, 400);
        try {
            AdvancedCommerceSubscriptionRevokeRequest revokeRequest = new AdvancedCommerceSubscriptionRevokeRequest(
                    new AdvancedCommerceRequestInfo(UUID.fromString("932c6903-0ab8-4469-9f21-015f6fab013c")),
                    AdvancedCommerceRefundReason.UNINTENDED_PURCHASE,
                    true,
                    AdvancedCommerceRefundType.PRORATED);
            client.revokeSubscription("4124214", revokeRequest);
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.REPEATED_REQUEST_REFERENCE_ID, e.getApiError());
            Assertions.assertEquals(4000097L, e.getRawApiError());
            Assertions.assertEquals("The requestReferenceId was repeated.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testProductionAndSandboxBaseUrls() throws IOException, APIException {
        Map<Environment, String> expectedHosts = Map.of(
                Environment.PRODUCTION, "api.storekit.apple.com",
                Environment.SANDBOX, "api.storekit-sandbox.apple.com");
        String body = TestingUtility.readFile("models/transactionInfoResponse.json");
        for (Map.Entry<Environment, String> expectedHost : expectedHosts.entrySet()) {
            try (InputStream key = this.getClass().getClassLoader().getResourceAsStream("certs/testSigningKey.p8")) {
                Assertions.assertNotNull(key);
                AppStoreServerAPIClient client = new AppStoreServerAPIClient(new String(key.readAllBytes()), "keyId", "issuerId", "com.example", expectedHost.getKey()) {
                    @Override
                    protected Response getResponse(Request request) {
                        Assertions.assertEquals("https", request.url().scheme());
                        Assertions.assertEquals(expectedHost.getValue(), request.url().host());
                        Assertions.assertEquals("/inApps/v1/transactions/1234", request.url().encodedPath());
                        return new Response.Builder()
                                .body(ResponseBody.create(body, MediaType.parse("application/json")))
                                .code(200)
                                .request(request)
                                .protocol(Protocol.HTTP_1_1)
                                .message("")
                                .build();
                    }
                };
                Assertions.assertNotNull(client.getTransactionInfo("1234"));
            }
        }
    }

    @Test
    public void testGetCustomerGroups() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getCustomerGroupsResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/groups/v1/currentGroups/1234", request.url().encodedPath());
            Assertions.assertEquals(0, request.url().querySize());
            Assertions.assertNull(request.body());
        });

        GetCustomerGroupsResponse getCustomerGroupsResponse = client.getCustomerGroups("1234");

        Assertions.assertNotNull(getCustomerGroupsResponse);
        GetCustomerGroupsResponse expectedGetCustomerGroupsResponse = new GetCustomerGroupsResponse()
                .groups(List.of(
                        new GroupEntry()
                                .groupId("900000000000000000")
                                .groupType(GroupType.ORGANIZATION)
                                .roles(List.of(
                                        new RoleEntry()
                                                .productId("example.productId.one")
                                                .role(Role.ADMIN),
                                        new RoleEntry()
                                                .productId("example.productId.two")
                                                .role(Role.NONE)
                                )),
                        new GroupEntry()
                                .groupId("900000000000000001")
                                .groupType(GroupType.CONSUMER)
                ));
        Assertions.assertEquals(expectedGetCustomerGroupsResponse, getCustomerGroupsResponse);
        GroupEntry organizationGroup = getCustomerGroupsResponse.getGroups().get(0);
        Assertions.assertEquals("900000000000000000", organizationGroup.getGroupId());
        Assertions.assertEquals(GroupType.ORGANIZATION, organizationGroup.getGroupType());
        Assertions.assertEquals("ORGANIZATION", organizationGroup.getRawGroupType());
        Assertions.assertEquals("example.productId.one", organizationGroup.getRoles().get(0).getProductId());
        Assertions.assertEquals(Role.ADMIN, organizationGroup.getRoles().get(0).getRole());
        Assertions.assertEquals("ADMIN", organizationGroup.getRoles().get(0).getRawRole());
        Assertions.assertEquals("example.productId.two", organizationGroup.getRoles().get(1).getProductId());
        Assertions.assertEquals(Role.NONE, organizationGroup.getRoles().get(1).getRole());
        Assertions.assertEquals("NONE", organizationGroup.getRoles().get(1).getRawRole());
        GroupEntry consumerGroup = getCustomerGroupsResponse.getGroups().get(1);
        Assertions.assertEquals("900000000000000001", consumerGroup.getGroupId());
        Assertions.assertEquals(GroupType.CONSUMER, consumerGroup.getGroupType());
        Assertions.assertEquals("CONSUMER", consumerGroup.getRawGroupType());
        Assertions.assertNull(consumerGroup.getRoles());
    }

    @Test
    public void testGetCustomerGroupsWithUnknownValues() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getCustomerGroupsResponseWithUnknownValues.json", request -> {});

        GetCustomerGroupsResponse getCustomerGroupsResponse = client.getCustomerGroups("1234");

        Assertions.assertNotNull(getCustomerGroupsResponse);
        Assertions.assertEquals(Map.of("unknownField", "unknown_value"), getCustomerGroupsResponse.getUnknownFields());
        GroupEntry groupEntry = getCustomerGroupsResponse.getGroups().get(0);
        Assertions.assertEquals("900000000000000002", groupEntry.getGroupId());
        Assertions.assertNull(groupEntry.getGroupType());
        Assertions.assertEquals("UNKNOWN_GROUP_TYPE", groupEntry.getRawGroupType());
        Assertions.assertEquals(Map.of("unknownGroupField", "unknown_group_value"), groupEntry.getUnknownFields());
        RoleEntry roleEntry = groupEntry.getRoles().get(0);
        Assertions.assertEquals("example.productId.three", roleEntry.getProductId());
        Assertions.assertNull(roleEntry.getRole());
        Assertions.assertEquals("UNKNOWN_ROLE", roleEntry.getRawRole());
        Assertions.assertEquals(Map.of("unknownRoleField", "unknown_role_value"), roleEntry.getUnknownFields());
    }

    @Test
    public void testGetCustomerGroupsInvalidTransactionIdError() throws IOException {
        String body = TestingUtility.readFile("models/invalidTransactionIdError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            client.getCustomerGroups("invalid_transaction_id");
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.INVALID_TRANSACTION_ID, e.getApiError());
            Assertions.assertEquals(4000006L, e.getRawApiError());
            Assertions.assertEquals("Invalid transaction id.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testGetCustomerGroupsTransactionIdNotFoundError() throws IOException {
        String body = TestingUtility.readFile("models/transactionIdNotFoundError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 404);
        try {
            client.getCustomerGroups("not_found_transaction_id");
        } catch (APIException e) {
            Assertions.assertEquals(404, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.TRANSACTION_ID_NOT_FOUND, e.getApiError());
            Assertions.assertEquals(4040010L, e.getRawApiError());
            Assertions.assertEquals("Transaction id not found.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testGetGroupMembers() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getGroupMembersResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/groups/v1/group/900000000000000000", request.url().encodedPath());
            Assertions.assertEquals(2, request.url().querySize());
            Assertions.assertEquals("pagination_token_input", request.url().queryParameter("paginationToken"));
            Assertions.assertEquals("50", request.url().queryParameter("limit"));
            Assertions.assertNull(request.body());
        });

        GetGroupMembersResponse getGroupMembersResponse = client.getGroupMembers("900000000000000000", "pagination_token_input", 50);

        Assertions.assertNotNull(getGroupMembersResponse);
        GetGroupMembersResponse expectedGetGroupMembersResponse = new GetGroupMembersResponse()
                .members(List.of(
                        new GroupMemberEntry()
                                .appTransactionId("700000000000000000"),
                        new GroupMemberEntry()
                                .appTransactionId("700000000000000001")
                ))
                .paginationToken("pagination_token_output")
                .hasMore(true);
        Assertions.assertEquals(expectedGetGroupMembersResponse, getGroupMembersResponse);
        Assertions.assertEquals("700000000000000000", getGroupMembersResponse.getMembers().get(0).getAppTransactionId());
        Assertions.assertEquals("700000000000000001", getGroupMembersResponse.getMembers().get(1).getAppTransactionId());
        Assertions.assertEquals("pagination_token_output", getGroupMembersResponse.getPaginationToken());
        Assertions.assertTrue(getGroupMembersResponse.getHasMore());
    }

    @Test
    public void testGetGroupMembersWithoutOptionalParameters() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getGroupMembersResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/groups/v1/group/900000000000000000", request.url().encodedPath());
            Assertions.assertEquals(0, request.url().querySize());
            Assertions.assertNull(request.body());
        });

        GetGroupMembersResponse getGroupMembersResponse = client.getGroupMembers("900000000000000000", null, null);

        Assertions.assertNotNull(getGroupMembersResponse);
        Assertions.assertEquals(2, getGroupMembersResponse.getMembers().size());
    }

    @Test
    public void testGetGroupMembersInvalidGroupIdError() throws IOException {
        String body = TestingUtility.readFile("models/invalidGroupIdError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            client.getGroupMembers("invalid_group_id", null, null);
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.INVALID_GROUP_ID, e.getApiError());
            Assertions.assertEquals(4000225L, e.getRawApiError());
            Assertions.assertEquals("Invalid request. The group ID is invalid.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testGetGroupMembersInvalidLimitError() throws IOException {
        String body = TestingUtility.readFile("models/invalidLimitError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            client.getGroupMembers("900000000000000000", null, 101);
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.INVALID_LIMIT, e.getApiError());
            Assertions.assertEquals(4000004L, e.getRawApiError());
            Assertions.assertEquals("Invalid request limit.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testGetGroupMembersGroupNotFoundError() throws IOException {
        String body = TestingUtility.readFile("models/groupNotFoundError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 404);
        try {
            client.getGroupMembers("900000000000000009", null, null);
        } catch (APIException e) {
            Assertions.assertEquals(404, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.GROUP_NOT_FOUND, e.getApiError());
            Assertions.assertEquals(4040022L, e.getRawApiError());
            Assertions.assertEquals("Group not found.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testGroupPathParametersArePercentEncoded() throws IOException, APIException {
        AppStoreServerAPIClient customerGroupsClient = getClientWithBody("models/getCustomerGroupsResponse.json", request -> {
            Assertions.assertEquals("/groups/v1/currentGroups/..%2F1234%3Ffoo%3Dbar", request.url().encodedPath());
            Assertions.assertNull(request.url().query());
        });
        customerGroupsClient.getCustomerGroups("../1234?foo=bar");

        AppStoreServerAPIClient groupMembersClient = getClientWithBody("models/getGroupMembersResponse.json", request -> {
            Assertions.assertEquals("/groups/v1/group/..%2F9000%23fragment", request.url().encodedPath());
            Assertions.assertNull(request.url().query());
            Assertions.assertNull(request.url().fragment());
        });
        groupMembersClient.getGroupMembers("../9000#fragment", null, null);
    }

    @Test
    public void testGetSeatInfo() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/getSeatInfoResponse.json", request -> {
            Assertions.assertEquals("GET", request.method());
            Assertions.assertEquals("/groups/v1/transactions/1234/seats", request.url().encodedPath());
            Assertions.assertEquals(0, request.url().querySize());
            Assertions.assertNull(request.body());
        });

        GetSeatInfoResponse getSeatInfoResponse = client.getSeatInfo("1234");

        Assertions.assertNotNull(getSeatInfoResponse);
        Assertions.assertEquals(6, getSeatInfoResponse.getTotalSeatCount());
        Assertions.assertEquals(2, getSeatInfoResponse.getAvailableSeatCount());
        Assertions.assertEquals(List.of(UUID.fromString("8b2c4c4b-3a6f-4e1b-9d8e-6f0a1b2c3d4e"), UUID.fromString("1f0e2d3c-4b5a-4968-8776-655443322110")), getSeatInfoResponse.getAssignedSeatClaimIds());
    }

    @Test
    public void testClaimSeat() throws APIException, IOException {
        AppStoreServerAPIClient client = getClientWithBody("models/claimSeatResponse.json", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/groups/v1/transactions/1234/seats", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals(Map.of("requestIdentifier", "claim-1", "appTransactionId", "71134"), root);
        });

        ClaimSeatResponse claimSeatResponse = client.claimSeat("1234", new ClaimSeatRequest("claim-1").appTransactionId("71134"));

        Assertions.assertNotNull(claimSeatResponse);
        Assertions.assertEquals(UUID.fromString("8b2c4c4b-3a6f-4e1b-9d8e-6f0a1b2c3d4e"), claimSeatResponse.getSeatClaimId());
    }

    @Test
    public void testClaimSeatNoAvailableSeatsError() throws IOException {
        String body = TestingUtility.readFile("models/noAvailableSeatsError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 400);
        try {
            client.claimSeat("1234", new ClaimSeatRequest("claim-1"));
        } catch (APIException e) {
            Assertions.assertEquals(400, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.NO_AVAILABLE_SEATS, e.getApiError());
            Assertions.assertEquals(4000251L, e.getRawApiError());
            Assertions.assertEquals("Invalid request. No available seats to claim on this subscription.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testUnclaimSeat() throws APIException, IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("DELETE", request.method());
            Assertions.assertEquals("/groups/v1/transactions/1234/seats/8b2c4c4b-3a6f-4e1b-9d8e-6f0a1b2c3d4e", request.url().encodedPath());
            Assertions.assertNull(request.body());
        });

        client.unclaimSeat("1234", UUID.fromString("8b2c4c4b-3a6f-4e1b-9d8e-6f0a1b2c3d4e"));
    }

    @Test
    public void testUnclaimSeatSeatClaimIdNotFoundError() throws IOException {
        String body = TestingUtility.readFile("models/seatClaimIdNotFoundError.json");
        AppStoreServerAPIClient client = getAppStoreServerAPIClient(body, request -> {}, 404);
        try {
            client.unclaimSeat("1234", UUID.fromString("8b2c4c4b-3a6f-4e1b-9d8e-6f0a1b2c3d4e"));
        } catch (APIException e) {
            Assertions.assertEquals(404, e.getHttpStatusCode());
            Assertions.assertEquals(APIError.SEAT_CLAIM_ID_NOT_FOUND, e.getApiError());
            Assertions.assertEquals(4040025L, e.getRawApiError());
            Assertions.assertEquals("Seat claim id not found.", e.getApiErrorMessage());
            return;
        }
        Assertions.fail();
    }

    @Test
    public void testAssociateSeat() throws APIException, IOException {
        AppStoreServerAPIClient client = getAppStoreServerAPIClient("", request -> {
            Assertions.assertEquals("POST", request.method());
            Assertions.assertEquals("/groups/v1/transactions/1234/seats/8b2c4c4b-3a6f-4e1b-9d8e-6f0a1b2c3d4e/associate", request.url().encodedPath());
            RequestBody body = request.body();
            Assertions.assertNotNull(body);
            Assertions.assertEquals(expectedMediaType, body.contentType());
            Buffer buffer = new Buffer();
            try {
                body.writeTo(buffer);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Map<String, Object> root;
            try {
                root = new ObjectMapper().readValue(buffer.readUtf8(), Map.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            Assertions.assertEquals(Map.of("appTransactionId", "71134"), root);
        });

        client.associateSeat("1234", UUID.fromString("8b2c4c4b-3a6f-4e1b-9d8e-6f0a1b2c3d4e"), new AssociateSeatRequest("71134"));
    }

    @Test
    public void testSeatPathParametersArePercentEncoded() throws IOException, APIException {
        AppStoreServerAPIClient client = getClientWithBody("models/getSeatInfoResponse.json", request -> {
            Assertions.assertEquals("/groups/v1/transactions/..%2F1234%3Ffoo%3Dbar/seats", request.url().encodedPath());
            Assertions.assertNull(request.url().query());
        });
        client.getSeatInfo("../1234?foo=bar");
    }

   public AppStoreServerAPIClient getClientWithBody(String path, Consumer<Request> requestVerifier) throws IOException {
        String body = TestingUtility.readFile(path);
        return getAppStoreServerAPIClient(body, requestVerifier);
    }

    private AppStoreServerAPIClient getAppStoreServerAPIClient(String body, Consumer<Request> requestVerifier) throws IOException {
        return getAppStoreServerAPIClient(body, requestVerifier, 200);
    }

    private AppStoreServerAPIClient getAppStoreServerAPIClient(String body, Consumer<Request> requestVerifier, int statusCode) throws IOException {
        return getAppStoreServerAPIClient(body, requestVerifier, statusCode, Map.of());
    }

    private AppStoreServerAPIClient getAppStoreServerAPIClient(String body, Consumer<Request> requestVerifier, int statusCode, Map<String, String> responseHeaders) throws IOException {
        try (InputStream key = this.getClass().getClassLoader().getResourceAsStream("certs/testSigningKey.p8")) {
            Assertions.assertNotNull(key);
            return new AppStoreServerAPIClient(new String(key.readAllBytes()), "keyId", "issuerId", "com.example", Environment.LOCAL_TESTING) {
                @Override
                protected Response getResponse(Request request) {
                    requestVerifier.accept(request);
                    Response.Builder responseBuilder = new Response.Builder()
                            .body(ResponseBody.create(body, MediaType.parse("application/json")))
                            .code(statusCode)
                            .request(request)
                            .protocol(Protocol.HTTP_1_1)
                            .message("");
                    responseHeaders.forEach(responseBuilder::addHeader);
                    return responseBuilder
                            .build();
                }
            };
        }
    }
}
