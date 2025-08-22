package com.google.mlkit.vision.barcode.common;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.List;

public class Barcode {
    public static final int A = 8;
    public static final int B = 9;
    public static final int C = 10;
    public static final int D = 11;
    public static final int E = 12;

    /* renamed from: d  reason: collision with root package name */
    public static final int f26523d = -1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f26524e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f26525f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f26526g = 2;

    /* renamed from: h  reason: collision with root package name */
    public static final int f26527h = 4;

    /* renamed from: i  reason: collision with root package name */
    public static final int f26528i = 8;

    /* renamed from: j  reason: collision with root package name */
    public static final int f26529j = 16;

    /* renamed from: k  reason: collision with root package name */
    public static final int f26530k = 32;

    /* renamed from: l  reason: collision with root package name */
    public static final int f26531l = 64;

    /* renamed from: m  reason: collision with root package name */
    public static final int f26532m = 128;

    /* renamed from: n  reason: collision with root package name */
    public static final int f26533n = 256;

    /* renamed from: o  reason: collision with root package name */
    public static final int f26534o = 512;

    /* renamed from: p  reason: collision with root package name */
    public static final int f26535p = 1024;

    /* renamed from: q  reason: collision with root package name */
    public static final int f26536q = 2048;

    /* renamed from: r  reason: collision with root package name */
    public static final int f26537r = 4096;

    /* renamed from: s  reason: collision with root package name */
    public static final int f26538s = 0;

    /* renamed from: t  reason: collision with root package name */
    public static final int f26539t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f26540u = 2;

    /* renamed from: v  reason: collision with root package name */
    public static final int f26541v = 3;

    /* renamed from: w  reason: collision with root package name */
    public static final int f26542w = 4;

    /* renamed from: x  reason: collision with root package name */
    public static final int f26543x = 5;

    /* renamed from: y  reason: collision with root package name */
    public static final int f26544y = 6;

    /* renamed from: z  reason: collision with root package name */
    public static final int f26545z = 7;

    /* renamed from: a  reason: collision with root package name */
    private final m3.a f26546a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Rect f26547b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Point[] f26548c;

    public static class Address {

        /* renamed from: c  reason: collision with root package name */
        public static final int f26549c = 0;

        /* renamed from: d  reason: collision with root package name */
        public static final int f26550d = 1;

        /* renamed from: e  reason: collision with root package name */
        public static final int f26551e = 2;

        /* renamed from: a  reason: collision with root package name */
        private final int f26552a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f26553b;

        @Retention(RetentionPolicy.CLASS)
        public @interface AddressType {
        }

        @KeepForSdk
        public Address(int i10, @NonNull String[] strArr) {
            this.f26552a = i10;
            this.f26553b = strArr;
        }

        @NonNull
        public String[] a() {
            return this.f26553b;
        }

        @AddressType
        public int b() {
            return this.f26552a;
        }
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface BarcodeFormat {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface BarcodeValueType {
    }

    public static class Email {

        /* renamed from: e  reason: collision with root package name */
        public static final int f26554e = 0;

        /* renamed from: f  reason: collision with root package name */
        public static final int f26555f = 1;

        /* renamed from: g  reason: collision with root package name */
        public static final int f26556g = 2;

        /* renamed from: a  reason: collision with root package name */
        private final int f26557a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26558b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f26559c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final String f26560d;

        @Retention(RetentionPolicy.CLASS)
        public @interface FormatType {
        }

        @KeepForSdk
        public Email(int i10, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f26557a = i10;
            this.f26558b = str;
            this.f26559c = str2;
            this.f26560d = str3;
        }

        @Nullable
        public String a() {
            return this.f26558b;
        }

        @Nullable
        public String b() {
            return this.f26560d;
        }

        @Nullable
        public String c() {
            return this.f26559c;
        }

        @FormatType
        public int d() {
            return this.f26557a;
        }
    }

    public static class Phone {

        /* renamed from: c  reason: collision with root package name */
        public static final int f26561c = 0;

        /* renamed from: d  reason: collision with root package name */
        public static final int f26562d = 1;

        /* renamed from: e  reason: collision with root package name */
        public static final int f26563e = 2;

        /* renamed from: f  reason: collision with root package name */
        public static final int f26564f = 3;

        /* renamed from: g  reason: collision with root package name */
        public static final int f26565g = 4;
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final String f26566a;

        /* renamed from: b  reason: collision with root package name */
        private final int f26567b;

        @Retention(RetentionPolicy.CLASS)
        public @interface FormatType {
        }

        @KeepForSdk
        public Phone(@Nullable String str, int i10) {
            this.f26566a = str;
            this.f26567b = i10;
        }

        @Nullable
        public String a() {
            return this.f26566a;
        }

        @FormatType
        public int b() {
            return this.f26567b;
        }
    }

    public static class WiFi {

        /* renamed from: d  reason: collision with root package name */
        public static final int f26568d = 1;

        /* renamed from: e  reason: collision with root package name */
        public static final int f26569e = 2;

        /* renamed from: f  reason: collision with root package name */
        public static final int f26570f = 3;
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final String f26571a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26572b;

        /* renamed from: c  reason: collision with root package name */
        private final int f26573c;

        @Retention(RetentionPolicy.CLASS)
        public @interface EncryptionType {
        }

        @KeepForSdk
        public WiFi(@Nullable String str, @Nullable String str2, int i10) {
            this.f26571a = str;
            this.f26572b = str2;
            this.f26573c = i10;
        }

        @EncryptionType
        public int a() {
            return this.f26573c;
        }

        @Nullable
        public String b() {
            return this.f26572b;
        }

        @Nullable
        public String c() {
            return this.f26571a;
        }
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f26574a;

        /* renamed from: b  reason: collision with root package name */
        private final int f26575b;

        /* renamed from: c  reason: collision with root package name */
        private final int f26576c;

        /* renamed from: d  reason: collision with root package name */
        private final int f26577d;

        /* renamed from: e  reason: collision with root package name */
        private final int f26578e;

        /* renamed from: f  reason: collision with root package name */
        private final int f26579f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f26580g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private final String f26581h;

        @KeepForSdk
        public a(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, @Nullable String str) {
            this.f26574a = i10;
            this.f26575b = i11;
            this.f26576c = i12;
            this.f26577d = i13;
            this.f26578e = i14;
            this.f26579f = i15;
            this.f26580g = z10;
            this.f26581h = str;
        }

        public int a() {
            return this.f26576c;
        }

        public int b() {
            return this.f26577d;
        }

        public int c() {
            return this.f26578e;
        }

        public int d() {
            return this.f26575b;
        }

        @Nullable
        public String e() {
            return this.f26581h;
        }

        public int f() {
            return this.f26579f;
        }

        public int g() {
            return this.f26574a;
        }

        public boolean h() {
            return this.f26580g;
        }
    }

    public static class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final String f26582a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26583b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f26584c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final String f26585d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final String f26586e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private final a f26587f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private final a f26588g;

        @KeepForSdk
        public b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable a aVar, @Nullable a aVar2) {
            this.f26582a = str;
            this.f26583b = str2;
            this.f26584c = str3;
            this.f26585d = str4;
            this.f26586e = str5;
            this.f26587f = aVar;
            this.f26588g = aVar2;
        }

