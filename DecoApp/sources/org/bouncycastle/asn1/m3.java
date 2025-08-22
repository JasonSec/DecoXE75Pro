package org.bouncycastle.asn1;

public class m3 {

    /* renamed from: a  reason: collision with root package name */
    private String f96517a;

    /* renamed from: b  reason: collision with root package name */
    private int f96518b = 0;

    public m3(String str) {
        this.f96517a = str;
    }

    public boolean a() {
        return this.f96518b != -1;
    }

    public String b() {
        int i10 = this.f96518b;
        if (i10 == -1) {
            return null;
        }
        int indexOf = this.f96517a.indexOf(46, i10);
        if (indexOf == -1) {
            String substring = this.f96517a.substring(this.f96518b);
            this.f96518b = -1;
            return substring;
        }
        String substring2 = this.f96517a.substring(this.f96518b, indexOf);
        this.f96518b = indexOf + 1;
        return substring2;
    }
}
