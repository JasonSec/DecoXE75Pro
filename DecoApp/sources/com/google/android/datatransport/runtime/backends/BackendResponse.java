package com.google.android.datatransport.runtime.backends;

import com.google.auto.value.AutoValue;

@AutoValue
public abstract class BackendResponse {

    public enum Status {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public static BackendResponse a() {
        return new b(Status.FATAL_ERROR, -1);
    }

    public static BackendResponse d() {
        return new b(Status.INVALID_PAYLOAD, -1);
    }

    public static BackendResponse e(long j10) {
        return new b(Status.OK, j10);
    }

    public static BackendResponse f() {
        return new b(Status.TRANSIENT_ERROR, -1);
    }

    public abstract long b();

    public abstract Status c();
}