        @Nullable
        public String a() {
            return this.f26583b;
        }

        @Nullable
        public a b() {
            return this.f26588g;
        }

        @Nullable
        public String c() {
            return this.f26584c;
        }

        @Nullable
        public String d() {
            return this.f26585d;
        }

        @Nullable
        public a e() {
            return this.f26587f;
        }

        @Nullable
        public String f() {
            return this.f26586e;
        }

        @Nullable
        public String g() {
            return this.f26582a;
        }
    }

    public static class c {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final f f26589a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26590b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f26591c;

        /* renamed from: d  reason: collision with root package name */
        private final List f26592d;

        /* renamed from: e  reason: collision with root package name */
        private final List f26593e;

        /* renamed from: f  reason: collision with root package name */
        private final List f26594f;

        /* renamed from: g  reason: collision with root package name */
        private final List f26595g;

        @KeepForSdk
        public c(@Nullable f fVar, @Nullable String str, @Nullable String str2, @NonNull List<Phone> list, @NonNull List<Email> list2, @NonNull List<String> list3, @NonNull List<Address> list4) {
            this.f26589a = fVar;
            this.f26590b = str;
            this.f26591c = str2;
            this.f26592d = list;
            this.f26593e = list2;
            this.f26594f = list3;
            this.f26595g = list4;
        }

        @NonNull
        public List<Address> a() {
            return this.f26595g;
        }

        @NonNull
        public List<Email> b() {
            return this.f26593e;
        }

        @Nullable
        public f c() {
            return this.f26589a;
        }

        @Nullable
        public String d() {
            return this.f26590b;
        }

        @NonNull
        public List<Phone> e() {
            return this.f26592d;
        }

        @Nullable
        public String f() {
            return this.f26591c;
        }

        @NonNull
        public List<String> g() {
            return this.f26594f;
        }
    }

    public static class d {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final String f26596a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26597b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f26598c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final String f26599d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final String f26600e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private final String f26601f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private final String f26602g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private final String f26603h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        private final String f26604i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private final String f26605j;
        @Nullable

        /* renamed from: k  reason: collision with root package name */
        private final String f26606k;
        @Nullable

        /* renamed from: l  reason: collision with root package name */
        private final String f26607l;
        @Nullable

        /* renamed from: m  reason: collision with root package name */
        private final String f26608m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        private final String f26609n;

        @KeepForSdk
        public d(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
            this.f26596a = str;
            this.f26597b = str2;
            this.f26598c = str3;
            this.f26599d = str4;
            this.f26600e = str5;
            this.f26601f = str6;
            this.f26602g = str7;
            this.f26603h = str8;
            this.f26604i = str9;
            this.f26605j = str10;
            this.f26606k = str11;
            this.f26607l = str12;
            this.f26608m = str13;
            this.f26609n = str14;
        }

