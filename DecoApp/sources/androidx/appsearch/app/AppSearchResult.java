package androidx.appsearch.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.core.util.m;
import androidx.core.util.r;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kl.a;

public final class AppSearchResult<ValueType> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f1715d = "AppSearchResult";

    /* renamed from: e  reason: collision with root package name */
    public static final int f1716e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f1717f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f1718g = 2;

    /* renamed from: h  reason: collision with root package name */
    public static final int f1719h = 3;

    /* renamed from: i  reason: collision with root package name */
    public static final int f1720i = 4;

    /* renamed from: j  reason: collision with root package name */
    public static final int f1721j = 5;

    /* renamed from: k  reason: collision with root package name */
    public static final int f1722k = 6;

    /* renamed from: l  reason: collision with root package name */
    public static final int f1723l = 7;

    /* renamed from: m  reason: collision with root package name */
    public static final int f1724m = 8;

    /* renamed from: a  reason: collision with root package name */
    private final int f1725a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final ValueType f1726b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f1727c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResultCode {
    }

    private AppSearchResult(int i10, @Nullable ValueType valuetype, @Nullable String str) {
        this.f1725a = i10;
        this.f1726b = valuetype;
        this.f1727c = str;
    }

    @NonNull
    public static <ValueType> AppSearchResult<ValueType> e(int i10, @Nullable String str) {
        return new AppSearchResult<>(i10, (Object) null, str);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static <ValueType> AppSearchResult<ValueType> f(@NonNull AppSearchResult<?> appSearchResult) {
        r.o(!appSearchResult.d(), "Cannot convert a success result to a failed result");
        return e(appSearchResult.b(), appSearchResult.a());
    }

    @NonNull
    public static <ValueType> AppSearchResult<ValueType> g(@Nullable ValueType valuetype) {
        return new AppSearchResult<>(0, valuetype, (String) null);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static <ValueType> AppSearchResult<ValueType> h(@NonNull Throwable th2) {
        boolean z10 = th2 instanceof AppSearchException;
        if (!z10 || ((AppSearchException) th2).getResultCode() != 6) {
            Log.d(f1715d, "Converting throwable to failed result.", th2);
        } else {
            Log.v(f1715d, "Converting throwable to failed result: " + th2);
        }
        if (z10) {
            return ((AppSearchException) th2).toAppSearchResult();
        }
        String simpleName = th2.getClass().getSimpleName();
        int i10 = ((th2 instanceof IllegalStateException) || (th2 instanceof NullPointerException)) ? 2 : th2 instanceof IllegalArgumentException ? 3 : th2 instanceof IOException ? 4 : th2 instanceof SecurityException ? 8 : 1;
        return e(i10, simpleName + a.f87086c + th2.getMessage());
    }

    @Nullable
    public String a() {
        return this.f1727c;
    }

    public int b() {
        return this.f1725a;
    }

    @Nullable
    public ValueType c() {
        if (d()) {
            return this.f1726b;
        }
        throw new IllegalStateException("AppSearchResult is a failure: " + this);
    }

    public boolean d() {
        return b() == 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppSearchResult)) {
            return false;
        }
        AppSearchResult appSearchResult = (AppSearchResult) obj;
        return this.f1725a == appSearchResult.f1725a && m.a(this.f1726b, appSearchResult.f1726b) && m.a(this.f1727c, appSearchResult.f1727c);
    }

    public int hashCode() {
        return m.b(Integer.valueOf(this.f1725a), this.f1726b, this.f1727c);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2;
        if (d()) {
            sb2 = new StringBuilder();
            sb2.append("[SUCCESS]: ");
            sb2.append(this.f1726b);
        } else {
            sb2 = new StringBuilder();
            sb2.append("[FAILURE(");
            sb2.append(this.f1725a);
            sb2.append(")]: ");
            sb2.append(this.f1727c);
        }
        return sb2.toString();
    }
}
