package com.tplink.apps.network.kasa.base.protocol;

import com.google.gson.d;
import com.google.gson.k;
import com.google.gson.l;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.schema.Ignore;
import com.tplink.apps.network.kasa.base.protocol.Request;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.base.response.ResponseHandler;
import com.tplink.apps.network.kasa.bean.ActorContext;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.bean.IOTContext;
import com.tplink.apps.network.kasa.bean.IOTContextImpl;
import com.tplink.apps.network.kasa.bean.UserContext;
import com.tplink.apps.network.kasa.bean.UserContextImpl;
import com.tplink.apps.network.kasa.util.g;
import java.util.Set;

public class IOTRequest<T extends Request> implements ServiceContext {
    private static final long serialVersionUID = 1;
    private String connectionId;
    private String correlationId;
    private T data;
    private transient String debugInfo;
    private IOTContextImpl iotContext;
    private String method;
    private String module;
    private RequestOptions options;
    @Ignore
    private String raw;
    private String requestId;
    private transient ResponseHandler responseHandler;
    private Boolean skipRedirection;
    private String source;
    private String sourceRegion;
    private TestContext testContext;
    private Integer timeout;
    private transient Long timestamp;
    private Integer version;

    public static class RequestBuilder<T extends Request> {
        private String connectionId;
        private String correlationId;
        private T data;
        private String debugInfo;
        private IOTContextImpl iotContext;
        private String method;
        private String module;
        private RequestOptions options;
        private String requestId;
        private transient ResponseHandler responseHandler;
        private Boolean skipRedirection;
        private String source;
        private String sourceRegion;
        private TestContext testContext;
        private Integer timeout;
        private transient Long timestamp;
        private Integer version;

        private UserContextImpl getOrCreateAdminContext() {
            IOTContextImpl orCreateIotContext = getOrCreateIotContext();
            UserContextImpl adminContext = orCreateIotContext.getAdminContext();
            if (adminContext != null) {
                return adminContext;
            }
            UserContextImpl userContextImpl = new UserContextImpl();
            orCreateIotContext.setAdminContext(userContextImpl);
            return userContextImpl;
        }

        private DeviceContextImpl getOrCreateDeviceContext() {
            IOTContextImpl orCreateIotContext = getOrCreateIotContext();
            DeviceContextImpl deviceContext = orCreateIotContext.getDeviceContext();
            if (deviceContext != null) {
                return deviceContext;
            }
            DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
            orCreateIotContext.setDeviceContext(deviceContextImpl);
            return deviceContextImpl;
        }

        private IOTContextImpl getOrCreateIotContext() {
            if (this.iotContext == null) {
                this.iotContext = new IOTContextImpl();
            }
            return this.iotContext;
        }

        private DeviceContextImpl getOrCreateParentDeviceContext() {
            DeviceContextImpl orCreateDeviceContext = getOrCreateDeviceContext();
            DeviceContextImpl parentDeviceContext = orCreateDeviceContext.getParentDeviceContext();
            if (parentDeviceContext != null) {
                return parentDeviceContext;
            }
            DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
            orCreateDeviceContext.setParentDeviceContext(deviceContextImpl);
            return deviceContextImpl;
        }

        private UserContextImpl getOrCreateUserContext() {
            IOTContextImpl orCreateIotContext = getOrCreateIotContext();
            UserContextImpl userContext = orCreateIotContext.getUserContext();
            if (userContext != null) {
                return userContext;
            }
            UserContextImpl userContextImpl = new UserContextImpl();
            orCreateIotContext.setUserContext(userContextImpl);
            return userContextImpl;
        }

        public RequestBuilder<T> accountId(Long l10) {
            return withAccountId(l10);
        }

        public RequestBuilder<T> accountToken(String str) {
            return withAccountToken(str);
        }

        public RequestBuilder<T> actorContext(ActorContext actorContext) {
            return withActorContext(actorContext);
        }

        public <UC extends UserContext> RequestBuilder<T> adminContext(UC uc2) {
            getOrCreateIotContext().setAdminContext((UserContextImpl) uc2);
            return this;
        }

