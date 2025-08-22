package org.apache.commons.net.pop3;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public int f95211a;

    /* renamed from: b  reason: collision with root package name */
    public int f95212b;

    /* renamed from: c  reason: collision with root package name */
    public String f95213c;

    public d() {
        this(0, (String) null, 0);
    }

    public d(int i10, int i11) {
        this(i10, (String) null, i11);
    }

    public d(int i10, String str) {
        this(i10, str, -1);
    }

    private d(int i10, String str, int i11) {
        this.f95211a = i10;
        this.f95212b = i11;
        this.f95213c = str;
    }

    public String toString() {
        return "Number: " + this.f95211a + ". Size: " + this.f95212b + ". Id: " + this.f95213c;
    }
}
