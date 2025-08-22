package yl;

import jcifs.pac.PACDecodingException;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private short f98585a;

    /* renamed from: b  reason: collision with root package name */
    private short f98586b;

    /* renamed from: c  reason: collision with root package name */
    private int f98587c;

    public k(short s10, short s11, int i10) {
        this.f98585a = s10;
        this.f98586b = s11;
        this.f98587c = i10;
    }

    public String a(String str) throws PACDecodingException {
        if (this.f98587c != 0 || str == null) {
            int i10 = this.f98585a / 2;
            if (str.length() == i10) {
                return str;
            }
            throw new PACDecodingException("Invalid string length, expected " + i10 + ", have " + str.length());
        }
        throw new PACDecodingException("Non-empty string");
    }

    public short b() {
        return this.f98585a;
    }

    public short c() {
        return this.f98586b;
    }

    public int d() {
        return this.f98587c;
    }
}
