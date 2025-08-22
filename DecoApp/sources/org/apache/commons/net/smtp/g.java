package org.apache.commons.net.smtp;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kl.a;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private final String f95272a;

    /* renamed from: b  reason: collision with root package name */
    private final String f95273b;

    /* renamed from: c  reason: collision with root package name */
    private final String f95274c;

    /* renamed from: d  reason: collision with root package name */
    private final StringBuffer f95275d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f95276e;

    /* renamed from: f  reason: collision with root package name */
    private StringBuffer f95277f;

    public g(String str, String str2, String str3) {
        if (str != null) {
            this.f95274c = str2;
            this.f95273b = str;
            this.f95272a = str3;
            this.f95275d = new StringBuffer();
            this.f95277f = null;
            return;
        }
        throw new IllegalArgumentException("From cannot be null");
    }

    public void a(String str) {
        StringBuffer stringBuffer = this.f95277f;
        if (stringBuffer == null) {
            this.f95277f = new StringBuffer();
        } else {
            stringBuffer.append(", ");
        }
        this.f95277f.append(str);
    }

    public void b(String str, String str2) {
        if (!this.f95276e && "Date".equals(str)) {
            this.f95276e = true;
        }
        this.f95275d.append(str);
        this.f95275d.append(a.f87086c);
        this.f95275d.append(str2);
        this.f95275d.append(10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", Locale.ENGLISH);
        if (!this.f95276e) {
            b("Date", simpleDateFormat.format(new Date()));
        }
        if (this.f95275d.length() > 0) {
            sb2.append(this.f95275d.toString());
        }
        sb2.append("From: ");
        sb2.append(this.f95273b);
        sb2.append("\n");
        if (this.f95274c != null) {
            sb2.append("To: ");
            sb2.append(this.f95274c);
            sb2.append("\n");
        }
        if (this.f95277f != null) {
            sb2.append("Cc: ");
            sb2.append(this.f95277f.toString());
            sb2.append("\n");
        }
        if (this.f95272a != null) {
            sb2.append("Subject: ");
            sb2.append(this.f95272a);
            sb2.append("\n");
        }
        sb2.append(10);
        return sb2.toString();
    }
}
