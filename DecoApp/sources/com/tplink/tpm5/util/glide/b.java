package com.tplink.tpm5.util.glide;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.a;
import com.bumptech.glide.request.h;

public final class b extends h implements Cloneable {
    private static b O2;
    private static b V2;

    /* renamed from: w2  reason: collision with root package name */
    private static b f79485w2;

    /* renamed from: w3  reason: collision with root package name */
    private static b f79486w3;

    /* renamed from: x2  reason: collision with root package name */
    private static b f79487x2;

    /* renamed from: y2  reason: collision with root package name */
    private static b f79488y2;

    @CheckResult
    @NonNull
    public static b C2(int i10) {
        return new b().z0(i10);
    }

    @CheckResult
    @NonNull
    public static b D1(@NonNull i<Bitmap> iVar) {
        return new b().P0(iVar);
    }

    @CheckResult
    @NonNull
    public static b D2(int i10, int i11) {
        return new b().A0(i10, i11);
    }

    @CheckResult
    @NonNull
    public static b F1() {
        if (f79488y2 == null) {
            f79488y2 = new b().i().h();
        }
        return f79488y2;
    }

    @CheckResult
    @NonNull
    public static b G2(@DrawableRes int i10) {
        return new b().B0(i10);
    }

    @CheckResult
    @NonNull
    public static b H1() {
        if (f79487x2 == null) {
            f79487x2 = new b().j().h();
        }
        return f79487x2;
    }

    @CheckResult
    @NonNull
    public static b H2(@Nullable Drawable drawable) {
        return new b().C0(drawable);
    }

    @CheckResult
    @NonNull
    public static b J1() {
        if (O2 == null) {
            O2 = new b().k().h();
        }
        return O2;
    }

    @CheckResult
    @NonNull
    public static b J2(@NonNull Priority priority) {
        return new b().D0(priority);
    }

    @CheckResult
    @NonNull
    public static b N1(@NonNull Class<?> cls) {
        return new b().q(cls);
    }

    @CheckResult
    @NonNull
    public static b N2(@NonNull c cVar) {
        return new b().K0(cVar);
    }

    @CheckResult
    @NonNull
    public static b Q1(@NonNull com.bumptech.glide.load.engine.h hVar) {
        return new b().t(hVar);
    }

    @CheckResult
    @NonNull
    public static b Q2(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return new b().L0(f10);
    }

    @CheckResult
    @NonNull
    public static b S2(boolean z10) {
        return new b().M0(z10);
    }

    @CheckResult
    @NonNull
    public static b U1(@NonNull DownsampleStrategy downsampleStrategy) {
        return new b().w(downsampleStrategy);
    }

    @CheckResult
    @NonNull
    public static b V2(@IntRange(from = 0) int i10) {
        return new b().O0(i10);
    }

    @CheckResult
    @NonNull
    public static b W1(@NonNull Bitmap.CompressFormat compressFormat) {
        return new b().x(compressFormat);
    }

    @CheckResult
    @NonNull
    public static b Z1(@IntRange(from = 0, to = 100) int i10) {
        return new b().y(i10);
    }

    @CheckResult
    @NonNull
    public static b c2(@DrawableRes int i10) {
        return new b().z(i10);
    }

    @CheckResult
    @NonNull
    public static b d2(@Nullable Drawable drawable) {
        return new b().A(drawable);
    }

    @CheckResult
    @NonNull
    public static b h2() {
        if (f79485w2 == null) {
            f79485w2 = new b().D().h();
        }
        return f79485w2;
    }

    @CheckResult
    @NonNull
    public static b k2(@NonNull DecodeFormat decodeFormat) {
        return new b().E(decodeFormat);
    }

    @CheckResult
    @NonNull
    public static b m2(@IntRange(from = 0) long j10) {
        return new b().F(j10);
    }

    @CheckResult
    @NonNull
    public static b o2() {
        if (f79486w3 == null) {
            f79486w3 = new b().u().h();
        }
        return f79486w3;
    }

    @CheckResult
    @NonNull
    public static b p2() {
        if (V2 == null) {
            V2 = new b().v().h();
        }
        return V2;
    }

    @CheckResult
    @NonNull
    public static <T> b r2(@NonNull e<T> eVar, @NonNull T t10) {
        return new b().J0(eVar, t10);
    }

