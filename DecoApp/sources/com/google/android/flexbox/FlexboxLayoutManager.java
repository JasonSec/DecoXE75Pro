package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.y;
import com.google.android.flexbox.c;
import java.util.ArrayList;
import java.util.List;

public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements a, RecyclerView.w.b {
    private static final String A = "FlexboxLayoutManager";
    private static final Rect B = new Rect();
    private static final boolean C = false;
    static final /* synthetic */ boolean D = false;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f21489a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f21490b;

    /* renamed from: c  reason: collision with root package name */
    private int f21491c;

    /* renamed from: d  reason: collision with root package name */
    private int f21492d;

    /* renamed from: e  reason: collision with root package name */
    private int f21493e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f21494f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f21495g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public List<b> f21496h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final c f21497i;

    /* renamed from: j  reason: collision with root package name */
    private RecyclerView.s f21498j;

    /* renamed from: k  reason: collision with root package name */
    private RecyclerView.x f21499k;

    /* renamed from: l  reason: collision with root package name */
    private c f21500l;

    /* renamed from: m  reason: collision with root package name */
    private b f21501m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public y f21502n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public y f21503o;

    /* renamed from: p  reason: collision with root package name */
    private SavedState f21504p;

    /* renamed from: q  reason: collision with root package name */
    private int f21505q;

    /* renamed from: r  reason: collision with root package name */
    private int f21506r;

    /* renamed from: s  reason: collision with root package name */
    private int f21507s;

    /* renamed from: t  reason: collision with root package name */
    private int f21508t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f21509u;

    /* renamed from: v  reason: collision with root package name */
    private SparseArray<View> f21510v;

    /* renamed from: w  reason: collision with root package name */
    private final Context f21511w;

    /* renamed from: x  reason: collision with root package name */
    private View f21512x;

    /* renamed from: y  reason: collision with root package name */
    private int f21513y;

    /* renamed from: z  reason: collision with root package name */
    private c.b f21514z;

    public static class LayoutParams extends RecyclerView.m implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        private float f21515e = 0.0f;

        /* renamed from: f  reason: collision with root package name */
        private float f21516f = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        private int f21517g = -1;

        /* renamed from: h  reason: collision with root package name */
        private float f21518h = -1.0f;

        /* renamed from: i  reason: collision with root package name */
        private int f21519i;

        /* renamed from: j  reason: collision with root package name */
        private int f21520j;

        /* renamed from: k  reason: collision with root package name */
        private int f21521k = 16777215;

        /* renamed from: l  reason: collision with root package name */
        private int f21522l = 16777215;

        /* renamed from: m  reason: collision with root package name */
        private boolean f21523m;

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
            super(i10, i11);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        protected LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f21515e = parcel.readFloat();
            this.f21516f = parcel.readFloat();
            this.f21517g = parcel.readInt();
            this.f21518h = parcel.readFloat();
            this.f21519i = parcel.readInt();
            this.f21520j = parcel.readInt();
            this.f21521k = parcel.readInt();
            this.f21522l = parcel.readInt();
            this.f21523m = parcel.readByte() != 0;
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

        public LayoutParams(RecyclerView.m mVar) {
            super(mVar);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((RecyclerView.m) layoutParams);
            this.f21515e = layoutParams.f21515e;
            this.f21516f = layoutParams.f21516f;
            this.f21517g = layoutParams.f21517g;
            this.f21518h = layoutParams.f21518h;
            this.f21519i = layoutParams.f21519i;
            this.f21520j = layoutParams.f21520j;
            this.f21521k = layoutParams.f21521k;
            this.f21522l = layoutParams.f21522l;
            this.f21523m = layoutParams.f21523m;
        }

        public void A(int i10) {
            this.f21522l = i10;
        }

        public int C() {
            return this.topMargin;
        }

        public int C3() {
            return this.rightMargin;
        }

        public void D(int i10) {
            this.f21520j = i10;
        }

        public void E0(float f10) {
            this.f21515e = f10;
        }

        public int F2() {
            return this.bottomMargin;
        }

        public int G3() {
            return this.f21520j;
        }

        public float I() {
            return this.f21515e;
        }

        public int J2() {
            return this.leftMargin;
        }

        public int N3() {
            return this.f21522l;
        }

        public float O() {
            return this.f21518h;
        }

        public void T3(int i10) {
            this.f21517g = i10;
        }

        public boolean U() {
            return this.f21523m;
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
            return 1;
        }

        public int getWidth() {
            return this.width;
        }

        public void l(int i10) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        public int l0() {
            return this.f21521k;
        }

        public void o2(float f10) {
            this.f21516f = f10;
        }

        public int q() {
            return this.f21517g;
        }

        public float r() {
            return this.f21516f;
        }

        public void r3(int i10) {
            this.width = i10;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.f21515e);
            parcel.writeFloat(this.f21516f);
            parcel.writeInt(this.f21517g);
            parcel.writeFloat(this.f21518h);
            parcel.writeInt(this.f21519i);
            parcel.writeInt(this.f21520j);
            parcel.writeInt(this.f21521k);
            parcel.writeInt(this.f21522l);
            parcel.writeByte(this.f21523m ? (byte) 1 : 0);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        public void x(int i10) {
            this.f21521k = i10;
        }

        public void x1(float f10) {
            this.f21518h = f10;
        }

        public void y(boolean z10) {
            this.f21523m = z10;
        }

        public int z() {
            return this.f21519i;
        }

        public void z2(int i10) {
            this.f21519i = i10;
        }
    }

    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f21524a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f21525b;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.f21524a = parcel.readInt();
            this.f21525b = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.f21524a = savedState.f21524a;
            this.f21525b = savedState.f21525b;
        }

        /* access modifiers changed from: private */
        public boolean m(int i10) {
            int i11 = this.f21524a;
            return i11 >= 0 && i11 < i10;
        }

        /* access modifiers changed from: private */
        public void n() {
            this.f21524a = -1;
        }

        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f21524a + ", mAnchorOffset=" + this.f21525b + '}';
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f21524a);
            parcel.writeInt(this.f21525b);
        }
    }

    private class b {

        /* renamed from: i  reason: collision with root package name */
        static final /* synthetic */ boolean f21526i = false;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f21527a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f21528b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f21529c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f21530d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f21531e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public boolean f21532f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public boolean f21533g;

        private b() {
            this.f21530d = 0;
        }

        /* access modifiers changed from: private */
        public void q() {
            int i10;
            if (FlexboxLayoutManager.this.k() || !FlexboxLayoutManager.this.f21494f) {
                if (!this.f21531e) {
                    i10 = FlexboxLayoutManager.this.f21502n.n();
                    this.f21529c = i10;
                }
            } else if (!this.f21531e) {
                i10 = FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f21502n.n();
                this.f21529c = i10;
            }
            i10 = FlexboxLayoutManager.this.f21502n.i();
            this.f21529c = i10;
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0067  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0078  */
        /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void r(android.view.View r4) {
            /*
                r3 = this;
                com.google.android.flexbox.FlexboxLayoutManager r0 = com.google.android.flexbox.FlexboxLayoutManager.this
                int r0 = r0.f21490b
                if (r0 != 0) goto L_0x000f
                com.google.android.flexbox.FlexboxLayoutManager r0 = com.google.android.flexbox.FlexboxLayoutManager.this
                androidx.recyclerview.widget.y r0 = r0.f21503o
                goto L_0x0015
            L_0x000f:
                com.google.android.flexbox.FlexboxLayoutManager r0 = com.google.android.flexbox.FlexboxLayoutManager.this
                androidx.recyclerview.widget.y r0 = r0.f21502n
            L_0x0015:
                com.google.android.flexbox.FlexboxLayoutManager r1 = com.google.android.flexbox.FlexboxLayoutManager.this
                boolean r1 = r1.k()
                if (r1 != 0) goto L_0x0033
                com.google.android.flexbox.FlexboxLayoutManager r1 = com.google.android.flexbox.FlexboxLayoutManager.this
                boolean r1 = r1.f21494f
                if (r1 == 0) goto L_0x0033
                boolean r1 = r3.f21531e
                if (r1 == 0) goto L_0x002e
                int r1 = r0.g(r4)
                goto L_0x003b
            L_0x002e:
                int r0 = r0.d(r4)
                goto L_0x0047
            L_0x0033:
                boolean r1 = r3.f21531e
                if (r1 == 0) goto L_0x0043
                int r1 = r0.d(r4)
            L_0x003b:
                int r0 = r0.p()
                int r1 = r1 + r0
                r3.f21529c = r1
                goto L_0x0049
            L_0x0043:
                int r0 = r0.g(r4)
            L_0x0047:
                r3.f21529c = r0
            L_0x0049:
                com.google.android.flexbox.FlexboxLayoutManager r0 = com.google.android.flexbox.FlexboxLayoutManager.this
                int r4 = r0.getPosition(r4)
                r3.f21527a = r4
                r4 = 0
                r3.f21533g = r4
                com.google.android.flexbox.FlexboxLayoutManager r0 = com.google.android.flexbox.FlexboxLayoutManager.this
                com.google.android.flexbox.c r0 = r0.f21497i
                int[] r0 = r0.f21573c
                int r1 = r3.f21527a
                r2 = -1
                if (r1 == r2) goto L_0x0062
                goto L_0x0063
            L_0x0062:
                r1 = r4
            L_0x0063:
                r0 = r0[r1]
                if (r0 == r2) goto L_0x0068
                r4 = r0
            L_0x0068:
                r3.f21528b = r4
                com.google.android.flexbox.FlexboxLayoutManager r4 = com.google.android.flexbox.FlexboxLayoutManager.this
                java.util.List r4 = r4.f21496h
                int r4 = r4.size()
                int r0 = r3.f21528b
                if (r4 <= r0) goto L_0x008a
                com.google.android.flexbox.FlexboxLayoutManager r4 = com.google.android.flexbox.FlexboxLayoutManager.this
                java.util.List r4 = r4.f21496h
                int r0 = r3.f21528b
                java.lang.Object r4 = r4.get(r0)
                com.google.android.flexbox.b r4 = (com.google.android.flexbox.b) r4
                int r4 = r4.f21564o
                r3.f21527a = r4
            L_0x008a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.b.r(android.view.View):void");
        }

        /* access modifiers changed from: private */
        public void s() {
            this.f21527a = -1;
            this.f21528b = -1;
            this.f21529c = Integer.MIN_VALUE;
            boolean z10 = false;
            this.f21532f = false;
            this.f21533g = false;
            if (!FlexboxLayoutManager.this.k() ? !(FlexboxLayoutManager.this.f21490b != 0 ? FlexboxLayoutManager.this.f21490b != 2 : FlexboxLayoutManager.this.f21489a != 3) : !(FlexboxLayoutManager.this.f21490b != 0 ? FlexboxLayoutManager.this.f21490b != 2 : FlexboxLayoutManager.this.f21489a != 1)) {
                z10 = true;
            }
            this.f21531e = z10;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f21527a + ", mFlexLinePosition=" + this.f21528b + ", mCoordinate=" + this.f21529c + ", mPerpendicularCoordinate=" + this.f21530d + ", mLayoutFromEnd=" + this.f21531e + ", mValid=" + this.f21532f + ", mAssignedFromSavedState=" + this.f21533g + '}';
        }
    }

    private static class c {

        /* renamed from: k  reason: collision with root package name */
        private static final int f21535k = Integer.MIN_VALUE;

        /* renamed from: l  reason: collision with root package name */
        private static final int f21536l = -1;

        /* renamed from: m  reason: collision with root package name */
        private static final int f21537m = 1;

        /* renamed from: n  reason: collision with root package name */
        private static final int f21538n = 1;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f21539a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f21540b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f21541c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f21542d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f21543e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f21544f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f21545g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public int f21546h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public int f21547i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public boolean f21548j;

        private c() {
            this.f21546h = 1;
            this.f21547i = 1;
        }

        static /* synthetic */ int i(c cVar) {
            int i10 = cVar.f21541c;
            cVar.f21541c = i10 + 1;
            return i10;
        }

        static /* synthetic */ int j(c cVar) {
            int i10 = cVar.f21541c;
            cVar.f21541c = i10 - 1;
            return i10;
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
            r2 = r1.f21541c;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean w(androidx.recyclerview.widget.RecyclerView.x r2, java.util.List<com.google.android.flexbox.b> r3) {
            /*
                r1 = this;
                int r0 = r1.f21542d
                if (r0 < 0) goto L_0x0016
                int r2 = r2.d()
                if (r0 >= r2) goto L_0x0016
                int r2 = r1.f21541c
                if (r2 < 0) goto L_0x0016
                int r3 = r3.size()
                if (r2 >= r3) goto L_0x0016
                r2 = 1
                goto L_0x0017
            L_0x0016:
                r2 = 0
            L_0x0017:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.c.w(androidx.recyclerview.widget.RecyclerView$x, java.util.List):boolean");
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f21539a + ", mFlexLinePosition=" + this.f21541c + ", mPosition=" + this.f21542d + ", mOffset=" + this.f21543e + ", mScrollingOffset=" + this.f21544f + ", mLastScrollDelta=" + this.f21545g + ", mItemDirection=" + this.f21546h + ", mLayoutDirection=" + this.f21547i + '}';
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i10) {
        this(context, i10, 1);
    }

    public FlexboxLayoutManager(Context context, int i10, int i11) {
        this.f21493e = -1;
        this.f21496h = new ArrayList();
        this.f21497i = new c(this);
        this.f21501m = new b();
        this.f21505q = -1;
        this.f21506r = Integer.MIN_VALUE;
        this.f21507s = Integer.MIN_VALUE;
        this.f21508t = Integer.MIN_VALUE;
        this.f21510v = new SparseArray<>();
        this.f21513y = -1;
        this.f21514z = new c.b();
        setFlexDirection(i10);
        setFlexWrap(i11);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.f21511w = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        int i12;
        this.f21493e = -1;
        this.f21496h = new ArrayList();
        this.f21497i = new c(this);
        this.f21501m = new b();
        this.f21505q = -1;
        this.f21506r = Integer.MIN_VALUE;
        this.f21507s = Integer.MIN_VALUE;
        this.f21508t = Integer.MIN_VALUE;
        this.f21510v = new SparseArray<>();
        this.f21513y = -1;
        this.f21514z = new c.b();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i10, i11);
        int i13 = properties.orientation;
        if (i13 != 0) {
            i12 = i13 == 1 ? properties.reverseLayout ? 3 : 2 : i12;
            setFlexWrap(1);
            setAlignItems(4);
            setAutoMeasureEnabled(true);
            this.f21511w = context;
        } else if (properties.reverseLayout) {
            setFlexDirection(1);
            setFlexWrap(1);
            setAlignItems(4);
            setAutoMeasureEnabled(true);
            this.f21511w = context;
        } else {
            i12 = 0;
        }
        setFlexDirection(i12);
        setFlexWrap(1);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.f21511w = context;
    }

    private View A(View view, b bVar) {
        boolean k10 = k();
        int childCount = (getChildCount() - bVar.f21557h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.f21494f || k10) {
                    if (this.f21502n.d(view) >= this.f21502n.d(childAt)) {
                    }
                } else if (this.f21502n.g(view) <= this.f21502n.g(childAt)) {
                }
                view = childAt;
            }
        }
        return view;
    }

    private View B(int i10, int i11, boolean z10) {
        int i12 = i11 > i10 ? 1 : -1;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            if (L(childAt, z10)) {
                return childAt;
            }
            i10 += i12;
        }
        return null;
    }

    private View C(int i10, int i11, int i12) {
        v();
        ensureLayoutState();
        int n10 = this.f21502n.n();
        int i13 = this.f21502n.i();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            int position = getPosition(childAt);
            if (position >= 0 && position < i12) {
                if (((RecyclerView.m) childAt.getLayoutParams()).m()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.f21502n.g(childAt) >= n10 && this.f21502n.d(childAt) <= i13) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i10 += i14;
        }
        return view != null ? view : view2;
    }

    private int D(View view) {
        return getDecoratedBottom(view) + ((RecyclerView.m) view.getLayoutParams()).bottomMargin;
    }

    private int E(View view) {
        return getDecoratedLeft(view) - ((RecyclerView.m) view.getLayoutParams()).leftMargin;
    }

    private int F(View view) {
        return getDecoratedRight(view) + ((RecyclerView.m) view.getLayoutParams()).rightMargin;
    }

    private int G(View view) {
        return getDecoratedTop(view) - ((RecyclerView.m) view.getLayoutParams()).topMargin;
    }

    private int I(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        v();
        int i11 = 1;
        boolean unused = this.f21500l.f21548j = true;
        boolean z10 = !k() && this.f21494f;
        if (!z10 ? i10 <= 0 : i10 >= 0) {
            i11 = -1;
        }
        int abs = Math.abs(i10);
        Z(i11, abs);
        int k10 = this.f21500l.f21544f + w(sVar, xVar, this.f21500l);
        if (k10 < 0) {
            return 0;
        }
        if (z10) {
            if (abs > k10) {
                i10 = (-i11) * k10;
            }
        } else if (abs > k10) {
            i10 = i11 * k10;
        }
        this.f21502n.t(-i10);
        int unused2 = this.f21500l.f21545g = i10;
        return i10;
    }

    private int J(int i10) {
        int i11;
        boolean z10 = false;
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        v();
        boolean k10 = k();
        View view = this.f21512x;
        int width = k10 ? view.getWidth() : view.getHeight();
        int width2 = k10 ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            z10 = true;
        }
        if (z10) {
            int abs = Math.abs(i10);
            if (i10 < 0) {
                i11 = Math.min((width2 + this.f21501m.f21530d) - width, abs);
                return -i11;
            } else if (this.f21501m.f21530d + i10 <= 0) {
                return i10;
            }
        } else if (i10 > 0) {
            return Math.min((width2 - this.f21501m.f21530d) - width, i10);
        } else {
            if (this.f21501m.f21530d + i10 >= 0) {
                return i10;
            }
        }
        i11 = this.f21501m.f21530d;
        return -i11;
    }

    private boolean L(View view, boolean z10) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int E = E(view);
        int G = G(view);
        int F = F(view);
        int D2 = D(view);
        return z10 ? (paddingLeft <= E && width >= F) && (paddingTop <= G && height >= D2) : (E >= width || F >= paddingLeft) && (G >= height || D2 >= paddingTop);
    }

    private int M(b bVar, c cVar) {
        return k() ? N(bVar, cVar) : O(bVar, cVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int N(com.google.android.flexbox.b r22, com.google.android.flexbox.FlexboxLayoutManager.c r23) {
        /*
            r21 = this;
            r0 = r21
            r8 = r22
            int r1 = r21.getPaddingLeft()
            int r2 = r21.getPaddingRight()
            int r3 = r21.getWidth()
            int r4 = r23.f21543e
            int r5 = r23.f21547i
            r6 = -1
            if (r5 != r6) goto L_0x001e
            int r5 = r8.f21556g
            int r4 = r4 - r5
        L_0x001e:
            r9 = r4
            int r10 = r23.f21542d
            int r4 = r0.f21491c
            r5 = 0
            r11 = 1
            if (r4 == 0) goto L_0x00ac
            if (r4 == r11) goto L_0x009e
            r6 = 2
            r7 = 1073741824(0x40000000, float:2.0)
            if (r4 == r6) goto L_0x008e
            r6 = 3
            if (r4 == r6) goto L_0x007b
            r6 = 4
            if (r4 == r6) goto L_0x0066
            r6 = 5
            if (r4 != r6) goto L_0x004d
            int r4 = r8.f21557h
            if (r4 == 0) goto L_0x0046
            int r6 = r8.f21554e
            int r6 = r3 - r6
            float r6 = (float) r6
            int r4 = r4 + r11
            float r4 = (float) r4
            float r6 = r6 / r4
            goto L_0x0047
        L_0x0046:
            r6 = r5
        L_0x0047:
            float r1 = (float) r1
            float r1 = r1 + r6
            int r3 = r3 - r2
            float r2 = (float) r3
            float r2 = r2 - r6
            goto L_0x00b0
        L_0x004d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.append(r3)
            int r3 = r0.f21491c
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0066:
            int r4 = r8.f21557h
            if (r4 == 0) goto L_0x0072
            int r6 = r8.f21554e
            int r6 = r3 - r6
            float r6 = (float) r6
            float r4 = (float) r4
            float r6 = r6 / r4
            goto L_0x0073
        L_0x0072:
            r6 = r5
        L_0x0073:
            float r1 = (float) r1
            float r4 = r6 / r7
            float r1 = r1 + r4
            int r3 = r3 - r2
            float r2 = (float) r3
            float r2 = r2 - r4
            goto L_0x00b0
        L_0x007b:
            float r1 = (float) r1
            int r4 = r8.f21557h
            if (r4 == r11) goto L_0x0083
            int r4 = r4 - r11
            float r4 = (float) r4
            goto L_0x0085
        L_0x0083:
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x0085:
            int r6 = r8.f21554e
            int r6 = r3 - r6
            float r6 = (float) r6
            float r6 = r6 / r4
            int r3 = r3 - r2
            float r2 = (float) r3
            goto L_0x00b0
        L_0x008e:
            float r1 = (float) r1
            int r4 = r8.f21554e
            int r6 = r3 - r4
            float r6 = (float) r6
            float r6 = r6 / r7
            float r1 = r1 + r6
            int r2 = r3 - r2
            float r2 = (float) r2
            int r3 = r3 - r4
            float r3 = (float) r3
            float r3 = r3 / r7
            float r2 = r2 - r3
            goto L_0x00af
        L_0x009e:
            int r4 = r8.f21554e
            int r3 = r3 - r4
            int r3 = r3 + r2
            float r2 = (float) r3
            int r4 = r4 - r1
            float r1 = (float) r4
            r6 = r5
            r20 = r2
            r2 = r1
            r1 = r20
            goto L_0x00b0
        L_0x00ac:
            float r1 = (float) r1
            int r3 = r3 - r2
            float r2 = (float) r3
        L_0x00af:
            r6 = r5
        L_0x00b0:
            com.google.android.flexbox.FlexboxLayoutManager$b r3 = r0.f21501m
            int r3 = r3.f21530d
            float r3 = (float) r3
            float r1 = r1 - r3
            com.google.android.flexbox.FlexboxLayoutManager$b r3 = r0.f21501m
            int r3 = r3.f21530d
            float r3 = (float) r3
            float r2 = r2 - r3
            float r12 = java.lang.Math.max(r6, r5)
            int r13 = r22.c()
            r3 = 0
            r14 = r10
        L_0x00ca:
            int r4 = r10 + r13
            if (r14 >= r4) goto L_0x0194
            android.view.View r15 = r0.d(r14)
            if (r15 != 0) goto L_0x00d6
            goto L_0x018f
        L_0x00d6:
            int r4 = r23.f21547i
            if (r4 != r11) goto L_0x00e5
            android.graphics.Rect r4 = B
            r0.calculateItemDecorationsForChild(r15, r4)
            r0.addView(r15)
            goto L_0x00ef
        L_0x00e5:
            android.graphics.Rect r4 = B
            r0.calculateItemDecorationsForChild(r15, r4)
            r0.addView(r15, r3)
            int r3 = r3 + 1
        L_0x00ef:
            r16 = r3
            com.google.android.flexbox.c r3 = r0.f21497i
            long[] r4 = r3.f21574d
            r5 = r4[r14]
            int r3 = r3.y(r5)
            com.google.android.flexbox.c r4 = r0.f21497i
            int r4 = r4.x(r5)
            android.view.ViewGroup$LayoutParams r5 = r15.getLayoutParams()
            r7 = r5
            com.google.android.flexbox.FlexboxLayoutManager$LayoutParams r7 = (com.google.android.flexbox.FlexboxLayoutManager.LayoutParams) r7
            boolean r5 = r0.shouldMeasureChild(r15, r3, r4, r7)
            if (r5 == 0) goto L_0x0111
            r15.measure(r3, r4)
        L_0x0111:
            int r3 = r7.leftMargin
            int r4 = r0.getLeftDecorationWidth(r15)
            int r3 = r3 + r4
            float r3 = (float) r3
            float r17 = r1 + r3
            int r1 = r7.rightMargin
            int r3 = r0.getRightDecorationWidth(r15)
            int r1 = r1 + r3
            float r1 = (float) r1
            float r18 = r2 - r1
            int r1 = r0.getTopDecorationHeight(r15)
            int r5 = r9 + r1
            boolean r1 = r0.f21494f
            if (r1 == 0) goto L_0x014c
            com.google.android.flexbox.c r1 = r0.f21497i
            int r2 = java.lang.Math.round(r18)
            int r3 = r15.getMeasuredWidth()
            int r4 = r2 - r3
            int r6 = java.lang.Math.round(r18)
            int r2 = r15.getMeasuredHeight()
            int r19 = r5 + r2
            r2 = r15
            r3 = r22
            r11 = r7
            r7 = r19
            goto L_0x0166
        L_0x014c:
            r11 = r7
            com.google.android.flexbox.c r1 = r0.f21497i
            int r4 = java.lang.Math.round(r17)
            int r2 = java.lang.Math.round(r17)
            int r3 = r15.getMeasuredWidth()
            int r6 = r2 + r3
            int r2 = r15.getMeasuredHeight()
            int r7 = r5 + r2
            r2 = r15
            r3 = r22
        L_0x0166:
            r1.Q(r2, r3, r4, r5, r6, r7)
            int r1 = r15.getMeasuredWidth()
            int r2 = r11.rightMargin
            int r1 = r1 + r2
            int r2 = r0.getRightDecorationWidth(r15)
            int r1 = r1 + r2
            float r1 = (float) r1
            float r1 = r1 + r12
            float r17 = r17 + r1
            int r1 = r15.getMeasuredWidth()
            int r2 = r11.leftMargin
            int r1 = r1 + r2
            int r2 = r0.getLeftDecorationWidth(r15)
            int r1 = r1 + r2
            float r1 = (float) r1
            float r1 = r1 + r12
            float r18 = r18 - r1
            r3 = r16
            r1 = r17
            r2 = r18
        L_0x018f:
            int r14 = r14 + 1
            r11 = 1
            goto L_0x00ca
        L_0x0194:
            int r1 = r23.f21541c
            com.google.android.flexbox.FlexboxLayoutManager$c r2 = r0.f21500l
            int r2 = r2.f21547i
            int r1 = r1 + r2
            r2 = r23
            int unused = r2.f21541c = r1
            int r1 = r22.a()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.N(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int O(com.google.android.flexbox.b r26, com.google.android.flexbox.FlexboxLayoutManager.c r27) {
        /*
            r25 = this;
            r0 = r25
            r9 = r26
            int r1 = r25.getPaddingTop()
            int r2 = r25.getPaddingBottom()
            int r3 = r25.getHeight()
            int r4 = r27.f21543e
            int r5 = r27.f21543e
            int r6 = r27.f21547i
            r7 = -1
            if (r6 != r7) goto L_0x0023
            int r6 = r9.f21556g
            int r4 = r4 - r6
            int r5 = r5 + r6
        L_0x0023:
            r10 = r4
            r11 = r5
            int r12 = r27.f21542d
            int r4 = r0.f21491c
            r5 = 0
            r13 = 1
            if (r4 == 0) goto L_0x00b2
            if (r4 == r13) goto L_0x00a4
            r6 = 2
            r7 = 1073741824(0x40000000, float:2.0)
            if (r4 == r6) goto L_0x0094
            r6 = 3
            if (r4 == r6) goto L_0x0081
            r6 = 4
            if (r4 == r6) goto L_0x006c
            r6 = 5
            if (r4 != r6) goto L_0x0053
            int r4 = r9.f21557h
            if (r4 == 0) goto L_0x004c
            int r6 = r9.f21554e
            int r6 = r3 - r6
            float r6 = (float) r6
            int r4 = r4 + r13
            float r4 = (float) r4
            float r6 = r6 / r4
            goto L_0x004d
        L_0x004c:
            r6 = r5
        L_0x004d:
            float r1 = (float) r1
            float r1 = r1 + r6
            int r3 = r3 - r2
            float r2 = (float) r3
            float r2 = r2 - r6
            goto L_0x00b6
        L_0x0053:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.append(r3)
            int r3 = r0.f21491c
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x006c:
            int r4 = r9.f21557h
            if (r4 == 0) goto L_0x0078
            int r6 = r9.f21554e
            int r6 = r3 - r6
            float r6 = (float) r6
            float r4 = (float) r4
            float r6 = r6 / r4
            goto L_0x0079
        L_0x0078:
            r6 = r5
        L_0x0079:
            float r1 = (float) r1
            float r4 = r6 / r7
            float r1 = r1 + r4
            int r3 = r3 - r2
            float r2 = (float) r3
            float r2 = r2 - r4
            goto L_0x00b6
        L_0x0081:
            float r1 = (float) r1
            int r4 = r9.f21557h
            if (r4 == r13) goto L_0x0089
            int r4 = r4 - r13
            float r4 = (float) r4
            goto L_0x008b
        L_0x0089:
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x008b:
            int r6 = r9.f21554e
            int r6 = r3 - r6
            float r6 = (float) r6
            float r6 = r6 / r4
            int r3 = r3 - r2
            float r2 = (float) r3
            goto L_0x00b6
        L_0x0094:
            float r1 = (float) r1
            int r4 = r9.f21554e
            int r6 = r3 - r4
            float r6 = (float) r6
            float r6 = r6 / r7
            float r1 = r1 + r6
            int r2 = r3 - r2
            float r2 = (float) r2
            int r3 = r3 - r4
            float r3 = (float) r3
            float r3 = r3 / r7
            float r2 = r2 - r3
            goto L_0x00b5
        L_0x00a4:
            int r4 = r9.f21554e
            int r3 = r3 - r4
            int r3 = r3 + r2
            float r2 = (float) r3
            int r4 = r4 - r1
            float r1 = (float) r4
            r6 = r5
            r24 = r2
            r2 = r1
            r1 = r24
            goto L_0x00b6
        L_0x00b2:
            float r1 = (float) r1
            int r3 = r3 - r2
            float r2 = (float) r3
        L_0x00b5:
            r6 = r5
        L_0x00b6:
            com.google.android.flexbox.FlexboxLayoutManager$b r3 = r0.f21501m
            int r3 = r3.f21530d
            float r3 = (float) r3
            float r1 = r1 - r3
            com.google.android.flexbox.FlexboxLayoutManager$b r3 = r0.f21501m
            int r3 = r3.f21530d
            float r3 = (float) r3
            float r2 = r2 - r3
            float r14 = java.lang.Math.max(r6, r5)
            int r15 = r26.c()
            r3 = 0
            r8 = r12
        L_0x00d0:
            int r4 = r12 + r15
            if (r8 >= r4) goto L_0x01ff
            android.view.View r7 = r0.d(r8)
            if (r7 != 0) goto L_0x00e2
            r23 = r8
            r22 = r13
            r17 = r14
            goto L_0x01f7
        L_0x00e2:
            com.google.android.flexbox.c r4 = r0.f21497i
            long[] r5 = r4.f21574d
            r17 = r14
            r13 = r5[r8]
            int r4 = r4.y(r13)
            com.google.android.flexbox.c r5 = r0.f21497i
            int r5 = r5.x(r13)
            android.view.ViewGroup$LayoutParams r6 = r7.getLayoutParams()
            r13 = r6
            com.google.android.flexbox.FlexboxLayoutManager$LayoutParams r13 = (com.google.android.flexbox.FlexboxLayoutManager.LayoutParams) r13
            boolean r6 = r0.shouldMeasureChild(r7, r4, r5, r13)
            if (r6 == 0) goto L_0x0104
            r7.measure(r4, r5)
        L_0x0104:
            int r4 = r13.topMargin
            int r5 = r0.getTopDecorationHeight(r7)
            int r4 = r4 + r5
            float r4 = (float) r4
            float r14 = r1 + r4
            int r1 = r13.rightMargin
            int r4 = r0.getBottomDecorationHeight(r7)
            int r1 = r1 + r4
            float r1 = (float) r1
            float r18 = r2 - r1
            int r1 = r27.f21547i
            r6 = 1
            if (r1 != r6) goto L_0x0128
            android.graphics.Rect r1 = B
            r0.calculateItemDecorationsForChild(r7, r1)
            r0.addView(r7)
            goto L_0x0132
        L_0x0128:
            android.graphics.Rect r1 = B
            r0.calculateItemDecorationsForChild(r7, r1)
            r0.addView(r7, r3)
            int r3 = r3 + 1
        L_0x0132:
            r16 = r3
            int r1 = r0.getLeftDecorationWidth(r7)
            int r5 = r10 + r1
            int r1 = r0.getRightDecorationWidth(r7)
            int r19 = r11 - r1
            boolean r4 = r0.f21494f
            if (r4 == 0) goto L_0x0191
            boolean r1 = r0.f21495g
            if (r1 == 0) goto L_0x016e
            com.google.android.flexbox.c r1 = r0.f21497i
            int r2 = r7.getMeasuredWidth()
            int r5 = r19 - r2
            int r2 = java.lang.Math.round(r18)
            int r3 = r7.getMeasuredHeight()
            int r20 = r2 - r3
            int r21 = java.lang.Math.round(r18)
            r2 = r7
            r3 = r26
            r22 = r6
            r6 = r20
            r20 = r7
            r7 = r19
            r23 = r8
            r8 = r21
            goto L_0x01cc
        L_0x016e:
            r22 = r6
            r20 = r7
            r23 = r8
            com.google.android.flexbox.c r1 = r0.f21497i
            int r2 = r20.getMeasuredWidth()
            int r5 = r19 - r2
            int r6 = java.lang.Math.round(r14)
            int r2 = java.lang.Math.round(r14)
            int r3 = r20.getMeasuredHeight()
            int r8 = r2 + r3
            r2 = r20
            r3 = r26
            r7 = r19
            goto L_0x01cc
        L_0x0191:
            r22 = r6
            r20 = r7
            r23 = r8
            boolean r1 = r0.f21495g
            if (r1 == 0) goto L_0x01b2
            com.google.android.flexbox.c r1 = r0.f21497i
            int r2 = java.lang.Math.round(r18)
            int r3 = r20.getMeasuredHeight()
            int r6 = r2 - r3
            int r2 = r20.getMeasuredWidth()
            int r7 = r5 + r2
            int r8 = java.lang.Math.round(r18)
            goto L_0x01c8
        L_0x01b2:
            com.google.android.flexbox.c r1 = r0.f21497i
            int r6 = java.lang.Math.round(r14)
            int r2 = r20.getMeasuredWidth()
            int r7 = r5 + r2
            int r2 = java.lang.Math.round(r14)
            int r3 = r20.getMeasuredHeight()
            int r8 = r2 + r3
        L_0x01c8:
            r2 = r20
            r3 = r26
        L_0x01cc:
            r1.R(r2, r3, r4, r5, r6, r7, r8)
            int r1 = r20.getMeasuredHeight()
            int r2 = r13.topMargin
            int r1 = r1 + r2
            r2 = r20
            int r3 = r0.getBottomDecorationHeight(r2)
            int r1 = r1 + r3
            float r1 = (float) r1
            float r1 = r1 + r17
            float r14 = r14 + r1
            int r1 = r2.getMeasuredHeight()
            int r3 = r13.bottomMargin
            int r1 = r1 + r3
            int r2 = r0.getTopDecorationHeight(r2)
            int r1 = r1 + r2
            float r1 = (float) r1
            float r1 = r1 + r17
            float r18 = r18 - r1
            r1 = r14
            r3 = r16
            r2 = r18
        L_0x01f7:
            int r8 = r23 + 1
            r14 = r17
            r13 = r22
            goto L_0x00d0
        L_0x01ff:
            int r1 = r27.f21541c
            com.google.android.flexbox.FlexboxLayoutManager$c r2 = r0.f21500l
            int r2 = r2.f21547i
            int r1 = r1 + r2
            r2 = r27
            int unused = r2.f21541c = r1
            int r1 = r26.a()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.O(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    private void P(RecyclerView.s sVar, c cVar) {
        if (cVar.f21548j) {
            if (cVar.f21547i == -1) {
                Q(sVar, cVar);
            } else {
                R(sVar, cVar);
            }
        }
    }

    private void Q(RecyclerView.s sVar, c cVar) {
        if (cVar.f21544f >= 0) {
            this.f21502n.h();
            int unused = cVar.f21544f;
            int childCount = getChildCount();
            if (childCount != 0) {
                int i10 = childCount - 1;
                int i11 = this.f21497i.f21573c[getPosition(getChildAt(i10))];
                if (i11 != -1) {
                    b bVar = this.f21496h.get(i11);
                    int i12 = i10;
                    while (true) {
                        if (i12 < 0) {
                            break;
                        }
                        View childAt = getChildAt(i12);
                        if (!s(childAt, cVar.f21544f)) {
                            break;
                        }
                        if (bVar.f21564o == getPosition(childAt)) {
                            if (i11 <= 0) {
                                childCount = i12;
                                break;
                            }
                            i11 += cVar.f21547i;
                            bVar = this.f21496h.get(i11);
                            childCount = i12;
                        }
                        i12--;
                    }
                    recycleChildren(sVar, childCount, i10);
                }
            }
        }
    }

    private void R(RecyclerView.s sVar, c cVar) {
        int childCount;
        if (cVar.f21544f >= 0 && (childCount = getChildCount()) != 0) {
            int i10 = this.f21497i.f21573c[getPosition(getChildAt(0))];
            int i11 = -1;
            if (i10 != -1) {
                b bVar = this.f21496h.get(i10);
                int i12 = 0;
                while (true) {
                    if (i12 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i12);
                    if (!t(childAt, cVar.f21544f)) {
                        break;
                    }
                    if (bVar.f21565p == getPosition(childAt)) {
                        if (i10 >= this.f21496h.size() - 1) {
                            i11 = i12;
                            break;
                        }
                        i10 += cVar.f21547i;
                        bVar = this.f21496h.get(i10);
                        i11 = i12;
                    }
                    i12++;
                }
                recycleChildren(sVar, 0, i11);
            }
        }
    }

    private void S() {
        int heightMode = k() ? getHeightMode() : getWidthMode();
        boolean unused = this.f21500l.f21540b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003f, code lost:
        if (r6.f21490b == 2) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0041, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x004c, code lost:
        if (r6.f21490b == 2) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void T() {
        /*
            r6 = this;
            int r0 = r6.getLayoutDirection()
            int r1 = r6.f21489a
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x0043
            if (r1 == r4) goto L_0x0036
            if (r1 == r2) goto L_0x0027
            r5 = 3
            if (r1 == r5) goto L_0x0017
            r6.f21494f = r3
        L_0x0014:
            r6.f21495g = r3
            goto L_0x004f
        L_0x0017:
            if (r0 != r4) goto L_0x001a
            r3 = r4
        L_0x001a:
            r6.f21494f = r3
            int r0 = r6.f21490b
            if (r0 != r2) goto L_0x0024
            r0 = r3 ^ 1
            r6.f21494f = r0
        L_0x0024:
            r6.f21495g = r4
            goto L_0x004f
        L_0x0027:
            if (r0 != r4) goto L_0x002b
            r0 = r4
            goto L_0x002c
        L_0x002b:
            r0 = r3
        L_0x002c:
            r6.f21494f = r0
            int r1 = r6.f21490b
            if (r1 != r2) goto L_0x0014
            r0 = r0 ^ r4
            r6.f21494f = r0
            goto L_0x0014
        L_0x0036:
            if (r0 == r4) goto L_0x003a
            r0 = r4
            goto L_0x003b
        L_0x003a:
            r0 = r3
        L_0x003b:
            r6.f21494f = r0
            int r0 = r6.f21490b
            if (r0 != r2) goto L_0x0014
        L_0x0041:
            r3 = r4
            goto L_0x0014
        L_0x0043:
            if (r0 != r4) goto L_0x0047
            r0 = r4
            goto L_0x0048
        L_0x0047:
            r0 = r3
        L_0x0048:
            r6.f21494f = r0
            int r0 = r6.f21490b
            if (r0 != r2) goto L_0x0014
            goto L_0x0041
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.T():void");
    }

    private boolean U(RecyclerView.x xVar, b bVar) {
        boolean z10 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View z11 = bVar.f21531e ? z(xVar.d()) : x(xVar.d());
        if (z11 == null) {
            return false;
        }
        bVar.r(z11);
        if (!xVar.j() && supportsPredictiveItemAnimations()) {
            if (this.f21502n.g(z11) >= this.f21502n.i() || this.f21502n.d(z11) < this.f21502n.n()) {
                z10 = true;
            }
            if (z10) {
                int unused = bVar.f21529c = bVar.f21531e ? this.f21502n.i() : this.f21502n.n();
            }
        }
        return true;
    }

    private boolean V(RecyclerView.x xVar, b bVar, SavedState savedState) {
        int i10;
        boolean z10 = false;
        if (!xVar.j() && (i10 = this.f21505q) != -1) {
            if (i10 < 0 || i10 >= xVar.d()) {
                this.f21505q = -1;
                this.f21506r = Integer.MIN_VALUE;
            } else {
                int unused = bVar.f21527a = this.f21505q;
                int unused2 = bVar.f21528b = this.f21497i.f21573c[bVar.f21527a];
                SavedState savedState2 = this.f21504p;
                if (savedState2 != null && savedState2.m(xVar.d())) {
                    int unused3 = bVar.f21529c = this.f21502n.n() + savedState.f21525b;
                    boolean unused4 = bVar.f21533g = true;
                    int unused5 = bVar.f21528b = -1;
                    return true;
                } else if (this.f21506r == Integer.MIN_VALUE) {
                    View findViewByPosition = findViewByPosition(this.f21505q);
                    if (findViewByPosition == null) {
                        if (getChildCount() > 0) {
                            if (this.f21505q < getPosition(getChildAt(0))) {
                                z10 = true;
                            }
                            boolean unused6 = bVar.f21531e = z10;
                        }
                        bVar.q();
                    } else if (this.f21502n.e(findViewByPosition) > this.f21502n.o()) {
                        bVar.q();
                        return true;
                    } else if (this.f21502n.g(findViewByPosition) - this.f21502n.n() < 0) {
                        int unused7 = bVar.f21529c = this.f21502n.n();
                        boolean unused8 = bVar.f21531e = false;
                        return true;
                    } else if (this.f21502n.i() - this.f21502n.d(findViewByPosition) < 0) {
                        int unused9 = bVar.f21529c = this.f21502n.i();
                        boolean unused10 = bVar.f21531e = true;
                        return true;
                    } else {
                        int unused11 = bVar.f21529c = bVar.f21531e ? this.f21502n.d(findViewByPosition) + this.f21502n.p() : this.f21502n.g(findViewByPosition);
                    }
                    return true;
                } else {
                    int unused12 = bVar.f21529c = (k() || !this.f21494f) ? this.f21502n.n() + this.f21506r : this.f21506r - this.f21502n.j();
                    return true;
                }
            }
        }
        return false;
    }

    private void W(RecyclerView.x xVar, b bVar) {
        if (!V(xVar, bVar, this.f21504p) && !U(xVar, bVar)) {
            bVar.q();
            int unused = bVar.f21527a = 0;
            int unused2 = bVar.f21528b = 0;
        }
    }

    private void X(int i10) {
        if (i10 < findLastVisibleItemPosition()) {
            int childCount = getChildCount();
            this.f21497i.t(childCount);
            this.f21497i.u(childCount);
            this.f21497i.s(childCount);
            if (i10 < this.f21497i.f21573c.length) {
                this.f21513y = i10;
                View childClosestToStart = getChildClosestToStart();
                if (childClosestToStart != null) {
                    this.f21505q = getPosition(childClosestToStart);
                    this.f21506r = (k() || !this.f21494f) ? this.f21502n.g(childClosestToStart) - this.f21502n.n() : this.f21502n.d(childClosestToStart) + this.f21502n.j();
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x012d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Y(int r12) {
        /*
            r11 = this;
            int r0 = r11.getWidth()
            int r1 = r11.getWidthMode()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r1)
            int r1 = r11.getHeight()
            int r2 = r11.getHeightMode()
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)
            int r2 = r11.getWidth()
            int r3 = r11.getHeight()
            boolean r4 = r11.k()
            r5 = 1
            r6 = 0
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 == 0) goto L_0x0047
            int r4 = r11.f21507s
            if (r4 == r7) goto L_0x0031
            if (r4 == r2) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r5 = r6
        L_0x0032:
            com.google.android.flexbox.FlexboxLayoutManager$c r4 = r11.f21500l
            boolean r4 = r4.f21540b
            if (r4 == 0) goto L_0x0064
            android.content.Context r4 = r11.f21511w
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = r4.heightPixels
            goto L_0x006a
        L_0x0047:
            int r4 = r11.f21508t
            if (r4 == r7) goto L_0x004e
            if (r4 == r3) goto L_0x004e
            goto L_0x004f
        L_0x004e:
            r5 = r6
        L_0x004f:
            com.google.android.flexbox.FlexboxLayoutManager$c r4 = r11.f21500l
            boolean r4 = r4.f21540b
            if (r4 == 0) goto L_0x0064
            android.content.Context r4 = r11.f21511w
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = r4.widthPixels
            goto L_0x006a
        L_0x0064:
            com.google.android.flexbox.FlexboxLayoutManager$c r4 = r11.f21500l
            int r4 = r4.f21539a
        L_0x006a:
            r6 = r4
            r11.f21507s = r2
            r11.f21508t = r3
            int r2 = r11.f21513y
            r3 = -1
            if (r2 != r3) goto L_0x00de
            int r4 = r11.f21505q
            if (r4 != r3) goto L_0x007a
            if (r5 == 0) goto L_0x00de
        L_0x007a:
            com.google.android.flexbox.FlexboxLayoutManager$b r12 = r11.f21501m
            boolean r12 = r12.f21531e
            if (r12 == 0) goto L_0x0083
            return
        L_0x0083:
            java.util.List<com.google.android.flexbox.b> r12 = r11.f21496h
            r12.clear()
            com.google.android.flexbox.c$b r12 = r11.f21514z
            r12.a()
            boolean r12 = r11.k()
            com.google.android.flexbox.c r2 = r11.f21497i
            com.google.android.flexbox.c$b r3 = r11.f21514z
            if (r12 == 0) goto L_0x00a5
            com.google.android.flexbox.FlexboxLayoutManager$b r12 = r11.f21501m
            int r7 = r12.f21527a
            java.util.List<com.google.android.flexbox.b> r8 = r11.f21496h
            r4 = r0
            r5 = r1
            r2.e(r3, r4, r5, r6, r7, r8)
            goto L_0x00b2
        L_0x00a5:
            com.google.android.flexbox.FlexboxLayoutManager$b r12 = r11.f21501m
            int r7 = r12.f21527a
            java.util.List<com.google.android.flexbox.b> r8 = r11.f21496h
            r4 = r0
            r5 = r1
            r2.h(r3, r4, r5, r6, r7, r8)
        L_0x00b2:
            com.google.android.flexbox.c$b r12 = r11.f21514z
            java.util.List<com.google.android.flexbox.b> r12 = r12.f21576a
            r11.f21496h = r12
            com.google.android.flexbox.c r12 = r11.f21497i
            r12.p(r0, r1)
            com.google.android.flexbox.c r12 = r11.f21497i
            r12.X()
            com.google.android.flexbox.FlexboxLayoutManager$b r12 = r11.f21501m
            com.google.android.flexbox.c r0 = r11.f21497i
            int[] r0 = r0.f21573c
            int r1 = r12.f21527a
            r0 = r0[r1]
            int unused = r12.f21528b = r0
            com.google.android.flexbox.FlexboxLayoutManager$c r12 = r11.f21500l
            com.google.android.flexbox.FlexboxLayoutManager$b r0 = r11.f21501m
            int r0 = r0.f21528b
            int unused = r12.f21541c = r0
            goto L_0x0170
        L_0x00de:
            if (r2 == r3) goto L_0x00eb
            com.google.android.flexbox.FlexboxLayoutManager$b r3 = r11.f21501m
            int r3 = r3.f21527a
            int r2 = java.lang.Math.min(r2, r3)
            goto L_0x00f1
        L_0x00eb:
            com.google.android.flexbox.FlexboxLayoutManager$b r2 = r11.f21501m
            int r2 = r2.f21527a
        L_0x00f1:
            r10 = r2
            com.google.android.flexbox.c$b r2 = r11.f21514z
            r2.a()
            boolean r2 = r11.k()
            if (r2 == 0) goto L_0x012d
            java.util.List<com.google.android.flexbox.b> r2 = r11.f21496h
            int r2 = r2.size()
            if (r2 <= 0) goto L_0x011b
            com.google.android.flexbox.c r12 = r11.f21497i
            java.util.List<com.google.android.flexbox.b> r2 = r11.f21496h
            r12.j(r2, r10)
            com.google.android.flexbox.c r2 = r11.f21497i
            com.google.android.flexbox.c$b r3 = r11.f21514z
            com.google.android.flexbox.FlexboxLayoutManager$b r12 = r11.f21501m
            int r8 = r12.f21527a
            java.util.List<com.google.android.flexbox.b> r9 = r11.f21496h
            r4 = r0
            r5 = r1
            goto L_0x014a
        L_0x011b:
            com.google.android.flexbox.c r2 = r11.f21497i
            r2.s(r12)
            com.google.android.flexbox.c r2 = r11.f21497i
            com.google.android.flexbox.c$b r3 = r11.f21514z
            r7 = 0
            java.util.List<com.google.android.flexbox.b> r8 = r11.f21496h
            r4 = r0
            r5 = r1
            r2.d(r3, r4, r5, r6, r7, r8)
            goto L_0x0160
        L_0x012d:
            java.util.List<com.google.android.flexbox.b> r2 = r11.f21496h
            int r2 = r2.size()
            if (r2 <= 0) goto L_0x014f
            com.google.android.flexbox.c r12 = r11.f21497i
            java.util.List<com.google.android.flexbox.b> r2 = r11.f21496h
            r12.j(r2, r10)
            com.google.android.flexbox.c r2 = r11.f21497i
            com.google.android.flexbox.c$b r3 = r11.f21514z
            com.google.android.flexbox.FlexboxLayoutManager$b r12 = r11.f21501m
            int r8 = r12.f21527a
            java.util.List<com.google.android.flexbox.b> r9 = r11.f21496h
            r4 = r1
            r5 = r0
        L_0x014a:
            r7 = r10
            r2.b(r3, r4, r5, r6, r7, r8, r9)
            goto L_0x0160
        L_0x014f:
            com.google.android.flexbox.c r2 = r11.f21497i
            r2.s(r12)
            com.google.android.flexbox.c r2 = r11.f21497i
            com.google.android.flexbox.c$b r3 = r11.f21514z
            r7 = 0
            java.util.List<com.google.android.flexbox.b> r8 = r11.f21496h
            r4 = r0
            r5 = r1
            r2.g(r3, r4, r5, r6, r7, r8)
        L_0x0160:
            com.google.android.flexbox.c$b r12 = r11.f21514z
            java.util.List<com.google.android.flexbox.b> r12 = r12.f21576a
            r11.f21496h = r12
            com.google.android.flexbox.c r12 = r11.f21497i
            r12.q(r0, r1, r10)
            com.google.android.flexbox.c r12 = r11.f21497i
            r12.Y(r10)
        L_0x0170:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.Y(int):void");
    }

    private void Z(int i10, int i11) {
        int unused = this.f21500l.f21547i = i10;
        boolean k10 = k();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int i12 = 0;
        boolean z10 = !k10 && this.f21494f;
        if (i10 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            int unused2 = this.f21500l.f21543e = this.f21502n.d(childAt);
            int position = getPosition(childAt);
            View A2 = A(childAt, this.f21496h.get(this.f21497i.f21573c[position]));
            int unused3 = this.f21500l.f21546h = 1;
            c cVar = this.f21500l;
            int unused4 = cVar.f21542d = position + cVar.f21546h;
            if (this.f21497i.f21573c.length <= this.f21500l.f21542d) {
                int unused5 = this.f21500l.f21541c = -1;
            } else {
                c cVar2 = this.f21500l;
                int unused6 = cVar2.f21541c = this.f21497i.f21573c[cVar2.f21542d];
            }
            if (z10) {
                int unused7 = this.f21500l.f21543e = this.f21502n.g(A2);
                int unused8 = this.f21500l.f21544f = (-this.f21502n.g(A2)) + this.f21502n.n();
                c cVar3 = this.f21500l;
                if (cVar3.f21544f >= 0) {
                    i12 = this.f21500l.f21544f;
                }
                int unused9 = cVar3.f21544f = i12;
            } else {
                int unused10 = this.f21500l.f21543e = this.f21502n.d(A2);
                int unused11 = this.f21500l.f21544f = this.f21502n.d(A2) - this.f21502n.i();
            }
            if ((this.f21500l.f21541c == -1 || this.f21500l.f21541c > this.f21496h.size() - 1) && this.f21500l.f21542d <= getFlexItemCount()) {
                int k11 = i11 - this.f21500l.f21544f;
                this.f21514z.a();
                if (k11 > 0) {
                    c cVar4 = this.f21497i;
                    c.b bVar = this.f21514z;
                    int n10 = this.f21500l.f21542d;
                    List<b> list = this.f21496h;
                    int i13 = makeMeasureSpec;
                    int i14 = makeMeasureSpec2;
                    if (k10) {
                        cVar4.d(bVar, i13, i14, k11, n10, list);
                    } else {
                        cVar4.g(bVar, i13, i14, k11, n10, list);
                    }
                    this.f21497i.q(makeMeasureSpec, makeMeasureSpec2, this.f21500l.f21542d);
                    this.f21497i.Y(this.f21500l.f21542d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            int unused12 = this.f21500l.f21543e = this.f21502n.g(childAt2);
            int position2 = getPosition(childAt2);
            View y10 = y(childAt2, this.f21496h.get(this.f21497i.f21573c[position2]));
            int unused13 = this.f21500l.f21546h = 1;
            int i15 = this.f21497i.f21573c[position2];
            if (i15 == -1) {
                i15 = 0;
            }
            if (i15 > 0) {
                int unused14 = this.f21500l.f21542d = position2 - this.f21496h.get(i15 - 1).c();
            } else {
                int unused15 = this.f21500l.f21542d = -1;
            }
            int unused16 = this.f21500l.f21541c = i15 > 0 ? i15 - 1 : 0;
            c cVar5 = this.f21500l;
            y yVar = this.f21502n;
            if (z10) {
                int unused17 = cVar5.f21543e = yVar.d(y10);
                int unused18 = this.f21500l.f21544f = this.f21502n.d(y10) - this.f21502n.i();
                c cVar6 = this.f21500l;
                if (cVar6.f21544f >= 0) {
                    i12 = this.f21500l.f21544f;
                }
                int unused19 = cVar6.f21544f = i12;
            } else {
                int unused20 = cVar5.f21543e = yVar.g(y10);
                int unused21 = this.f21500l.f21544f = (-this.f21502n.g(y10)) + this.f21502n.n();
            }
        }
        c cVar7 = this.f21500l;
        int unused22 = cVar7.f21539a = i11 - cVar7.f21544f;
    }

    private void a0(b bVar, boolean z10, boolean z11) {
        c cVar;
        int i10;
        int i11;
        if (z11) {
            S();
        } else {
            boolean unused = this.f21500l.f21540b = false;
        }
        if (k() || !this.f21494f) {
            cVar = this.f21500l;
            i11 = this.f21502n.i();
            i10 = bVar.f21529c;
        } else {
            cVar = this.f21500l;
            i11 = bVar.f21529c;
            i10 = getPaddingRight();
        }
        int unused2 = cVar.f21539a = i11 - i10;
        int unused3 = this.f21500l.f21542d = bVar.f21527a;
        int unused4 = this.f21500l.f21546h = 1;
        int unused5 = this.f21500l.f21547i = 1;
        int unused6 = this.f21500l.f21543e = bVar.f21529c;
        int unused7 = this.f21500l.f21544f = Integer.MIN_VALUE;
        int unused8 = this.f21500l.f21541c = bVar.f21528b;
        if (z10 && this.f21496h.size() > 1 && bVar.f21528b >= 0 && bVar.f21528b < this.f21496h.size() - 1) {
            c.i(this.f21500l);
            c cVar2 = this.f21500l;
            int unused9 = cVar2.f21542d = cVar2.f21542d + this.f21496h.get(bVar.f21528b).c();
        }
    }

    private void b0(b bVar, boolean z10, boolean z11) {
        c cVar;
        int i10;
        if (z11) {
            S();
        } else {
            boolean unused = this.f21500l.f21540b = false;
        }
        if (k() || !this.f21494f) {
            cVar = this.f21500l;
            i10 = bVar.f21529c;
        } else {
            cVar = this.f21500l;
            i10 = this.f21512x.getWidth() - bVar.f21529c;
        }
        int unused2 = cVar.f21539a = i10 - this.f21502n.n();
        int unused3 = this.f21500l.f21542d = bVar.f21527a;
        int unused4 = this.f21500l.f21546h = 1;
        int unused5 = this.f21500l.f21547i = -1;
        int unused6 = this.f21500l.f21543e = bVar.f21529c;
        int unused7 = this.f21500l.f21544f = Integer.MIN_VALUE;
        int unused8 = this.f21500l.f21541c = bVar.f21528b;
        if (z10 && bVar.f21528b > 0 && this.f21496h.size() > bVar.f21528b) {
            c.j(this.f21500l);
            c cVar2 = this.f21500l;
            int unused9 = cVar2.f21542d = cVar2.f21542d - this.f21496h.get(bVar.f21528b).c();
        }
    }

    private int computeScrollExtent(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        int d10 = xVar.d();
        v();
        View x10 = x(d10);
        View z10 = z(d10);
        if (xVar.d() == 0 || x10 == null || z10 == null) {
            return 0;
        }
        return Math.min(this.f21502n.o(), this.f21502n.d(z10) - this.f21502n.g(x10));
    }

    private int computeScrollOffset(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        int d10 = xVar.d();
        View x10 = x(d10);
        View z10 = z(d10);
        if (!(xVar.d() == 0 || x10 == null || z10 == null)) {
            int position = getPosition(x10);
            int position2 = getPosition(z10);
            int abs = Math.abs(this.f21502n.d(z10) - this.f21502n.g(x10));
            int[] iArr = this.f21497i.f21573c;
            int i10 = iArr[position];
            if (!(i10 == 0 || i10 == -1)) {
                return Math.round((((float) i10) * (((float) abs) / ((float) ((iArr[position2] - i10) + 1)))) + ((float) (this.f21502n.n() - this.f21502n.g(x10))));
            }
        }
        return 0;
    }

    private int computeScrollRange(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        int d10 = xVar.d();
        View x10 = x(d10);
        View z10 = z(d10);
        if (xVar.d() == 0 || x10 == null || z10 == null) {
            return 0;
        }
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((((float) Math.abs(this.f21502n.d(z10) - this.f21502n.g(x10))) / ((float) ((findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1))) * ((float) xVar.d()));
    }

    private void ensureLayoutState() {
        if (this.f21500l == null) {
            this.f21500l = new c();
        }
    }

    private int fixLayoutEndGap(int i10, RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int i11;
        int i12;
        if (!k() && this.f21494f) {
            int n10 = i10 - this.f21502n.n();
            if (n10 <= 0) {
                return 0;
            }
            i11 = I(n10, sVar, xVar);
        } else {
            int i13 = this.f21502n.i() - i10;
            if (i13 <= 0) {
                return 0;
            }
            i11 = -I(-i13, sVar, xVar);
        }
        int i14 = i10 + i11;
        if (!z10 || (i12 = this.f21502n.i() - i14) <= 0) {
            return i11;
        }
        this.f21502n.t(i12);
        return i12 + i11;
    }

    private int fixLayoutStartGap(int i10, RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int i11;
        int n10;
        if (k() || !this.f21494f) {
            int n11 = i10 - this.f21502n.n();
            if (n11 <= 0) {
                return 0;
            }
            i11 = -I(n11, sVar, xVar);
        } else {
            int i12 = this.f21502n.i() - i10;
            if (i12 <= 0) {
                return 0;
            }
            i11 = I(-i12, sVar, xVar);
        }
        int i13 = i10 + i11;
        if (!z10 || (n10 = i13 - this.f21502n.n()) <= 0) {
            return i11;
        }
        this.f21502n.t(-n10);
        return i11 - n10;
    }

    private View getChildClosestToStart() {
        return getChildAt(0);
    }

    private static boolean isMeasurementUpToDate(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i10;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i10;
        }
        return true;
    }

    private void recycleChildren(RecyclerView.s sVar, int i10, int i11) {
        while (i11 >= i10) {
            removeAndRecycleViewAt(i11, sVar);
            i11--;
        }
    }

    private boolean s(View view, int i10) {
        return (k() || !this.f21494f) ? this.f21502n.g(view) >= this.f21502n.h() - i10 : this.f21502n.d(view) <= i10;
    }

    private boolean shouldMeasureChild(View view, int i10, int i11, RecyclerView.m mVar) {
        return view.isLayoutRequested() || !isMeasurementCacheEnabled() || !isMeasurementUpToDate(view.getWidth(), i10, mVar.width) || !isMeasurementUpToDate(view.getHeight(), i11, mVar.height);
    }

    private boolean t(View view, int i10) {
        return (k() || !this.f21494f) ? this.f21502n.d(view) <= i10 : this.f21502n.h() - this.f21502n.g(view) <= i10;
    }

    private void u() {
        this.f21496h.clear();
        this.f21501m.s();
        int unused = this.f21501m.f21530d = 0;
    }

    private void v() {
        y yVar;
        if (this.f21502n == null) {
            if (!k() ? this.f21490b != 0 : this.f21490b == 0) {
                this.f21502n = y.a(this);
                yVar = y.c(this);
            } else {
                this.f21502n = y.c(this);
                yVar = y.a(this);
            }
            this.f21503o = yVar;
        }
    }

    private int w(RecyclerView.s sVar, RecyclerView.x xVar, c cVar) {
        if (cVar.f21544f != Integer.MIN_VALUE) {
            if (cVar.f21539a < 0) {
                int unused = cVar.f21544f = cVar.f21544f + cVar.f21539a;
            }
            P(sVar, cVar);
        }
        int e10 = cVar.f21539a;
        int e11 = cVar.f21539a;
        boolean k10 = k();
        int i10 = 0;
        while (true) {
            if ((e11 > 0 || this.f21500l.f21540b) && cVar.w(xVar, this.f21496h)) {
                b bVar = this.f21496h.get(cVar.f21541c);
                int unused2 = cVar.f21542d = bVar.f21564o;
                i10 += M(bVar, cVar);
                int unused3 = cVar.f21543e = (k10 || !this.f21494f) ? cVar.f21543e + (bVar.a() * cVar.f21547i) : cVar.f21543e - (bVar.a() * cVar.f21547i);
                e11 -= bVar.a();
            }
        }
        int unused4 = cVar.f21539a = cVar.f21539a - i10;
        if (cVar.f21544f != Integer.MIN_VALUE) {
            int unused5 = cVar.f21544f = cVar.f21544f + i10;
            if (cVar.f21539a < 0) {
                int unused6 = cVar.f21544f = cVar.f21544f + cVar.f21539a;
            }
            P(sVar, cVar);
        }
        return e10 - cVar.f21539a;
    }

    private View x(int i10) {
        int i11;
        View C2 = C(0, getChildCount(), i10);
        if (C2 == null || (i11 = this.f21497i.f21573c[getPosition(C2)]) == -1) {
            return null;
        }
        return y(C2, this.f21496h.get(i11));
    }

    private View y(View view, b bVar) {
        boolean k10 = k();
        int i10 = bVar.f21557h;
        for (int i11 = 1; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.f21494f || k10) {
                    if (this.f21502n.g(view) <= this.f21502n.g(childAt)) {
                    }
                } else if (this.f21502n.d(view) >= this.f21502n.d(childAt)) {
                }
                view = childAt;
            }
        }
        return view;
    }

    private View z(int i10) {
        View C2 = C(getChildCount() - 1, -1, i10);
        if (C2 == null) {
            return null;
        }
        return A(C2, this.f21496h.get(this.f21497i.f21573c[getPosition(C2)]));
    }

    /* access modifiers changed from: package-private */
    public int H(int i10) {
        return this.f21497i.f21573c[i10];
    }

    /* access modifiers changed from: package-private */
    public boolean K() {
        return this.f21494f;
    }

    public void b(View view, int i10, int i11, b bVar) {
        int i12;
        int i13;
        calculateItemDecorationsForChild(view, B);
        if (k()) {
            i12 = getLeftDecorationWidth(view);
            i13 = getRightDecorationWidth(view);
        } else {
            i12 = getTopDecorationHeight(view);
            i13 = getBottomDecorationHeight(view);
        }
        int i14 = i12 + i13;
        bVar.f21554e += i14;
        bVar.f21555f += i14;
    }

    public int c(int i10, int i11, int i12) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i11, i12, canScrollHorizontally());
    }

    public boolean canScrollHorizontally() {
        if (this.f21490b == 0) {
            return k();
        }
        if (k()) {
            int width = getWidth();
            View view = this.f21512x;
            return width > (view != null ? view.getWidth() : 0);
        }
    }

    public boolean canScrollVertically() {
        if (this.f21490b == 0) {
            return !k();
        }
        if (k()) {
            return true;
        }
        int height = getHeight();
        View view = this.f21512x;
        return height > (view != null ? view.getHeight() : 0);
    }

    public boolean checkLayoutParams(RecyclerView.m mVar) {
        return mVar instanceof LayoutParams;
    }

    public int computeHorizontalScrollExtent(RecyclerView.x xVar) {
        return computeScrollExtent(xVar);
    }

    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return computeScrollOffset(xVar);
    }

    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return computeScrollRange(xVar);
    }

    public PointF computeScrollVectorForPosition(int i10) {
        if (getChildCount() == 0) {
            return null;
        }
        int i11 = i10 < getPosition(getChildAt(0)) ? -1 : 1;
        return k() ? new PointF(0.0f, (float) i11) : new PointF((float) i11, 0.0f);
    }

    public int computeVerticalScrollExtent(RecyclerView.x xVar) {
        return computeScrollExtent(xVar);
    }

    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return computeScrollOffset(xVar);
    }

    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return computeScrollRange(xVar);
    }

    public View d(int i10) {
        View view = this.f21510v.get(i10);
        return view != null ? view : this.f21498j.p(i10);
    }

    public int e(int i10, int i11, int i12) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i11, i12, canScrollVertically());
    }

    public int f(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (k()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View B2 = B(0, getChildCount(), true);
        if (B2 == null) {
            return -1;
        }
        return getPosition(B2);
    }

    public int findFirstVisibleItemPosition() {
        View B2 = B(0, getChildCount(), false);
        if (B2 == null) {
            return -1;
        }
        return getPosition(B2);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View B2 = B(getChildCount() - 1, -1, true);
        if (B2 == null) {
            return -1;
        }
        return getPosition(B2);
    }

    public int findLastVisibleItemPosition() {
        View B2 = B(getChildCount() - 1, -1, false);
        if (B2 == null) {
            return -1;
        }
        return getPosition(B2);
    }

    public void g(b bVar) {
    }

    public RecyclerView.m generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public RecyclerView.m generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public int getAlignContent() {
        return 5;
    }

    public int getAlignItems() {
        return this.f21492d;
    }

    public int getFlexDirection() {
        return this.f21489a;
    }

    public int getFlexItemCount() {
        return this.f21499k.d();
    }

    public List<b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f21496h.size());
        int size = this.f21496h.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f21496h.get(i10);
            if (bVar.c() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public List<b> getFlexLinesInternal() {
        return this.f21496h;
    }

    public int getFlexWrap() {
        return this.f21490b;
    }

    public int getJustifyContent() {
        return this.f21491c;
    }

    public int getLargestMainSize() {
        if (this.f21496h.size() == 0) {
            return 0;
        }
        int size = this.f21496h.size();
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = Math.max(i10, this.f21496h.get(i11).f21554e);
        }
        return i10;
    }

    public int getMaxLine() {
        return this.f21493e;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.f21509u;
    }

    public int getSumOfCrossSize() {
        int size = this.f21496h.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += this.f21496h.get(i11).f21556g;
        }
        return i10;
    }

    public View h(int i10) {
        return d(i10);
    }

    public void i(int i10, View view) {
        this.f21510v.put(i10, view);
    }

    public int j(View view, int i10, int i11) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (k()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    public boolean k() {
        int i10 = this.f21489a;
        return i10 == 0 || i10 == 1;
    }

    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f21512x = (View) recyclerView.getParent();
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.s sVar) {
        super.onDetachedFromWindow(recyclerView, sVar);
        if (this.f21509u) {
            removeAndRecycleAllViews(sVar);
            sVar.d();
        }
    }

    public void onItemsAdded(@NonNull RecyclerView recyclerView, int i10, int i11) {
        super.onItemsAdded(recyclerView, i10, i11);
        X(i10);
    }

    public void onItemsMoved(@NonNull RecyclerView recyclerView, int i10, int i11, int i12) {
        super.onItemsMoved(recyclerView, i10, i11, i12);
        X(Math.min(i10, i11));
    }

    public void onItemsRemoved(@NonNull RecyclerView recyclerView, int i10, int i11) {
        super.onItemsRemoved(recyclerView, i10, i11);
        X(i10);
    }

    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i10, int i11) {
        super.onItemsUpdated(recyclerView, i10, i11);
        X(i10);
    }

    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i10, int i11, Object obj) {
        super.onItemsUpdated(recyclerView, i10, i11, obj);
        X(i10);
    }

    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        int i10;
        int i11;
        this.f21498j = sVar;
        this.f21499k = xVar;
        int d10 = xVar.d();
        if (d10 != 0 || !xVar.j()) {
            T();
            v();
            ensureLayoutState();
            this.f21497i.t(d10);
            this.f21497i.u(d10);
            this.f21497i.s(d10);
            boolean unused = this.f21500l.f21548j = false;
            SavedState savedState = this.f21504p;
            if (savedState != null && savedState.m(d10)) {
                this.f21505q = this.f21504p.f21524a;
            }
            if (!(this.f21501m.f21532f && this.f21505q == -1 && this.f21504p == null)) {
                this.f21501m.s();
                W(xVar, this.f21501m);
                boolean unused2 = this.f21501m.f21532f = true;
            }
            detachAndScrapAttachedViews(sVar);
            if (this.f21501m.f21531e) {
                b0(this.f21501m, false, true);
            } else {
                a0(this.f21501m, false, true);
            }
            Y(d10);
            if (this.f21501m.f21531e) {
                w(sVar, xVar, this.f21500l);
                i11 = this.f21500l.f21543e;
                a0(this.f21501m, true, false);
                w(sVar, xVar, this.f21500l);
                i10 = this.f21500l.f21543e;
            } else {
                w(sVar, xVar, this.f21500l);
                i10 = this.f21500l.f21543e;
                b0(this.f21501m, true, false);
                w(sVar, xVar, this.f21500l);
                i11 = this.f21500l.f21543e;
            }
            if (getChildCount() <= 0) {
                return;
            }
            if (this.f21501m.f21531e) {
                fixLayoutStartGap(i11 + fixLayoutEndGap(i10, sVar, xVar, true), sVar, xVar, false);
            } else {
                fixLayoutEndGap(i10 + fixLayoutStartGap(i11, sVar, xVar, true), sVar, xVar, false);
            }
        }
    }

    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.f21504p = null;
        this.f21505q = -1;
        this.f21506r = Integer.MIN_VALUE;
        this.f21513y = -1;
        this.f21501m.s();
        this.f21510v.clear();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f21504p = (SavedState) parcelable;
            requestLayout();
        }
    }

    public Parcelable onSaveInstanceState() {
        if (this.f21504p != null) {
            return new SavedState(this.f21504p);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            View childClosestToStart = getChildClosestToStart();
            int unused = savedState.f21524a = getPosition(childClosestToStart);
            int unused2 = savedState.f21525b = this.f21502n.g(childClosestToStart) - this.f21502n.n();
        } else {
            savedState.n();
        }
        return savedState;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (!k() || (this.f21490b == 0 && k())) {
            int I = I(i10, sVar, xVar);
            this.f21510v.clear();
            return I;
        }
        int J = J(i10);
        b bVar = this.f21501m;
        int unused = bVar.f21530d = bVar.f21530d + J;
        this.f21503o.t(-J);
        return J;
    }

    public void scrollToPosition(int i10) {
        this.f21505q = i10;
        this.f21506r = Integer.MIN_VALUE;
        SavedState savedState = this.f21504p;
        if (savedState != null) {
            savedState.n();
        }
        requestLayout();
    }

    public int scrollVerticallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (k() || (this.f21490b == 0 && !k())) {
            int I = I(i10, sVar, xVar);
            this.f21510v.clear();
            return I;
        }
        int J = J(i10);
        b bVar = this.f21501m;
        int unused = bVar.f21530d = bVar.f21530d + J;
        this.f21503o.t(-J);
        return J;
    }

    public void setAlignContent(int i10) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
    }

    public void setAlignItems(int i10) {
        int i11 = this.f21492d;
        if (i11 != i10) {
            if (i11 == 4 || i10 == 4) {
                removeAllViews();
                u();
            }
            this.f21492d = i10;
            requestLayout();
        }
    }

    public void setFlexDirection(int i10) {
        if (this.f21489a != i10) {
            removeAllViews();
            this.f21489a = i10;
            this.f21502n = null;
            this.f21503o = null;
            u();
            requestLayout();
        }
    }

    public void setFlexLines(List<b> list) {
        this.f21496h = list;
    }

    public void setFlexWrap(int i10) {
        if (i10 != 2) {
            int i11 = this.f21490b;
            if (i11 != i10) {
                if (i11 == 0 || i10 == 0) {
                    removeAllViews();
                    u();
                }
                this.f21490b = i10;
                this.f21502n = null;
                this.f21503o = null;
                requestLayout();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    public void setJustifyContent(int i10) {
        if (this.f21491c != i10) {
            this.f21491c = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.f21493e != i10) {
            this.f21493e = i10;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z10) {
        this.f21509u = z10;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i10) {
        r rVar = new r(recyclerView.getContext());
        rVar.q(i10);
        startSmoothScroll(rVar);
    }
}
