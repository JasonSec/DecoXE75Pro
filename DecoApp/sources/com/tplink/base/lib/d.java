package com.tplink.base.lib;

import com.tplink.base.lib.model.SpeedTestMode;
import java.math.BigDecimal;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final long f45077a;

    /* renamed from: b  reason: collision with root package name */
    private final long f45078b;

    /* renamed from: c  reason: collision with root package name */
    private final BigDecimal f45079c;

    /* renamed from: d  reason: collision with root package name */
    private final BigDecimal f45080d;

    /* renamed from: e  reason: collision with root package name */
    private final long f45081e;

    /* renamed from: f  reason: collision with root package name */
    private final long f45082f;

    /* renamed from: g  reason: collision with root package name */
    private final SpeedTestMode f45083g;

    /* renamed from: h  reason: collision with root package name */
    private final float f45084h;

    /* renamed from: i  reason: collision with root package name */
    private final int f45085i;

    public d(SpeedTestMode speedTestMode, float f10, long j10, long j11, long j12, long j13, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i10) {
        this.f45083g = speedTestMode;
        this.f45084h = f10;
        this.f45081e = j10;
        this.f45082f = j11;
        this.f45077a = j12;
        this.f45078b = j13;
        this.f45079c = bigDecimal;
        this.f45080d = bigDecimal2;
        this.f45085i = i10;
    }

    public float a() {
        return this.f45084h;
    }

    public long b() {
        return this.f45082f;
    }

    public int c() {
        return this.f45085i;
    }

    public SpeedTestMode d() {
        return this.f45083g;
    }

    public long e() {
        return this.f45081e;
    }

    public long f() {
        return this.f45077a;
    }

    public long g() {
        return this.f45078b;
    }

    public BigDecimal h() {
        return this.f45080d;
    }

    public BigDecimal i() {
        return this.f45079c;
    }
}