        public IOTRequest<T> build() {
            IOTRequest<T> iOTRequest = new IOTRequest<>();
            iOTRequest.setIotContext(this.iotContext);
            iOTRequest.setModule(this.module);
            iOTRequest.setMethod(this.method);
            iOTRequest.setData(this.data);
            iOTRequest.setRequestId(this.requestId);
            iOTRequest.setCorrelationId(this.correlationId);
            iOTRequest.setResponseHandler(this.responseHandler);
            iOTRequest.setTimestamp(this.timestamp);
            iOTRequest.setVersion(this.version);
            iOTRequest.setSource(this.source);
            iOTRequest.setTimeout(this.timeout);
            iOTRequest.setSourceRegion(this.sourceRegion);
            iOTRequest.setConnectionId(this.connectionId);
            iOTRequest.setOptions(this.options);
            iOTRequest.setDebugInfo(this.debugInfo);
            iOTRequest.setTestContext(this.testContext);
            iOTRequest.setSkipRedirection(this.skipRedirection);
            if (g.Z(iOTRequest.getRequestId())) {
                iOTRequest.setRequestId(g.z());
            }
            if (iOTRequest.getTimestamp() == null) {
                iOTRequest.setTimestamp(Long.valueOf(System.currentTimeMillis()));
            }
            return iOTRequest;
        }

        public RequestBuilder<T> clientId(String str) {
            return withClientId(str);
        }

        public RequestBuilder<T> clientSecret(String str) {
            return withClientSecret(str);
        }

        public RequestBuilder<T> connectionId(String str) {
            return withConnectionId(str);
        }

        public RequestBuilder<T> correlationId(String str) {
            return withCorrelationId(str);
        }

        public RequestBuilder<T> debugInfo(String str) {
            return withDebugInfo(str);
        }

        public <DC extends DeviceContext> RequestBuilder<T> deviceContext(DC dc2) {
            return withDeviceContext(dc2);
        }

        public RequestBuilder<T> deviceId(String str) {
            return withDeviceId(str);
        }

        public RequestBuilder<T> deviceToken(String str) {
            return withDeviceToken(str);
        }

        public RequestBuilder<T> deviceType(String str) {
            return withDeviceType(str);
        }

        public RequestBuilder<T> email(String str) {
            return withEmail(str);
        }

        public <IOTC extends IOTContext> RequestBuilder<T> iotContext(IOTC iotc) {
            return withIotContext(iotc);
        }

        public RequestBuilder<T> method(String str) {
            return withMethod(str);
        }

        public RequestBuilder<T> model(String str) {
            return withModel(str);
        }

        public RequestBuilder<T> module(String str) {
            return withModule(str);
        }

        public RequestBuilder<T> options(RequestOptions requestOptions) {
            return withOptions(requestOptions);
        }

        public RequestBuilder<T> parentDeviceId(String str) {
            return withParentDeviceId(str);
        }

        public RequestBuilder<T> parentDeviceType(String str) {
            return withParentDeviceType(str);
        }

        public RequestBuilder<T> parentModel(String str) {
            return withParentModel(str);
        }

        public RequestBuilder<T> profileId(String str) {
            getOrCreateUserContext().setProfileId(str);
            return this;
        }

        public RequestBuilder<T> request(T t10) {
            return withRequest(t10);
        }

        public RequestBuilder<T> requestId(String str) {
            return withRequestId(str);
        }

        public RequestBuilder<T> responseHandler(ResponseHandler responseHandler2) {
            return withResponseHandler(responseHandler2);
        }

        public RequestBuilder<T> skipRedirection(Boolean bool) {
            this.skipRedirection = bool;
            return this;
        }

        public RequestBuilder<T> source(String str) {
            return withSource(str);
        }

        public RequestBuilder<T> sourceRegion(String str) {
            return withSourceRegion(str);
        }

        public RequestBuilder<T> terminalId(String str) {
            return withTerminalId(str);
        }

        public RequestBuilder<T> testContext(TestContext testContext2) {
            return withTestContext(testContext2);
        }

        public RequestBuilder<T> timeout(Integer num) {
            return withTimeout(num);
        }

        public RequestBuilder<T> timestamp(Long l10) {
            return withTimestamp(l10);
        }

        public RequestBuilder<T> timezoneId(String str) {
            return withTimezoneId(str);
        }

        public <UC extends UserContext> RequestBuilder<T> userContext(UC uc2) {
            return withUserContext(uc2);
        }

        public RequestBuilder<T> version(Integer num) {
            return withVersion(num);
        }

