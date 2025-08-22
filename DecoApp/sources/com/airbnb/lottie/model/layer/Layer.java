package com.airbnb.lottie.model.layer;

import androidx.annotation.Nullable;
import com.airbnb.lottie.f;
import com.airbnb.lottie.model.animatable.j;
import com.airbnb.lottie.model.animatable.k;
import com.airbnb.lottie.model.animatable.l;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.b;
import com.airbnb.lottie.value.a;
import java.util.List;
import java.util.Locale;

public class Layer {

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f17016a;

    /* renamed from: b  reason: collision with root package name */
    private final f f17017b;

    /* renamed from: c  reason: collision with root package name */
    private final String f17018c;

    /* renamed from: d  reason: collision with root package name */
    private final long f17019d;

    /* renamed from: e  reason: collision with root package name */
    private final LayerType f17020e;

    /* renamed from: f  reason: collision with root package name */
    private final long f17021f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final String f17022g;

    /* renamed from: h  reason: collision with root package name */
    private final List<Mask> f17023h;

    /* renamed from: i  reason: collision with root package name */
    private final l f17024i;

    /* renamed from: j  reason: collision with root package name */
    private final int f17025j;

    /* renamed from: k  reason: collision with root package name */
    private final int f17026k;

    /* renamed from: l  reason: collision with root package name */
    private final int f17027l;

    /* renamed from: m  reason: collision with root package name */
    private final float f17028m;

    /* renamed from: n  reason: collision with root package name */
    private final float f17029n;

    /* renamed from: o  reason: collision with root package name */
    private final int f17030o;

    /* renamed from: p  reason: collision with root package name */
    private final int f17031p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private final j f17032q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private final k f17033r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f17034s;

    /* renamed from: t  reason: collision with root package name */
    private final List<a<Float>> f17035t;

    /* renamed from: u  reason: collision with root package name */
    private final MatteType f17036u;

    /* renamed from: v  reason: collision with root package name */
    private final boolean f17037v;

    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        UNKNOWN
    }

    public Layer(List<b> list, f fVar, String str, long j10, LayerType layerType, long j11, @Nullable String str2, List<Mask> list2, l lVar, int i10, int i11, int i12, float f10, float f11, int i13, int i14, @Nullable j jVar, @Nullable k kVar, List<a<Float>> list3, MatteType matteType, @Nullable com.airbnb.lottie.model.animatable.b bVar, boolean z10) {
        this.f17016a = list;
        this.f17017b = fVar;
        this.f17018c = str;
        this.f17019d = j10;
        this.f17020e = layerType;
        this.f17021f = j11;
        this.f17022g = str2;
        this.f17023h = list2;
        this.f17024i = lVar;
        this.f17025j = i10;
        this.f17026k = i11;
        this.f17027l = i12;
        this.f17028m = f10;
        this.f17029n = f11;
        this.f17030o = i13;
        this.f17031p = i14;
        this.f17032q = jVar;
        this.f17033r = kVar;
        this.f17035t = list3;
        this.f17036u = matteType;
        this.f17034s = bVar;
        this.f17037v = z10;
    }

    /* access modifiers changed from: package-private */
    public f a() {
        return this.f17017b;
    }

    public long b() {
        return this.f17019d;
    }

    /* access modifiers changed from: package-private */
    public List<a<Float>> c() {
        return this.f17035t;
    }

    public LayerType d() {
        return this.f17020e;
    }

    /* access modifiers changed from: package-private */
    public List<Mask> e() {
        return this.f17023h;
    }

    /* access modifiers changed from: package-private */
    public MatteType f() {
        return this.f17036u;
    }

    /* access modifiers changed from: package-private */
    public String g() {
        return this.f17018c;
    }

    /* access modifiers changed from: package-private */
    public long h() {
        return this.f17021f;
    }

    /* access modifiers changed from: package-private */
    public int i() {
        return this.f17031p;
    }

    /* access modifiers changed from: package-private */
    public int j() {
        return this.f17030o;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public String k() {
        return this.f17022g;
    }

    /* access modifiers changed from: package-private */
    public List<b> l() {
        return this.f17016a;
    }

    /* access modifiers changed from: package-private */
    public int m() {
        return this.f17027l;
    }

    /* access modifiers changed from: package-private */
    public int n() {
        return this.f17026k;
    }

    /* access modifiers changed from: package-private */
    public int o() {
        return this.f17025j;
    }

    /* access modifiers changed from: package-private */
    public float p() {
        return this.f17029n / this.f17017b.e();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public j q() {
        return this.f17032q;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public k r() {
        return this.f17033r;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public com.airbnb.lottie.model.animatable.b s() {
        return this.f17034s;
    }

    /* access modifiers changed from: package-private */
    public float t() {
        return this.f17028m;
    }

    public String toString() {
        return w("");
    }

    /* access modifiers changed from: package-private */
    public l u() {
        return this.f17024i;
    }

    public boolean v() {
        return this.f17037v;
    }

    public String w(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(g());
        sb2.append("\n");
        Layer v10 = this.f17017b.v(h());
        if (v10 != null) {
            String str2 = "\t\tParents: ";
            while (true) {
                sb2.append(str2);
                sb2.append(v10.g());
                v10 = this.f17017b.v(v10.h());
                if (v10 == null) {
                    break;
                }
                str2 = "->";
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!e().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(e().size());
            sb2.append("\n");
        }
        if (!(o() == 0 || n() == 0)) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", new Object[]{Integer.valueOf(o()), Integer.valueOf(n()), Integer.valueOf(m())}));
        }
        if (!this.f17016a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (b next : this.f17016a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(next);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
