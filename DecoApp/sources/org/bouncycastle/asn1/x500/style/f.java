package org.bouncycastle.asn1.x500.style;

import io.netty.util.internal.StringUtil;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private String f97204a;

    /* renamed from: b  reason: collision with root package name */
    private int f97205b;

    /* renamed from: c  reason: collision with root package name */
    private char f97206c;

    /* renamed from: d  reason: collision with root package name */
    private StringBuffer f97207d;

    public f(String str) {
        this(str, StringUtil.COMMA);
    }

    public f(String str, char c10) {
        this.f97207d = new StringBuffer();
        this.f97204a = str;
        this.f97205b = -1;
        this.f97206c = c10;
    }

    public boolean a() {
        return this.f97205b != this.f97204a.length();
    }

    public String b() {
        if (this.f97205b == this.f97204a.length()) {
            return null;
        }
        int i10 = this.f97205b + 1;
        this.f97207d.setLength(0);
        boolean z10 = false;
        boolean z11 = false;
        while (i10 != this.f97204a.length()) {
            char charAt = this.f97204a.charAt(i10);
            if (charAt == '\"') {
                if (!z10) {
                    z11 = !z11;
                }
            } else if (!z10 && !z11) {
                if (charAt == '\\') {
                    this.f97207d.append(charAt);
                    z10 = true;
                } else if (charAt == this.f97206c) {
                    break;
                } else {
                    this.f97207d.append(charAt);
                }
                i10++;
            }
            this.f97207d.append(charAt);
            z10 = false;
            i10++;
        }
        this.f97205b = i10;
        return this.f97207d.toString();
    }
}
