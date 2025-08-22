package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

final class d extends j {

    /* renamed from: a  reason: collision with root package name */
    private final List<l> f21018a;

    d(List<l> list) {
        if (list != null) {
            this.f21018a = list;
            return;
        }
        throw new NullPointerException("Null logRequests");
    }

    @NonNull
    @Encodable.Field(name = "logRequest")
    public List<l> c() {
        return this.f21018a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f21018a.equals(((j) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f21018a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f21018a + "}";
    }
}
