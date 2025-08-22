package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.i0;
import androidx.core.widget.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class c {

    /* renamed from: f  reason: collision with root package name */
    private static final int f21568f = 10;

    /* renamed from: g  reason: collision with root package name */
    private static final long f21569g = 4294967295L;

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ boolean f21570h = false;

    /* renamed from: a  reason: collision with root package name */
    private final a f21571a;

    /* renamed from: b  reason: collision with root package name */
    private boolean[] f21572b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    int[] f21573c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    long[] f21574d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private long[] f21575e;

    static class b {

        /* renamed from: a  reason: collision with root package name */
        List<b> f21576a;

        /* renamed from: b  reason: collision with root package name */
        int f21577b;

        b() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f21576a = null;
            this.f21577b = 0;
        }
    }

    /* renamed from: com.google.android.flexbox.c$c  reason: collision with other inner class name */
    private static class C0244c implements Comparable<C0244c> {

        /* renamed from: a  reason: collision with root package name */
        int f21578a;

        /* renamed from: b  reason: collision with root package name */
        int f21579b;

        private C0244c() {
        }

        /* renamed from: a */
        public int compareTo(@NonNull C0244c cVar) {
            int i10 = this.f21579b;
            int i11 = cVar.f21579b;
            return i10 != i11 ? i10 - i11 : this.f21578a - cVar.f21578a;
        }

        @NonNull
        public String toString() {
            return "Order{order=" + this.f21579b + ", index=" + this.f21578a + '}';
        }
    }

    c(a aVar) {
        this.f21571a = aVar;
    }

    private int A(int i10, FlexItem flexItem, int i11) {
        int z10;
        a aVar = this.f21571a;
        int c10 = aVar.c(i10, aVar.getPaddingLeft() + this.f21571a.getPaddingRight() + flexItem.J2() + flexItem.C3() + i11, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(c10);
        if (size > flexItem.l0()) {
            z10 = flexItem.l0();
        } else if (size >= flexItem.z()) {
            return c10;
        } else {
            z10 = flexItem.z();
        }
        return View.MeasureSpec.makeMeasureSpec(z10, View.MeasureSpec.getMode(c10));
    }

    private int B(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.F2() : flexItem.C3();
    }

    private int C(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.C3() : flexItem.F2();
    }

    private int D(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.C() : flexItem.J2();
    }

    private int E(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.J2() : flexItem.C();
    }

    private int F(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.getHeight() : flexItem.getWidth();
    }

    private int G(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.getWidth() : flexItem.getHeight();
    }

    private int H(boolean z10) {
        return z10 ? this.f21571a.getPaddingBottom() : this.f21571a.getPaddingEnd();
    }

    private int I(boolean z10) {
        return z10 ? this.f21571a.getPaddingEnd() : this.f21571a.getPaddingBottom();
    }

    private int J(boolean z10) {
        return z10 ? this.f21571a.getPaddingTop() : this.f21571a.getPaddingStart();
    }

    private int K(boolean z10) {
        return z10 ? this.f21571a.getPaddingStart() : this.f21571a.getPaddingTop();
    }

    private int L(View view, boolean z10) {
        return z10 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int M(View view, boolean z10) {
        return z10 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private boolean N(int i10, int i11, b bVar) {
        return i10 == i11 - 1 && bVar.d() != 0;
    }

    private boolean P(View view, int i10, int i11, int i12, int i13, FlexItem flexItem, int i14, int i15, int i16) {
        if (this.f21571a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.U()) {
            return true;
        }
        if (i10 == 0) {
            return false;
        }
        int maxLine = this.f21571a.getMaxLine();
        if (maxLine != -1 && maxLine <= i16 + 1) {
            return false;
        }
        int j10 = this.f21571a.j(view, i14, i15);
        if (j10 > 0) {
            i13 += j10;
        }
        return i11 < i12 + i13;
    }

    private void T(int i10, int i11, b bVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        int i17;
        b bVar2 = bVar;
        int i18 = i12;
        int i19 = bVar2.f21554e;
        float f10 = bVar2.f21560k;
        float f11 = 0.0f;
        if (f10 > 0.0f && i18 <= i19) {
            float f12 = ((float) (i19 - i18)) / f10;
            bVar2.f21554e = i13 + bVar2.f21555f;
            if (!z10) {
                bVar2.f21556g = Integer.MIN_VALUE;
            }
            int i20 = 0;
            boolean z11 = false;
            int i21 = 0;
            float f13 = 0.0f;
            while (i20 < bVar2.f21557h) {
                int i22 = bVar2.f21564o + i20;
                View h10 = this.f21571a.h(i22);
                if (h10 == null || h10.getVisibility() == 8) {
                    int i23 = i11;
                    i15 = i19;
                    i14 = i20;
                } else {
                    FlexItem flexItem = (FlexItem) h10.getLayoutParams();
                    int flexDirection = this.f21571a.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        i15 = i19;
                        int i24 = i20;
                        int i25 = i10;
                        int measuredWidth = h10.getMeasuredWidth();
                        long[] jArr = this.f21575e;
                        if (jArr != null) {
                            measuredWidth = y(jArr[i22]);
                        }
                        int measuredHeight = h10.getMeasuredHeight();
                        long[] jArr2 = this.f21575e;
                        int i26 = i24;
                        if (jArr2 != null) {
                            measuredHeight = x(jArr2[i22]);
                        }
                        if (this.f21572b[i22] || flexItem.r() <= 0.0f) {
                            int i27 = i11;
                            i17 = i26;
                        } else {
                            float r10 = ((float) measuredWidth) - (flexItem.r() * f12);
                            i17 = i26;
                            if (i17 == bVar2.f21557h - 1) {
                                r10 += f13;
                                f13 = 0.0f;
                            }
                            int round = Math.round(r10);
                            if (round < flexItem.z()) {
                                round = flexItem.z();
                                this.f21572b[i22] = true;
                                bVar2.f21560k -= flexItem.r();
                                z11 = true;
                            } else {
                                f13 += r10 - ((float) round);
                                double d10 = (double) f13;
                                if (d10 > 1.0d) {
                                    round++;
                                    f13 -= 1.0f;
                                } else if (d10 < -1.0d) {
                                    round--;
                                    f13 += 1.0f;
                                }
                            }
                            int z12 = z(i11, flexItem, bVar2.f21562m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            h10.measure(makeMeasureSpec, z12);
                            int measuredWidth2 = h10.getMeasuredWidth();
                            int measuredHeight2 = h10.getMeasuredHeight();
                            Z(i22, makeMeasureSpec, z12, h10);
                            this.f21571a.i(i22, h10);
                            measuredWidth = measuredWidth2;
                            measuredHeight = measuredHeight2;
                        }
                        int max = Math.max(i21, measuredHeight + flexItem.C() + flexItem.F2() + this.f21571a.f(h10));
                        bVar2.f21554e += measuredWidth + flexItem.J2() + flexItem.C3();
                        i16 = max;
                    } else {
                        int measuredHeight3 = h10.getMeasuredHeight();
                        long[] jArr3 = this.f21575e;
                        if (jArr3 != null) {
                            measuredHeight3 = x(jArr3[i22]);
                        }
                        int measuredWidth3 = h10.getMeasuredWidth();
                        long[] jArr4 = this.f21575e;
                        if (jArr4 != null) {
                            measuredWidth3 = y(jArr4[i22]);
                        }
                        if (this.f21572b[i22] || flexItem.r() <= f11) {
                            i15 = i19;
                            i14 = i20;
                            int i28 = i10;
                        } else {
                            float r11 = ((float) measuredHeight3) - (flexItem.r() * f12);
                            if (i20 == bVar2.f21557h - 1) {
                                r11 += f13;
                                f13 = f11;
                            }
                            int round2 = Math.round(r11);
                            if (round2 < flexItem.G3()) {
                                round2 = flexItem.G3();
                                this.f21572b[i22] = true;
                                bVar2.f21560k -= flexItem.r();
                                i15 = i19;
                                i14 = i20;
                                z11 = true;
                            } else {
                                f13 += r11 - ((float) round2);
                                i15 = i19;
                                i14 = i20;
                                double d11 = (double) f13;
                                if (d11 > 1.0d) {
                                    round2++;
                                    f13 -= 1.0f;
                                } else if (d11 < -1.0d) {
                                    round2--;
                                    f13 += 1.0f;
                                }
                            }
                            int A = A(i10, flexItem, bVar2.f21562m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            h10.measure(A, makeMeasureSpec2);
                            measuredWidth3 = h10.getMeasuredWidth();
                            int measuredHeight4 = h10.getMeasuredHeight();
                            Z(i22, A, makeMeasureSpec2, h10);
                            this.f21571a.i(i22, h10);
                            measuredHeight3 = measuredHeight4;
                        }
                        i16 = Math.max(i21, measuredWidth3 + flexItem.J2() + flexItem.C3() + this.f21571a.f(h10));
                        bVar2.f21554e += measuredHeight3 + flexItem.C() + flexItem.F2();
                        int i29 = i11;
                    }
                    bVar2.f21556g = Math.max(bVar2.f21556g, i16);
                    i21 = i16;
                }
                i20 = i14 + 1;
                i19 = i15;
                f11 = 0.0f;
            }
            int i30 = i11;
            int i31 = i19;
            if (z11 && i31 != bVar2.f21554e) {
                T(i10, i11, bVar, i12, i13, true);
            }
        }
    }

    private int[] U(int i10, List<C0244c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        int i11 = 0;
        for (C0244c next : list) {
            int i12 = next.f21578a;
            iArr[i11] = i12;
            sparseIntArray.append(i12, next.f21579b);
            i11++;
        }
        return iArr;
    }

    private void V(View view, int i10, int i11) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i10 - flexItem.J2()) - flexItem.C3()) - this.f21571a.f(view), flexItem.z()), flexItem.l0());
        long[] jArr = this.f21575e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? x(jArr[i11]) : view.getMeasuredHeight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        Z(i11, makeMeasureSpec2, makeMeasureSpec, view);
        this.f21571a.i(i11, view);
    }

    private void W(View view, int i10, int i11) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i10 - flexItem.C()) - flexItem.F2()) - this.f21571a.f(view), flexItem.G3()), flexItem.N3());
        long[] jArr = this.f21575e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? y(jArr[i11]) : view.getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        Z(i11, makeMeasureSpec, makeMeasureSpec2, view);
        this.f21571a.i(i11, view);
    }

    private void Z(int i10, int i11, int i12, View view) {
        long[] jArr = this.f21574d;
        if (jArr != null) {
            jArr[i10] = S(i11, i12);
        }
        long[] jArr2 = this.f21575e;
        if (jArr2 != null) {
            jArr2[i10] = S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void a(List<b> list, b bVar, int i10, int i11) {
        bVar.f21562m = i11;
        this.f21571a.g(bVar);
        bVar.f21565p = i10;
        list.add(bVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.z()
            r4 = 1
            if (r1 >= r3) goto L_0x001b
            int r1 = r0.z()
        L_0x0019:
            r3 = r4
            goto L_0x0027
        L_0x001b:
            int r3 = r0.l0()
            if (r1 <= r3) goto L_0x0026
            int r1 = r0.l0()
            goto L_0x0019
        L_0x0026:
            r3 = 0
        L_0x0027:
            int r5 = r0.G3()
            if (r2 >= r5) goto L_0x0032
            int r2 = r0.G3()
            goto L_0x003e
        L_0x0032:
            int r5 = r0.N3()
            if (r2 <= r5) goto L_0x003d
            int r2 = r0.N3()
            goto L_0x003e
        L_0x003d:
            r4 = r3
        L_0x003e:
            if (r4 == 0) goto L_0x0055
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.Z(r8, r1, r0, r7)
            com.google.android.flexbox.a r0 = r6.f21571a
            r0.i(r8, r7)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.c.i(android.view.View, int):void");
    }

    private List<b> k(List<b> list, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        b bVar = new b();
        bVar.f21556g = (i10 - i11) / 2;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (i12 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add(list.get(i12));
            if (i12 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @NonNull
    private List<C0244c> l(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            C0244c cVar = new C0244c();
            cVar.f21579b = ((FlexItem) this.f21571a.d(i11).getLayoutParams()).getOrder();
            cVar.f21578a = i11;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private void r(int i10) {
        boolean[] zArr = this.f21572b;
        if (zArr == null) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f21572b = new boolean[i10];
        } else if (zArr.length < i10) {
            int length = zArr.length * 2;
            if (length >= i10) {
                i10 = length;
            }
            this.f21572b = new boolean[i10];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void v(CompoundButton compoundButton) {
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int z10 = flexItem.z();
        int G3 = flexItem.G3();
        Drawable a10 = d.a(compoundButton);
        int i10 = 0;
        int minimumWidth = a10 == null ? 0 : a10.getMinimumWidth();
        if (a10 != null) {
            i10 = a10.getMinimumHeight();
        }
        if (z10 == -1) {
            z10 = minimumWidth;
        }
        flexItem.z2(z10);
        if (G3 == -1) {
            G3 = i10;
        }
        flexItem.D(G3);
    }

    private void w(int i10, int i11, b bVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        double d10;
        int i17;
        double d11;
        b bVar2 = bVar;
        int i18 = i12;
        float f10 = bVar2.f21559j;
        float f11 = 0.0f;
        if (f10 > 0.0f && i18 >= (i14 = bVar2.f21554e)) {
            float f12 = ((float) (i18 - i14)) / f10;
            bVar2.f21554e = i13 + bVar2.f21555f;
            if (!z10) {
                bVar2.f21556g = Integer.MIN_VALUE;
            }
            int i19 = 0;
            boolean z11 = false;
            int i20 = 0;
            float f13 = 0.0f;
            while (i19 < bVar2.f21557h) {
                int i21 = bVar2.f21564o + i19;
                View h10 = this.f21571a.h(i21);
                if (h10 == null || h10.getVisibility() == 8) {
                    int i22 = i11;
                    i15 = i14;
                } else {
                    FlexItem flexItem = (FlexItem) h10.getLayoutParams();
                    int flexDirection = this.f21571a.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        int i23 = i14;
                        int i24 = i10;
                        int measuredWidth = h10.getMeasuredWidth();
                        long[] jArr = this.f21575e;
                        if (jArr != null) {
                            measuredWidth = y(jArr[i21]);
                        }
                        int measuredHeight = h10.getMeasuredHeight();
                        long[] jArr2 = this.f21575e;
                        i15 = i23;
                        if (jArr2 != null) {
                            measuredHeight = x(jArr2[i21]);
                        }
                        if (this.f21572b[i21] || flexItem.I() <= 0.0f) {
                            int i25 = i11;
                        } else {
                            float I = ((float) measuredWidth) + (flexItem.I() * f12);
                            if (i19 == bVar2.f21557h - 1) {
                                I += f13;
                                f13 = 0.0f;
                            }
                            int round = Math.round(I);
                            if (round > flexItem.l0()) {
                                round = flexItem.l0();
                                this.f21572b[i21] = true;
                                bVar2.f21559j -= flexItem.I();
                                z11 = true;
                            } else {
                                f13 += I - ((float) round);
                                double d12 = (double) f13;
                                if (d12 > 1.0d) {
                                    round++;
                                    d10 = d12 - 1.0d;
                                } else if (d12 < -1.0d) {
                                    round--;
                                    d10 = d12 + 1.0d;
                                }
                                f13 = (float) d10;
                            }
                            int z12 = z(i11, flexItem, bVar2.f21562m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            h10.measure(makeMeasureSpec, z12);
                            int measuredWidth2 = h10.getMeasuredWidth();
                            int measuredHeight2 = h10.getMeasuredHeight();
                            Z(i21, makeMeasureSpec, z12, h10);
                            this.f21571a.i(i21, h10);
                            measuredWidth = measuredWidth2;
                            measuredHeight = measuredHeight2;
                        }
                        int max = Math.max(i20, measuredHeight + flexItem.C() + flexItem.F2() + this.f21571a.f(h10));
                        bVar2.f21554e += measuredWidth + flexItem.J2() + flexItem.C3();
                        i16 = max;
                    } else {
                        int measuredHeight3 = h10.getMeasuredHeight();
                        long[] jArr3 = this.f21575e;
                        if (jArr3 != null) {
                            measuredHeight3 = x(jArr3[i21]);
                        }
                        int measuredWidth3 = h10.getMeasuredWidth();
                        long[] jArr4 = this.f21575e;
                        if (jArr4 != null) {
                            measuredWidth3 = y(jArr4[i21]);
                        }
                        if (this.f21572b[i21] || flexItem.I() <= f11) {
                            i17 = i14;
                            int i26 = i10;
                        } else {
                            float I2 = ((float) measuredHeight3) + (flexItem.I() * f12);
                            if (i19 == bVar2.f21557h - 1) {
                                I2 += f13;
                                f13 = f11;
                            }
                            int round2 = Math.round(I2);
                            if (round2 > flexItem.N3()) {
                                round2 = flexItem.N3();
                                this.f21572b[i21] = true;
                                bVar2.f21559j -= flexItem.I();
                                i17 = i14;
                                z11 = true;
                            } else {
                                f13 += I2 - ((float) round2);
                                i17 = i14;
                                double d13 = (double) f13;
                                if (d13 > 1.0d) {
                                    round2++;
                                    d11 = d13 - 1.0d;
                                } else if (d13 < -1.0d) {
                                    round2--;
                                    d11 = d13 + 1.0d;
                                }
                                f13 = (float) d11;
                            }
                            int A = A(i10, flexItem, bVar2.f21562m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            h10.measure(A, makeMeasureSpec2);
                            measuredWidth3 = h10.getMeasuredWidth();
                            int measuredHeight4 = h10.getMeasuredHeight();
                            Z(i21, A, makeMeasureSpec2, h10);
                            this.f21571a.i(i21, h10);
                            measuredHeight3 = measuredHeight4;
                        }
                        i16 = Math.max(i20, measuredWidth3 + flexItem.J2() + flexItem.C3() + this.f21571a.f(h10));
                        bVar2.f21554e += measuredHeight3 + flexItem.C() + flexItem.F2();
                        int i27 = i11;
                        i15 = i17;
                    }
                    bVar2.f21556g = Math.max(bVar2.f21556g, i16);
                    i20 = i16;
                }
                i19++;
                i14 = i15;
                f11 = 0.0f;
            }
            int i28 = i11;
            int i29 = i14;
            if (z11 && i29 != bVar2.f21554e) {
                w(i10, i11, bVar, i12, i13, true);
            }
        }
    }

    private int z(int i10, FlexItem flexItem, int i11) {
        int G3;
        a aVar = this.f21571a;
        int e10 = aVar.e(i10, aVar.getPaddingTop() + this.f21571a.getPaddingBottom() + flexItem.C() + flexItem.F2() + i11, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(e10);
        if (size > flexItem.N3()) {
            G3 = flexItem.N3();
        } else if (size >= flexItem.G3()) {
            return e10;
        } else {
            G3 = flexItem.G3();
        }
        return View.MeasureSpec.makeMeasureSpec(G3, View.MeasureSpec.getMode(e10));
    }

    /* access modifiers changed from: package-private */
    public boolean O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f21571a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i10 = 0; i10 < flexItemCount; i10++) {
            View d10 = this.f21571a.d(i10);
            if (d10 != null && ((FlexItem) d10.getLayoutParams()).getOrder() != sparseIntArray.get(i10)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void Q(View view, b bVar, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int F2;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f21571a.getAlignItems();
        if (flexItem.q() != -1) {
            alignItems = flexItem.q();
        }
        int i18 = bVar.f21556g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    int measuredHeight = (((i18 - view.getMeasuredHeight()) + flexItem.C()) - flexItem.F2()) / 2;
                    int i19 = this.f21571a.getFlexWrap() != 2 ? i11 + measuredHeight : i11 - measuredHeight;
                    view.layout(i10, i19, i12, view.getMeasuredHeight() + i19);
                    return;
                } else if (alignItems == 3) {
                    int flexWrap = this.f21571a.getFlexWrap();
                    int i20 = bVar.f21561l;
                    if (flexWrap != 2) {
                        i17 = Math.max(i20 - view.getBaseline(), flexItem.C());
                        i15 = i11 + i17;
                        i14 = i13 + i17;
                        view.layout(i10, i15, i12, i14);
                    }
                    i16 = Math.max((i20 - view.getMeasuredHeight()) + view.getBaseline(), flexItem.F2());
                    F2 = i11 - i16;
                    i14 = i13 - i16;
                    view.layout(i10, i15, i12, i14);
                } else if (alignItems != 4) {
                    return;
                }
            } else if (this.f21571a.getFlexWrap() != 2) {
                int i21 = i11 + i18;
                view.layout(i10, (i21 - view.getMeasuredHeight()) - flexItem.F2(), i12, i21 - flexItem.F2());
                return;
            } else {
                i15 = (i11 - i18) + view.getMeasuredHeight() + flexItem.C();
                i13 = (i13 - i18) + view.getMeasuredHeight();
                i17 = flexItem.C();
                i14 = i13 + i17;
                view.layout(i10, i15, i12, i14);
            }
        }
        if (this.f21571a.getFlexWrap() != 2) {
            i15 = i11 + flexItem.C();
            i17 = flexItem.C();
            i14 = i13 + i17;
            view.layout(i10, i15, i12, i14);
        }
        F2 = i11 - flexItem.F2();
        i16 = flexItem.F2();
        i14 = i13 - i16;
        view.layout(i10, i15, i12, i14);
    }

    /* access modifiers changed from: package-private */
    public void R(View view, b bVar, boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f21571a.getAlignItems();
        if (flexItem.q() != -1) {
            alignItems = flexItem.q();
        }
        int i18 = bVar.f21556g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    i16 = (((i18 - view.getMeasuredWidth()) + i0.c(marginLayoutParams)) - i0.b(marginLayoutParams)) / 2;
                    if (!z10) {
                        i15 = i10 + i16;
                        i14 = i12 + i16;
                        view.layout(i15, i11, i14, i13);
                    }
                    i17 = i10 - i16;
                    i14 = i12 - i16;
                    view.layout(i15, i11, i14, i13);
                } else if (!(alignItems == 3 || alignItems == 4)) {
                    return;
                }
            } else if (!z10) {
                i17 = ((i10 + i18) - view.getMeasuredWidth()) - flexItem.C3();
                i12 = (i12 + i18) - view.getMeasuredWidth();
                i16 = flexItem.C3();
                i14 = i12 - i16;
                view.layout(i15, i11, i14, i13);
            } else {
                i15 = (i10 - i18) + view.getMeasuredWidth() + flexItem.J2();
                i12 = (i12 - i18) + view.getMeasuredWidth();
                i16 = flexItem.J2();
                i14 = i12 + i16;
                view.layout(i15, i11, i14, i13);
            }
        }
        if (!z10) {
            i15 = i10 + flexItem.J2();
            i16 = flexItem.J2();
            i14 = i12 + i16;
            view.layout(i15, i11, i14, i13);
        }
        i17 = i10 - flexItem.C3();
        i16 = flexItem.C3();
        i14 = i12 - i16;
        view.layout(i15, i11, i14, i13);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public long S(int i10, int i11) {
        return (((long) i10) & 4294967295L) | (((long) i11) << 32);
    }

    /* access modifiers changed from: package-private */
    public void X() {
        Y(0);
    }

    /* access modifiers changed from: package-private */
    public void Y(int i10) {
        View h10;
        int i11 = i10;
        if (i11 < this.f21571a.getFlexItemCount()) {
            int flexDirection = this.f21571a.getFlexDirection();
            if (this.f21571a.getAlignItems() == 4) {
                int[] iArr = this.f21573c;
                List<b> flexLinesInternal = this.f21571a.getFlexLinesInternal();
                int size = flexLinesInternal.size();
                for (int i12 = iArr != null ? iArr[i11] : 0; i12 < size; i12++) {
                    b bVar = flexLinesInternal.get(i12);
                    int i13 = bVar.f21557h;
                    for (int i14 = 0; i14 < i13; i14++) {
                        int i15 = bVar.f21564o + i14;
                        if (!(i14 >= this.f21571a.getFlexItemCount() || (h10 = this.f21571a.h(i15)) == null || h10.getVisibility() == 8)) {
                            FlexItem flexItem = (FlexItem) h10.getLayoutParams();
                            if (flexItem.q() == -1 || flexItem.q() == 4) {
                                if (flexDirection == 0 || flexDirection == 1) {
                                    W(h10, bVar.f21556g, i15);
                                } else if (flexDirection == 2 || flexDirection == 3) {
                                    V(h10, bVar.f21556g, i15);
                                } else {
                                    throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                                }
                            }
                        }
                    }
                }
                return;
            }
            for (b next : this.f21571a.getFlexLinesInternal()) {
                Iterator<Integer> it2 = next.f21563n.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Integer next2 = it2.next();
                        View h11 = this.f21571a.h(next2.intValue());
                        if (flexDirection == 0 || flexDirection == 1) {
                            W(h11, next.f21556g, next2.intValue());
                        } else if (flexDirection == 2 || flexDirection == 3) {
                            V(h11, next.f21556g, next2.intValue());
                        } else {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0066, code lost:
        if (N(r6, r1, r3) != false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0083, code lost:
        if (N(r6, r1, r3) != false) goto L_0x0068;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.google.android.flexbox.c.b r32, int r33, int r34, int r35, int r36, int r37, @androidx.annotation.Nullable java.util.List<com.google.android.flexbox.b> r38) {
        /*
            r31 = this;
            r10 = r31
            r11 = r32
            r12 = r33
            r13 = r34
            r14 = r37
            com.google.android.flexbox.a r0 = r10.f21571a
            boolean r15 = r0.k()
            int r9 = android.view.View.MeasureSpec.getMode(r33)
            int r8 = android.view.View.MeasureSpec.getSize(r33)
            if (r38 != 0) goto L_0x0021
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7 = r0
            goto L_0x0023
        L_0x0021:
            r7 = r38
        L_0x0023:
            r11.f21576a = r7
            r6 = -1
            if (r14 != r6) goto L_0x002a
            r0 = 1
            goto L_0x002b
        L_0x002a:
            r0 = 0
        L_0x002b:
            int r1 = r10.K(r15)
            int r2 = r10.I(r15)
            int r16 = r10.J(r15)
            int r17 = r10.H(r15)
            com.google.android.flexbox.b r3 = new com.google.android.flexbox.b
            r3.<init>()
            r6 = r36
            r3.f21564o = r6
            int r2 = r2 + r1
            r3.f21554e = r2
            com.google.android.flexbox.a r1 = r10.f21571a
            int r1 = r1.getFlexItemCount()
            r18 = -2147483648(0xffffffff80000000, float:-0.0)
            r19 = r0
            r22 = r18
            r0 = 0
            r20 = 0
            r21 = 0
        L_0x0058:
            if (r6 >= r1) goto L_0x0344
            com.google.android.flexbox.a r4 = r10.f21571a
            android.view.View r4 = r4.h(r6)
            if (r4 != 0) goto L_0x006c
            boolean r4 = r10.N(r6, r1, r3)
            if (r4 == 0) goto L_0x0086
        L_0x0068:
            r10.a(r7, r3, r6, r0)
            goto L_0x0086
        L_0x006c:
            int r5 = r4.getVisibility()
            r11 = 8
            if (r5 != r11) goto L_0x0097
            int r4 = r3.f21558i
            r5 = 1
            int r4 = r4 + r5
            r3.f21558i = r4
            int r4 = r3.f21557h
            int r4 = r4 + r5
            r3.f21557h = r4
            boolean r4 = r10.N(r6, r1, r3)
            if (r4 == 0) goto L_0x0086
            goto L_0x0068
        L_0x0086:
            r12 = r35
            r24 = r8
            r26 = r9
            r4 = r13
            r9 = r14
            r11 = -1
            r27 = 0
            r14 = r7
            r7 = r2
            r2 = r1
            r1 = 1
            goto L_0x0333
        L_0x0097:
            boolean r5 = r4 instanceof android.widget.CompoundButton
            if (r5 == 0) goto L_0x00a1
            r5 = r4
            android.widget.CompoundButton r5 = (android.widget.CompoundButton) r5
            r10.v(r5)
        L_0x00a1:
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            r11 = r5
            com.google.android.flexbox.FlexItem r11 = (com.google.android.flexbox.FlexItem) r11
            int r5 = r11.q()
            r25 = r1
            r1 = 4
            if (r5 != r1) goto L_0x00ba
            java.util.List<java.lang.Integer> r1 = r3.f21563n
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            r1.add(r5)
        L_0x00ba:
            int r1 = r10.G(r11, r15)
            float r5 = r11.O()
            r26 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r5 > r26 ? 1 : (r5 == r26 ? 0 : -1))
            if (r5 == 0) goto L_0x00d6
            r5 = 1073741824(0x40000000, float:2.0)
            if (r9 != r5) goto L_0x00d6
            float r1 = (float) r8
            float r5 = r11.O()
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
        L_0x00d6:
            if (r15 == 0) goto L_0x0112
            com.google.android.flexbox.a r5 = r10.f21571a
            r14 = 1
            int r24 = r10.E(r11, r14)
            int r24 = r2 + r24
            int r26 = r10.C(r11, r14)
            int r14 = r24 + r26
            int r1 = r5.c(r12, r14, r1)
            com.google.android.flexbox.a r5 = r10.f21571a
            int r14 = r16 + r17
            r24 = r8
            r8 = 1
            int r26 = r10.D(r11, r8)
            int r14 = r14 + r26
            int r26 = r10.B(r11, r8)
            int r14 = r14 + r26
            int r14 = r14 + r0
            r26 = r9
            int r9 = r10.F(r11, r8)
            int r5 = r5.e(r13, r14, r9)
            r4.measure(r1, r5)
            r10.Z(r6, r1, r5, r4)
            r9 = r1
            r14 = 0
            goto L_0x0149
        L_0x0112:
            r24 = r8
            r26 = r9
            r8 = 1
            com.google.android.flexbox.a r5 = r10.f21571a
            int r9 = r16 + r17
            r14 = 0
            int r23 = r10.D(r11, r14)
            int r9 = r9 + r23
            int r23 = r10.B(r11, r14)
            int r9 = r9 + r23
            int r9 = r9 + r0
            int r8 = r10.F(r11, r14)
            int r5 = r5.c(r13, r9, r8)
            com.google.android.flexbox.a r8 = r10.f21571a
            int r9 = r10.E(r11, r14)
            int r9 = r9 + r2
            int r23 = r10.C(r11, r14)
            int r9 = r9 + r23
            int r1 = r8.e(r12, r9, r1)
            r4.measure(r5, r1)
            r10.Z(r6, r5, r1, r4)
            r9 = r1
        L_0x0149:
            com.google.android.flexbox.a r1 = r10.f21571a
            r1.i(r6, r4)
            r10.i(r4, r6)
            int r1 = r4.getMeasuredState()
            r5 = r20
            int r20 = android.view.View.combineMeasuredStates(r5, r1)
            int r5 = r3.f21554e
            int r1 = r10.M(r4, r15)
            int r8 = r10.E(r11, r15)
            int r1 = r1 + r8
            int r8 = r10.C(r11, r15)
            int r8 = r8 + r1
            int r23 = r7.size()
            r1 = r0
            r0 = r31
            r12 = r1
            r14 = r25
            r1 = r4
            r14 = r2
            r2 = r26
            r28 = r3
            r3 = r24
            r29 = r14
            r27 = 0
            r14 = r4
            r4 = r5
            r5 = r8
            r8 = r6
            r36 = r14
            r14 = -1
            r6 = r11
            r14 = r7
            r7 = r8
            r13 = r8
            r8 = r21
            r30 = r9
            r9 = r23
            boolean r0 = r0.P(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L_0x0230
            int r0 = r28.d()
            if (r0 <= 0) goto L_0x01ae
            if (r13 <= 0) goto L_0x01a3
            int r4 = r13 + -1
            goto L_0x01a5
        L_0x01a3:
            r4 = r27
        L_0x01a5:
            r3 = r28
            r10.a(r14, r3, r4, r12)
            int r0 = r3.f21556g
            int r0 = r0 + r12
            goto L_0x01af
        L_0x01ae:
            r0 = r12
        L_0x01af:
            if (r15 == 0) goto L_0x01e9
            int r1 = r11.getHeight()
            r2 = -1
            if (r1 != r2) goto L_0x01e3
            com.google.android.flexbox.a r1 = r10.f21571a
            int r2 = r1.getPaddingTop()
            com.google.android.flexbox.a r3 = r10.f21571a
            int r3 = r3.getPaddingBottom()
            int r2 = r2 + r3
            int r3 = r11.C()
            int r2 = r2 + r3
            int r3 = r11.F2()
            int r2 = r2 + r3
            int r2 = r2 + r0
            int r3 = r11.getHeight()
            r4 = r34
            r6 = r13
            int r1 = r1.e(r4, r2, r3)
            r2 = r36
            r3 = r30
            r2.measure(r3, r1)
            goto L_0x021a
        L_0x01e3:
            r4 = r34
            r2 = r36
            r6 = r13
            goto L_0x021d
        L_0x01e9:
            r4 = r34
            r2 = r36
            r6 = r13
            r3 = r30
            int r1 = r11.getWidth()
            r5 = -1
            if (r1 != r5) goto L_0x021d
            com.google.android.flexbox.a r1 = r10.f21571a
            int r5 = r1.getPaddingLeft()
            com.google.android.flexbox.a r7 = r10.f21571a
            int r7 = r7.getPaddingRight()
            int r5 = r5 + r7
            int r7 = r11.J2()
            int r5 = r5 + r7
            int r7 = r11.C3()
            int r5 = r5 + r7
            int r5 = r5 + r0
            int r7 = r11.getWidth()
            int r1 = r1.c(r4, r5, r7)
            r2.measure(r1, r3)
        L_0x021a:
            r10.i(r2, r6)
        L_0x021d:
            com.google.android.flexbox.b r3 = new com.google.android.flexbox.b
            r3.<init>()
            r1 = 1
            r3.f21557h = r1
            r7 = r29
            r3.f21554e = r7
            r3.f21564o = r6
            r8 = r18
            r5 = r27
            goto L_0x0245
        L_0x0230:
            r4 = r34
            r2 = r36
            r6 = r13
            r3 = r28
            r7 = r29
            r1 = 1
            int r0 = r3.f21557h
            int r0 = r0 + r1
            r3.f21557h = r0
            int r0 = r21 + 1
            r5 = r0
            r0 = r12
            r8 = r22
        L_0x0245:
            boolean r9 = r3.f21566q
            float r12 = r11.I()
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 == 0) goto L_0x0252
            r12 = r1
            goto L_0x0254
        L_0x0252:
            r12 = r27
        L_0x0254:
            r9 = r9 | r12
            r3.f21566q = r9
            boolean r9 = r3.f21567r
            float r12 = r11.r()
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 == 0) goto L_0x0263
            r12 = r1
            goto L_0x0265
        L_0x0263:
            r12 = r27
        L_0x0265:
            r9 = r9 | r12
            r3.f21567r = r9
            int[] r9 = r10.f21573c
            if (r9 == 0) goto L_0x0272
            int r12 = r14.size()
            r9[r6] = r12
        L_0x0272:
            int r9 = r3.f21554e
            int r12 = r10.M(r2, r15)
            int r13 = r10.E(r11, r15)
            int r12 = r12 + r13
            int r13 = r10.C(r11, r15)
            int r12 = r12 + r13
            int r9 = r9 + r12
            r3.f21554e = r9
            float r9 = r3.f21559j
            float r12 = r11.I()
            float r9 = r9 + r12
            r3.f21559j = r9
            float r9 = r3.f21560k
            float r12 = r11.r()
            float r9 = r9 + r12
            r3.f21560k = r9
            com.google.android.flexbox.a r9 = r10.f21571a
            r9.b(r2, r6, r5, r3)
            int r9 = r10.L(r2, r15)
            int r12 = r10.D(r11, r15)
            int r9 = r9 + r12
            int r12 = r10.B(r11, r15)
            int r9 = r9 + r12
            com.google.android.flexbox.a r12 = r10.f21571a
            int r12 = r12.f(r2)
            int r9 = r9 + r12
            int r8 = java.lang.Math.max(r8, r9)
            int r9 = r3.f21556g
            int r9 = java.lang.Math.max(r9, r8)
            r3.f21556g = r9
            if (r15 == 0) goto L_0x02ee
            com.google.android.flexbox.a r9 = r10.f21571a
            int r9 = r9.getFlexWrap()
            r12 = 2
            if (r9 == r12) goto L_0x02d8
            int r9 = r3.f21561l
            int r2 = r2.getBaseline()
            int r11 = r11.C()
            int r2 = r2 + r11
            int r2 = java.lang.Math.max(r9, r2)
            goto L_0x02ec
        L_0x02d8:
            int r9 = r3.f21561l
            int r12 = r2.getMeasuredHeight()
            int r2 = r2.getBaseline()
            int r12 = r12 - r2
            int r2 = r11.F2()
            int r12 = r12 + r2
            int r2 = java.lang.Math.max(r9, r12)
        L_0x02ec:
            r3.f21561l = r2
        L_0x02ee:
            r2 = r25
            boolean r9 = r10.N(r6, r2, r3)
            if (r9 == 0) goto L_0x02fc
            r10.a(r14, r3, r6, r0)
            int r9 = r3.f21556g
            int r0 = r0 + r9
        L_0x02fc:
            r9 = r37
            r11 = -1
            if (r9 == r11) goto L_0x0324
            int r12 = r14.size()
            if (r12 <= 0) goto L_0x0324
            int r12 = r14.size()
            int r12 = r12 - r1
            java.lang.Object r12 = r14.get(r12)
            com.google.android.flexbox.b r12 = (com.google.android.flexbox.b) r12
            int r12 = r12.f21565p
            if (r12 < r9) goto L_0x0324
            if (r6 < r9) goto L_0x0324
            if (r19 != 0) goto L_0x0324
            int r0 = r3.a()
            int r0 = -r0
            r12 = r35
            r19 = r1
            goto L_0x0326
        L_0x0324:
            r12 = r35
        L_0x0326:
            if (r0 <= r12) goto L_0x032f
            if (r19 == 0) goto L_0x032f
            r0 = r32
            r5 = r20
            goto L_0x0348
        L_0x032f:
            r21 = r5
            r22 = r8
        L_0x0333:
            int r6 = r6 + 1
            r11 = r32
            r12 = r33
            r1 = r2
            r13 = r4
            r2 = r7
            r7 = r14
            r8 = r24
            r14 = r9
            r9 = r26
            goto L_0x0058
        L_0x0344:
            r5 = r20
            r0 = r32
        L_0x0348:
            r0.f21577b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.c.b(com.google.android.flexbox.c$b, int, int, int, int, int, java.util.List):void");
    }

    /* access modifiers changed from: package-private */
    public void c(b bVar, int i10, int i11) {
        b(bVar, i10, i11, Integer.MAX_VALUE, 0, -1, (List<b>) null);
    }

    /* access modifiers changed from: package-private */
    public void d(b bVar, int i10, int i11, int i12, int i13, @Nullable List<b> list) {
        b(bVar, i10, i11, i12, i13, -1, list);
    }

    /* access modifiers changed from: package-private */
    public void e(b bVar, int i10, int i11, int i12, int i13, List<b> list) {
        b(bVar, i10, i11, i12, 0, i13, list);
    }

    /* access modifiers changed from: package-private */
    public void f(b bVar, int i10, int i11) {
        b(bVar, i11, i10, Integer.MAX_VALUE, 0, -1, (List<b>) null);
    }

    /* access modifiers changed from: package-private */
    public void g(b bVar, int i10, int i11, int i12, int i13, @Nullable List<b> list) {
        b(bVar, i11, i10, i12, i13, -1, list);
    }

    /* access modifiers changed from: package-private */
    public void h(b bVar, int i10, int i11, int i12, int i13, List<b> list) {
        b(bVar, i11, i10, i12, 0, i13, list);
    }

    /* access modifiers changed from: package-private */
    public void j(List<b> list, int i10) {
        int i11 = this.f21573c[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        for (int size = list.size() - 1; size >= i11; size--) {
            list.remove(size);
        }
        int[] iArr = this.f21573c;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.f21574d;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0);
        } else {
            Arrays.fill(jArr, i10, length2, 0);
        }
    }

    /* access modifiers changed from: package-private */
    public int[] m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f21571a.getFlexItemCount();
        return U(flexItemCount, l(flexItemCount), sparseIntArray);
    }

    /* access modifiers changed from: package-private */
    public int[] n(View view, int i10, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f21571a.getFlexItemCount();
        List<C0244c> l10 = l(flexItemCount);
        C0244c cVar = new C0244c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            cVar.f21579b = 1;
        } else {
            cVar.f21579b = ((FlexItem) layoutParams).getOrder();
        }
        if (i10 == -1 || i10 == flexItemCount || i10 >= this.f21571a.getFlexItemCount()) {
            cVar.f21578a = flexItemCount;
        } else {
            cVar.f21578a = i10;
            while (i10 < flexItemCount) {
                l10.get(i10).f21578a++;
                i10++;
            }
        }
        l10.add(cVar);
        return U(flexItemCount + 1, l10, sparseIntArray);
    }

    /* access modifiers changed from: package-private */
    public void o(int i10, int i11, int i12) {
        int i13;
        int i14;
        ArrayList arrayList;
        int flexDirection = this.f21571a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            i13 = mode;
            i14 = size;
        } else if (flexDirection == 2 || flexDirection == 3) {
            i13 = View.MeasureSpec.getMode(i10);
            i14 = View.MeasureSpec.getSize(i10);
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        }
        List<b> flexLinesInternal = this.f21571a.getFlexLinesInternal();
        if (i13 == 1073741824) {
            int sumOfCrossSize = this.f21571a.getSumOfCrossSize() + i12;
            int i15 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f21556g = i14 - i12;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f21571a.getAlignContent();
                if (alignContent != 1) {
                    if (alignContent != 2) {
                        if (alignContent != 3) {
                            if (alignContent != 4) {
                                if (alignContent == 5 && sumOfCrossSize < i14) {
                                    float size2 = ((float) (i14 - sumOfCrossSize)) / ((float) flexLinesInternal.size());
                                    int size3 = flexLinesInternal.size();
                                    float f10 = 0.0f;
                                    while (i15 < size3) {
                                        b bVar = flexLinesInternal.get(i15);
                                        float f11 = ((float) bVar.f21556g) + size2;
                                        if (i15 == flexLinesInternal.size() - 1) {
                                            f11 += f10;
                                            f10 = 0.0f;
                                        }
                                        int round = Math.round(f11);
                                        f10 += f11 - ((float) round);
                                        if (f10 > 1.0f) {
                                            round++;
                                            f10 -= 1.0f;
                                        } else if (f10 < -1.0f) {
                                            round--;
                                            f10 += 1.0f;
                                        }
                                        bVar.f21556g = round;
                                        i15++;
                                    }
                                    return;
                                }
                                return;
                            } else if (sumOfCrossSize < i14) {
                                int size4 = (i14 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                                arrayList = new ArrayList();
                                b bVar2 = new b();
                                bVar2.f21556g = size4;
                                for (b add : flexLinesInternal) {
                                    arrayList.add(bVar2);
                                    arrayList.add(add);
                                    arrayList.add(bVar2);
                                }
                            }
                        } else if (sumOfCrossSize < i14) {
                            float size5 = ((float) (i14 - sumOfCrossSize)) / ((float) (flexLinesInternal.size() - 1));
                            arrayList = new ArrayList();
                            int size6 = flexLinesInternal.size();
                            float f12 = 0.0f;
                            while (i15 < size6) {
                                arrayList.add(flexLinesInternal.get(i15));
                                if (i15 != flexLinesInternal.size() - 1) {
                                    b bVar3 = new b();
                                    if (i15 == flexLinesInternal.size() - 2) {
                                        bVar3.f21556g = Math.round(f12 + size5);
                                        f12 = 0.0f;
                                    } else {
                                        bVar3.f21556g = Math.round(size5);
                                    }
                                    int i16 = bVar3.f21556g;
                                    f12 += size5 - ((float) i16);
                                    if (f12 > 1.0f) {
                                        bVar3.f21556g = i16 + 1;
                                        f12 -= 1.0f;
                                    } else if (f12 < -1.0f) {
                                        bVar3.f21556g = i16 - 1;
                                        f12 += 1.0f;
                                    }
                                    arrayList.add(bVar3);
                                }
                                i15++;
                            }
                        } else {
                            return;
                        }
                        this.f21571a.setFlexLines(arrayList);
                        return;
                    }
                    this.f21571a.setFlexLines(k(flexLinesInternal, i14, sumOfCrossSize));
                    return;
                }
                int i17 = i14 - sumOfCrossSize;
                b bVar4 = new b();
                bVar4.f21556g = i17;
                flexLinesInternal.add(0, bVar4);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void p(int i10, int i11) {
        q(i10, i11, 0);
    }

    /* access modifiers changed from: package-private */
    public void q(int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        r(this.f21571a.getFlexItemCount());
        if (i12 < this.f21571a.getFlexItemCount()) {
            int flexDirection = this.f21571a.getFlexDirection();
            int flexDirection2 = this.f21571a.getFlexDirection();
            if (flexDirection2 == 0 || flexDirection2 == 1) {
                int mode = View.MeasureSpec.getMode(i10);
                int size = View.MeasureSpec.getSize(i10);
                int largestMainSize = this.f21571a.getLargestMainSize();
                if (mode != 1073741824 && largestMainSize <= size) {
                    size = largestMainSize;
                }
                i15 = this.f21571a.getPaddingLeft();
                i13 = this.f21571a.getPaddingRight();
            } else if (flexDirection2 == 2 || flexDirection2 == 3) {
                int mode2 = View.MeasureSpec.getMode(i11);
                i14 = View.MeasureSpec.getSize(i11);
                if (mode2 != 1073741824) {
                    i14 = this.f21571a.getLargestMainSize();
                }
                i15 = this.f21571a.getPaddingTop();
                i13 = this.f21571a.getPaddingBottom();
            } else {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int i16 = i15 + i13;
            int[] iArr = this.f21573c;
            List<b> flexLinesInternal = this.f21571a.getFlexLinesInternal();
            int size2 = flexLinesInternal.size();
            for (int i17 = iArr != null ? iArr[i12] : 0; i17 < size2; i17++) {
                b bVar = flexLinesInternal.get(i17);
                int i18 = bVar.f21554e;
                if (i18 < i14 && bVar.f21566q) {
                    w(i10, i11, bVar, i14, i16, false);
                } else if (i18 > i14 && bVar.f21567r) {
                    T(i10, i11, bVar, i14, i16, false);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void s(int i10) {
        int[] iArr = this.f21573c;
        if (iArr == null) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f21573c = new int[i10];
        } else if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (length >= i10) {
                i10 = length;
            }
            this.f21573c = Arrays.copyOf(iArr, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void t(int i10) {
        long[] jArr = this.f21574d;
        if (jArr == null) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f21574d = new long[i10];
        } else if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (length >= i10) {
                i10 = length;
            }
            this.f21574d = Arrays.copyOf(jArr, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void u(int i10) {
        long[] jArr = this.f21575e;
        if (jArr == null) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f21575e = new long[i10];
        } else if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (length >= i10) {
                i10 = length;
            }
            this.f21575e = Arrays.copyOf(jArr, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public int x(long j10) {
        return (int) (j10 >> 32);
    }

    /* access modifiers changed from: package-private */
    public int y(long j10) {
        return (int) j10;
    }
}