        public RequestBuilder<T> withAccountId(Long l10) {
            getOrCreateUserContext().setAccountId(l10);
            return this;
        }

        public RequestBuilder<T> withAccountToken(String str) {
            getOrCreateUserContext().setAccountToken(str);
            return this;
        }

        public RequestBuilder<T> withActorContext(ActorContext actorContext) {
            getOrCreateIotContext().setActorContext(actorContext);
            return this;
        }

        public RequestBuilder<T> withClientId(String str) {
            getOrCreateUserContext().setClientId(str);
            return this;
        }

        public RequestBuilder<T> withClientSecret(String str) {
            getOrCreateUserContext().setClientSecret(str);
            return this;
        }

        public RequestBuilder<T> withConnectionId(String str) {
            this.connectionId = str;
            return this;
        }

        public RequestBuilder<T> withCorrelationId(String str) {
            this.correlationId = str;
            return this;
        }

        public RequestBuilder<T> withDebugInfo(String str) {
            this.debugInfo = str;
            return this;
        }

        public <DC extends DeviceContext> RequestBuilder<T> withDeviceContext(DC dc2) {
            getOrCreateIotContext().setDeviceContext(dc2);
            return this;
        }

        public RequestBuilder<T> withDeviceId(String str) {
            getOrCreateDeviceContext().setDeviceId(str);
            return this;
        }

        public RequestBuilder<T> withDeviceToken(String str) {
            getOrCreateDeviceContext().setDeviceToken(str);
            return this;
        }

        public RequestBuilder<T> withDeviceType(String str) {
            getOrCreateDeviceContext().setDeviceType(str);
            return this;
        }

        public RequestBuilder<T> withEmail(String str) {
            getOrCreateUserContext().setEmail(g.n0(str));
            return this;
        }

        public <IOTC extends IOTContext> RequestBuilder<T> withIotContext(IOTC iotc) {
            this.iotContext = (IOTContextImpl) iotc;
            return this;
        }

        public RequestBuilder<T> withMethod(String str) {
            this.method = str;
            return this;
        }

        public RequestBuilder<T> withModel(String str) {
            getOrCreateDeviceContext().setModel(str);
            return this;
        }

        public RequestBuilder<T> withModule(String str) {
            this.module = str;
            return this;
        }

        public RequestBuilder<T> withOptions(RequestOptions requestOptions) {
            this.options = requestOptions;
            return this;
        }

        public RequestBuilder<T> withParentDeviceId(String str) {
            getOrCreateParentDeviceContext().setDeviceId(str);
            return this;
        }

        public RequestBuilder<T> withParentDeviceType(String str) {
            getOrCreateParentDeviceContext().setDeviceType(str);
            return this;
        }

        public RequestBuilder<T> withParentModel(String str) {
            getOrCreateParentDeviceContext().setModel(str);
            return this;
        }

        public RequestBuilder<T> withRequest(T t10) {
            if (t10 == null) {
                return this;
            }
            this.data = t10;
            this.method = t10.getMethod();
            return this;
        }

        public RequestBuilder<T> withRequestId(String str) {
            this.requestId = str;
            return this;
        }

        public RequestBuilder<T> withResponseHandler(ResponseHandler responseHandler2) {
            this.responseHandler = responseHandler2;
            return this;
        }

        public RequestBuilder<T> withSource(String str) {
            this.source = str;
            return this;
        }

        public RequestBuilder<T> withSourceRegion(String str) {
            this.sourceRegion = str;
            return this;
        }

        public RequestBuilder<T> withTerminalId(String str) {
            getOrCreateUserContext().setTerminalId(str);
            return this;
        }

        public RequestBuilder<T> withTestContext(TestContext testContext2) {
            this.testContext = testContext2;
            return this;
        }

        public RequestBuilder<T> withTimeout(Integer num) {
            this.timeout = num;
            return this;
        }

        public RequestBuilder<T> withTimestamp(Long l10) {
            this.timestamp = l10;
            return this;
        }

        public RequestBuilder<T> withTimezoneId(String str) {
            getOrCreateUserContext().setTimezoneId(str);
            return this;
        }

        public <UC extends UserContext> RequestBuilder<T> withUserContext(UC uc2) {
            getOrCreateIotContext().setUserContext(uc2);
            return this;
        }

