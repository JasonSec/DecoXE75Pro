package com.google.zxing;

import io.netty.util.internal.StringUtil;
import q3.a;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private final float f27161a;

    /* renamed from: b  reason: collision with root package name */
    private final float f27162b;

    public l(float f10, float f11) {
        this.f27161a = f10;
        this.f27162b = f11;
    }

    private static float a(l lVar, l lVar2, l lVar3) {
        float f10 = lVar2.f27161a;
        float f11 = lVar2.f27162b;
        return ((lVar3.f27161a - f10) * (lVar.f27162b - f11)) - ((lVar3.f27162b - f11) * (lVar.f27161a - f10));
    }

    public static float b(l lVar, l lVar2) {
        return a.a(lVar.f27161a, lVar.f27162b, lVar2.f27161a, lVar2.f27162b);
    }

    public static void e(l[] lVarArr) {
        l lVar;
        l lVar2;
        l lVar3;
        float b10 = b(lVarArr[0], lVarArr[1]);
        float b11 = b(lVarArr[1], lVarArr[2]);
        float b12 = b(lVarArr[0], lVarArr[2]);
        if (b11 >= b10 && b11 >= b12) {
            lVar3 = lVarArr[0];
            lVar2 = lVarArr[1];
            lVar = lVarArr[2];
        } else if (b12 < b11 || b12 < b10) {
            lVar3 = lVarArr[2];
            lVar2 = lVarArr[0];
            lVar = lVarArr[1];
        } else {
            lVar3 = lVarArr[1];
            lVar2 = lVarArr[0];
            lVar = lVarArr[2];
        }
        if (a(lVar2, lVar3, lVar) < 0.0f) {
            l lVar4 = lVar;
            lVar = lVar2;
            lVar2 = lVar4;
        }
        lVarArr[0] = lVar2;
        lVarArr[1] = lVar3;
        lVarArr[2] = lVar;
    }

    public final float c() {
        return this.f27161a;
    }

    public final float d() {
        return this.f27162b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            return this.f27161a == lVar.f27161a && this.f27162b == lVar.f27162b;
        }
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f27161a) * 31) + Float.floatToIntBits(this.f27162b);
    }

    public final String toString() {
        return "(" + this.f27161a + StringUtil.COMMA + this.f27162b + ')';
    }
}
