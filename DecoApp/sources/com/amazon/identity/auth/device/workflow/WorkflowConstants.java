package com.amazon.identity.auth.device.workflow;

public final class WorkflowConstants {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17985a = "com.amazon.identity.auth.device.workflow";

    /* renamed from: b  reason: collision with root package name */
    public static final int f17986b = 0;

    public enum API {
        RESPONSE_URL("com.amazon.identity.auth.device.workflow.responseUrl"),
        CANCELLATION_CODE("com.amazon.identity.auth.device.workflow.cancellationCode"),
        CANCELLATION_DESCRIPTION("com.amazon.identity.auth.device.workflow.cancellationDescription");
        
        public final String val;

        private API(String str) {
            this.val = str;
        }
    }

    public enum OPTION {
        MINIMUM_TOKEN_LIFETIME("com.amazon.identity.auth.device.workflow.minTokenLifetime");
        
        public final String val;

        private OPTION(String str) {
            this.val = str;
        }
    }
}
