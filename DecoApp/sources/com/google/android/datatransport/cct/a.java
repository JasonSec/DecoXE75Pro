package com.google.android.datatransport.cct;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.c;
import com.google.android.datatransport.runtime.h;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

public final class a implements h {

    /* renamed from: c  reason: collision with root package name */
    static final String f20911c = "cct";

    /* renamed from: d  reason: collision with root package name */
    static final String f20912d;

    /* renamed from: e  reason: collision with root package name */
    static final String f20913e;

    /* renamed from: f  reason: collision with root package name */
    private static final String f20914f;

    /* renamed from: g  reason: collision with root package name */
    private static final String f20915g = "1$";

    /* renamed from: h  reason: collision with root package name */
    private static final String f20916h = "\\";

    /* renamed from: i  reason: collision with root package name */
    private static final Set<c> f20917i = Collections.unmodifiableSet(new HashSet(Arrays.asList(new c[]{c.b("proto"), c.b("json")})));

    /* renamed from: j  reason: collision with root package name */
    public static final a f20918j;

    /* renamed from: k  reason: collision with root package name */
    public static final a f20919k;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f20920a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f20921b;

    static {
        String a10 = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f20912d = a10;
        String a11 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f20913e = a11;
        String a12 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f20914f = a12;
        f20918j = new a(a10, (String) null);
        f20919k = new a(a11, a12);
    }

    public a(@NonNull String str, @Nullable String str2) {
        this.f20920a = str;
        this.f20921b = str2;
    }

    @NonNull
    static String c(@NonNull byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }

    @NonNull
    static byte[] d(@NonNull String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }

    @NonNull
    public static a e(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (str.startsWith(f20915g)) {
            String[] split = str.substring(2).split(Pattern.quote(f20916h), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new a(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    public Set<c> a() {
        return f20917i;
    }

    @Nullable
    public byte[] b() {
        String str = this.f20921b;
        if (str == null && this.f20920a == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = f20915g;
        objArr[1] = this.f20920a;
        objArr[2] = f20916h;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName("UTF-8"));
    }

    @Nullable
    public String f() {
        return this.f20921b;
    }

    @NonNull
    public String g() {
        return this.f20920a;
    }

    @Nullable
    public byte[] getExtras() {
        return b();
    }

    @NonNull
    public String getName() {
        return f20911c;
    }
}
