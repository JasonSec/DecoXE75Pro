package okio;

import javax.annotation.Nullable;

final class v {

    /* renamed from: h  reason: collision with root package name */
    static final int f94356h = 8192;

    /* renamed from: i  reason: collision with root package name */
    static final int f94357i = 1024;

    /* renamed from: a  reason: collision with root package name */
    final byte[] f94358a;

    /* renamed from: b  reason: collision with root package name */
    int f94359b;

    /* renamed from: c  reason: collision with root package name */
    int f94360c;

    /* renamed from: d  reason: collision with root package name */
    boolean f94361d;

    /* renamed from: e  reason: collision with root package name */
    boolean f94362e;

    /* renamed from: f  reason: collision with root package name */
    v f94363f;

    /* renamed from: g  reason: collision with root package name */
    v f94364g;

    v() {
        this.f94358a = new byte[8192];
        this.f94362e = true;
        this.f94361d = false;
    }

    v(byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        this.f94358a = bArr;
        this.f94359b = i10;
        this.f94360c = i11;
        this.f94361d = z10;
        this.f94362e = z11;
    }

    public final void a() {
        v vVar = this.f94364g;
        if (vVar == this) {
            throw new IllegalStateException();
        } else if (vVar.f94362e) {
            int i10 = this.f94360c - this.f94359b;
            if (i10 <= (8192 - vVar.f94360c) + (vVar.f94361d ? 0 : vVar.f94359b)) {
                g(vVar, i10);
                b();
                w.a(this);
            }
        }
    }

    @Nullable
    public final v b() {
        v vVar = this.f94363f;
        v vVar2 = vVar != this ? vVar : null;
        v vVar3 = this.f94364g;
        vVar3.f94363f = vVar;
        this.f94363f.f94364g = vVar3;
        this.f94363f = null;
        this.f94364g = null;
        return vVar2;
    }

    public final v c(v vVar) {
        vVar.f94364g = this;
        vVar.f94363f = this.f94363f;
        this.f94363f.f94364g = vVar;
        this.f94363f = vVar;
        return vVar;
    }

    /* access modifiers changed from: package-private */
    public final v d() {
        this.f94361d = true;
        return new v(this.f94358a, this.f94359b, this.f94360c, true, false);
    }

    public final v e(int i10) {
        v vVar;
        if (i10 <= 0 || i10 > this.f94360c - this.f94359b) {
            throw new IllegalArgumentException();
        }
        if (i10 >= 1024) {
            vVar = d();
        } else {
            vVar = w.b();
            System.arraycopy(this.f94358a, this.f94359b, vVar.f94358a, 0, i10);
        }
        vVar.f94360c = vVar.f94359b + i10;
        this.f94359b += i10;
        this.f94364g.c(vVar);
        return vVar;
    }

    /* access modifiers changed from: package-private */
    public final v f() {
        return new v((byte[]) this.f94358a.clone(), this.f94359b, this.f94360c, false, true);
    }

    public final void g(v vVar, int i10) {
        if (vVar.f94362e) {
            int i11 = vVar.f94360c;
            if (i11 + i10 > 8192) {
                if (!vVar.f94361d) {
                    int i12 = vVar.f94359b;
                    if ((i11 + i10) - i12 <= 8192) {
                        byte[] bArr = vVar.f94358a;
                        System.arraycopy(bArr, i12, bArr, 0, i11 - i12);
                        vVar.f94360c -= vVar.f94359b;
                        vVar.f94359b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f94358a, this.f94359b, vVar.f94358a, vVar.f94360c, i10);
            vVar.f94360c += i10;
            this.f94359b += i10;
            return;
        }
        throw new IllegalArgumentException();
    }
}
