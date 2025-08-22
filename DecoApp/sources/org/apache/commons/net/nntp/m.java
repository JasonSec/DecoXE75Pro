package org.apache.commons.net.nntp;

import io.netty.util.internal.StringUtil;
import kl.a;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private final String f95145a;

    /* renamed from: b  reason: collision with root package name */
    private final String f95146b;

    /* renamed from: c  reason: collision with root package name */
    private final StringBuilder f95147c = new StringBuilder();

    /* renamed from: d  reason: collision with root package name */
    private final StringBuilder f95148d = new StringBuilder();

    /* renamed from: e  reason: collision with root package name */
    private int f95149e = 0;

    public m(String str, String str2) {
        this.f95146b = str;
        this.f95145a = str2;
    }

    public void a(String str, String str2) {
        this.f95148d.append(str);
        this.f95148d.append(a.f87086c);
        this.f95148d.append(str2);
        this.f95148d.append(10);
    }

    public void b(String str) {
        int i10 = this.f95149e;
        this.f95149e = i10 + 1;
        if (i10 > 0) {
            this.f95147c.append(StringUtil.COMMA);
        }
        this.f95147c.append(str);
    }

    public String c() {
        return this.f95146b;
    }

    public String d() {
        return this.f95147c.toString();
    }

    public String e() {
        return this.f95145a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("From: ");
        sb2.append(this.f95146b);
        sb2.append("\nNewsgroups: ");
        sb2.append(this.f95147c.toString());
        sb2.append("\nSubject: ");
        sb2.append(this.f95145a);
        sb2.append(10);
        if (this.f95148d.length() > 0) {
            sb2.append(this.f95148d.toString());
        }
        sb2.append(10);
        return sb2.toString();
    }
}