        @Nullable
        public String a() {
            return this.f26602g;
        }

        @Nullable
        public String b() {
            return this.f26603h;
        }

        @Nullable
        public String c() {
            return this.f26601f;
        }

        @Nullable
        public String d() {
            return this.f26604i;
        }

        @Nullable
        public String e() {
            return this.f26608m;
        }

        @Nullable
        public String f() {
            return this.f26596a;
        }

        @Nullable
        public String g() {
            return this.f26607l;
        }

        @Nullable
        public String h() {
            return this.f26597b;
        }

        @Nullable
        public String i() {
            return this.f26600e;
        }

        @Nullable
        public String j() {
            return this.f26606k;
        }

        @Nullable
        public String k() {
            return this.f26609n;
        }

        @Nullable
        public String l() {
            return this.f26599d;
        }

        @Nullable
        public String m() {
            return this.f26605j;
        }

        @Nullable
        public String n() {
            return this.f26598c;
        }
    }

    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final double f26610a;

        /* renamed from: b  reason: collision with root package name */
        private final double f26611b;

        @KeepForSdk
        public e(double d10, double d11) {
            this.f26610a = d10;
            this.f26611b = d11;
        }

        public double a() {
            return this.f26610a;
        }

        public double b() {
            return this.f26611b;
        }
    }

    public static class f {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final String f26612a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26613b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f26614c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final String f26615d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final String f26616e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private final String f26617f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private final String f26618g;

        @KeepForSdk
        public f(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
            this.f26612a = str;
            this.f26613b = str2;
            this.f26614c = str3;
            this.f26615d = str4;
            this.f26616e = str5;
            this.f26617f = str6;
            this.f26618g = str7;
        }

        @Nullable
        public String a() {
            return this.f26615d;
        }

        @Nullable
        public String b() {
            return this.f26612a;
        }

        @Nullable
        public String c() {
            return this.f26617f;
        }

        @Nullable
        public String d() {
            return this.f26616e;
        }

        @Nullable
        public String e() {
            return this.f26614c;
        }

        @Nullable
        public String f() {
            return this.f26613b;
        }

        @Nullable
        public String g() {
            return this.f26618g;
        }
    }

    public static class g {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final String f26619a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26620b;

        @KeepForSdk
        public g(@Nullable String str, @Nullable String str2) {
            this.f26619a = str;
            this.f26620b = str2;
        }

        @Nullable
        public String a() {
            return this.f26619a;
        }

        @Nullable
        public String b() {
            return this.f26620b;
        }
    }

    public static class h {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final String f26621a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f26622b;

        @KeepForSdk
        public h(@Nullable String str, @Nullable String str2) {
            this.f26621a = str;
            this.f26622b = str2;
        }

        @Nullable
        public String a() {
            return this.f26621a;
        }

        @Nullable
        public String b() {
            return this.f26622b;
        }
    }

    @KeepForSdk
    public Barcode(@NonNull m3.a aVar) {
        this(aVar, (Matrix) null);
    }

    @KeepForSdk
    public Barcode(@NonNull m3.a aVar, @Nullable Matrix matrix) {
        this.f26546a = (m3.a) Preconditions.checkNotNull(aVar);
        Rect e10 = aVar.e();
        if (!(e10 == null || matrix == null)) {
            com.google.mlkit.vision.common.internal.c.g(e10, matrix);
        }
        this.f26547b = e10;
        Point[] k10 = aVar.k();
        if (!(k10 == null || matrix == null)) {
            com.google.mlkit.vision.common.internal.c.d(k10, matrix);
        }
        this.f26548c = k10;
    }

    @Nullable
    public Rect a() {
        return this.f26547b;
    }

    @Nullable
    public b b() {
        return this.f26546a.a();
    }

    @Nullable
    public c c() {
        return this.f26546a.i();
    }

    @Nullable
    public Point[] d() {
        return this.f26548c;
    }

    @Nullable
    public String e() {
        return this.f26546a.b();
    }

    @Nullable
    public d f() {
        return this.f26546a.d();
    }

    @Nullable
    public Email g() {
        return this.f26546a.getEmail();
    }

    @BarcodeFormat
    public int h() {
        int format = this.f26546a.getFormat();
        if (format > 4096) {
            return -1;
        }
        if (format == 0) {
            return -1;
        }
        return format;
    }

    @Nullable
    public e i() {
        return this.f26546a.l();
    }

    @Nullable
    public Phone j() {
        return this.f26546a.c();
    }

    @Nullable
    public byte[] k() {
        byte[] j10 = this.f26546a.j();
        if (j10 != null) {
            return Arrays.copyOf(j10, j10.length);
        }
        return null;
    }

    @Nullable
    public String l() {
        return this.f26546a.f();
    }

    @Nullable
    public g m() {
        return this.f26546a.h();
    }

    @Nullable
    public h n() {
        return this.f26546a.getUrl();
    }

    @BarcodeValueType
    public int o() {
        return this.f26546a.g();
    }

    @Nullable
    public WiFi p() {
        return this.f26546a.m();
    }
}
