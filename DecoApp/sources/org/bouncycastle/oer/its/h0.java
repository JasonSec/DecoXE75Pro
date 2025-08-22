package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.w;

public class h0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final String f100686a;

    public h0(String str) {
        this.f100686a = str;
    }

    public static h0 J(Object obj) {
        if (obj instanceof h0) {
            return (h0) obj;
        }
        if (obj instanceof String) {
            return new h0((String) obj);
        }
        if (obj instanceof k0) {
            return new h0(((k0) obj).getString());
        }
        throw new IllegalArgumentException("hostname accepts Hostname, String and ASN1String");
    }

    public c0 o() {
        return new p2(this.f100686a);
    }
}
