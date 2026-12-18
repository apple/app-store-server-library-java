# Changelog

## Version 6.0.0
- Incorporate changes for App Store Server Notifications v2.17 [https://github.com/apple/app-store-server-library-java/pull/270]
- Add the Retry-After header value to API exceptions [https://github.com/apple/app-store-server-library-java/pull/271]
- Add a 30 second request timeout to the API client [https://github.com/apple/app-store-server-library-java/pull/269]
- Decode JWS payloads as UTF-8 instead of the JVM default charset [https://github.com/apple/app-store-server-library-java/pull/266] from @matteobaccan
- Add Advanced Commerce API client calls [https://github.com/apple/app-store-server-library-java/pull/286]
- Incorporate changes for App Store Server API v1.22, and align the models with the documentation [https://github.com/apple/app-store-server-library-java/pull/293]
  - Fields the documentation marks as required are now required: the no-arg constructors of the affected models are protected, the public constructors take the required fields, builders and setters reject null, and decoding fails when a required field is missing, which is a breaking change
  - Constructors take base members, then required fields, then optional fields, each in the order of the documentation, which changes the parameter order of several constructors and is a breaking change
  - APIError has one name per error code, and the five *_ERROR names are removed, which is a breaking change
  - AdvancedCommerceRequestRefundItem.refundAmount and ErrorPayload.errorCode are now Long, and PerformanceTestResponse.requestId and the getPerformanceTestResults parameter are now UUID, which is a breaking change
  - Deprecated members are removed, including the add...Item list methods (use add<Item>), uploadImage(UUID, byte[]), AdvancedCommerceRequestInfo.consistencyToken() and the currentSKU accessors, which is a breaking change
  - Documented limits are checked when a request is built and when a response is decoded
  - ReceiptUtility throws IllegalArgumentException for a malformed receipt instead of returning null or throwing other exceptions
  - Path parameters are percent-encoded, and an empty, "." or ".." value is rejected before the request is sent
- Incorporate changes for App Store Server API v1.23 through v1.25, Advanced Commerce API v1.3 and Retention Messaging API v1.6 [https://github.com/apple/app-store-server-library-java/pull/314] from @riyazpanjwani
  - The Advanced Commerce API models use the V2 shapes under their existing names, the V1 shapes are new ...V1 types, and the V1 client calls are new ...V1 methods, which is a breaking change
- Reject invalid x5c chain lengths before parsing [https://github.com/apple/app-store-server-library-java/pull/302] from @visheshupadhyay
- Incorporate changes for App Store Server API v1.26, Retention Messaging API v1.7 and new Advanced Commerce API error codes [https://github.com/apple/app-store-server-library-java/pull/316]
  - Optional lists may be empty, and lists reject null elements
  - List fields store a copy of the list they are given, and list getters return a read-only view, which is a breaking change for code that modifies a returned list
  - Enum cases follow the order of the documentation, which changes the values() order of ImageSize, NotificationTypeV2, RevocationReason, SendAttemptResult and Subtype

## Version 5.2.0
- Move the default for model constructors from private to protected [https://github.com/apple/app-store-server-library-java/pull/255]

## Version 5.1.1
- Fix inclusion of static fields in new Advanced Commerce API types [https://github.com/apple/app-store-server-library-java/pull/253]

## Version 5.1.0
- Incorporate changes for Advanced Commerce API, Retention Messaging API 1.5 and App Store Server API v1.21 [https://github.com/apple/app-store-server-library-java/pull/245] [https://github.com/apple/app-store-server-library-java/pull/246] from @riyazpanjwani
- Incorporate changes for App Store Server API v1.20 [https://github.com/apple/app-store-server-library-java/pull/248] from @riyazpanjwani
- Incorporate changes for Retention Messaging API v1.3 and 1.4 [https://github.com/apple/app-store-server-library-java/pull/242]

## Version 5.0.0
- Incorporate changes for App Store Server API v1.19 [https://github.com/apple/app-store-server-library-java/pull/220] from @riyazpanjwani
  - This changes ConsumptionRequest and several dependent types to the V2 variant, while the V1 version was created as a new type, to align with documentation, which is a breaking change

## Version 4.0.0
- Support Retention Messaging API [https://github.com/apple/app-store-server-library-java/pull/198]
  - This changes internal details of BaseAppStoreServerAPIClient, which is a breaking change for subclassing clients
- Incorporate changes for App Store Server API v1.17 [https://github.com/apple/app-store-server-library-java/pull/201] from @riyazpanjwani
- Add a new VerificationStatus case for retryable OCSP network failures [https://github.com/apple/app-store-server-library-java/pull/204]
- Incorporate changes for App Store Server API v1.18 [https://github.com/apple/app-store-server-library-java/pull/209] from @izanger
  - This changes OfferType's case SUBSCRIPTION_OFFER_CODE to OFFER_CODE, which is a breaking change

## Version 3.6.0
- Testing new Maven Central deployment process [https://github.com/apple/app-store-server-library-java/pull/185]

## Version 3.5.0
- Incorporate changes for App Store Server API v1.16 [https://github.com/apple/app-store-server-library-java/pull/165]

## Version 3.4.0
- Incorporate changes for App Store Server API v1.15 and App Store Server Notifications v2.15 [https://github.com/apple/app-store-server-library-java/pull/152]

## Version 3.3.0
- Update BaseAppStoreServerAPIClient to move URL selection to a method [https://github.com/apple/app-store-server-library-java/pull/136]

## Version 3.2.0
- Incorporate caching of validated certificate chains to prevent repetitive OCSP fetches [https://github.com/apple/app-store-server-library-java/pull/127]

## Version 3.1.0
- Incorporate changes for App Store Server API v1.13 and App Store Server Notifications v2.13 [https://github.com/apple/app-store-server-library-java/pull/116]
- Handle parsing empty or unexpected bodies on API exceptions without throwing a caused-by exception [https://github.com/apple/app-store-server-library-java/pull/119]

## Version 3.0.0
- Allow providing a custom bearer token provider and HTTP client implementation [https://github.com/apple/app-store-server-library-java/pull/109]
  - This change refactors the internal implementation of the AppStoreServerAPIClient class. Users extending this class may see interface changes
- Rename applicationUsername to appAccountToken [https://github.com/apple/app-store-server-library-java/pull/104]

## Version 2.2.0
- Incorporate changes for App Store Server API v1.12 and App Store Server Notifications v2.12 [https://github.com/apple/app-store-server-library-java/pull/103]
- Handle null appAccountToken appropriately in ConsumptionRequest [https://github.com/apple/app-store-server-library-java/pull/100]

## Version 2.1.0
- Incorporate changes for App Store Server API v1.11 and App Store Server Notifications v2.11 [https://github.com/apple/app-store-server-library-java/pull/94]
- Add proxy authenticator support [https://github.com/apple/app-store-server-library-java/pull/93]
- Various documentation and quality of life improvements, including contributions from @hakusai22

## Version 2.0.0
- Incorporate changes for App Store Server API v1.10.1 [https://github.com/apple/app-store-server-library-java/pull/77]
  - This change is a breaking change, as the datatype of the price field has changed from Integer to Long

## Version 1.1.0
- Support App Store Server Notifications v2.10 [https://github.com/apple/app-store-server-library-java/pull/74]
- Require appAppleId in SignedDataVerifier for the Production environment [https://github.com/apple/app-store-server-library-java/pull/68]

## Version 1.0.0
- Switch from GSON to Jackson for parsing [https://github.com/apple/app-store-server-library-java/pull/58]
- Rename Status to VerificationStatus [https://github.com/apple/app-store-server-library-java/pull/59]
- Add message to APIException and update JavaDocs [https://github.com/apple/app-store-server-library-java/pull/60]

## Version 0.2.0
- Significantly increase unit test coverage [https://github.com/apple/app-store-server-library-java/pull/51]
- Add support for Xcode and LocalTesting environments [https://github.com/apple/app-store-server-library-java/pull/49]
- Allow parsing unknown Enum values [https://github.com/apple/app-store-server-library-java/pull/50]
- Add support for testing in Java 21 [https://github.com/apple/app-store-server-library-java/pull/48]
- Add error codes from App Store Server API v1.9 [https://github.com/apple/app-store-server-library-java/pull/43]
- Add new fields from App Store Server API v1.10 [https://github.com/apple/app-store-server-library-java/pull/53]
- Fix private key parsing on Windows from @vpavic [https://github.com/apple/app-store-server-library-java/pull/41]

## Version 0.1.3

- Add status field to Data [https://github.com/apple/app-store-server-library-java/pull/34]
- Publish JavaDocs

## Version 0.1.2

- Make SignedDataVerifier::decodeSignedObject protected

## Version 0.1.1

- Move release to Maven Central
- The additional repository is no longer needed in a Gradle/Maven config