    @CheckResult
    @NonNull
    /* renamed from: A2 */
    public b z0(int i10) {
        return (b) super.z0(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: B1 */
    public b a(@NonNull a<?> aVar) {
        return (b) super.a(aVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: B2 */
    public b A0(int i10, int i11) {
        return (b) super.A0(i10, i11);
    }

    @NonNull
    /* renamed from: C1 */
    public b h() {
        return (b) super.h();
    }

    @CheckResult
    @NonNull
    /* renamed from: E1 */
    public b i() {
        return (b) super.i();
    }

    @CheckResult
    @NonNull
    /* renamed from: E2 */
    public b B0(@DrawableRes int i10) {
        return (b) super.B0(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: F2 */
    public b C0(@Nullable Drawable drawable) {
        return (b) super.C0(drawable);
    }

    @CheckResult
    @NonNull
    /* renamed from: G1 */
    public b j() {
        return (b) super.j();
    }

    @CheckResult
    @NonNull
    /* renamed from: I1 */
    public b k() {
        return (b) super.k();
    }

    @CheckResult
    @NonNull
    /* renamed from: I2 */
    public b D0(@NonNull Priority priority) {
        return (b) super.D0(priority);
    }

    @CheckResult
    /* renamed from: K1 */
    public b n() {
        return (b) super.clone();
    }

    @CheckResult
    @NonNull
    /* renamed from: K2 */
    public <Y> b J0(@NonNull e<Y> eVar, @NonNull Y y10) {
        return (b) super.J0(eVar, y10);
    }

    @CheckResult
    @NonNull
    /* renamed from: L2 */
    public b K0(@NonNull c cVar) {
        return (b) super.K0(cVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: M1 */
    public b q(@NonNull Class<?> cls) {
        return (b) super.q(cls);
    }

    @CheckResult
    @NonNull
    /* renamed from: O1 */
    public b s() {
        return (b) super.s();
    }

    @CheckResult
    @NonNull
    /* renamed from: O2 */
    public b L0(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return (b) super.L0(f10);
    }

    @CheckResult
    @NonNull
    /* renamed from: P1 */
    public b t(@NonNull com.bumptech.glide.load.engine.h hVar) {
        return (b) super.t(hVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: R1 */
    public b u() {
        return (b) super.u();
    }

    @CheckResult
    @NonNull
    /* renamed from: R2 */
    public b M0(boolean z10) {
        return (b) super.M0(z10);
    }

    @CheckResult
    @NonNull
    /* renamed from: S1 */
    public b v() {
        return (b) super.v();
    }

    @CheckResult
    @NonNull
    /* renamed from: T1 */
    public b w(@NonNull DownsampleStrategy downsampleStrategy) {
        return (b) super.w(downsampleStrategy);
    }

    @CheckResult
    @NonNull
    /* renamed from: T2 */
    public b N0(@Nullable Resources.Theme theme) {
        return (b) super.N0(theme);
    }

    @CheckResult
    @NonNull
    /* renamed from: U2 */
    public b O0(@IntRange(from = 0) int i10) {
        return (b) super.O0(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: V1 */
    public b x(@NonNull Bitmap.CompressFormat compressFormat) {
        return (b) super.x(compressFormat);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* renamed from: W2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.tpm5.util.glide.b P0(@androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r1) {
        /*
            r0 = this;
            com.bumptech.glide.request.a r1 = super.P0(r1)
            com.tplink.tpm5.util.glide.b r1 = (com.tplink.tpm5.util.glide.b) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.glide.b.P0(com.bumptech.glide.load.i):com.tplink.tpm5.util.glide.b");
    }

    @CheckResult
    @NonNull
    /* renamed from: X2 */
    public <Y> b S0(@NonNull Class<Y> cls, @NonNull i<Y> iVar) {
        return (b) super.S0(cls, iVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: Y1 */
    public b y(@IntRange(from = 0, to = 100) int i10) {
        return (b) super.y(i10);
    }

    @SafeVarargs
    @CheckResult
    @NonNull
    /* renamed from: Y2 */
    public final b U0(@NonNull i<Bitmap>... iVarArr) {
        return (b) super.U0(iVarArr);
    }

    @SafeVarargs
    @CheckResult
    @NonNull
    @Deprecated
    /* renamed from: Z2 */
    public final b V0(@NonNull i<Bitmap>... iVarArr) {
        return (b) super.V0(iVarArr);
    }

    @CheckResult
    @NonNull
    /* renamed from: a2 */
    public b z(@DrawableRes int i10) {
        return (b) super.z(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: a3 */
    public b W0(boolean z10) {
        return (b) super.W0(z10);
    }

    @CheckResult
    @NonNull
    /* renamed from: b2 */
    public b A(@Nullable Drawable drawable) {
        return (b) super.A(drawable);
    }

    @CheckResult
    @NonNull
    /* renamed from: b3 */
    public b X0(boolean z10) {
        return (b) super.X0(z10);
    }

    @CheckResult
    @NonNull
    /* renamed from: e2 */
    public b B(@DrawableRes int i10) {
        return (b) super.B(i10);
    }

    @CheckResult
    @NonNull
    /* renamed from: f2 */
    public b C(@Nullable Drawable drawable) {
        return (b) super.C(drawable);
    }

    @CheckResult
    @NonNull
    /* renamed from: g2 */
    public b D() {
        return (b) super.D();
    }

    @CheckResult
    @NonNull
    /* renamed from: i2 */
    public b E(@NonNull DecodeFormat decodeFormat) {
        return (b) super.E(decodeFormat);
    }

    @CheckResult
    @NonNull
    /* renamed from: l2 */
    public b F(@IntRange(from = 0) long j10) {
        return (b) super.F(j10);
    }

    @NonNull
    /* renamed from: n2 */
    public b o0() {
        return (b) super.o0();
    }

    @CheckResult
    @NonNull
    /* renamed from: q2 */
    public b p0(boolean z10) {
        return (b) super.p0(z10);
    }

    @CheckResult
    @NonNull
    /* renamed from: s2 */
    public b q0() {
        return (b) super.q0();
    }

    @CheckResult
    @NonNull
    /* renamed from: t2 */
    public b r0() {
        return (b) super.r0();
    }

    @CheckResult
    @NonNull
    /* renamed from: v2 */
    public b s0() {
        return (b) super.s0();
    }

    @CheckResult
    @NonNull
    /* renamed from: x2 */
    public b t0() {
        return (b) super.t0();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* renamed from: y2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.tpm5.util.glide.b v0(@androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r1) {
        /*
            r0 = this;
            com.bumptech.glide.request.a r1 = super.v0(r1)
            com.tplink.tpm5.util.glide.b r1 = (com.tplink.tpm5.util.glide.b) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.glide.b.v0(com.bumptech.glide.load.i):com.tplink.tpm5.util.glide.b");
    }

    @CheckResult
    @NonNull
    /* renamed from: z2 */
    public <Y> b y0(@NonNull Class<Y> cls, @NonNull i<Y> iVar) {
        return (b) super.y0(cls, iVar);
    }
}