        public RequestBuilder<T> withVersion(Integer num) {
            this.version = num;
            return this;
        }
    }

    public static class ResponseBuilder<R> {
        private String correlationId;
        private R data;
        private String debugInfo;
        private String description;
        private Integer errorCode;
        private transient Exception exception;
        private String method;
        private String module;
        private String msg;
        private String raw;
        private IOTRequest request;
        private String requestId;
        private Long responseTime;
        private IOTResponseStatus status;
        private TestContext testContext;
        private Integer version;

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0099, code lost:
            if (r0.getStatus() == null) goto L_0x009b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c6, code lost:
            if (r0.getStatus() == null) goto L_0x009b;
         */
        /* JADX WARNING: Removed duplicated region for block: B:11:0x0075  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x009e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.tplink.apps.network.kasa.base.protocol.IOTResponse<R> build() {
            /*
                r5 = this;
                com.tplink.apps.network.kasa.base.protocol.IOTResponse r0 = new com.tplink.apps.network.kasa.base.protocol.IOTResponse
                r0.<init>()
                com.tplink.apps.network.kasa.base.protocol.IOTRequest r1 = r5.request
                r0.setRequest(r1)
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = r5.status
                r0.setStatus(r1)
                java.lang.Integer r1 = r5.errorCode
                r0.setErrorCode(r1)
                java.lang.String r1 = r5.msg
                r0.setMsg(r1)
                java.lang.String r1 = r5.description
                r0.setDescription(r1)
                R r1 = r5.data
                r0.setData(r1)
                java.lang.String r1 = r5.raw
                r0.setRaw(r1)
                java.lang.Long r1 = r5.responseTime
                r0.setResponseTime(r1)
                java.lang.String r1 = r5.requestId
                r0.setRequestId(r1)
                java.lang.String r1 = r5.correlationId
                r0.setCorrelationId(r1)
                java.lang.String r1 = r5.raw
                r0.setRaw(r1)
                java.lang.Integer r1 = r5.version
                r0.setVersion(r1)
                com.tplink.apps.network.kasa.base.protocol.TestContext r1 = r5.testContext
                r0.setTestContext(r1)
                java.lang.String r1 = r5.method
                r0.setMethod(r1)
                java.lang.String r1 = r5.module
                r0.setModule(r1)
                java.lang.String r1 = r5.debugInfo
                r0.setDebugInfo(r1)
                java.lang.Exception r1 = r5.exception
                if (r1 == 0) goto L_0x00f7
                r0.setException(r1)
                java.lang.Exception r1 = r5.exception
                boolean r2 = r1 instanceof com.tplink.apps.network.kasa.base.exceptions.UnauthorizedException
                if (r2 == 0) goto L_0x0068
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.UNAUTHORIZED
            L_0x0064:
                r0.setStatus(r1)
                goto L_0x006f
            L_0x0068:
                boolean r1 = r1 instanceof com.tplink.apps.network.kasa.base.exceptions.ForbiddenException
                if (r1 == 0) goto L_0x006f
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.FORBIDDEN
                goto L_0x0064
            L_0x006f:
                java.lang.Exception r1 = r5.exception
                boolean r2 = r1 instanceof com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException
                if (r2 == 0) goto L_0x009e
                com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException r1 = (com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException) r1
                java.lang.Integer r2 = r0.getErrorCode()
                if (r2 != 0) goto L_0x0084
                java.lang.Integer r2 = r1.getErrorCode()
                r0.setErrorCode(r2)
            L_0x0084:
                java.lang.String r2 = r0.getMsg()
                boolean r2 = com.tplink.apps.network.kasa.util.g.Z(r2)
                if (r2 == 0) goto L_0x0095
                java.lang.String r1 = r1.getMessage()
                r0.setMsg(r1)
            L_0x0095:
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = r0.getStatus()
                if (r1 != 0) goto L_0x00f7
            L_0x009b:
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.FAILED
                goto L_0x00f4
            L_0x009e:
                boolean r2 = r1 instanceof com.tplink.apps.network.kasa.base.exceptions.IOTException
                if (r2 == 0) goto L_0x00c9
                com.tplink.apps.network.kasa.base.exceptions.IOTException r1 = (com.tplink.apps.network.kasa.base.exceptions.IOTException) r1
                java.lang.Integer r2 = r0.getErrorCode()
                if (r2 != 0) goto L_0x00b1
                java.lang.Integer r2 = r1.getErrorCode()
                r0.setErrorCode(r2)
            L_0x00b1:
                java.lang.String r2 = r0.getMsg()
                boolean r2 = com.tplink.apps.network.kasa.util.g.Z(r2)
                if (r2 == 0) goto L_0x00c2
                java.lang.String r1 = r1.getMessage()
                r0.setMsg(r1)
            L_0x00c2:
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = r0.getStatus()
                if (r1 != 0) goto L_0x00f7
                goto L_0x009b
            L_0x00c9:
                java.lang.String r1 = r0.getMsg()
                boolean r1 = com.tplink.apps.network.kasa.util.g.Z(r1)
                if (r1 == 0) goto L_0x00dc
                java.lang.Exception r1 = r5.exception
                java.lang.String r1 = r1.getMessage()
                r0.setMsg(r1)
            L_0x00dc:
                java.lang.Integer r1 = r0.getErrorCode()
                if (r1 != 0) goto L_0x00ec
                r1 = -99000(0xfffffffffffe7d48, float:NaN)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.setErrorCode(r1)
            L_0x00ec:
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = r0.getStatus()
                if (r1 != 0) goto L_0x00f7
                com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.ERROR
            L_0x00f4:
                r0.setStatus(r1)
            L_0x00f7:
                java.lang.Long r1 = r5.responseTime
                if (r1 != 0) goto L_0x0118
                com.tplink.apps.network.kasa.base.protocol.IOTRequest r1 = r5.request
                java.lang.Long r1 = r1.getTimestamp()
                if (r1 == 0) goto L_0x0118
                long r1 = java.lang.System.currentTimeMillis()
                com.tplink.apps.network.kasa.base.protocol.IOTRequest r3 = r5.request
                java.lang.Long r3 = r3.getTimestamp()
                long r3 = r3.longValue()
                long r1 = r1 - r3
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                r5.responseTime = r1
            L_0x0118:
                java.lang.String r1 = r5.requestId
                boolean r1 = com.tplink.apps.network.kasa.util.g.Z(r1)
                if (r1 == 0) goto L_0x012a
                com.tplink.apps.network.kasa.base.protocol.IOTRequest r1 = r5.request
                if (r1 == 0) goto L_0x012a
                java.lang.String r1 = r1.getRequestId()
                r5.requestId = r1
            L_0x012a:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.protocol.IOTRequest.ResponseBuilder.build():com.tplink.apps.network.kasa.base.protocol.IOTResponse");
        }

        public ResponseBuilder<R> withCorrelationId(String str) {
            this.correlationId = str;
            return this;
        }

        public ResponseBuilder<R> withDebugInfo(String str) {
            this.debugInfo = str;
            return this;
        }

        public ResponseBuilder<R> withDescription(String str) {
            this.description = str;
            return this;
        }

        public ResponseBuilder<R> withErrorCode(Integer num) {
            this.errorCode = num;
            return this;
        }

        public ResponseBuilder<R> withException(Exception exc) {
            this.exception = exc;
            return this;
        }

        public ResponseBuilder<R> withIotRequest(IOTRequest iOTRequest) {
            this.request = iOTRequest;
            this.requestId = iOTRequest.getRequestId();
            this.correlationId = iOTRequest.getCorrelationId();
            this.version = iOTRequest.getVersion();
            return this;
        }

        public ResponseBuilder<R> withMethod(String str) {
            this.method = str;
            return this;
        }

        public ResponseBuilder<R> withModule(String str) {
            this.module = str;
            return this;
        }

        public ResponseBuilder<R> withMsg(String str) {
            this.msg = str;
            return this;
        }

        public ResponseBuilder<R> withRaw(String str) {
            this.raw = str;
            return this;
        }

        public ResponseBuilder<R> withRequestId(String str) {
            this.requestId = str;
            return this;
        }

        public ResponseBuilder<R> withResponse(R r10) {
            this.data = r10;
            return this;
        }

        public ResponseBuilder<R> withResponseTime(Long l10) {
            this.responseTime = l10;
            return this;
        }

        public ResponseBuilder<R> withStatus(IOTResponseStatus iOTResponseStatus) {
            this.status = iOTResponseStatus;
            return this;
        }

        public ResponseBuilder<R> withTestContext(TestContext testContext2) {
            this.testContext = testContext2;
            return this;
        }

        public ResponseBuilder<R> withVersion(Integer num) {
            this.version = num;
            return this;
        }
    }

    public IOTRequest() {
        this.requestId = g.z();
        this.timestamp = Long.valueOf(System.currentTimeMillis());
    }

    public IOTRequest(T t10) {
        this.data = t10;
        if (t10 != null) {
            this.method = t10.getMethod();
        }
        this.requestId = g.z();
        this.timestamp = Long.valueOf(System.currentTimeMillis());
    }

    public IOTRequest(IOTContext iOTContext) {
        this.iotContext = (IOTContextImpl) iOTContext;
        this.timestamp = Long.valueOf(System.currentTimeMillis());
    }

    public IOTRequest(IOTContext iOTContext, T t10) {
        this.iotContext = (IOTContextImpl) iOTContext;
        this.data = t10;
        if (t10 != null) {
            this.method = t10.getMethod();
        }
        this.requestId = g.z();
        this.timestamp = Long.valueOf(System.currentTimeMillis());
    }

    public static <T extends Request> RequestBuilder<T> builder() {
        return new RequestBuilder<>();
    }

    private <R> void cloneCommon(ResponseBuilder<R> responseBuilder) {
        responseBuilder.withIotRequest(this);
        responseBuilder.withRequestId(this.requestId);
        responseBuilder.withCorrelationId(this.correlationId);
        responseBuilder.withMethod(this.method);
        responseBuilder.withModule(this.module);
        responseBuilder.withDebugInfo(this.debugInfo);
        TestContext testContext2 = this.testContext;
        if (testContext2 != null) {
            responseBuilder.withTestContext(testContext2);
        }
    }

    private void cloneCommon(IOTResponse iOTResponse) {
        iOTResponse.setRequestId(this.requestId);
        iOTResponse.setCorrelationId(this.correlationId);
        iOTResponse.setMethod(this.method);
        iOTResponse.setModule(this.module);
        iOTResponse.setDebugInfo(this.debugInfo);
        TestContext testContext2 = this.testContext;
        if (testContext2 != null) {
            iOTResponse.setTestContext(testContext2);
        }
    }

    private DeviceContextImpl getOrCreateDeviceContext() {
        IOTContextImpl orCreateIotContext = getOrCreateIotContext();
        DeviceContextImpl deviceContext = orCreateIotContext.getDeviceContext();
        if (deviceContext != null) {
            return deviceContext;
        }
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        orCreateIotContext.setDeviceContext(deviceContextImpl);
        return deviceContextImpl;
    }

    private IOTContextImpl getOrCreateIotContext() {
        IOTContextImpl iOTContextImpl = this.iotContext;
        if (iOTContextImpl == null) {
            iOTContextImpl = new IOTContextImpl();
        }
        this.iotContext = iOTContextImpl;
        return iOTContextImpl;
    }

    private DeviceContextImpl getOrCreateParentDeviceContext() {
        DeviceContextImpl orCreateDeviceContext = getOrCreateDeviceContext();
        DeviceContextImpl parentDeviceContext = orCreateDeviceContext.getParentDeviceContext();
        if (parentDeviceContext != null) {
            return parentDeviceContext;
        }
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        orCreateDeviceContext.setParentDeviceContext(deviceContextImpl);
        return deviceContextImpl;
    }

    private TestContext getOrCreateTestContext() {
        TestContext testContext2 = this.testContext;
        if (testContext2 == null) {
            testContext2 = new TestContext();
        }
        this.testContext = testContext2;
        return testContext2;
    }

    private UserContextImpl getOrCreateUserContext() {
        IOTContextImpl orCreateIotContext = getOrCreateIotContext();
        UserContextImpl userContext = orCreateIotContext.getUserContext();
        if (userContext != null) {
            return userContext;
        }
        UserContextImpl userContextImpl = new UserContextImpl();
        orCreateIotContext.setUserContext(userContextImpl);
        return userContextImpl;
    }

    /* access modifiers changed from: private */
    public void setDebugInfo(String str) {
        this.debugInfo = str;
    }

