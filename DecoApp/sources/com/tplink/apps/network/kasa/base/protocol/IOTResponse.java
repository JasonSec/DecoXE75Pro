package com.tplink.apps.network.kasa.base.protocol;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.network.kasa.base.common.schema.Attributes;
import com.tplink.apps.network.kasa.base.common.schema.Ignore;
import com.tplink.apps.network.kasa.base.response.IOTRedirectResponseStatus;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;

public class IOTResponse<T> {
    private String correlationId;
    private T data;
    private transient String debugInfo;
    private String description;
    @SerializedName("code")
    @Attributes(name = "code")
    private Integer errorCode;
    @Ignore
    private transient Exception exception;
    private String method;
    private String module;
    @Attributes(required = false)
    private String msg;
    @Ignore
    private String raw;
    @Ignore
    private IOTRedirectResponseStatus redirectResponseStatus;
    @Ignore
    private String redirectToRegion;
    private String region;
    @Ignore
    private IOTRequest request;
    private String requestId;
    @Ignore
    private Long responseTime;
    private IOTResponseStatus status;
    private Integer statusCode;
    private TestContext testContext;
    private Integer version;

    public static final class IOTResponseBuilder<T> {
        private String correlationId;
        private T data;
        private String description;
        private Integer errorCode;
        private transient Exception exception;
        private String msg;
        private String raw;
        private IOTRedirectResponseStatus redirectResponseStatus;
        private String redirectToRegion;
        private IOTRequest request;
        private String requestId;
        private Long responseTime;
        private IOTResponseStatus status;
        private transient Integer statusCode;
        private TestContext testContext;
        private Integer version;

        private IOTResponseBuilder() {
        }

        public static IOTResponseBuilder anIOTResponse() {
            return new IOTResponseBuilder();
        }

        public IOTResponse build() {
            IOTResponse iOTResponse;
            Exception exc = this.exception;
            if (exc == null) {
                iOTResponse = new IOTResponse();
            }
            iOTResponse.setRequest(this.request);
            iOTResponse.setStatus(this.status);
            iOTResponse.setErrorCode(this.errorCode);
            iOTResponse.setStatusCode(this.statusCode);
            iOTResponse.setMsg(this.msg);
            iOTResponse.setDescription(this.description);
            iOTResponse.setException(this.exception);
            iOTResponse.setData(this.data);
            iOTResponse.setRaw(this.raw);
            iOTResponse.setResponseTime(this.responseTime);
            iOTResponse.setRequestId(this.requestId);
            iOTResponse.setCorrelationId(this.correlationId);
            iOTResponse.setVersion(this.version);
            iOTResponse.setRedirectResponseStatus(this.redirectResponseStatus);
            iOTResponse.setRedirectToRegion(this.redirectToRegion);
            iOTResponse.setTestContext(this.testContext);
            return iOTResponse;
        }

        public IOTResponseBuilder correlationId(String str) {
            this.correlationId = str;
            return this;
        }

        public IOTResponseBuilder data(T t10) {
            this.data = t10;
            return this;
        }

        public IOTResponseBuilder description(String str) {
            this.description = str;
            return this;
        }

        public IOTResponseBuilder errorCode(Integer num) {
            this.errorCode = num;
            return this;
        }

        public IOTResponseBuilder exception(Exception exc) {
            this.exception = exc;
            return this;
        }

        public IOTResponseBuilder msg(String str) {
            this.msg = str;
            return this;
        }

        public IOTResponseBuilder raw(String str) {
            this.raw = str;
            return this;
        }

        public IOTResponseBuilder redirectResponseStatus(IOTRedirectResponseStatus iOTRedirectResponseStatus) {
            this.redirectResponseStatus = iOTRedirectResponseStatus;
            return this;
        }

        public IOTResponseBuilder redirectToRegion(String str) {
            this.redirectToRegion = str;
            return this;
        }

        public IOTResponseBuilder request(IOTRequest iOTRequest) {
            this.request = iOTRequest;
            return this;
        }

        public IOTResponseBuilder requestId(String str) {
            this.requestId = str;
            return this;
        }

        public IOTResponseBuilder responseTime(Long l10) {
            this.responseTime = l10;
            return this;
        }

        public IOTResponseBuilder status(IOTResponseStatus iOTResponseStatus) {
            this.status = iOTResponseStatus;
            return this;
        }

        public IOTResponseBuilder statusCode(Integer num) {
            this.statusCode = num;
            return this;
        }

        public IOTResponseBuilder testContext(TestContext testContext2) {
            this.testContext = testContext2;
            return this;
        }

        public IOTResponseBuilder version(Integer num) {
            this.version = num;
            return this;
        }
    }

    public IOTResponse() {
    }

    public IOTResponse(IOTResponseStatus iOTResponseStatus, Exception exc) {
        this(exc);
        this.status = iOTResponseStatus;
    }

    public IOTResponse(IOTResponseStatus iOTResponseStatus, Integer num, String str) {
        this.status = iOTResponseStatus;
        this.errorCode = num;
        this.msg = str;
    }

