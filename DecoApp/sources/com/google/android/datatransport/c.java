package com.google.android.datatransport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final String f20910a;

    private c(@NonNull String str) {
        if (str != null) {
            this.f20910a = str;
            return;
        }
        throw new NullPointerException("name is null");
    }

    public static c b(@NonNull String str) {
        return new c(str);
    }

    public String a() {
        return this.f20910a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f20910a.equals(((c) obj).f20910a);
    }

    public int hashCode() {
        return this.f20910a.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.f20910a + "\"}";
    }
}