    public void addDebugInfo(String str) {
        if (!g.Z(str)) {
            if (this.debugInfo == null) {
                this.debugInfo = str;
                return;
            }
            this.debugInfo += ", " + str;
        }
    }

    public <REQ extends Request> IOTRequest<REQ> clone(REQ req) {
        IOTContextImpl iOTContextImpl = this.iotContext;
        IOTRequest<REQ> iOTRequest = new IOTRequest<>(iOTContextImpl != null ? iOTContextImpl.clone() : null, req);
        iOTRequest.setRequestId(this.requestId);
        iOTRequest.setCorrelationId(this.correlationId);
        iOTRequest.setSource(this.source);
        iOTRequest.setSourceRegion(this.sourceRegion);
        iOTRequest.setRaw(this.raw);
        iOTRequest.setOptions(this.options);
        iOTRequest.setDebugInfo(this.debugInfo);
        iOTRequest.setTestContext(this.testContext);
        if (getTimeout() != null) {
            iOTRequest.setTimeout(getTimeout());
        }
        if (getConnectionId() != null) {
            iOTRequest.setConnectionId(getConnectionId());
        }
        return iOTRequest;
    }

    public <RES extends Response> IOTResponse<RES> clone(int i10, String str) {
        return clone(i10, str, (String) null);
    }

