package com.airbnb.lottie.model;

import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DocumentData {

    /* renamed from: a  reason: collision with root package name */
    public final String f16874a;

    /* renamed from: b  reason: collision with root package name */
    public final String f16875b;

    /* renamed from: c  reason: collision with root package name */
    public final float f16876c;

    /* renamed from: d  reason: collision with root package name */
    public final Justification f16877d;

    /* renamed from: e  reason: collision with root package name */
    public final int f16878e;

    /* renamed from: f  reason: collision with root package name */
    public final float f16879f;

    /* renamed from: g  reason: collision with root package name */
    public final float f16880g;
    @ColorInt

    /* renamed from: h  reason: collision with root package name */
    public final int f16881h;
    @ColorInt

    /* renamed from: i  reason: collision with root package name */
    public final int f16882i;

    /* renamed from: j  reason: collision with root package name */
    public final float f16883j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f16884k;

    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f10, Justification justification, int i10, float f11, float f12, @ColorInt int i11, @ColorInt int i12, float f13, boolean z10) {
        this.f16874a = str;
        this.f16875b = str2;
        this.f16876c = f10;
        this.f16877d = justification;
        this.f16878e = i10;
        this.f16879f = f11;
        this.f16880g = f12;
        this.f16881h = i11;
        this.f16882i = i12;
        this.f16883j = f13;
        this.f16884k = z10;
    }

    public int hashCode() {
        int hashCode = (((((int) (((float) (((this.f16874a.hashCode() * 31) + this.f16875b.hashCode()) * 31)) + this.f16876c)) * 31) + this.f16877d.ordinal()) * 31) + this.f16878e;
        long floatToRawIntBits = (long) Float.floatToRawIntBits(this.f16879f);
        return (((hashCode * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.f16881h;
    }
}
