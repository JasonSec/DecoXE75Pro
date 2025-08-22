package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.flexbox.c;
import com.google.android.flexbox.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class FlexboxLayout extends ViewGroup implements a {

    /* renamed from: r  reason: collision with root package name */
    public static final int f21458r = 0;

    /* renamed from: s  reason: collision with root package name */
    public static final int f21459s = 1;

    /* renamed from: t  reason: collision with root package name */
    public static final int f21460t = 2;

    /* renamed from: u  reason: collision with root package name */
    public static final int f21461u = 4;

    /* renamed from: a  reason: collision with root package name */
    private int f21462a;

    /* renamed from: b  reason: collision with root package name */
    private int f21463b;

    /* renamed from: c  reason: collision with root package name */
    private int f21464c;

    /* renamed from: d  reason: collision with root package name */
    private int f21465d;

    /* renamed from: e  reason: collision with root package name */
    private int f21466e;

    /* renamed from: f  reason: collision with root package name */
    private int f21467f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Drawable f21468g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Drawable f21469h;

    /* renamed from: i  reason: collision with root package name */
    private int f21470i;

    /* renamed from: j  reason: collision with root package name */
    private int f21471j;

    /* renamed from: k  reason: collision with root package name */
    private int f21472k;

    /* renamed from: l  reason: collision with root package name */
    private int f21473l;

    /* renamed from: m  reason: collision with root package name */
    private int[] f21474m;

    /* renamed from: n  reason: collision with root package name */
    private SparseIntArray f21475n;

    /* renamed from: o  reason: collision with root package name */
    private c f21476o;

    /* renamed from: p  reason: collision with root package name */
    private List<b> f21477p;

    /* renamed from: q  reason: collision with root package name */
    private c.b f21478q;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerMode {
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private int f21479a = 1;

        /* renamed from: b  reason: collision with root package name */
        private float f21480b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        private float f21481c = 1.0f;

        /* renamed from: d  reason: collision with root package name */
        private int f21482d = -1;

        /* renamed from: e  reason: collision with root package name */
        private float f21483e = -1.0f;

        /* renamed from: f  reason: collision with root package name */
        private int f21484f = -1;

        /* renamed from: g  reason: collision with root package name */
        private int f21485g = -1;

        /* renamed from: h  reason: collision with root package name */
        private int f21486h = 16777215;

        /* renamed from: i  reason: collision with root package name */
        private int f21487i = 16777215;

        /* renamed from: j  reason: collision with root package name */
        private boolean f21488j;

        static class a implements Parcelable.Creator<LayoutParams> {
            a() {
            }

            /* renamed from: a */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            /* renamed from: b */
            public LayoutParams[] newArray(int i10) {
                return new LayoutParams[i10];
            }
        }

        public LayoutParams(int i10, int i11) {
            super(new ViewGroup.LayoutParams(i10, i11));
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.c.FlexboxLayout_Layout);
            this.f21479a = obtainStyledAttributes.getInt(e.c.FlexboxLayout_Layout_layout_order, 1);
            this.f21480b = obtainStyledAttributes.getFloat(e.c.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f21481c = obtainStyledAttributes.getFloat(e.c.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f21482d = obtainStyledAttributes.getInt(e.c.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f21483e = obtainStyledAttributes.getFraction(e.c.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f21484f = obtainStyledAttributes.getDimensionPixelSize(e.c.FlexboxLayout_Layout_layout_minWidth, -1);
            this.f21485g = obtainStyledAttributes.getDimensionPixelSize(e.c.FlexboxLayout_Layout_layout_minHeight, -1);
            this.f21486h = obtainStyledAttributes.getDimensionPixelSize(e.c.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.f21487i = obtainStyledAttributes.getDimensionPixelSize(e.c.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.f21488j = obtainStyledAttributes.getBoolean(e.c.FlexboxLayout_Layout_layout_wrapBefore, false);
            obtainStyledAttributes.recycle();
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        protected LayoutParams(Parcel parcel) {
            super(0, 0);
            boolean z10 = false;
            this.f21479a = parcel.readInt();
            this.f21480b = parcel.readFloat();
            this.f21481c = parcel.readFloat();
            this.f21482d = parcel.readInt();
            this.f21483e = parcel.readFloat();
            this.f21484f = parcel.readInt();
            this.f21485g = parcel.readInt();
            this.f21486h = parcel.readInt();
            this.f21487i = parcel.readInt();
            this.f21488j = parcel.readByte() != 0 ? true : z10;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.f21479a = layoutParams.f21479a;
            this.f21480b = layoutParams.f21480b;
            this.f21481c = layoutParams.f21481c;
            this.f21482d = layoutParams.f21482d;
            this.f21483e = layoutParams.f21483e;
            this.f21484f = layoutParams.f21484f;
            this.f21485g = layoutParams.f21485g;
            this.f21486h = layoutParams.f21486h;
            this.f21487i = layoutParams.f21487i;
            this.f21488j = layoutParams.f21488j;
        }

        public void A(int i10) {
            this.f21487i = i10;
        }

        public int C() {
            return this.topMargin;
        }

        public int C3() {
            return this.rightMargin;
        }

        public void D(int i10) {
            this.f21485g = i10;
        }

        public void E0(float f10) {
            this.f21480b = f10;
        }

        public int F2() {
            return this.bottomMargin;
        }

        public int G3() {
            return this.f21485g;
        }

        public float I() {
            return this.f21480b;
        }

        public int J2() {
            return this.leftMargin;
        }

        public int N3() {
            return this.f21487i;
        }

        public float O() {
            return this.f21483e;
        }

        public void T3(int i10) {
            this.f21482d = i10;
        }

        public boolean U() {
            return this.f21488j;
        }

        public void d3(int i10) {
            this.height = i10;
        }

        public int describeContents() {
            return 0;
        }

        public int getHeight() {
            return this.height;
        }

        public int getOrder() {
            return this.f21479a;
        }

        public int getWidth() {
            return this.width;
        }

        public void l(int i10) {
            this.f21479a = i10;
        }

        public int l0() {
            return this.f21486h;
        }

        public void o2(float f10) {
            this.f21481c = f10;
        }

        public int q() {
            return this.f21482d;
        }

        public float r() {
            return this.f21481c;
        }

        public void r3(int i10) {
            this.width = i10;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f21479a);
            parcel.writeFloat(this.f21480b);
            parcel.writeFloat(this.f21481c);
            parcel.writeInt(this.f21482d);
            parcel.writeFloat(this.f21483e);
            parcel.writeInt(this.f21484f);
            parcel.writeInt(this.f21485g);
            parcel.writeInt(this.f21486h);
            parcel.writeInt(this.f21487i);
            parcel.writeByte(this.f21488j ? (byte) 1 : 0);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        public void x(int i10) {
            this.f21486h = i10;
        }

        public void x1(float f10) {
            this.f21483e = f10;
        }

        public void y(boolean z10) {
            this.f21488j = z10;
        }

        public int z() {
            return this.f21484f;
        }

        public void z2(int i10) {
            this.f21484f = i10;
        }
    }

    public FlexboxLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21467f = -1;
        this.f21476o = new c(this);
        this.f21477p = new ArrayList();
        this.f21478q = new c.b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.c.FlexboxLayout, i10, 0);
        this.f21462a = obtainStyledAttributes.getInt(e.c.FlexboxLayout_flexDirection, 0);
        this.f21463b = obtainStyledAttributes.getInt(e.c.FlexboxLayout_flexWrap, 0);
        this.f21464c = obtainStyledAttributes.getInt(e.c.FlexboxLayout_justifyContent, 0);
        this.f21465d = obtainStyledAttributes.getInt(e.c.FlexboxLayout_alignItems, 0);
        this.f21466e = obtainStyledAttributes.getInt(e.c.FlexboxLayout_alignContent, 0);
        this.f21467f = obtainStyledAttributes.getInt(e.c.FlexboxLayout_maxLine, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(e.c.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(e.c.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(e.c.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i11 = obtainStyledAttributes.getInt(e.c.FlexboxLayout_showDivider, 0);
        if (i11 != 0) {
            this.f21471j = i11;
            this.f21470i = i11;
        }
        int i12 = obtainStyledAttributes.getInt(e.c.FlexboxLayout_showDividerVertical, 0);
        if (i12 != 0) {
            this.f21471j = i12;
        }
        int i13 = obtainStyledAttributes.getInt(e.c.FlexboxLayout_showDividerHorizontal, 0);
        if (i13 != 0) {
            this.f21470i = i13;
        }
        obtainStyledAttributes.recycle();
    }

    private void A() {
        setWillNotDraw(this.f21468g == null && this.f21469h == null);
    }

    private boolean a(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f21477p.get(i11).d() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean l(int i10, int i11) {
        for (int i12 = 1; i12 <= i11; i12++) {
            View r10 = r(i10 - i12);
            if (r10 != null && r10.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void m(Canvas canvas, boolean z10, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f21477p.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f21477p.get(i10);
            for (int i11 = 0; i11 < bVar.f21557h; i11++) {
                int i12 = bVar.f21564o + i11;
                View r10 = r(i12);
                if (!(r10 == null || r10.getVisibility() == 8)) {
                    LayoutParams layoutParams = (LayoutParams) r10.getLayoutParams();
                    if (s(i12, i11)) {
                        p(canvas, z10 ? r10.getRight() + layoutParams.rightMargin : (r10.getLeft() - layoutParams.leftMargin) - this.f21473l, bVar.f21551b, bVar.f21556g);
                    }
                    if (i11 == bVar.f21557h - 1 && (this.f21471j & 4) > 0) {
                        p(canvas, z10 ? (r10.getLeft() - layoutParams.leftMargin) - this.f21473l : r10.getRight() + layoutParams.rightMargin, bVar.f21551b, bVar.f21556g);
                    }
                }
            }
            if (t(i10)) {
                o(canvas, paddingLeft, z11 ? bVar.f21553d : bVar.f21551b - this.f21472k, max);
            }
            if (u(i10) && (this.f21470i & 4) > 0) {
                o(canvas, paddingLeft, z11 ? bVar.f21551b - this.f21472k : bVar.f21553d, max);
            }
        }
    }

    private void n(Canvas canvas, boolean z10, boolean z11) {
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f21477p.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f21477p.get(i10);
            for (int i11 = 0; i11 < bVar.f21557h; i11++) {
                int i12 = bVar.f21564o + i11;
                View r10 = r(i12);
                if (!(r10 == null || r10.getVisibility() == 8)) {
                    LayoutParams layoutParams = (LayoutParams) r10.getLayoutParams();
                    if (s(i12, i11)) {
                        o(canvas, bVar.f21550a, z11 ? r10.getBottom() + layoutParams.bottomMargin : (r10.getTop() - layoutParams.topMargin) - this.f21472k, bVar.f21556g);
                    }
                    if (i11 == bVar.f21557h - 1 && (this.f21470i & 4) > 0) {
                        o(canvas, bVar.f21550a, z11 ? (r10.getTop() - layoutParams.topMargin) - this.f21472k : r10.getBottom() + layoutParams.bottomMargin, bVar.f21556g);
                    }
                }
            }
            if (t(i10)) {
                p(canvas, z10 ? bVar.f21552c : bVar.f21550a - this.f21473l, paddingTop, max);
            }
            if (u(i10) && (this.f21471j & 4) > 0) {
                p(canvas, z10 ? bVar.f21550a - this.f21473l : bVar.f21552c, paddingTop, max);
            }
        }
    }

    private void o(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f21468g;
        if (drawable != null) {
            drawable.setBounds(i10, i11, i12 + i10, this.f21472k + i11);
            this.f21468g.draw(canvas);
        }
    }

    private void p(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f21469h;
        if (drawable != null) {
            drawable.setBounds(i10, i11, this.f21473l + i10, i12 + i11);
            this.f21469h.draw(canvas);
        }
    }

    private boolean s(int i10, int i11) {
        return l(i10, i11) ? k() ? (this.f21471j & 1) != 0 : (this.f21470i & 1) != 0 : k() ? (this.f21471j & 2) != 0 : (this.f21470i & 2) != 0;
    }

    private boolean t(int i10) {
        if (i10 < 0 || i10 >= this.f21477p.size()) {
            return false;
        }
        return a(i10) ? k() ? (this.f21470i & 1) != 0 : (this.f21471j & 1) != 0 : k() ? (this.f21470i & 2) != 0 : (this.f21471j & 2) != 0;
    }

    private boolean u(int i10) {
        if (i10 < 0 || i10 >= this.f21477p.size()) {
            return false;
        }
        for (int i11 = i10 + 1; i11 < this.f21477p.size(); i11++) {
            if (this.f21477p.get(i11).d() > 0) {
                return false;
            }
        }
        return k() ? (this.f21470i & 4) != 0 : (this.f21471j & 4) != 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01e2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void v(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            r28 = this;
            r0 = r28
            int r1 = r28.getPaddingLeft()
            int r2 = r28.getPaddingRight()
            int r3 = r33 - r31
            int r4 = r32 - r30
            int r5 = r28.getPaddingBottom()
            int r3 = r3 - r5
            int r5 = r28.getPaddingTop()
            java.util.List<com.google.android.flexbox.b> r6 = r0.f21477p
            int r6 = r6.size()
            r8 = 0
        L_0x001e:
            if (r8 >= r6) goto L_0x020c
            java.util.List<com.google.android.flexbox.b> r9 = r0.f21477p
            java.lang.Object r9 = r9.get(r8)
            com.google.android.flexbox.b r9 = (com.google.android.flexbox.b) r9
            boolean r10 = r0.t(r8)
            if (r10 == 0) goto L_0x0032
            int r10 = r0.f21472k
            int r3 = r3 - r10
            int r5 = r5 + r10
        L_0x0032:
            int r10 = r0.f21464c
            r15 = 4
            r14 = 2
            r11 = 0
            r13 = 1
            if (r10 == 0) goto L_0x00c7
            if (r10 == r13) goto L_0x00bd
            r12 = 1073741824(0x40000000, float:2.0)
            if (r10 == r14) goto L_0x00ab
            r7 = 3
            if (r10 == r7) goto L_0x0093
            if (r10 == r15) goto L_0x007a
            r7 = 5
            if (r10 != r7) goto L_0x0061
            int r7 = r9.d()
            if (r7 == 0) goto L_0x0058
            int r10 = r9.f21554e
            int r10 = r4 - r10
            float r10 = (float) r10
            int r7 = r7 + 1
            float r7 = (float) r7
            float r10 = r10 / r7
            goto L_0x0059
        L_0x0058:
            r10 = r11
        L_0x0059:
            float r7 = (float) r1
            float r7 = r7 + r10
            int r12 = r4 - r2
            float r12 = (float) r12
            float r12 = r12 - r10
            goto L_0x00cc
        L_0x0061:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.append(r3)
            int r3 = r0.f21464c
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x007a:
            int r7 = r9.d()
            if (r7 == 0) goto L_0x0088
            int r10 = r9.f21554e
            int r10 = r4 - r10
            float r10 = (float) r10
            float r7 = (float) r7
            float r10 = r10 / r7
            goto L_0x0089
        L_0x0088:
            r10 = r11
        L_0x0089:
            float r7 = (float) r1
            float r12 = r10 / r12
            float r7 = r7 + r12
            int r14 = r4 - r2
            float r14 = (float) r14
            float r12 = r14 - r12
            goto L_0x00cc
        L_0x0093:
            float r7 = (float) r1
            int r10 = r9.d()
            if (r10 == r13) goto L_0x009e
            int r10 = r10 + -1
            float r10 = (float) r10
            goto L_0x00a0
        L_0x009e:
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x00a0:
            int r12 = r9.f21554e
            int r12 = r4 - r12
            float r12 = (float) r12
            float r10 = r12 / r10
            int r12 = r4 - r2
            float r12 = (float) r12
            goto L_0x00cc
        L_0x00ab:
            float r7 = (float) r1
            int r10 = r9.f21554e
            int r14 = r4 - r10
            float r14 = (float) r14
            float r14 = r14 / r12
            float r7 = r7 + r14
            int r14 = r4 - r2
            float r14 = (float) r14
            int r10 = r4 - r10
            float r10 = (float) r10
            float r10 = r10 / r12
            float r12 = r14 - r10
            goto L_0x00cb
        L_0x00bd:
            int r7 = r9.f21554e
            int r10 = r4 - r7
            int r10 = r10 + r2
            float r10 = (float) r10
            int r7 = r7 - r1
            float r12 = (float) r7
            r7 = r10
            goto L_0x00cb
        L_0x00c7:
            float r7 = (float) r1
            int r10 = r4 - r2
            float r12 = (float) r10
        L_0x00cb:
            r10 = r11
        L_0x00cc:
            float r17 = java.lang.Math.max(r10, r11)
            r14 = 0
        L_0x00d1:
            int r10 = r9.f21557h
            if (r14 >= r10) goto L_0x0200
            int r10 = r9.f21564o
            int r10 = r10 + r14
            android.view.View r18 = r0.r(r10)
            if (r18 == 0) goto L_0x01ec
            int r11 = r18.getVisibility()
            r15 = 8
            if (r11 != r15) goto L_0x00f2
            r23 = r1
            r26 = r13
            r22 = r14
            r25 = 2
            r27 = 4
            goto L_0x01f6
        L_0x00f2:
            android.view.ViewGroup$LayoutParams r11 = r18.getLayoutParams()
            r15 = r11
            com.google.android.flexbox.FlexboxLayout$LayoutParams r15 = (com.google.android.flexbox.FlexboxLayout.LayoutParams) r15
            int r11 = r15.leftMargin
            float r11 = (float) r11
            float r7 = r7 + r11
            int r11 = r15.rightMargin
            float r11 = (float) r11
            float r12 = r12 - r11
            boolean r10 = r0.s(r10, r14)
            if (r10 == 0) goto L_0x0111
            int r10 = r0.f21473l
            float r11 = (float) r10
            float r7 = r7 + r11
            float r12 = r12 - r11
            r20 = r10
            r19 = r12
            goto L_0x0115
        L_0x0111:
            r19 = r12
            r20 = 0
        L_0x0115:
            int r10 = r9.f21557h
            int r10 = r10 - r13
            if (r14 != r10) goto L_0x0127
            int r10 = r0.f21471j
            r16 = 4
            r10 = r10 & 4
            if (r10 <= 0) goto L_0x0129
            int r10 = r0.f21473l
            r21 = r10
            goto L_0x012b
        L_0x0127:
            r16 = 4
        L_0x0129:
            r21 = 0
        L_0x012b:
            int r10 = r0.f21463b
            r12 = 2
            if (r10 != r12) goto L_0x0184
            if (r29 == 0) goto L_0x015d
            com.google.android.flexbox.c r10 = r0.f21476o
            int r11 = java.lang.Math.round(r19)
            int r22 = r18.getMeasuredWidth()
            int r22 = r11 - r22
            int r11 = r18.getMeasuredHeight()
            int r23 = r3 - r11
            int r24 = java.lang.Math.round(r19)
            r11 = r18
            r25 = r12
            r12 = r9
            r26 = r13
            r13 = r22
            r22 = r14
            r14 = r23
            r23 = r1
            r1 = r15
            r27 = r16
            r15 = r24
            goto L_0x0181
        L_0x015d:
            r23 = r1
            r25 = r12
            r26 = r13
            r22 = r14
            r1 = r15
            r27 = r16
            com.google.android.flexbox.c r10 = r0.f21476o
            int r13 = java.lang.Math.round(r7)
            int r11 = r18.getMeasuredHeight()
            int r14 = r3 - r11
            int r11 = java.lang.Math.round(r7)
            int r12 = r18.getMeasuredWidth()
            int r15 = r11 + r12
            r11 = r18
            r12 = r9
        L_0x0181:
            r16 = r3
            goto L_0x01ba
        L_0x0184:
            r23 = r1
            r25 = r12
            r26 = r13
            r22 = r14
            r1 = r15
            r27 = r16
            com.google.android.flexbox.c r10 = r0.f21476o
            if (r29 == 0) goto L_0x01a2
            int r11 = java.lang.Math.round(r19)
            int r12 = r18.getMeasuredWidth()
            int r13 = r11 - r12
            int r15 = java.lang.Math.round(r19)
            goto L_0x01b0
        L_0x01a2:
            int r13 = java.lang.Math.round(r7)
            int r11 = java.lang.Math.round(r7)
            int r12 = r18.getMeasuredWidth()
            int r15 = r11 + r12
        L_0x01b0:
            int r11 = r18.getMeasuredHeight()
            int r16 = r5 + r11
            r11 = r18
            r12 = r9
            r14 = r5
        L_0x01ba:
            r10.Q(r11, r12, r13, r14, r15, r16)
            int r10 = r18.getMeasuredWidth()
            float r10 = (float) r10
            float r10 = r10 + r17
            int r11 = r1.rightMargin
            float r11 = (float) r11
            float r10 = r10 + r11
            float r7 = r7 + r10
            int r10 = r18.getMeasuredWidth()
            float r10 = (float) r10
            float r10 = r10 + r17
            int r1 = r1.leftMargin
            float r1 = (float) r1
            float r10 = r10 + r1
            float r19 = r19 - r10
            r13 = 0
            r15 = 0
            r10 = r9
            r11 = r18
            if (r29 == 0) goto L_0x01e2
            r12 = r21
            r14 = r20
            goto L_0x01e6
        L_0x01e2:
            r12 = r20
            r14 = r21
        L_0x01e6:
            r10.h(r11, r12, r13, r14, r15)
            r12 = r19
            goto L_0x01f6
        L_0x01ec:
            r23 = r1
            r26 = r13
            r22 = r14
            r27 = r15
            r25 = 2
        L_0x01f6:
            int r14 = r22 + 1
            r1 = r23
            r13 = r26
            r15 = r27
            goto L_0x00d1
        L_0x0200:
            r23 = r1
            int r1 = r9.f21556g
            int r5 = r5 + r1
            int r3 = r3 - r1
            int r8 = r8 + 1
            r1 = r23
            goto L_0x001e
        L_0x020c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.v(boolean, int, int, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01e1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void w(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            r29 = this;
            r0 = r29
            int r1 = r29.getPaddingTop()
            int r2 = r29.getPaddingBottom()
            int r3 = r29.getPaddingRight()
            int r4 = r29.getPaddingLeft()
            int r5 = r34 - r32
            int r6 = r35 - r33
            int r5 = r5 - r3
            java.util.List<com.google.android.flexbox.b> r3 = r0.f21477p
            int r3 = r3.size()
            r8 = 0
        L_0x001e:
            if (r8 >= r3) goto L_0x0203
            java.util.List<com.google.android.flexbox.b> r9 = r0.f21477p
            java.lang.Object r9 = r9.get(r8)
            com.google.android.flexbox.b r9 = (com.google.android.flexbox.b) r9
            boolean r10 = r0.t(r8)
            if (r10 == 0) goto L_0x0032
            int r10 = r0.f21473l
            int r4 = r4 + r10
            int r5 = r5 - r10
        L_0x0032:
            int r10 = r0.f21464c
            r15 = 4
            r11 = 0
            r14 = 1
            if (r10 == 0) goto L_0x00c5
            if (r10 == r14) goto L_0x00bd
            r12 = 2
            r13 = 1073741824(0x40000000, float:2.0)
            if (r10 == r12) goto L_0x00aa
            r12 = 3
            if (r10 == r12) goto L_0x0093
            if (r10 == r15) goto L_0x007a
            r12 = 5
            if (r10 != r12) goto L_0x0061
            int r10 = r9.d()
            if (r10 == 0) goto L_0x0058
            int r12 = r9.f21554e
            int r12 = r6 - r12
            float r12 = (float) r12
            int r10 = r10 + 1
            float r10 = (float) r10
            float r12 = r12 / r10
            goto L_0x0059
        L_0x0058:
            r12 = r11
        L_0x0059:
            float r10 = (float) r1
            float r10 = r10 + r12
            int r13 = r6 - r2
            float r13 = (float) r13
            float r13 = r13 - r12
            goto L_0x00ca
        L_0x0061:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.append(r3)
            int r3 = r0.f21464c
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x007a:
            int r10 = r9.d()
            if (r10 == 0) goto L_0x0088
            int r12 = r9.f21554e
            int r12 = r6 - r12
            float r12 = (float) r12
            float r10 = (float) r10
            float r12 = r12 / r10
            goto L_0x0089
        L_0x0088:
            r12 = r11
        L_0x0089:
            float r10 = (float) r1
            float r13 = r12 / r13
            float r10 = r10 + r13
            int r7 = r6 - r2
            float r7 = (float) r7
            float r13 = r7 - r13
            goto L_0x00ca
        L_0x0093:
            float r10 = (float) r1
            int r7 = r9.d()
            if (r7 == r14) goto L_0x009e
            int r7 = r7 + -1
            float r7 = (float) r7
            goto L_0x00a0
        L_0x009e:
            r7 = 1065353216(0x3f800000, float:1.0)
        L_0x00a0:
            int r12 = r9.f21554e
            int r12 = r6 - r12
            float r12 = (float) r12
            float r12 = r12 / r7
            int r7 = r6 - r2
            float r13 = (float) r7
            goto L_0x00ca
        L_0x00aa:
            float r7 = (float) r1
            int r10 = r9.f21554e
            int r12 = r6 - r10
            float r12 = (float) r12
            float r12 = r12 / r13
            float r7 = r7 + r12
            int r12 = r6 - r2
            float r12 = (float) r12
            int r10 = r6 - r10
            float r10 = (float) r10
            float r10 = r10 / r13
            float r13 = r12 - r10
            r10 = r7
            goto L_0x00c9
        L_0x00bd:
            int r7 = r9.f21554e
            int r10 = r6 - r7
            int r10 = r10 + r2
            float r10 = (float) r10
            int r7 = r7 - r1
            goto L_0x00c8
        L_0x00c5:
            float r10 = (float) r1
            int r7 = r6 - r2
        L_0x00c8:
            float r13 = (float) r7
        L_0x00c9:
            r12 = r11
        L_0x00ca:
            float r7 = java.lang.Math.max(r12, r11)
            r12 = 0
        L_0x00cf:
            int r11 = r9.f21557h
            if (r12 >= r11) goto L_0x01fb
            int r11 = r9.f21564o
            int r11 = r11 + r12
            android.view.View r18 = r0.r(r11)
            if (r18 == 0) goto L_0x01ed
            int r15 = r18.getVisibility()
            r14 = 8
            if (r15 != r14) goto L_0x00ec
            r25 = r12
            r26 = 1
            r28 = 4
            goto L_0x01f3
        L_0x00ec:
            android.view.ViewGroup$LayoutParams r14 = r18.getLayoutParams()
            r15 = r14
            com.google.android.flexbox.FlexboxLayout$LayoutParams r15 = (com.google.android.flexbox.FlexboxLayout.LayoutParams) r15
            int r14 = r15.topMargin
            float r14 = (float) r14
            float r10 = r10 + r14
            int r14 = r15.bottomMargin
            float r14 = (float) r14
            float r13 = r13 - r14
            boolean r11 = r0.s(r11, r12)
            if (r11 == 0) goto L_0x010d
            int r11 = r0.f21472k
            float r14 = (float) r11
            float r10 = r10 + r14
            float r13 = r13 - r14
            r19 = r10
            r21 = r11
            r20 = r13
            goto L_0x0113
        L_0x010d:
            r19 = r10
            r20 = r13
            r21 = 0
        L_0x0113:
            int r10 = r9.f21557h
            r14 = 1
            int r10 = r10 - r14
            if (r12 != r10) goto L_0x0126
            int r10 = r0.f21470i
            r16 = 4
            r10 = r10 & 4
            if (r10 <= 0) goto L_0x0128
            int r10 = r0.f21472k
            r22 = r10
            goto L_0x012a
        L_0x0126:
            r16 = 4
        L_0x0128:
            r22 = 0
        L_0x012a:
            if (r30 == 0) goto L_0x017e
            if (r31 == 0) goto L_0x0159
            com.google.android.flexbox.c r10 = r0.f21476o
            r13 = 1
            int r11 = r18.getMeasuredWidth()
            int r17 = r5 - r11
            int r11 = java.lang.Math.round(r20)
            int r23 = r18.getMeasuredHeight()
            int r23 = r11 - r23
            int r24 = java.lang.Math.round(r20)
            r11 = r18
            r25 = r12
            r12 = r9
            r26 = r14
            r14 = r17
            r27 = r15
            r28 = r16
            r15 = r23
            r16 = r5
            r17 = r24
            goto L_0x01b8
        L_0x0159:
            r25 = r12
            r26 = r14
            r27 = r15
            r28 = r16
            com.google.android.flexbox.c r10 = r0.f21476o
            r13 = 1
            int r11 = r18.getMeasuredWidth()
            int r14 = r5 - r11
            int r15 = java.lang.Math.round(r19)
            int r11 = java.lang.Math.round(r19)
            int r12 = r18.getMeasuredHeight()
            int r17 = r11 + r12
            r11 = r18
            r12 = r9
            r16 = r5
            goto L_0x01b8
        L_0x017e:
            r25 = r12
            r26 = r14
            r27 = r15
            r28 = r16
            com.google.android.flexbox.c r10 = r0.f21476o
            r13 = 0
            if (r31 == 0) goto L_0x01a0
            int r11 = java.lang.Math.round(r20)
            int r12 = r18.getMeasuredHeight()
            int r15 = r11 - r12
            int r11 = r18.getMeasuredWidth()
            int r16 = r4 + r11
            int r17 = java.lang.Math.round(r20)
            goto L_0x01b4
        L_0x01a0:
            int r15 = java.lang.Math.round(r19)
            int r11 = r18.getMeasuredWidth()
            int r16 = r4 + r11
            int r11 = java.lang.Math.round(r19)
            int r12 = r18.getMeasuredHeight()
            int r17 = r11 + r12
        L_0x01b4:
            r11 = r18
            r12 = r9
            r14 = r4
        L_0x01b8:
            r10.R(r11, r12, r13, r14, r15, r16, r17)
            int r10 = r18.getMeasuredHeight()
            float r10 = (float) r10
            float r10 = r10 + r7
            r14 = r27
            int r11 = r14.bottomMargin
            float r11 = (float) r11
            float r10 = r10 + r11
            float r19 = r19 + r10
            int r10 = r18.getMeasuredHeight()
            float r10 = (float) r10
            float r10 = r10 + r7
            int r11 = r14.topMargin
            float r11 = (float) r11
            float r10 = r10 + r11
            float r20 = r20 - r10
            r12 = 0
            r14 = 0
            r10 = r9
            r11 = r18
            if (r31 == 0) goto L_0x01e1
            r13 = r22
            r15 = r21
            goto L_0x01e5
        L_0x01e1:
            r13 = r21
            r15 = r22
        L_0x01e5:
            r10.h(r11, r12, r13, r14, r15)
            r10 = r19
            r13 = r20
            goto L_0x01f3
        L_0x01ed:
            r25 = r12
            r26 = r14
            r28 = r15
        L_0x01f3:
            int r12 = r25 + 1
            r14 = r26
            r15 = r28
            goto L_0x00cf
        L_0x01fb:
            int r7 = r9.f21556g
            int r4 = r4 + r7
            int r5 = r5 - r7
            int r8 = r8 + 1
            goto L_0x001e
        L_0x0203:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.w(boolean, boolean, int, int, int, int):void");
    }

    private void x(int i10, int i11) {
        int i12;
        this.f21477p.clear();
        this.f21478q.a();
        this.f21476o.c(this.f21478q, i10, i11);
        this.f21477p = this.f21478q.f21576a;
        this.f21476o.p(i10, i11);
        if (this.f21465d == 3) {
            for (b next : this.f21477p) {
                int i13 = Integer.MIN_VALUE;
                for (int i14 = 0; i14 < next.f21557h; i14++) {
                    View r10 = r(next.f21564o + i14);
                    if (!(r10 == null || r10.getVisibility() == 8)) {
                        LayoutParams layoutParams = (LayoutParams) r10.getLayoutParams();
                        if (this.f21463b != 2) {
                            i12 = r10.getMeasuredHeight() + Math.max(next.f21561l - r10.getBaseline(), layoutParams.topMargin) + layoutParams.bottomMargin;
                        } else {
                            i12 = r10.getMeasuredHeight() + layoutParams.topMargin + Math.max((next.f21561l - r10.getMeasuredHeight()) + r10.getBaseline(), layoutParams.bottomMargin);
                        }
                        i13 = Math.max(i13, i12);
                    }
                }
                next.f21556g = i13;
            }
        }
        this.f21476o.o(i10, i11, getPaddingTop() + getPaddingBottom());
        this.f21476o.X();
        z(this.f21462a, i10, i11, this.f21478q.f21577b);
    }

    private void y(int i10, int i11) {
        this.f21477p.clear();
        this.f21478q.a();
        this.f21476o.f(this.f21478q, i10, i11);
        this.f21477p = this.f21478q.f21576a;
        this.f21476o.p(i10, i11);
        this.f21476o.o(i10, i11, getPaddingLeft() + getPaddingRight());
        this.f21476o.X();
        z(this.f21462a, i10, i11, this.f21478q.f21577b);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0064, code lost:
        if (r1 < r4) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0098, code lost:
        if (r3 < r9) goto L_0x009a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void z(int r9, int r10, int r11, int r12) {
        /*
            r8 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r10)
            int r1 = android.view.View.MeasureSpec.getSize(r10)
            int r2 = android.view.View.MeasureSpec.getMode(r11)
            int r3 = android.view.View.MeasureSpec.getSize(r11)
            if (r9 == 0) goto L_0x0046
            r4 = 1
            if (r9 == r4) goto L_0x0046
            r4 = 2
            if (r9 == r4) goto L_0x0033
            r4 = 3
            if (r9 != r4) goto L_0x001c
            goto L_0x0033
        L_0x001c:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "Invalid flex direction: "
            r11.append(r12)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.<init>(r9)
            throw r10
        L_0x0033:
            int r9 = r8.getLargestMainSize()
            int r4 = r8.getSumOfCrossSize()
            int r5 = r8.getPaddingLeft()
            int r4 = r4 + r5
            int r5 = r8.getPaddingRight()
            int r4 = r4 + r5
            goto L_0x0058
        L_0x0046:
            int r9 = r8.getSumOfCrossSize()
            int r4 = r8.getPaddingTop()
            int r9 = r9 + r4
            int r4 = r8.getPaddingBottom()
            int r9 = r9 + r4
            int r4 = r8.getLargestMainSize()
        L_0x0058:
            r5 = 16777216(0x1000000, float:2.3509887E-38)
            r6 = 1073741824(0x40000000, float:2.0)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r7) goto L_0x008b
            if (r0 == 0) goto L_0x0086
            if (r0 != r6) goto L_0x006f
            if (r1 >= r4) goto L_0x006a
        L_0x0066:
            int r12 = android.view.View.combineMeasuredStates(r12, r5)
        L_0x006a:
            int r10 = android.view.View.resolveSizeAndState(r1, r10, r12)
            goto L_0x0090
        L_0x006f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Unknown width mode is set: "
            r10.append(r11)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x0086:
            int r10 = android.view.View.resolveSizeAndState(r4, r10, r12)
            goto L_0x0090
        L_0x008b:
            if (r1 >= r4) goto L_0x008e
            goto L_0x0066
        L_0x008e:
            r1 = r4
            goto L_0x006a
        L_0x0090:
            r0 = 256(0x100, float:3.59E-43)
            if (r2 == r7) goto L_0x00bf
            if (r2 == 0) goto L_0x00ba
            if (r2 != r6) goto L_0x00a3
            if (r3 >= r9) goto L_0x009e
        L_0x009a:
            int r12 = android.view.View.combineMeasuredStates(r12, r0)
        L_0x009e:
            int r9 = android.view.View.resolveSizeAndState(r3, r11, r12)
            goto L_0x00c4
        L_0x00a3:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Unknown height mode is set: "
            r10.append(r11)
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x00ba:
            int r9 = android.view.View.resolveSizeAndState(r9, r11, r12)
            goto L_0x00c4
        L_0x00bf:
            if (r3 >= r9) goto L_0x00c2
            goto L_0x009a
        L_0x00c2:
            r3 = r9
            goto L_0x009e
        L_0x00c4:
            r8.setMeasuredDimension(r10, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.z(int, int, int, int):void");
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f21475n == null) {
            this.f21475n = new SparseIntArray(getChildCount());
        }
        this.f21474m = this.f21476o.n(view, i10, layoutParams, this.f21475n);
        super.addView(view, i10, layoutParams);
    }

    public void b(View view, int i10, int i11, b bVar) {
        int i12;
        int i13;
        if (s(i10, i11)) {
            if (k()) {
                i13 = bVar.f21554e;
                i12 = this.f21473l;
            } else {
                i13 = bVar.f21554e;
                i12 = this.f21472k;
            }
            bVar.f21554e = i13 + i12;
            bVar.f21555f += i12;
        }
    }

    public int c(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public View d(int i10) {
        return getChildAt(i10);
    }

    public int e(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    public int f(View view) {
        return 0;
    }

    public void g(b bVar) {
        int i10;
        int i11;
        if (k()) {
            if ((this.f21471j & 4) > 0) {
                i11 = bVar.f21554e;
                i10 = this.f21473l;
            } else {
                return;
            }
        } else if ((this.f21470i & 4) > 0) {
            i11 = bVar.f21554e;
            i10 = this.f21472k;
        } else {
            return;
        }
        bVar.f21554e = i11 + i10;
        bVar.f21555f += i10;
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public int getAlignContent() {
        return this.f21466e;
    }

    public int getAlignItems() {
        return this.f21465d;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f21468g;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f21469h;
    }

    public int getFlexDirection() {
        return this.f21462a;
    }

    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f21477p.size());
        for (b next : this.f21477p) {
            if (next.d() != 0) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<b> getFlexLinesInternal() {
        return this.f21477p;
    }

    public int getFlexWrap() {
        return this.f21463b;
    }

    public int getJustifyContent() {
        return this.f21464c;
    }

    public int getLargestMainSize() {
        int i10 = Integer.MIN_VALUE;
        for (b bVar : this.f21477p) {
            i10 = Math.max(i10, bVar.f21554e);
        }
        return i10;
    }

    public int getMaxLine() {
        return this.f21467f;
    }

    public int getShowDividerHorizontal() {
        return this.f21470i;
    }

    public int getShowDividerVertical() {
        return this.f21471j;
    }

    public int getSumOfCrossSize() {
        int size = this.f21477p.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f21477p.get(i11);
            if (t(i11)) {
                i10 += k() ? this.f21472k : this.f21473l;
            }
            if (u(i11)) {
                i10 += k() ? this.f21472k : this.f21473l;
            }
            i10 += bVar.f21556g;
        }
        return i10;
    }

    public View h(int i10) {
        return r(i10);
    }

    public void i(int i10, View view) {
    }

    public int j(View view, int i10, int i11) {
        int i12;
        int i13 = 0;
        if (k()) {
            if (s(i10, i11)) {
                i13 = 0 + this.f21473l;
            }
            if ((this.f21471j & 4) <= 0) {
                return i13;
            }
            i12 = this.f21473l;
        } else {
            if (s(i10, i11)) {
                i13 = 0 + this.f21472k;
            }
            if ((this.f21470i & 4) <= 0) {
                return i13;
            }
            i12 = this.f21472k;
        }
        return i13 + i12;
    }

    public boolean k() {
        int i10 = this.f21462a;
        return i10 == 0 || i10 == 1;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0047, code lost:
        if (r6.f21463b == 2) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0051, code lost:
        if (r6.f21463b == 2) goto L_0x0053;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r7) {
        /*
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.f21469h
            if (r0 != 0) goto L_0x0009
            android.graphics.drawable.Drawable r0 = r6.f21468g
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            int r0 = r6.f21470i
            if (r0 != 0) goto L_0x0012
            int r0 = r6.f21471j
            if (r0 != 0) goto L_0x0012
            return
        L_0x0012:
            int r0 = androidx.core.view.ViewCompat.Z(r6)
            int r1 = r6.f21462a
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x004a
            if (r1 == r4) goto L_0x0040
            if (r1 == r2) goto L_0x0032
            r5 = 3
            if (r1 == r5) goto L_0x0025
            goto L_0x0057
        L_0x0025:
            if (r0 != r4) goto L_0x0028
            r3 = r4
        L_0x0028:
            int r0 = r6.f21463b
            if (r0 != r2) goto L_0x002e
            r3 = r3 ^ 1
        L_0x002e:
            r6.n(r7, r3, r4)
            goto L_0x0057
        L_0x0032:
            if (r0 != r4) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r4 = r3
        L_0x0036:
            int r0 = r6.f21463b
            if (r0 != r2) goto L_0x003c
            r4 = r4 ^ 1
        L_0x003c:
            r6.n(r7, r4, r3)
            goto L_0x0057
        L_0x0040:
            if (r0 == r4) goto L_0x0044
            r0 = r4
            goto L_0x0045
        L_0x0044:
            r0 = r3
        L_0x0045:
            int r1 = r6.f21463b
            if (r1 != r2) goto L_0x0054
            goto L_0x0053
        L_0x004a:
            if (r0 != r4) goto L_0x004e
            r0 = r4
            goto L_0x004f
        L_0x004e:
            r0 = r3
        L_0x004f:
            int r1 = r6.f21463b
            if (r1 != r2) goto L_0x0054
        L_0x0053:
            r3 = r4
        L_0x0054:
            r6.m(r7, r0, r3)
        L_0x0057:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.onDraw(android.graphics.Canvas):void");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004f, code lost:
        if (r0 != 1) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0052, code lost:
        if (r0 == 1) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0056, code lost:
        r1 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            int r0 = androidx.core.view.ViewCompat.Z(r7)
            int r1 = r7.f21462a
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0052
            if (r1 == r3) goto L_0x004f
            r4 = 2
            if (r1 == r4) goto L_0x0039
            r5 = 3
            if (r1 != r5) goto L_0x0020
            if (r0 != r3) goto L_0x0015
            r2 = r3
        L_0x0015:
            int r0 = r7.f21463b
            if (r0 != r4) goto L_0x001d
            r0 = r2 ^ 1
            r1 = r0
            goto L_0x001e
        L_0x001d:
            r1 = r2
        L_0x001e:
            r2 = 1
            goto L_0x0046
        L_0x0020:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid flex direction is set: "
            r1.append(r2)
            int r2 = r7.f21462a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0039:
            if (r0 != r3) goto L_0x003c
            r2 = r3
        L_0x003c:
            int r0 = r7.f21463b
            if (r0 != r4) goto L_0x0044
            r0 = r2 ^ 1
            r1 = r0
            goto L_0x0045
        L_0x0044:
            r1 = r2
        L_0x0045:
            r2 = 0
        L_0x0046:
            r0 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.w(r1, r2, r3, r4, r5, r6)
            goto L_0x005f
        L_0x004f:
            if (r0 == r3) goto L_0x0056
            goto L_0x0054
        L_0x0052:
            if (r0 != r3) goto L_0x0056
        L_0x0054:
            r1 = r3
            goto L_0x0057
        L_0x0056:
            r1 = r2
        L_0x0057:
            r0 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.v(r1, r2, r3, r4, r5)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.onLayout(boolean, int, int, int, int):void");
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (this.f21475n == null) {
            this.f21475n = new SparseIntArray(getChildCount());
        }
        if (this.f21476o.O(this.f21475n)) {
            this.f21474m = this.f21476o.m(this.f21475n);
        }
        int i12 = this.f21462a;
        if (i12 == 0 || i12 == 1) {
            x(i10, i11);
        } else if (i12 == 2 || i12 == 3) {
            y(i10, i11);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f21462a);
        }
    }

    /* renamed from: q */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public View r(int i10) {
        if (i10 < 0) {
            return null;
        }
        int[] iArr = this.f21474m;
        if (i10 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i10]);
    }

    public void setAlignContent(int i10) {
        if (this.f21466e != i10) {
            this.f21466e = i10;
            requestLayout();
        }
    }

    public void setAlignItems(int i10) {
        if (this.f21465d != i10) {
            this.f21465d = i10;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable != this.f21468g) {
            this.f21468g = drawable;
            this.f21472k = drawable != null ? drawable.getIntrinsicHeight() : 0;
            A();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable != this.f21469h) {
            this.f21469h = drawable;
            this.f21473l = drawable != null ? drawable.getIntrinsicWidth() : 0;
            A();
            requestLayout();
        }
    }

    public void setFlexDirection(int i10) {
        if (this.f21462a != i10) {
            this.f21462a = i10;
            requestLayout();
        }
    }

    public void setFlexLines(List<b> list) {
        this.f21477p = list;
    }

    public void setFlexWrap(int i10) {
        if (this.f21463b != i10) {
            this.f21463b = i10;
            requestLayout();
        }
    }

    public void setJustifyContent(int i10) {
        if (this.f21464c != i10) {
            this.f21464c = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.f21467f != i10) {
            this.f21467f = i10;
            requestLayout();
        }
    }

    public void setShowDivider(int i10) {
        setShowDividerVertical(i10);
        setShowDividerHorizontal(i10);
    }

    public void setShowDividerHorizontal(int i10) {
        if (i10 != this.f21470i) {
            this.f21470i = i10;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i10) {
        if (i10 != this.f21471j) {
            this.f21471j = i10;
            requestLayout();
        }
    }
}