    public <RES extends Response> IOTResponse<RES> clone(int i10, String str, String str2) {
        IOTResponseStatus iOTResponseStatus = IOTResponseStatus.FAILED;
        if (i10 == -20651) {
            iOTResponseStatus = IOTResponseStatus.UNAUTHORIZED;
        } else if (i10 == -99106) {
            iOTResponseStatus = IOTResponseStatus.FORBIDDEN;
        }
        IOTResponse<RES> iOTResponse = new IOTResponse<>(iOTResponseStatus, Integer.valueOf(i10), str);
        cloneCommon((IOTResponse) iOTResponse);
        iOTResponse.setDescription(str2);
        return iOTResponse;
    }

    public <RES extends Response> IOTResponse<RES> clone(IOTResponseStatus iOTResponseStatus, RES res) {
        IOTResponse<RES> iOTResponse = new IOTResponse<>(iOTResponseStatus);
        cloneCommon((IOTResponse) iOTResponse);
        iOTResponse.setData(res);
        return iOTResponse;
    }

    public <RES extends Response> IOTResponse<RES> clone(IOTResponseStatus iOTResponseStatus, Exception exc) {
        IOTResponse<RES> iOTResponse = new IOTResponse<>(exc);
        iOTResponse.setStatus(iOTResponseStatus);
        cloneCommon((IOTResponse) iOTResponse);
        return iOTResponse;
    }

