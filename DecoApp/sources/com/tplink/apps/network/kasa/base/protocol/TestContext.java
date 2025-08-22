package com.tplink.apps.network.kasa.base.protocol;

import com.tplink.apps.network.kasa.base.security.TokenType;
import com.tplink.apps.network.kasa.base.security.b;
import com.tplink.apps.network.kasa.base.security.c;

public class TestContext {
    private b credentials;
    private TokenType identifiedTokenType;
    private String method;
    private String mockId;
    private String module;
    private String testId;
    private String testSuiteId;

    public static final class TestContextBuilder {
        private b credentials;
        private TokenType identifiedTokenType;
        private String method;
        private String mockId;
        private String module;
        private String testId;
        private String testSuiteId;

        private TestContextBuilder() {
        }

        public static TestContextBuilder aTestContext() {
            return new TestContextBuilder();
        }

        public TestContext build() {
            TestContext testContext = new TestContext();
            testContext.setTestSuiteId(this.testSuiteId);
            testContext.setTestId(this.testId);
            testContext.setModule(this.module);
            testContext.setMethod(this.method);
            testContext.setMockId(this.mockId);
            testContext.setIdentifiedTokenType(this.identifiedTokenType);
            testContext.setCredentials(this.credentials);
            return testContext;
        }

        public TestContextBuilder credentials(b bVar) {
            this.credentials = bVar;
            return this;
        }

        public TestContextBuilder identifiedTokenType(TokenType tokenType) {
            this.identifiedTokenType = tokenType;
            return this;
        }

        public TestContextBuilder method(String str) {
            this.method = str;
            return this;
        }

        public TestContextBuilder mockId(String str) {
            this.mockId = str;
            return this;
        }

        public TestContextBuilder module(String str) {
            this.module = str;
            return this;
        }

        public TestContextBuilder testId(String str) {
            this.testId = str;
            return this;
        }

        public TestContextBuilder testSuiteId(String str) {
            this.testSuiteId = str;
            return this;
        }
    }

    public static TestContextBuilder builder() {
        return new TestContextBuilder();
    }

    public TestContextBuilder cloneUsingBuilder() {
        return builder().testSuiteId(this.testSuiteId).testId(this.testId).module(this.module).method(this.method).mockId(this.mockId).identifiedTokenType(this.identifiedTokenType).credentials(this.credentials);
    }

    public b getCredentials() {
        return this.credentials;
    }

    public TokenType getIdentifiedTokenType() {
        return this.identifiedTokenType;
    }

    public String getMethod() {
        return this.method;
    }

    public String getMockId() {
        return this.mockId;
    }

    public String getModule() {
        return this.module;
    }

    public String getTestId() {
        return this.testId;
    }

    public String getTestSuiteId() {
        return this.testSuiteId;
    }

    public void setAdminCredentials(c cVar) {
        if (this.credentials == null) {
            this.credentials = new b();
        }
        this.credentials.e(cVar);
    }

    public void setClientCredentials(c cVar) {
        if (this.credentials == null) {
            this.credentials = new b();
        }
        this.credentials.f(cVar);
    }

    public void setCredentials(b bVar) {
        this.credentials = bVar;
    }

    public void setCustomerCredentials(c cVar) {
        if (this.credentials == null) {
            this.credentials = new b();
        }
        this.credentials.g(cVar);
    }

    public void setIdentifiedTokenType(TokenType tokenType) {
        this.identifiedTokenType = tokenType;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setMockId(String str) {
        this.mockId = str;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public void setTestId(String str) {
        this.testId = str;
    }

    public void setTestSuiteId(String str) {
        this.testSuiteId = str;
    }
}
