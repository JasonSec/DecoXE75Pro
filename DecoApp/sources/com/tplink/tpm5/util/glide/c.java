package com.tplink.tpm5.util.glide;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Priority;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.m;
import com.bumptech.glide.request.a;
import com.bumptech.glide.request.g;
import java.io.File;
import java.net.URL;
import java.util.List;

public class c<TranscodeType> extends k<TranscodeType> implements Cloneable {
    c(@NonNull com.bumptech.glide.c cVar, @NonNull l lVar, @NonNull Class<TranscodeType> cls, @NonNull Context context) {
        super(cVar, lVar, cls, context);
    }

    c(@NonNull Class<TranscodeType> cls, @NonNull k<?> kVar) {
        super(cls, kVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: A2 */
    public c<TranscodeType> d(@Nullable Uri uri) {
        return (c) super.d(uri);
    }

    @CheckResult
    @NonNull
    /* renamed from: B2 */
    public c<TranscodeType> f(@Nullable File file) {
        return (c) super.f(file);
    }

    @CheckResult
    @NonNull
    /* renamed from: C2 */
    public c<TranscodeType> p(@RawRes @DrawableRes @Nullable Integer num) {
        return (c) super.p(num);
    }

    @CheckResult
    @NonNull
    /* renamed from: D2 */
    public c<TranscodeType> o(@Nullable Object obj) {
        return (c) super.o(obj);
    }

    @CheckResult
    @NonNull
    /* renamed from: E2 */
    public c<TranscodeType> r(@Nullable String str) {
        return (c) super.r(str);
    }

    @CheckResult
    @Deprecated
    /* renamed from: F2 */
    public c<TranscodeType> b(@Nullable URL url) {
        return (c) super.b(url);
    }

    @CheckResult
    @NonNull
    /* renamed from: G2 */
    public c<TranscodeType> e(@Nullable byte[] bArr) {
        return (c) super.e(bArr);
    }

    @NonNull
    /* renamed from: H2 */
    public c<TranscodeType> o0() {
        return (c) super.o0();
    }

    @CheckResult
    @NonNull
    /* renamed from: I2 */
    public c<TranscodeType> p0(boolean z10) {
        return (c) super.p0(z10);
    }

    @CheckResult
    @NonNull
    /* renamed from: J2 */
    public c<TranscodeType> q0() {
        return (c) super.q0();
    }

    @CheckResult
    @NonNull
    /* renamed from: K2 */
    public c<TranscodeType> r0() {
        return (c) super.r0();
    }

    @CheckResult
    @NonNull
    /* renamed from: L2 */
    public c<TranscodeType> s0() {
        return (c) super.s0();
    }

    @CheckResult
    @NonNull
    /* renamed from: N2 */
    public c<TranscodeType> t0() {
        return (c) super.t0();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* renamed from: O2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.tpm5.util.glide.c<TranscodeType> v0(@androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r1) {
        /*
            r0 = this;
            com.bumptech.glide.request.a r1 = super.v0(r1)
            com.tplink.tpm5.util.glide.c r1 = (com.tplink.tpm5.util.glide.c) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.glide.c.v0(com.bumptech.glide.load.i):com.tplink.tpm5.util.glide.c");
    }

    @CheckResult
    @NonNull
    /* renamed from: Q2 */
    public <Y> c<TranscodeType> y0(@NonNull Class<Y> cls, @NonNull i<Y> iVar) {
        return (c) super.y0(cls, iVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: R2 */
    public c<TranscodeType> z0(int i10) {
        return (c) super.z0(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: S2 */
    public c<TranscodeType> A0(int i10, int i11) {
        return (c) super.A0(i10, i11);
    }

    @CheckResult
    @NonNull
    /* renamed from: T2 */
    public c<TranscodeType> B0(@DrawableRes int i10) {
        return (c) super.B0(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: U1 */
    public c<TranscodeType> Y0(@Nullable g<TranscodeType> gVar) {
        return (c) super.Y0(gVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: U2 */
    public c<TranscodeType> C0(@Nullable Drawable drawable) {
        return (c) super.C0(drawable);
    }

    @CheckResult
    @NonNull
    /* renamed from: V1 */
    public c<TranscodeType> a(@NonNull a<?> aVar) {
        return (c) super.a(aVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: V2 */
    public c<TranscodeType> D0(@NonNull Priority priority) {
        return (c) super.D0(priority);
    }

    @NonNull
    /* renamed from: W1 */
    public c<TranscodeType> h() {
        return (c) super.h();
    }

    @CheckResult
    @NonNull
    /* renamed from: W2 */
    public <Y> c<TranscodeType> J0(@NonNull e<Y> eVar, @NonNull Y y10) {
        return (c) super.J0(eVar, y10);
    }

    @CheckResult
    @NonNull
    /* renamed from: X2 */
    public c<TranscodeType> K0(@NonNull com.bumptech.glide.load.c cVar) {
        return (c) super.K0(cVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: Y1 */
    public c<TranscodeType> i() {
        return (c) super.i();
    }

    @CheckResult
    @NonNull
    /* renamed from: Y2 */
    public c<TranscodeType> L0(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return (c) super.L0(f10);
    }

    @CheckResult
    @NonNull
    /* renamed from: Z1 */
    public c<TranscodeType> j() {
        return (c) super.j();
    }

    @CheckResult
    @NonNull
    /* renamed from: Z2 */
    public c<TranscodeType> M0(boolean z10) {
        return (c) super.M0(z10);
    }

    @CheckResult
    @NonNull
    /* renamed from: a2 */
    public c<TranscodeType> k() {
        return (c) super.k();
    }

    @CheckResult
    @NonNull
    /* renamed from: a3 */
    public c<TranscodeType> N0(@Nullable Resources.Theme theme) {
        return (c) super.N0(theme);
    }

    @CheckResult
    /* renamed from: b2 */
    public c<TranscodeType> n() {
        return (c) super.n();
    }

    @CheckResult
    @NonNull
    @Deprecated
    /* renamed from: b3 */
    public c<TranscodeType> P1(float f10) {
        return (c) super.P1(f10);
    }

    @CheckResult
    @NonNull
    /* renamed from: c2 */
    public c<TranscodeType> q(@NonNull Class<?> cls) {
        return (c) super.q(cls);
    }

    @CheckResult
    @NonNull
    /* renamed from: d2 */
    public c<TranscodeType> s() {
        return (c) super.s();
    }

    @CheckResult
    @NonNull
    /* renamed from: d3 */
    public c<TranscodeType> Q1(@Nullable k<TranscodeType> kVar) {
        return (c) super.Q1(kVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: e2 */
    public c<TranscodeType> t(@NonNull h hVar) {
        return (c) super.t(hVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: e3 */
    public c<TranscodeType> R1(@Nullable List<k<TranscodeType>> list) {
        return (c) super.R1(list);
    }

    @CheckResult
    @NonNull
    /* renamed from: f2 */
    public c<TranscodeType> u() {
        return (c) super.u();
    }

    @SafeVarargs
    @CheckResult
    @NonNull
    /* renamed from: f3 */
    public final c<TranscodeType> S1(@Nullable k<TranscodeType>... kVarArr) {
        return (c) super.S1(kVarArr);
    }

    @CheckResult
    @NonNull
    /* renamed from: g2 */
    public c<TranscodeType> v() {
        return (c) super.v();
    }

    @CheckResult
    @NonNull
    /* renamed from: g3 */
    public c<TranscodeType> O0(@IntRange(from = 0) int i10) {
        return (c) super.O0(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: h2 */
    public c<TranscodeType> w(@NonNull DownsampleStrategy downsampleStrategy) {
        return (c) super.w(downsampleStrategy);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* renamed from: h3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.tpm5.util.glide.c<TranscodeType> P0(@androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r1) {
        /*
            r0 = this;
            com.bumptech.glide.request.a r1 = super.P0(r1)
            com.tplink.tpm5.util.glide.c r1 = (com.tplink.tpm5.util.glide.c) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.glide.c.P0(com.bumptech.glide.load.i):com.tplink.tpm5.util.glide.c");
    }

    @CheckResult
    @NonNull
    /* renamed from: i2 */
    public c<TranscodeType> x(@NonNull Bitmap.CompressFormat compressFormat) {
        return (c) super.x(compressFormat);
    }

    @CheckResult
    @NonNull
    /* renamed from: i3 */
    public <Y> c<TranscodeType> S0(@NonNull Class<Y> cls, @NonNull i<Y> iVar) {
        return (c) super.S0(cls, iVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: j3 */
    public c<TranscodeType> U0(@NonNull i<Bitmap>... iVarArr) {
        return (c) super.U0(iVarArr);
    }

    @CheckResult
    @NonNull
    /* renamed from: k2 */
    public c<TranscodeType> y(@IntRange(from = 0, to = 100) int i10) {
        return (c) super.y(i10);
    }

    @CheckResult
    @NonNull
    @Deprecated
    /* renamed from: k3 */
    public c<TranscodeType> V0(@NonNull i<Bitmap>... iVarArr) {
        return (c) super.V0(iVarArr);
    }

    @CheckResult
    @NonNull
    /* renamed from: l2 */
    public c<TranscodeType> z(@DrawableRes int i10) {
        return (c) super.z(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: l3 */
    public c<TranscodeType> T1(@NonNull m<?, ? super TranscodeType> mVar) {
        return (c) super.T1(mVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: m2 */
    public c<TranscodeType> A(@Nullable Drawable drawable) {
        return (c) super.A(drawable);
    }

    @CheckResult
    @NonNull
    /* renamed from: m3 */
    public c<TranscodeType> W0(boolean z10) {
        return (c) super.W0(z10);
    }

    @NonNull
    /* renamed from: n2 */
    public c<TranscodeType> j1(@Nullable k<TranscodeType> kVar) {
        return (c) super.j1(kVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: n3 */
    public c<TranscodeType> X0(boolean z10) {
        return (c) super.X0(z10);
    }

    @CheckResult
    @NonNull
    /* renamed from: o2 */
    public c<TranscodeType> k1(Object obj) {
        return (c) super.k1(obj);
    }

    @CheckResult
    @NonNull
    /* renamed from: p2 */
    public c<TranscodeType> B(@DrawableRes int i10) {
        return (c) super.B(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: q2 */
    public c<TranscodeType> C(@Nullable Drawable drawable) {
        return (c) super.C(drawable);
    }

    @CheckResult
    @NonNull
    /* renamed from: r2 */
    public c<TranscodeType> D() {
        return (c) super.D();
    }

    @CheckResult
    @NonNull
    /* renamed from: s2 */
    public c<TranscodeType> E(@NonNull DecodeFormat decodeFormat) {
        return (c) super.E(decodeFormat);
    }

    @CheckResult
    @NonNull
    /* renamed from: t2 */
    public c<TranscodeType> F(@IntRange(from = 0) long j10) {
        return (c) super.F(j10);
    }

    /* access modifiers changed from: protected */
    @CheckResult
    @NonNull
    /* renamed from: v2 */
    public c<File> m1() {
        return new c(File.class, this).a(k.E3);
    }

    @CheckResult
    @NonNull
    /* renamed from: x2 */
    public c<TranscodeType> x1(@Nullable g<TranscodeType> gVar) {
        return (c) super.x1(gVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: y2 */
    public c<TranscodeType> y1(@Nullable Bitmap bitmap) {
        return (c) super.l(bitmap);
    }

    @CheckResult
    @NonNull
    /* renamed from: z2 */
    public c<TranscodeType> z1(@Nullable Drawable drawable) {
        return (c) super.g(drawable);
    }
}