    public <RES extends Response> IOTResponse<RES> clone(IOTResponseStatus iOTResponseStatus, String str) {
        if (iOTResponseStatus != IOTResponseStatus.SUCCESS) {
            return clone(iOTResponseStatus.getCode(), str, (String) null);
        }
        IOTResponse<RES> iOTResponse = new IOTResponse<>();
        cloneCommon((IOTResponse) iOTResponse);
        iOTResponse.setStatus(iOTResponseStatus);
        iOTResponse.setMsg(str);
        return iOTResponse;
    }

    public <RES extends Response> IOTResponse<RES> clone(Exception exc) {
        IOTResponse<RES> iOTResponse = new IOTResponse<>(exc);
        cloneCommon((IOTResponse) iOTResponse);
        return iOTResponse;
    }

    public <REQ extends Request> IOTRequest<REQ> cloneMinimal(REQ req) {
        IOTRequest<REQ> iOTRequest = new IOTRequest<>(req);
        iOTRequest.setRequestId(this.requestId);
        iOTRequest.setCorrelationId(this.correlationId);
        iOTRequest.setTestContext(this.testContext);
        return iOTRequest;
    }

    public <S extends Request> RequestBuilder<S> cloneUsingBuilder() {
        RequestBuilder<S> requestBuilder = new RequestBuilder<>();
        requestBuilder.iotContext(this.iotContext).requestId(this.requestId).responseHandler(this.responseHandler).source(this.source).sourceRegion(this.sourceRegion).timeout(this.timeout).connectionId(this.connectionId).correlationId(this.correlationId).options(this.options).debugInfo(this.debugInfo).testContext(this.testContext);
        return requestBuilder;
    }

