package org.bouncycastle.asn1.x509;

import io.netty.util.internal.StringUtil;

public class y1 {

    /* renamed from: a  reason: collision with root package name */
    private String f97670a;

    /* renamed from: b  reason: collision with root package name */
    private int f97671b;

    /* renamed from: c  reason: collision with root package name */
    private char f97672c;

    /* renamed from: d  reason: collision with root package name */
    private StringBuffer f97673d;

    public y1(String str) {
        this(str, StringUtil.COMMA);
    }

    public y1(String str, char c10) {
        this.f97673d = new StringBuffer();
        this.f97670a = str;
        this.f97671b = -1;
        this.f97672c = c10;
    }

    public boolean a() {
        return this.f97671b != this.f97670a.length();
    }

    public String b() {
        if (this.f97671b == this.f97670a.length()) {
            return null;
        }
        int i10 = this.f97671b + 1;
        this.f97673d.setLength(0);
        boolean z10 = false;
        boolean z11 = false;
        while (i10 != this.f97670a.length()) {
            char charAt = this.f97670a.charAt(i10);
            if (charAt == '\"') {
                if (!z10) {
                    z11 = !z11;
                }
            } else if (!z10 && !z11) {
                if (charAt == '\\') {
                    this.f97673d.append(charAt);
                    z10 = true;
                } else if (charAt == this.f97672c) {
                    break;
                } else {
                    this.f97673d.append(charAt);
                }
                i10++;
            }
            this.f97673d.append(charAt);
            z10 = false;
            i10++;
        }
        this.f97671b = i10;
        return this.f97673d.toString();
    }
}