    public IOTResponse(IOTResponseStatus iOTResponseStatus, T t10) {
        this.status = iOTResponseStatus;
        this.data = t10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x007c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public IOTResponse(java.lang.Exception r6) {
        /*
            r5 = this;
            r5.<init>()
            com.tplink.apps.network.kasa.base.response.IOTResponseStatus r0 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.ERROR
            r5.status = r0
            r5.exception = r6
            if (r6 == 0) goto L_0x008b
            java.lang.String r0 = r6.getMessage()
            r5.msg = r0
            boolean r0 = r6 instanceof com.tplink.apps.network.kasa.base.exceptions.IOTException
            if (r0 != 0) goto L_0x003d
            boolean r1 = r6 instanceof com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException
            if (r1 == 0) goto L_0x001a
            goto L_0x003d
        L_0x001a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getCanonicalName()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.String r6 = r6.getMessage()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.msg = r6
            goto L_0x008b
        L_0x003d:
            boolean r1 = r6 instanceof com.tplink.apps.network.kasa.base.exceptions.UnauthorizedException
            if (r1 == 0) goto L_0x0046
        L_0x0041:
            com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.UNAUTHORIZED
        L_0x0043:
            r5.status = r1
            goto L_0x006d
        L_0x0046:
            boolean r1 = r6 instanceof com.tplink.apps.network.kasa.base.exceptions.ForbiddenException
            if (r1 == 0) goto L_0x004d
        L_0x004a:
            com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.FORBIDDEN
            goto L_0x0043
        L_0x004d:
            r1 = 1
            int[] r2 = new int[r1]
            r3 = -99106(0xfffffffffffe7cde, float:NaN)
            r4 = 0
            r2[r4] = r3
            boolean r2 = com.tplink.apps.network.kasa.util.d.w0(r6, r2)
            if (r2 == 0) goto L_0x005d
            goto L_0x004a
        L_0x005d:
            int[] r1 = new int[r1]
            r2 = -20651(0xffffffffffffaf55, float:NaN)
            r1[r4] = r2
            boolean r1 = com.tplink.apps.network.kasa.util.d.w0(r6, r1)
            if (r1 == 0) goto L_0x006a
            goto L_0x0041
        L_0x006a:
            com.tplink.apps.network.kasa.base.response.IOTResponseStatus r1 = com.tplink.apps.network.kasa.base.response.IOTResponseStatus.FAILED
            goto L_0x0043
        L_0x006d:
            if (r0 == 0) goto L_0x007c
            com.tplink.apps.network.kasa.base.exceptions.IOTException r6 = (com.tplink.apps.network.kasa.base.exceptions.IOTException) r6
            java.lang.Integer r0 = r6.getErrorCode()
            if (r0 == 0) goto L_0x008b
            java.lang.Integer r6 = r6.getErrorCode()
            goto L_0x0088
        L_0x007c:
            com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException r6 = (com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException) r6
            java.lang.Integer r0 = r6.getErrorCode()
            if (r0 == 0) goto L_0x008b
            java.lang.Integer r6 = r6.getErrorCode()
        L_0x0088:
            r5.setErrorCode(r6)
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.protocol.IOTResponse.<init>(java.lang.Exception):void");
    }

    public IOTResponse(T t10) {
        if (t10 instanceof IOTResponseStatus) {
            this.status = (IOTResponseStatus) t10;
            return;
        }
        this.status = IOTResponseStatus.SUCCESS;
        this.data = t10;
    }

    public static IOTResponseBuilder builder() {
        return new IOTResponseBuilder();
    }

    public IOTResponse get() {
        return this;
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

    public String getDescription() {
        return this.description;
    }

    public Integer getErrorCode() {
        return this.errorCode;
    }

    public Exception getException() {
        return this.exception;
    }

    public String getMethod() {
        return this.method;
    }

    public String getModule() {
        return this.module;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getRaw() {
        return this.raw;
    }

    public IOTRedirectResponseStatus getRedirectResponseStatus() {
        return this.redirectResponseStatus;
    }

    public String getRedirectToRegion() {
        return this.redirectToRegion;
    }

    public String getRegion() {
        return this.region;
    }

    public IOTRequest getRequest() {
        return this.request;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public Long getResponseTime() {
        return this.responseTime;
    }

    public IOTResponseStatus getStatus() {
        return this.status;
    }

    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TestContext getTestContext() {
        return this.testContext;
    }

    public Integer getVersion() {
        return this.version;
    }

    public void setCorrelationId(String str) {
        this.correlationId = str;
    }

    public void setData(T t10) {
        this.data = t10;
    }

    public void setDebugInfo(String str) {
        this.debugInfo = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setErrorCode(Integer num) {
        this.errorCode = num;
    }

    public void setException(Exception exc) {
        this.exception = exc;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setRaw(String str) {
        this.raw = str;
    }

    public void setRedirectResponseStatus(IOTRedirectResponseStatus iOTRedirectResponseStatus) {
        this.redirectResponseStatus = iOTRedirectResponseStatus;
    }

    public void setRedirectToRegion(String str) {
        this.redirectToRegion = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setRequest(IOTRequest iOTRequest) {
        this.request = iOTRequest;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setResponseTime(Long l10) {
        this.responseTime = l10;
    }

    public void setStatus(IOTResponseStatus iOTResponseStatus) {
        this.status = iOTResponseStatus;
    }

    public void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public void setTestContext(TestContext testContext2) {
        this.testContext = testContext2;
    }

    public void setVersion(Integer num) {
        this.version = num;
    }
}
