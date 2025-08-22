package com.tplink.tpm5.util.glide;

import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.model.i;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u000b\u0018\u0000 \u00032\u00020\u0001:\u0001%B\u001d\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b#\u0010$J\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u001c\u0010\u001a\u001a\u00020\u00028B@\u0002X\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u001b8B@\u0002X\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u0011\u0010\u001dR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0011\u0010\"\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010!¨\u0006&"}, d2 = {"Lcom/tplink/tpm5/util/glide/f;", "Lcom/bumptech/glide/load/c;", "", "h", "", "d", "toString", "Ljava/security/MessageDigest;", "messageDigest", "Lkotlin/d1;", "b", "", "other", "", "equals", "", "hashCode", "c", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "stringUrl", "Lcom/bumptech/glide/load/model/i;", "Lcom/bumptech/glide/load/model/i;", "headers", "e", "safeStringUrl", "", "[B", "()[B", "cacheKeyBytes", "g", "I", "()Z", "isHandleLegal", "<init>", "(Ljava/lang/String;Lcom/bumptech/glide/load/model/i;)V", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class f implements c {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f79489h = new a((u) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f79490i = "@#&=*+-_.,:!?()/~'%;$";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f79491c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final i f79492d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private String f79493e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private volatile byte[] f79494f;

    /* renamed from: g  reason: collision with root package name */
    private int f79495g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/util/glide/f$a;", "", "", "ALLOWED_URI_CHARS", "Ljava/lang/String;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public f(@NotNull String str) {
        this(str, (i) null, 2, (u) null);
        f0.p(str, "stringUrl");
    }

    @JvmOverloads
    public f(@NotNull String str, @Nullable i iVar) {
        f0.p(str, "stringUrl");
        this.f79491c = str;
        this.f79493e = "";
        if (iVar == null) {
            iVar = i.f19152b;
            f0.o(iVar, "DEFAULT");
        }
        this.f79492d = iVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(String str, i iVar, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? i.f19152b : iVar);
    }

    private final byte[] c() {
        if (this.f79494f == null) {
            String str = this.f79491c;
            Charset charset = c.f18634b;
            f0.o(charset, "CHARSET");
            byte[] bytes = str.getBytes(charset);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            this.f79494f = bytes;
        }
        return this.f79494f;
    }

    private final String e() {
        if (TextUtils.isEmpty(this.f79493e)) {
            String encode = Uri.encode(this.f79491c, f79490i);
            f0.o(encode, "encode(stringUrl, ALLOWED_URI_CHARS)");
            this.f79493e = encode;
        }
        return this.f79493e;
    }

    public void b(@NotNull MessageDigest messageDigest) {
        f0.p(messageDigest, "messageDigest");
        byte[] c10 = c();
        if (c10 != null) {
            messageDigest.update(c10);
        }
    }

    @NotNull
    public final Map<String, String> d() {
        Map<String, String> a10 = this.f79492d.a();
        f0.o(a10, "headers.headers");
        return a10;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return f0.g(this.f79491c, fVar.f79491c) && f0.g(this.f79492d, fVar.f79492d);
    }

    @NotNull
    public final String f() {
        return this.f79491c;
    }

    public final boolean g() {
        if (!TextUtils.isEmpty(this.f79491c)) {
            return u.u2(this.f79491c, "http://", false, 2, (Object) null) || u.u2(this.f79491c, "https://", false, 2, (Object) null);
        }
        return false;
    }

    @NotNull
    public final String h() {
        return e();
    }

    public int hashCode() {
        if (this.f79495g == 0) {
            int hashCode = this.f79491c.hashCode();
            this.f79495g = hashCode;
            this.f79495g = (hashCode * 31) + this.f79492d.hashCode();
        }
        return this.f79495g;
    }

    @NotNull
    public String toString() {
        return this.f79491c;
    }
}
