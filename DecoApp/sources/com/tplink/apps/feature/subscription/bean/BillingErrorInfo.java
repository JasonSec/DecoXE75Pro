package com.tplink.apps.feature.subscription.bean;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import rd.b;

public class BillingErrorInfo {

    /* renamed from: a  reason: collision with root package name */
    private String f43006a;

    /* renamed from: b  reason: collision with root package name */
    private String f43007b;

    /* renamed from: c  reason: collision with root package name */
    private String f43008c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorPage {
        public static final String ACKNOWLEDGEMENT_ERROR = "AcknowledgementError";
        public static final String UPDATE_SUBSCRIPTION = "UpdateSubscription";
        public static final String VERIFY_RECEIPT = "VerifyReceipt";
    }

    public BillingErrorInfo() {
    }

    public BillingErrorInfo(String str, String str2, String str3) {
        this.f43006a = str;
        this.f43007b = str2;
        this.f43008c = str3;
    }

    public String a() {
        return this.f43008c;
    }

    public String b() {
        return this.f43007b;
    }

    public String c() {
        return this.f43006a;
    }

    public void d(String str) {
        this.f43008c = str;
    }

    public void e(String str) {
        this.f43007b = str;
    }

    public void f(String str) {
        this.f43006a = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
