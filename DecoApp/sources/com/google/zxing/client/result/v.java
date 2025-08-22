package com.google.zxing.client.result;

import io.netty.util.internal.StringUtil;
import kotlin.text.y;

public final class v extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String[] f26983b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f26984c;

    /* renamed from: d  reason: collision with root package name */
    private final String f26985d;

    /* renamed from: e  reason: collision with root package name */
    private final String f26986e;

    public v(String str, String str2, String str3, String str4) {
        super(ParsedResultType.SMS);
        this.f26983b = new String[]{str};
        this.f26984c = new String[]{str2};
        this.f26985d = str3;
        this.f26986e = str4;
    }

    public v(String[] strArr, String[] strArr2, String str, String str2) {
        super(ParsedResultType.SMS);
        this.f26983b = strArr;
        this.f26984c = strArr2;
        this.f26985d = str;
        this.f26986e = str2;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(100);
        q.d(this.f26983b, sb2);
        q.c(this.f26985d, sb2);
        q.c(this.f26986e, sb2);
        return sb2.toString();
    }

    public String e() {
        return this.f26986e;
    }

    public String[] f() {
        return this.f26983b;
    }

    public String g() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sms:");
        boolean z10 = true;
        boolean z11 = true;
        for (int i10 = 0; i10 < this.f26983b.length; i10++) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(StringUtil.COMMA);
            }
            sb2.append(this.f26983b[i10]);
            String[] strArr = this.f26984c;
            if (!(strArr == null || strArr[i10] == null)) {
                sb2.append(";via=");
                sb2.append(this.f26984c[i10]);
            }
        }
        boolean z12 = this.f26986e != null;
        if (this.f26985d == null) {
            z10 = false;
        }
        if (z12 || z10) {
            sb2.append('?');
            if (z12) {
                sb2.append("body=");
                sb2.append(this.f26986e);
            }
            if (z10) {
                if (z12) {
                    sb2.append(y.f92897d);
                }
                sb2.append("subject=");
                sb2.append(this.f26985d);
            }
        }
        return sb2.toString();
    }

    public String h() {
        return this.f26985d;
    }

    public String[] i() {
        return this.f26984c;
    }
}