    public <R> ResponseBuilder<R> cloneUsingResponseBuilder() {
        ResponseBuilder<R> responseBuilder = new ResponseBuilder<>();
        cloneCommon(responseBuilder);
        return responseBuilder;
    }

    public String getConnectionId() {
        return this.connectionId;
    }

    public String getCorrelationId() {
        return this.correlationId;
    }

    public T getData() {
        return this.data;
    }

    public String getDebugInfo() {
        return this.debugInfo;
    }

    public IOTContextImpl getIotContext() {
        return this.iotContext;
    }

    public String getMethod() {
        return this.method;
    }

    public String getModule() {
        return this.module;
    }

    public RequestOptions getOptions() {
        return this.options;
    }

    public String getRaw() {
        return this.raw;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public ResponseHandler getResponseHandler() {
        return this.responseHandler;
    }

    public Boolean getSkipRedirection() {
        return this.skipRedirection;
    }

    public String getSource() {
        return this.source;
    }

    public String getSourceRegion() {
        return this.sourceRegion;
    }

    public TestContext getTestContext() {
        return this.testContext;
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public Integer getVersion() {
        return this.version;
    }

    public boolean hasAccountRegion() {
        IOTContextImpl iOTContextImpl = this.iotContext;
        if (iOTContextImpl == null || iOTContextImpl.getUserContext() == null) {
            return false;
        }
        return !g.Z(this.iotContext.getUserContext().getRegion());
    }

    public <R> ResponseBuilder<R> responseBuilder() {
        return new ResponseBuilder().withIotRequest(this);
    }

    public void setAccountId(Long l10) {
        getOrCreateUserContext().setAccountId(l10);
    }

    public void setAccountRegion(String str) {
        getOrCreateUserContext().setRegion(str);
    }

    public void setAccountToken(String str) {
        getOrCreateUserContext().setAccountToken(str);
    }

    public void setActorContext(ActorContext actorContext) {
        getOrCreateIotContext().setActorContext(actorContext);
    }

    public void setConnectionId(String str) {
        this.connectionId = str;
    }

    public void setCorrelationId(String str) {
        this.correlationId = str;
    }

    public void setData(T t10) {
        if (t10 != null) {
            this.data = t10;
            this.method = t10.getMethod();
        }
    }

    public void setDeviceContext(DeviceContext deviceContext) {
        getOrCreateIotContext().setDeviceContext(deviceContext);
    }

    public void setDeviceId(String str) {
        getOrCreateDeviceContext().setDeviceId(str);
    }

    public void setDeviceToken(String str) {
        getOrCreateDeviceContext().setDeviceToken(str);
    }

    public void setEmail(String str) {
        getOrCreateUserContext().setEmail(g.n0(str));
    }

    public void setIotContext(IOTContext iOTContext) {
        this.iotContext = (IOTContextImpl) iOTContext;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public void setOptions(RequestOptions requestOptions) {
        this.options = requestOptions;
    }

    public void setParentDeviceToken(String str) {
        getOrCreateParentDeviceContext().setDeviceToken(str);
    }

    public void setProfileId(String str) {
        getOrCreateUserContext().setProfileId(str);
    }

    public void setRaw(String str) {
        this.raw = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setResponseHandler(ResponseHandler responseHandler2) {
        this.responseHandler = responseHandler2;
    }

    public void setSkipRedirection(Boolean bool) {
        this.skipRedirection = bool;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setSourceRegion(String str) {
        this.sourceRegion = str;
    }

    public void setTerminalId(String str) {
        getOrCreateUserContext().setTerminalId(str);
    }

    public void setTestContext(TestContext testContext2) {
        this.testContext = testContext2;
    }

    public void setTimeout(Integer num) {
        this.timeout = num;
    }

    public void setTimestamp(Long l10) {
        this.timestamp = l10;
    }

    public void setVersion(Integer num) {
        this.version = num;
    }

    public void setWhitelistRoles(Set<String> set) {
        getOrCreateUserContext().setWhitelistRoles(set);
    }

    public void setWhitelistStatus(Integer num) {
        getOrCreateUserContext().setWhitelistStatus(num);
    }

    public String toJSON() {
        return new d().d().z(this);
    }

    public k toJsonObject() {
        return new l().c(toJSON()).t();
    }
}
