package com.google.android.icing.protobuf;

final class u2 implements w1 {

    /* renamed from: a  reason: collision with root package name */
    private final y1 f15922a;

    /* renamed from: b  reason: collision with root package name */
    private final String f15923b;

    /* renamed from: c  reason: collision with root package name */
    private final Object[] f15924c;

    /* renamed from: d  reason: collision with root package name */
    private final int f15925d;

    u2(y1 y1Var, String str, Object[] objArr) {
        char charAt;
        this.f15922a = y1Var;
        this.f15923b = str;
        this.f15924c = objArr;
        char charAt2 = str.charAt(0);
        if (charAt2 >= 55296) {
            char c10 = charAt2 & 8191;
            int i10 = 13;
            int i11 = 1;
            while (true) {
                int i12 = i11 + 1;
                charAt = str.charAt(i11);
                if (charAt < 55296) {
                    break;
                }
                c10 |= (charAt & 8191) << i10;
                i10 += 13;
                i11 = i12;
            }
            charAt2 = c10 | (charAt << i10);
        }
        this.f15925d = charAt2;
    }

    public boolean a() {
        return (this.f15925d & 2) == 2;
    }

    public y1 b() {
        return this.f15922a;
    }

    /* access modifiers changed from: package-private */
    public Object[] c() {
        return this.f15924c;
    }

    /* access modifiers changed from: package-private */
    public String d() {
        return this.f15923b;
    }

    public ProtoSyntax g() {
        return (this.f15925d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }
}
