package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.util.List;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final String f9237a;

    /* renamed from: b  reason: collision with root package name */
    private final String f9238b;

    /* renamed from: c  reason: collision with root package name */
    private final String f9239c;

    /* renamed from: d  reason: collision with root package name */
    private final List<List<byte[]>> f9240d;

    /* renamed from: e  reason: collision with root package name */
    private final int f9241e;

    /* renamed from: f  reason: collision with root package name */
    private final String f9242f;

    public f(@NonNull String str, @NonNull String str2, @NonNull String str3, @ArrayRes int i10) {
        this.f9237a = (String) r.l(str);
        this.f9238b = (String) r.l(str2);
        this.f9239c = (String) r.l(str3);
        this.f9240d = null;
        r.a(i10 != 0);
        this.f9241e = i10;
        this.f9242f = a(str, str2, str3);
    }

    public f(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        this.f9237a = (String) r.l(str);
        this.f9238b = (String) r.l(str2);
        this.f9239c = (String) r.l(str3);
        this.f9240d = (List) r.l(list);
        this.f9241e = 0;
        this.f9242f = a(str, str2, str3);
    }

    private String a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    @Nullable
    public List<List<byte[]>> b() {
        return this.f9240d;
    }

    @ArrayRes
    public int c() {
        return this.f9241e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String d() {
        return this.f9242f;
    }

    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public String e() {
        return this.f9242f;
    }

    @NonNull
    public String f() {
        return this.f9237a;
    }

    @NonNull
    public String g() {
        return this.f9238b;
    }

    @NonNull
    public String h() {
        return this.f9239c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f9237a + ", mProviderPackage: " + this.f9238b + ", mQuery: " + this.f9239c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f9240d.size(); i10++) {
            sb2.append(" [");
            List list = this.f9240d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f9241e);
        return sb2.toString();
    }
}
