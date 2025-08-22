package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class InAppMessageResult {

    /* renamed from: a  reason: collision with root package name */
    private final int f18152a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f18153b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface InAppMessageResponseCode {
        public static final int NO_ACTION_NEEDED = 0;
        public static final int SUBSCRIPTION_STATUS_UPDATED = 1;
    }

    public InAppMessageResult(int i10, @Nullable String str) {
        this.f18152a = i10;
        this.f18153b = str;
    }

    @Nullable
    public String a() {
        return this.f18153b;
    }

    public int b() {
        return this.f18152a;
    }
}
