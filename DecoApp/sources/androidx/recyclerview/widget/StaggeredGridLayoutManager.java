package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.w.b {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 0;
    @Deprecated
    public static final int D = 1;
    public static final int E = 2;
    static final int F = Integer.MIN_VALUE;
    private static final float G = 0.33333334f;

    /* renamed from: y  reason: collision with root package name */
    private static final String f13224y = "StaggeredGridLManager";

    /* renamed from: z  reason: collision with root package name */
    static final boolean f13225z = false;

    /* renamed from: a  reason: collision with root package name */
    private int f13226a = -1;

    /* renamed from: b  reason: collision with root package name */
    d[] f13227b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    y f13228c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    y f13229d;

    /* renamed from: e  reason: collision with root package name */
    private int f13230e;

    /* renamed from: f  reason: collision with root package name */
    private int f13231f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final q f13232g;

    /* renamed from: h  reason: collision with root package name */
    boolean f13233h = false;

    /* renamed from: i  reason: collision with root package name */
    boolean f13234i = false;

    /* renamed from: j  reason: collision with root package name */
    private BitSet f13235j;

    /* renamed from: k  reason: collision with root package name */
    int f13236k = -1;

    /* renamed from: l  reason: collision with root package name */
    int f13237l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    LazySpanLookup f13238m = new LazySpanLookup();

    /* renamed from: n  reason: collision with root package name */
    private int f13239n = 2;

    /* renamed from: o  reason: collision with root package name */
    private boolean f13240o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f13241p;

    /* renamed from: q  reason: collision with root package name */
    private SavedState f13242q;

    /* renamed from: r  reason: collision with root package name */
    private int f13243r;

    /* renamed from: s  reason: collision with root package name */
    private final Rect f13244s = new Rect();

    /* renamed from: t  reason: collision with root package name */
    private final b f13245t = new b();

    /* renamed from: u  reason: collision with root package name */
    private boolean f13246u = false;

    /* renamed from: v  reason: collision with root package name */
    private boolean f13247v = true;

    /* renamed from: w  reason: collision with root package name */
    private int[] f13248w;

    /* renamed from: x  reason: collision with root package name */
    private final Runnable f13249x = new a();

    static class LazySpanLookup {

        /* renamed from: c  reason: collision with root package name */
        private static final int f13250c = 10;

        /* renamed from: a  reason: collision with root package name */
        int[] f13251a;

        /* renamed from: b  reason: collision with root package name */
        List<FullSpanItem> f13252b;

        @SuppressLint({"BanParcelableUsage"})
        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();

            /* renamed from: a  reason: collision with root package name */
            int f13253a;

            /* renamed from: b  reason: collision with root package name */
            int f13254b;

            /* renamed from: c  reason: collision with root package name */
            int[] f13255c;

            /* renamed from: d  reason: collision with root package name */
            boolean f13256d;

            class a implements Parcelable.Creator<FullSpanItem> {
                a() {
                }

                /* renamed from: a */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                /* renamed from: b */
                public FullSpanItem[] newArray(int i10) {
                    return new FullSpanItem[i10];
                }
            }

            FullSpanItem() {
            }

            FullSpanItem(Parcel parcel) {
                this.f13253a = parcel.readInt();
                this.f13254b = parcel.readInt();
                this.f13256d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f13255c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* access modifiers changed from: package-private */
            public int b(int i10) {
                int[] iArr = this.f13255c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f13253a + ", mGapDir=" + this.f13254b + ", mHasUnwantedGapAfter=" + this.f13256d + ", mGapPerSpan=" + Arrays.toString(this.f13255c) + '}';
            }

            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f13253a);
                parcel.writeInt(this.f13254b);
                parcel.writeInt(this.f13256d ? 1 : 0);
                int[] iArr = this.f13255c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f13255c);
            }
        }

        LazySpanLookup() {
        }

        private int i(int i10) {
            if (this.f13252b == null) {
                return -1;
            }
            FullSpanItem f10 = f(i10);
            if (f10 != null) {
                this.f13252b.remove(f10);
            }
            int size = this.f13252b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                } else if (this.f13252b.get(i11).f13253a >= i10) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 == -1) {
                return -1;
            }
            this.f13252b.remove(i11);
            return this.f13252b.get(i11).f13253a;
        }

        private void l(int i10, int i11) {
            List<FullSpanItem> list = this.f13252b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f13252b.get(size);
                    int i12 = fullSpanItem.f13253a;
                    if (i12 >= i10) {
                        fullSpanItem.f13253a = i12 + i11;
                    }
                }
            }
        }

        private void m(int i10, int i11) {
            List<FullSpanItem> list = this.f13252b;
            if (list != null) {
                int i12 = i10 + i11;
                for (int size = list.size() - 1; size >= 0; size--) {
                    FullSpanItem fullSpanItem = this.f13252b.get(size);
                    int i13 = fullSpanItem.f13253a;
                    if (i13 >= i10) {
                        if (i13 < i12) {
                            this.f13252b.remove(size);
                        } else {
                            fullSpanItem.f13253a = i13 - i11;
                        }
                    }
                }
            }
        }

        public void a(FullSpanItem fullSpanItem) {
            if (this.f13252b == null) {
                this.f13252b = new ArrayList();
            }
            int size = this.f13252b.size();
            for (int i10 = 0; i10 < size; i10++) {
                FullSpanItem fullSpanItem2 = this.f13252b.get(i10);
                if (fullSpanItem2.f13253a == fullSpanItem.f13253a) {
                    this.f13252b.remove(i10);
                }
                if (fullSpanItem2.f13253a >= fullSpanItem.f13253a) {
                    this.f13252b.add(i10, fullSpanItem);
                    return;
                }
            }
            this.f13252b.add(fullSpanItem);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f13251a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f13252b = null;
        }

        /* access modifiers changed from: package-private */
        public void c(int i10) {
            int[] iArr = this.f13251a;
            if (iArr == null) {
                int[] iArr2 = new int[(Math.max(i10, 10) + 1)];
                this.f13251a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f13251a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f13251a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* access modifiers changed from: package-private */
        public int d(int i10) {
            List<FullSpanItem> list = this.f13252b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f13252b.get(size).f13253a >= i10) {
                        this.f13252b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public FullSpanItem e(int i10, int i11, int i12, boolean z10) {
            List<FullSpanItem> list = this.f13252b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                FullSpanItem fullSpanItem = this.f13252b.get(i13);
                int i14 = fullSpanItem.f13253a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || fullSpanItem.f13254b == i12 || (z10 && fullSpanItem.f13256d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem f(int i10) {
            List<FullSpanItem> list = this.f13252b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f13252b.get(size);
                if (fullSpanItem.f13253a == i10) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        public int g(int i10) {
            int[] iArr = this.f13251a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        /* access modifiers changed from: package-private */
        public int h(int i10) {
            int[] iArr = this.f13251a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f13251a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f13251a.length;
            }
            int min = Math.min(i11 + 1, this.f13251a.length);
            Arrays.fill(this.f13251a, i10, min, -1);
            return min;
        }

        /* access modifiers changed from: package-private */
        public void j(int i10, int i11) {
            int[] iArr = this.f13251a;
            if (iArr != null && i10 < iArr.length) {
                int i12 = i10 + i11;
                c(i12);
                int[] iArr2 = this.f13251a;
                System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
                Arrays.fill(this.f13251a, i10, i12, -1);
                l(i10, i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void k(int i10, int i11) {
            int[] iArr = this.f13251a;
            if (iArr != null && i10 < iArr.length) {
                int i12 = i10 + i11;
                c(i12);
                int[] iArr2 = this.f13251a;
                System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
                int[] iArr3 = this.f13251a;
                Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
                m(i10, i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void n(int i10, d dVar) {
            c(i10);
            this.f13251a[i10] = dVar.f13283e;
        }

        /* access modifiers changed from: package-private */
        public int o(int i10) {
            int length = this.f13251a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f13257a;

        /* renamed from: b  reason: collision with root package name */
        int f13258b;

        /* renamed from: c  reason: collision with root package name */
        int f13259c;

        /* renamed from: d  reason: collision with root package name */
        int[] f13260d;

        /* renamed from: e  reason: collision with root package name */
        int f13261e;

        /* renamed from: f  reason: collision with root package name */
        int[] f13262f;

        /* renamed from: g  reason: collision with root package name */
        List<LazySpanLookup.FullSpanItem> f13263g;

        /* renamed from: h  reason: collision with root package name */
        boolean f13264h;

        /* renamed from: i  reason: collision with root package name */
        boolean f13265i;

        /* renamed from: j  reason: collision with root package name */
        boolean f13266j;

        class a implements Parcelable.Creator<SavedState> {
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

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f13257a = parcel.readInt();
            this.f13258b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f13259c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f13260d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f13261e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f13262f = iArr2;
                parcel.readIntArray(iArr2);
            }
            boolean z10 = false;
            this.f13264h = parcel.readInt() == 1;
            this.f13265i = parcel.readInt() == 1;
            this.f13266j = parcel.readInt() == 1 ? true : z10;
            this.f13263g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f13259c = savedState.f13259c;
            this.f13257a = savedState.f13257a;
            this.f13258b = savedState.f13258b;
            this.f13260d = savedState.f13260d;
            this.f13261e = savedState.f13261e;
            this.f13262f = savedState.f13262f;
            this.f13264h = savedState.f13264h;
            this.f13265i = savedState.f13265i;
            this.f13266j = savedState.f13266j;
            this.f13263g = savedState.f13263g;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f13260d = null;
            this.f13259c = 0;
            this.f13257a = -1;
            this.f13258b = -1;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f13260d = null;
            this.f13259c = 0;
            this.f13261e = 0;
            this.f13262f = null;
            this.f13263g = null;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f13257a);
            parcel.writeInt(this.f13258b);
            parcel.writeInt(this.f13259c);
            if (this.f13259c > 0) {
                parcel.writeIntArray(this.f13260d);
            }
            parcel.writeInt(this.f13261e);
            if (this.f13261e > 0) {
                parcel.writeIntArray(this.f13262f);
            }
            parcel.writeInt(this.f13264h ? 1 : 0);
            parcel.writeInt(this.f13265i ? 1 : 0);
            parcel.writeInt(this.f13266j ? 1 : 0);
            parcel.writeList(this.f13263g);
        }
    }

    class a implements Runnable {
        a() {
        }

        public void run() {
            StaggeredGridLayoutManager.this.r();
        }
    }

    class b {

        /* renamed from: a  reason: collision with root package name */
        int f13268a;

        /* renamed from: b  reason: collision with root package name */
        int f13269b;

        /* renamed from: c  reason: collision with root package name */
        boolean f13270c;

        /* renamed from: d  reason: collision with root package name */
        boolean f13271d;

        /* renamed from: e  reason: collision with root package name */
        boolean f13272e;

        /* renamed from: f  reason: collision with root package name */
        int[] f13273f;

        b() {
            c();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f13269b = this.f13270c ? StaggeredGridLayoutManager.this.f13228c.i() : StaggeredGridLayoutManager.this.f13228c.n();
        }

        /* access modifiers changed from: package-private */
        public void b(int i10) {
            this.f13269b = this.f13270c ? StaggeredGridLayoutManager.this.f13228c.i() - i10 : StaggeredGridLayoutManager.this.f13228c.n() + i10;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f13268a = -1;
            this.f13269b = Integer.MIN_VALUE;
            this.f13270c = false;
            this.f13271d = false;
            this.f13272e = false;
            int[] iArr = this.f13273f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* access modifiers changed from: package-private */
        public void d(d[] dVarArr) {
            int length = dVarArr.length;
            int[] iArr = this.f13273f;
            if (iArr == null || iArr.length < length) {
                this.f13273f = new int[StaggeredGridLayoutManager.this.f13227b.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f13273f[i10] = dVarArr[i10].u(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.m {

        /* renamed from: g  reason: collision with root package name */
        public static final int f13275g = -1;

        /* renamed from: e  reason: collision with root package name */
        d f13276e;

        /* renamed from: f  reason: collision with root package name */
        boolean f13277f;

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(RecyclerView.m mVar) {
            super(mVar);
        }

        public final int p() {
            d dVar = this.f13276e;
            if (dVar == null) {
                return -1;
            }
            return dVar.f13283e;
        }

        public boolean s() {
            return this.f13277f;
        }

        public void t(boolean z10) {
            this.f13277f = z10;
        }
    }

    class d {

        /* renamed from: g  reason: collision with root package name */
        static final int f13278g = Integer.MIN_VALUE;

        /* renamed from: a  reason: collision with root package name */
        ArrayList<View> f13279a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        int f13280b = Integer.MIN_VALUE;

        /* renamed from: c  reason: collision with root package name */
        int f13281c = Integer.MIN_VALUE;

        /* renamed from: d  reason: collision with root package name */
        int f13282d = 0;

        /* renamed from: e  reason: collision with root package name */
        final int f13283e;

        d(int i10) {
            this.f13283e = i10;
        }

        /* access modifiers changed from: package-private */
        public void A(int i10) {
            this.f13280b = i10;
            this.f13281c = i10;
        }

        /* access modifiers changed from: package-private */
        public void a(View view) {
            c s10 = s(view);
            s10.f13276e = this;
            this.f13279a.add(view);
            this.f13281c = Integer.MIN_VALUE;
            if (this.f13279a.size() == 1) {
                this.f13280b = Integer.MIN_VALUE;
            }
            if (s10.m() || s10.k()) {
                this.f13282d += StaggeredGridLayoutManager.this.f13228c.e(view);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(boolean z10, int i10) {
            int q10 = z10 ? q(Integer.MIN_VALUE) : u(Integer.MIN_VALUE);
            e();
            if (q10 != Integer.MIN_VALUE) {
                if (z10 && q10 < StaggeredGridLayoutManager.this.f13228c.i()) {
                    return;
                }
                if (z10 || q10 <= StaggeredGridLayoutManager.this.f13228c.n()) {
                    if (i10 != Integer.MIN_VALUE) {
                        q10 += i10;
                    }
                    this.f13281c = q10;
                    this.f13280b = q10;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            LazySpanLookup.FullSpanItem f10;
            ArrayList<View> arrayList = this.f13279a;
            View view = arrayList.get(arrayList.size() - 1);
            c s10 = s(view);
            this.f13281c = StaggeredGridLayoutManager.this.f13228c.d(view);
            if (s10.f13277f && (f10 = StaggeredGridLayoutManager.this.f13238m.f(s10.f())) != null && f10.f13254b == 1) {
                this.f13281c += f10.b(this.f13283e);
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            LazySpanLookup.FullSpanItem f10;
            View view = this.f13279a.get(0);
            c s10 = s(view);
            this.f13280b = StaggeredGridLayoutManager.this.f13228c.g(view);
            if (s10.f13277f && (f10 = StaggeredGridLayoutManager.this.f13238m.f(s10.f())) != null && f10.f13254b == -1) {
                this.f13280b -= f10.b(this.f13283e);
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f13279a.clear();
            v();
            this.f13282d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f13233h ? n(this.f13279a.size() - 1, -1, true) : n(0, this.f13279a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f13233h ? m(this.f13279a.size() - 1, -1, true) : m(0, this.f13279a.size(), true);
        }

        public int h() {
            return StaggeredGridLayoutManager.this.f13233h ? n(this.f13279a.size() - 1, -1, false) : n(0, this.f13279a.size(), false);
        }

        public int i() {
            return StaggeredGridLayoutManager.this.f13233h ? n(0, this.f13279a.size(), true) : n(this.f13279a.size() - 1, -1, true);
        }

        public int j() {
            return StaggeredGridLayoutManager.this.f13233h ? m(0, this.f13279a.size(), true) : m(this.f13279a.size() - 1, -1, true);
        }

        public int k() {
            return StaggeredGridLayoutManager.this.f13233h ? n(0, this.f13279a.size(), false) : n(this.f13279a.size() - 1, -1, false);
        }

        /* access modifiers changed from: package-private */
        public int l(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int n10 = StaggeredGridLayoutManager.this.f13228c.n();
            int i12 = StaggeredGridLayoutManager.this.f13228c.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f13279a.get(i10);
                int g10 = StaggeredGridLayoutManager.this.f13228c.g(view);
                int d10 = StaggeredGridLayoutManager.this.f13228c.d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? g10 < i12 : g10 <= i12;
                if (!z12 ? d10 > n10 : d10 >= n10) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (!z10 || !z11) {
                        if (!z11 && g10 >= n10 && d10 <= i12) {
                        }
                    } else if (g10 >= n10 && d10 <= i12) {
                    }
                    return StaggeredGridLayoutManager.this.getPosition(view);
                }
                i10 += i13;
            }
            return -1;
        }

        /* access modifiers changed from: package-private */
        public int m(int i10, int i11, boolean z10) {
            return l(i10, i11, false, false, z10);
        }

        /* access modifiers changed from: package-private */
        public int n(int i10, int i11, boolean z10) {
            return l(i10, i11, z10, true, false);
        }

        public int o() {
            return this.f13282d;
        }

        /* access modifiers changed from: package-private */
        public int p() {
            int i10 = this.f13281c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f13281c;
        }

        /* access modifiers changed from: package-private */
        public int q(int i10) {
            int i11 = this.f13281c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f13279a.size() == 0) {
                return i10;
            }
            c();
            return this.f13281c;
        }

        public View r(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f13279a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f13279a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f13233h && staggeredGridLayoutManager.getPosition(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f13233h && staggeredGridLayoutManager2.getPosition(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f13279a.size();
                int i12 = 0;
                while (i12 < size2) {
                    View view3 = this.f13279a.get(i12);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f13233h && staggeredGridLayoutManager3.getPosition(view3) <= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f13233h && staggeredGridLayoutManager4.getPosition(view3) >= i10) || !view3.hasFocusable()) {
                        break;
                    }
                    i12++;
                    view = view3;
                }
            }
            return view;
        }

        /* access modifiers changed from: package-private */
        public c s(View view) {
            return (c) view.getLayoutParams();
        }

        /* access modifiers changed from: package-private */
        public int t() {
            int i10 = this.f13280b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f13280b;
        }

        /* access modifiers changed from: package-private */
        public int u(int i10) {
            int i11 = this.f13280b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f13279a.size() == 0) {
                return i10;
            }
            d();
            return this.f13280b;
        }

        /* access modifiers changed from: package-private */
        public void v() {
            this.f13280b = Integer.MIN_VALUE;
            this.f13281c = Integer.MIN_VALUE;
        }

        /* access modifiers changed from: package-private */
        public void w(int i10) {
            int i11 = this.f13280b;
            if (i11 != Integer.MIN_VALUE) {
                this.f13280b = i11 + i10;
            }
            int i12 = this.f13281c;
            if (i12 != Integer.MIN_VALUE) {
                this.f13281c = i12 + i10;
            }
        }

        /* access modifiers changed from: package-private */
        public void x() {
            int size = this.f13279a.size();
            View remove = this.f13279a.remove(size - 1);
            c s10 = s(remove);
            s10.f13276e = null;
            if (s10.m() || s10.k()) {
                this.f13282d -= StaggeredGridLayoutManager.this.f13228c.e(remove);
            }
            if (size == 1) {
                this.f13280b = Integer.MIN_VALUE;
            }
            this.f13281c = Integer.MIN_VALUE;
        }

        /* access modifiers changed from: package-private */
        public void y() {
            View remove = this.f13279a.remove(0);
            c s10 = s(remove);
            s10.f13276e = null;
            if (this.f13279a.size() == 0) {
                this.f13281c = Integer.MIN_VALUE;
            }
            if (s10.m() || s10.k()) {
                this.f13282d -= StaggeredGridLayoutManager.this.f13228c.e(remove);
            }
            this.f13280b = Integer.MIN_VALUE;
        }

        /* access modifiers changed from: package-private */
        public void z(View view) {
            c s10 = s(view);
            s10.f13276e = this;
            this.f13279a.add(0, view);
            this.f13280b = Integer.MIN_VALUE;
            if (this.f13279a.size() == 1) {
                this.f13281c = Integer.MIN_VALUE;
            }
            if (s10.m() || s10.k()) {
                this.f13282d += StaggeredGridLayoutManager.this.f13228c.e(view);
            }
        }
    }

    public StaggeredGridLayoutManager(int i10, int i11) {
        this.f13230e = i11;
        g0(i10);
        this.f13232g = new q();
        v();
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.orientation);
        g0(properties.spanCount);
        setReverseLayout(properties.reverseLayout);
        this.f13232g = new q();
        v();
    }

    private int E(int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    private void G(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int i10;
        int L = L(Integer.MIN_VALUE);
        if (L != Integer.MIN_VALUE && (i10 = this.f13228c.i() - L) > 0) {
            int i11 = i10 - (-scrollBy(-i10, sVar, xVar));
            if (z10 && i11 > 0) {
                this.f13228c.t(i11);
            }
        }
    }

    private void H(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int n10;
        int O = O(Integer.MAX_VALUE);
        if (O != Integer.MAX_VALUE && (n10 = O - this.f13228c.n()) > 0) {
            int scrollBy = n10 - scrollBy(n10, sVar, xVar);
            if (z10 && scrollBy > 0) {
                this.f13228c.t(-scrollBy);
            }
        }
    }

    private int L(int i10) {
        int q10 = this.f13227b[0].q(i10);
        for (int i11 = 1; i11 < this.f13226a; i11++) {
            int q11 = this.f13227b[i11].q(i10);
            if (q11 > q10) {
                q10 = q11;
            }
        }
        return q10;
    }

    private int M(int i10) {
        int u10 = this.f13227b[0].u(i10);
        for (int i11 = 1; i11 < this.f13226a; i11++) {
            int u11 = this.f13227b[i11].u(i10);
            if (u11 > u10) {
                u10 = u11;
            }
        }
        return u10;
    }

    private int N(int i10) {
        int q10 = this.f13227b[0].q(i10);
        for (int i11 = 1; i11 < this.f13226a; i11++) {
            int q11 = this.f13227b[i11].q(i10);
            if (q11 < q10) {
                q10 = q11;
            }
        }
        return q10;
    }

    private int O(int i10) {
        int u10 = this.f13227b[0].u(i10);
        for (int i11 = 1; i11 < this.f13226a; i11++) {
            int u11 = this.f13227b[i11].u(i10);
            if (u11 < u10) {
                u10 = u11;
            }
        }
        return u10;
    }

    private d P(q qVar) {
        int i10;
        int i11;
        int i12;
        if (X(qVar.f13693e)) {
            i12 = this.f13226a - 1;
            i11 = -1;
            i10 = -1;
        } else {
            i11 = this.f13226a;
            i12 = 0;
            i10 = 1;
        }
        d dVar = null;
        if (qVar.f13693e == 1) {
            int n10 = this.f13228c.n();
            int i13 = Integer.MAX_VALUE;
            while (i12 != i11) {
                d dVar2 = this.f13227b[i12];
                int q10 = dVar2.q(n10);
                if (q10 < i13) {
                    dVar = dVar2;
                    i13 = q10;
                }
                i12 += i10;
            }
            return dVar;
        }
        int i14 = this.f13228c.i();
        int i15 = Integer.MIN_VALUE;
        while (i12 != i11) {
            d dVar3 = this.f13227b[i12];
            int u10 = dVar3.u(i14);
            if (u10 > i15) {
                dVar = dVar3;
                i15 = u10;
            }
            i12 += i10;
        }
        return dVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0043 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void R(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f13234i
            if (r0 == 0) goto L_0x0009
            int r0 = r6.K()
            goto L_0x000d
        L_0x0009:
            int r0 = r6.I()
        L_0x000d:
            r1 = 8
            if (r9 != r1) goto L_0x001a
            if (r7 >= r8) goto L_0x0016
            int r2 = r8 + 1
            goto L_0x001c
        L_0x0016:
            int r2 = r7 + 1
            r3 = r8
            goto L_0x001d
        L_0x001a:
            int r2 = r7 + r8
        L_0x001c:
            r3 = r7
        L_0x001d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.f13238m
            r4.h(r3)
            r4 = 1
            if (r9 == r4) goto L_0x003c
            r5 = 2
            if (r9 == r5) goto L_0x0036
            if (r9 == r1) goto L_0x002b
            goto L_0x0041
        L_0x002b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f13238m
            r9.k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.f13238m
            r7.j(r8, r4)
            goto L_0x0041
        L_0x0036:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f13238m
            r9.k(r7, r8)
            goto L_0x0041
        L_0x003c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f13238m
            r9.j(r7, r8)
        L_0x0041:
            if (r2 > r0) goto L_0x0044
            return
        L_0x0044:
            boolean r7 = r6.f13234i
            if (r7 == 0) goto L_0x004d
            int r7 = r6.I()
            goto L_0x0051
        L_0x004d:
            int r7 = r6.K()
        L_0x0051:
            if (r3 > r7) goto L_0x0056
            r6.requestLayout()
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.R(int, int, int):void");
    }

    private void U(View view, int i10, int i11, boolean z10) {
        calculateItemDecorationsForChild(view, this.f13244s);
        c cVar = (c) view.getLayoutParams();
        int i12 = cVar.leftMargin;
        Rect rect = this.f13244s;
        int o02 = o0(i10, i12 + rect.left, cVar.rightMargin + rect.right);
        int i13 = cVar.topMargin;
        Rect rect2 = this.f13244s;
        int o03 = o0(i11, i13 + rect2.top, cVar.bottomMargin + rect2.bottom);
        if (z10 ? shouldReMeasureChild(view, o02, o03, cVar) : shouldMeasureChild(view, o02, o03, cVar)) {
            view.measure(o02, o03);
        }
    }

    private void V(View view, c cVar, boolean z10) {
        int i10;
        int i11;
        if (cVar.f13277f) {
            if (this.f13230e == 1) {
                i11 = this.f13243r;
            } else {
                U(view, RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), cVar.width, true), this.f13243r, z10);
                return;
            }
        } else if (this.f13230e == 1) {
            i11 = RecyclerView.LayoutManager.getChildMeasureSpec(this.f13231f, getWidthMode(), 0, cVar.width, false);
        } else {
            i11 = RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), cVar.width, true);
            i10 = RecyclerView.LayoutManager.getChildMeasureSpec(this.f13231f, getHeightMode(), 0, cVar.height, false);
            U(view, i11, i10, z10);
        }
        i10 = RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), cVar.height, true);
        U(view, i11, i10, z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:83:0x014b, code lost:
        if (r() != false) goto L_0x014f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void W(androidx.recyclerview.widget.RecyclerView.s r9, androidx.recyclerview.widget.RecyclerView.x r10, boolean r11) {
        /*
            r8 = this;
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r0 = r8.f13245t
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r1 = r8.f13242q
            r2 = -1
            if (r1 != 0) goto L_0x000b
            int r1 = r8.f13236k
            if (r1 == r2) goto L_0x0018
        L_0x000b:
            int r1 = r10.d()
            if (r1 != 0) goto L_0x0018
            r8.removeAndRecycleAllViews(r9)
            r0.c()
            return
        L_0x0018:
            boolean r1 = r0.f13272e
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x0029
            int r1 = r8.f13236k
            if (r1 != r2) goto L_0x0029
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r1 = r8.f13242q
            if (r1 == 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r1 = r3
            goto L_0x002a
        L_0x0029:
            r1 = r4
        L_0x002a:
            if (r1 == 0) goto L_0x0043
            r0.c()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r5 = r8.f13242q
            if (r5 == 0) goto L_0x0037
            r8.m(r0)
            goto L_0x003e
        L_0x0037:
            r8.resolveShouldLayoutReverse()
            boolean r5 = r8.f13234i
            r0.f13270c = r5
        L_0x003e:
            r8.k0(r10, r0)
            r0.f13272e = r4
        L_0x0043:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r5 = r8.f13242q
            if (r5 != 0) goto L_0x0060
            int r5 = r8.f13236k
            if (r5 != r2) goto L_0x0060
            boolean r5 = r0.f13270c
            boolean r6 = r8.f13240o
            if (r5 != r6) goto L_0x0059
            boolean r5 = r8.isLayoutRTL()
            boolean r6 = r8.f13241p
            if (r5 == r6) goto L_0x0060
        L_0x0059:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r5 = r8.f13238m
            r5.b()
            r0.f13271d = r4
        L_0x0060:
            int r5 = r8.getChildCount()
            if (r5 <= 0) goto L_0x00c9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r5 = r8.f13242q
            if (r5 == 0) goto L_0x006e
            int r5 = r5.f13259c
            if (r5 >= r4) goto L_0x00c9
        L_0x006e:
            boolean r5 = r0.f13271d
            if (r5 == 0) goto L_0x008e
            r1 = r3
        L_0x0073:
            int r5 = r8.f13226a
            if (r1 >= r5) goto L_0x00c9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d[] r5 = r8.f13227b
            r5 = r5[r1]
            r5.e()
            int r5 = r0.f13269b
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 == r6) goto L_0x008b
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d[] r6 = r8.f13227b
            r6 = r6[r1]
            r6.A(r5)
        L_0x008b:
            int r1 = r1 + 1
            goto L_0x0073
        L_0x008e:
            if (r1 != 0) goto L_0x00af
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r1 = r8.f13245t
            int[] r1 = r1.f13273f
            if (r1 != 0) goto L_0x0097
            goto L_0x00af
        L_0x0097:
            r1 = r3
        L_0x0098:
            int r5 = r8.f13226a
            if (r1 >= r5) goto L_0x00c9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d[] r5 = r8.f13227b
            r5 = r5[r1]
            r5.e()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r6 = r8.f13245t
            int[] r6 = r6.f13273f
            r6 = r6[r1]
            r5.A(r6)
            int r1 = r1 + 1
            goto L_0x0098
        L_0x00af:
            r1 = r3
        L_0x00b0:
            int r5 = r8.f13226a
            if (r1 >= r5) goto L_0x00c2
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d[] r5 = r8.f13227b
            r5 = r5[r1]
            boolean r6 = r8.f13234i
            int r7 = r0.f13269b
            r5.b(r6, r7)
            int r1 = r1 + 1
            goto L_0x00b0
        L_0x00c2:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r1 = r8.f13245t
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d[] r5 = r8.f13227b
            r1.d(r5)
        L_0x00c9:
            r8.detachAndScrapAttachedViews(r9)
            androidx.recyclerview.widget.q r1 = r8.f13232g
            r1.f13689a = r3
            r8.f13246u = r3
            androidx.recyclerview.widget.y r1 = r8.f13229d
            int r1 = r1.o()
            r8.m0(r1)
            int r1 = r0.f13268a
            r8.l0(r1, r10)
            boolean r1 = r0.f13270c
            if (r1 == 0) goto L_0x00f0
            r8.f0(r2)
            androidx.recyclerview.widget.q r1 = r8.f13232g
            r8.w(r9, r1, r10)
            r8.f0(r4)
            goto L_0x00fb
        L_0x00f0:
            r8.f0(r4)
            androidx.recyclerview.widget.q r1 = r8.f13232g
            r8.w(r9, r1, r10)
            r8.f0(r2)
        L_0x00fb:
            androidx.recyclerview.widget.q r1 = r8.f13232g
            int r2 = r0.f13268a
            int r5 = r1.f13692d
            int r2 = r2 + r5
            r1.f13691c = r2
            r8.w(r9, r1, r10)
            r8.d0()
            int r1 = r8.getChildCount()
            if (r1 <= 0) goto L_0x0121
            boolean r1 = r8.f13234i
            if (r1 == 0) goto L_0x011b
            r8.G(r9, r10, r4)
            r8.H(r9, r10, r3)
            goto L_0x0121
        L_0x011b:
            r8.H(r9, r10, r4)
            r8.G(r9, r10, r3)
        L_0x0121:
            if (r11 == 0) goto L_0x014e
            boolean r11 = r10.j()
            if (r11 != 0) goto L_0x014e
            int r11 = r8.f13239n
            if (r11 == 0) goto L_0x013f
            int r11 = r8.getChildCount()
            if (r11 <= 0) goto L_0x013f
            boolean r11 = r8.f13246u
            if (r11 != 0) goto L_0x013d
            android.view.View r11 = r8.S()
            if (r11 == 0) goto L_0x013f
        L_0x013d:
            r11 = r4
            goto L_0x0140
        L_0x013f:
            r11 = r3
        L_0x0140:
            if (r11 == 0) goto L_0x014e
            java.lang.Runnable r11 = r8.f13249x
            r8.removeCallbacks(r11)
            boolean r11 = r8.r()
            if (r11 == 0) goto L_0x014e
            goto L_0x014f
        L_0x014e:
            r4 = r3
        L_0x014f:
            boolean r11 = r10.j()
            if (r11 == 0) goto L_0x015a
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r11 = r8.f13245t
            r11.c()
        L_0x015a:
            boolean r11 = r0.f13270c
            r8.f13240o = r11
            boolean r11 = r8.isLayoutRTL()
            r8.f13241p = r11
            if (r4 == 0) goto L_0x016e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r11 = r8.f13245t
            r11.c()
            r8.W(r9, r10, r3)
        L_0x016e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.W(androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$x, boolean):void");
    }

    private boolean X(int i10) {
        if (this.f13230e == 0) {
            return (i10 == -1) != this.f13234i;
        }
        return ((i10 == -1) == this.f13234i) == isLayoutRTL();
    }

    private void Z(View view) {
        for (int i10 = this.f13226a - 1; i10 >= 0; i10--) {
            this.f13227b[i10].z(view);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0010, code lost:
        if (r4.f13693e == -1) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a0(androidx.recyclerview.widget.RecyclerView.s r3, androidx.recyclerview.widget.q r4) {
        /*
            r2 = this;
            boolean r0 = r4.f13689a
            if (r0 == 0) goto L_0x004d
            boolean r0 = r4.f13697i
            if (r0 == 0) goto L_0x0009
            goto L_0x004d
        L_0x0009:
            int r0 = r4.f13690b
            r1 = -1
            if (r0 != 0) goto L_0x001e
            int r0 = r4.f13693e
            if (r0 != r1) goto L_0x0018
        L_0x0012:
            int r4 = r4.f13695g
        L_0x0014:
            r2.b0(r3, r4)
            goto L_0x004d
        L_0x0018:
            int r4 = r4.f13694f
        L_0x001a:
            r2.c0(r3, r4)
            goto L_0x004d
        L_0x001e:
            int r0 = r4.f13693e
            if (r0 != r1) goto L_0x0037
            int r0 = r4.f13694f
            int r1 = r2.M(r0)
            int r0 = r0 - r1
            if (r0 >= 0) goto L_0x002c
            goto L_0x0012
        L_0x002c:
            int r1 = r4.f13695g
            int r4 = r4.f13690b
            int r4 = java.lang.Math.min(r0, r4)
            int r4 = r1 - r4
            goto L_0x0014
        L_0x0037:
            int r0 = r4.f13695g
            int r0 = r2.N(r0)
            int r1 = r4.f13695g
            int r0 = r0 - r1
            if (r0 >= 0) goto L_0x0043
            goto L_0x0018
        L_0x0043:
            int r1 = r4.f13694f
            int r4 = r4.f13690b
            int r4 = java.lang.Math.min(r0, r4)
            int r4 = r4 + r1
            goto L_0x001a
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a0(androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.q):void");
    }

    private void b0(RecyclerView.s sVar, int i10) {
        int childCount = getChildCount() - 1;
        while (childCount >= 0) {
            View childAt = getChildAt(childCount);
            if (this.f13228c.g(childAt) >= i10 && this.f13228c.r(childAt) >= i10) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f13277f) {
                    int i11 = 0;
                    while (i11 < this.f13226a) {
                        if (this.f13227b[i11].f13279a.size() != 1) {
                            i11++;
                        } else {
                            return;
                        }
                    }
                    for (int i12 = 0; i12 < this.f13226a; i12++) {
                        this.f13227b[i12].x();
                    }
                } else if (cVar.f13276e.f13279a.size() != 1) {
                    cVar.f13276e.x();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, sVar);
                childCount--;
            } else {
                return;
            }
        }
    }

    private void c0(RecyclerView.s sVar, int i10) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f13228c.d(childAt) <= i10 && this.f13228c.q(childAt) <= i10) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f13277f) {
                    int i11 = 0;
                    while (i11 < this.f13226a) {
                        if (this.f13227b[i11].f13279a.size() != 1) {
                            i11++;
                        } else {
                            return;
                        }
                    }
                    for (int i12 = 0; i12 < this.f13226a; i12++) {
                        this.f13227b[i12].y();
                    }
                } else if (cVar.f13276e.f13279a.size() != 1) {
                    cVar.f13276e.y();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, sVar);
            } else {
                return;
            }
        }
    }

    private int computeScrollExtent(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return b0.a(xVar, this.f13228c, A(!this.f13247v), z(!this.f13247v), this, this.f13247v);
    }

    private int computeScrollOffset(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return b0.b(xVar, this.f13228c, A(!this.f13247v), z(!this.f13247v), this, this.f13247v, this.f13234i);
    }

    private int computeScrollRange(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        return b0.c(xVar, this.f13228c, A(!this.f13247v), z(!this.f13247v), this, this.f13247v);
    }

    private int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 == 1) {
            return (this.f13230e != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f13230e != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f13230e == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f13230e == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 66) {
            return this.f13230e == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i10 != 130) {
            return Integer.MIN_VALUE;
        }
        return this.f13230e == 1 ? 1 : Integer.MIN_VALUE;
    }

    private void d0() {
        if (this.f13229d.l() != 1073741824) {
            int childCount = getChildCount();
            float f10 = 0.0f;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                float e10 = (float) this.f13229d.e(childAt);
                if (e10 >= f10) {
                    if (((c) childAt.getLayoutParams()).s()) {
                        e10 = (e10 * 1.0f) / ((float) this.f13226a);
                    }
                    f10 = Math.max(f10, e10);
                }
            }
            int i11 = this.f13231f;
            int round = Math.round(f10 * ((float) this.f13226a));
            if (this.f13229d.l() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f13229d.o());
            }
            m0(round);
            if (this.f13231f != i11) {
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt2 = getChildAt(i12);
                    c cVar = (c) childAt2.getLayoutParams();
                    if (!cVar.f13277f) {
                        if (!isLayoutRTL() || this.f13230e != 1) {
                            int i13 = cVar.f13276e.f13283e;
                            int i14 = this.f13230e;
                            int i15 = (this.f13231f * i13) - (i13 * i11);
                            if (i14 == 1) {
                                childAt2.offsetLeftAndRight(i15);
                            } else {
                                childAt2.offsetTopAndBottom(i15);
                            }
                        } else {
                            int i16 = this.f13226a;
                            int i17 = cVar.f13276e.f13283e;
                            childAt2.offsetLeftAndRight(((-((i16 - 1) - i17)) * this.f13231f) - ((-((i16 - 1) - i17)) * i11));
                        }
                    }
                }
            }
        }
    }

    private void f0(int i10) {
        q qVar = this.f13232g;
        qVar.f13693e = i10;
        int i11 = 1;
        if (this.f13234i != (i10 == -1)) {
            i11 = -1;
        }
        qVar.f13692d = i11;
    }

    private void h0(int i10, int i11) {
        for (int i12 = 0; i12 < this.f13226a; i12++) {
            if (!this.f13227b[i12].f13279a.isEmpty()) {
                n0(this.f13227b[i12], i10, i11);
            }
        }
    }

    private boolean i0(RecyclerView.x xVar, b bVar) {
        boolean z10 = this.f13240o;
        int d10 = xVar.d();
        bVar.f13268a = z10 ? E(d10) : y(d10);
        bVar.f13269b = Integer.MIN_VALUE;
        return true;
    }

    private void l(View view) {
        for (int i10 = this.f13226a - 1; i10 >= 0; i10--) {
            this.f13227b[i10].a(view);
        }
    }

    private void l0(int i10, RecyclerView.x xVar) {
        int i11;
        int i12;
        int g10;
        q qVar = this.f13232g;
        boolean z10 = false;
        qVar.f13690b = 0;
        qVar.f13691c = i10;
        if (!isSmoothScrolling() || (g10 = xVar.g()) == -1) {
            i12 = 0;
            i11 = 0;
        } else {
            if (this.f13234i == (g10 < i10)) {
                i12 = this.f13228c.o();
                i11 = 0;
            } else {
                i11 = this.f13228c.o();
                i12 = 0;
            }
        }
        if (getClipToPadding()) {
            this.f13232g.f13694f = this.f13228c.n() - i11;
            this.f13232g.f13695g = this.f13228c.i() + i12;
        } else {
            this.f13232g.f13695g = this.f13228c.h() + i12;
            this.f13232g.f13694f = -i11;
        }
        q qVar2 = this.f13232g;
        qVar2.f13696h = false;
        qVar2.f13689a = true;
        if (this.f13228c.l() == 0 && this.f13228c.h() == 0) {
            z10 = true;
        }
        qVar2.f13697i = z10;
    }

    private void m(b bVar) {
        boolean z10;
        SavedState savedState = this.f13242q;
        int i10 = savedState.f13259c;
        if (i10 > 0) {
            if (i10 == this.f13226a) {
                for (int i11 = 0; i11 < this.f13226a; i11++) {
                    this.f13227b[i11].e();
                    SavedState savedState2 = this.f13242q;
                    int i12 = savedState2.f13260d[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += savedState2.f13265i ? this.f13228c.i() : this.f13228c.n();
                    }
                    this.f13227b[i11].A(i12);
                }
            } else {
                savedState.c();
                SavedState savedState3 = this.f13242q;
                savedState3.f13257a = savedState3.f13258b;
            }
        }
        SavedState savedState4 = this.f13242q;
        this.f13241p = savedState4.f13266j;
        setReverseLayout(savedState4.f13264h);
        resolveShouldLayoutReverse();
        SavedState savedState5 = this.f13242q;
        int i13 = savedState5.f13257a;
        if (i13 != -1) {
            this.f13236k = i13;
            z10 = savedState5.f13265i;
        } else {
            z10 = this.f13234i;
        }
        bVar.f13270c = z10;
        if (savedState5.f13261e > 1) {
            LazySpanLookup lazySpanLookup = this.f13238m;
            lazySpanLookup.f13251a = savedState5.f13262f;
            lazySpanLookup.f13252b = savedState5.f13263g;
        }
    }

    private void n0(d dVar, int i10, int i11) {
        int o10 = dVar.o();
        if (i10 == -1) {
            if (dVar.t() + o10 > i11) {
                return;
            }
        } else if (dVar.p() - o10 < i11) {
            return;
        }
        this.f13235j.set(dVar.f13283e, false);
    }

    private int o0(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private void p(View view, c cVar, q qVar) {
        if (qVar.f13693e == 1) {
            if (cVar.f13277f) {
                l(view);
            } else {
                cVar.f13276e.a(view);
            }
        } else if (cVar.f13277f) {
            Z(view);
        } else {
            cVar.f13276e.z(view);
        }
    }

    private int q(int i10) {
        if (getChildCount() == 0) {
            return this.f13234i ? 1 : -1;
        }
        return (i10 < I()) != this.f13234i ? -1 : 1;
    }

    private void resolveShouldLayoutReverse() {
        this.f13234i = (this.f13230e == 1 || !isLayoutRTL()) ? this.f13233h : !this.f13233h;
    }

    private boolean s(d dVar) {
        if (this.f13234i) {
            if (dVar.p() < this.f13228c.i()) {
                ArrayList<View> arrayList = dVar.f13279a;
                return !dVar.s(arrayList.get(arrayList.size() - 1)).f13277f;
            }
        } else if (dVar.t() > this.f13228c.n()) {
            return !dVar.s(dVar.f13279a.get(0)).f13277f;
        }
        return false;
    }

    private LazySpanLookup.FullSpanItem t(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f13255c = new int[this.f13226a];
        for (int i11 = 0; i11 < this.f13226a; i11++) {
            fullSpanItem.f13255c[i11] = i10 - this.f13227b[i11].q(i10);
        }
        return fullSpanItem;
    }

    private LazySpanLookup.FullSpanItem u(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f13255c = new int[this.f13226a];
        for (int i11 = 0; i11 < this.f13226a; i11++) {
            fullSpanItem.f13255c[i11] = this.f13227b[i11].u(i10) - i10;
        }
        return fullSpanItem;
    }

    private void v() {
        this.f13228c = y.b(this, this.f13230e);
        this.f13229d = y.b(this, 1 - this.f13230e);
    }

    /* JADX WARNING: type inference failed for: r9v0 */
    /* JADX WARNING: type inference failed for: r9v1, types: [int, boolean] */
    /* JADX WARNING: type inference failed for: r9v5 */
    private int w(RecyclerView.s sVar, q qVar, RecyclerView.x xVar) {
        d dVar;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        View view;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        boolean z10;
        RecyclerView.s sVar2 = sVar;
        q qVar2 = qVar;
        ? r92 = 0;
        this.f13235j.set(0, this.f13226a, true);
        int i16 = this.f13232g.f13697i ? qVar2.f13693e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : qVar2.f13693e == 1 ? qVar2.f13695g + qVar2.f13690b : qVar2.f13694f - qVar2.f13690b;
        h0(qVar2.f13693e, i16);
        int i17 = this.f13234i ? this.f13228c.i() : this.f13228c.n();
        boolean z11 = false;
        while (qVar.a(xVar) && (this.f13232g.f13697i || !this.f13235j.isEmpty())) {
            View b10 = qVar2.b(sVar2);
            c cVar = (c) b10.getLayoutParams();
            int f10 = cVar.f();
            int g10 = this.f13238m.g(f10);
            boolean z12 = g10 == -1 ? true : r92;
            if (z12) {
                dVar = cVar.f13277f ? this.f13227b[r92] : P(qVar2);
                this.f13238m.n(f10, dVar);
            } else {
                dVar = this.f13227b[g10];
            }
            d dVar2 = dVar;
            cVar.f13276e = dVar2;
            if (qVar2.f13693e == 1) {
                addView(b10);
            } else {
                addView(b10, r92);
            }
            V(b10, cVar, r92);
            if (qVar2.f13693e == 1) {
                int L = cVar.f13277f ? L(i17) : dVar2.q(i17);
                int e10 = this.f13228c.e(b10) + L;
                if (z12 && cVar.f13277f) {
                    LazySpanLookup.FullSpanItem t10 = t(L);
                    t10.f13254b = -1;
                    t10.f13253a = f10;
                    this.f13238m.a(t10);
                }
                i10 = e10;
                i11 = L;
            } else {
                int O = cVar.f13277f ? O(i17) : dVar2.u(i17);
                i11 = O - this.f13228c.e(b10);
                if (z12 && cVar.f13277f) {
                    LazySpanLookup.FullSpanItem u10 = u(O);
                    u10.f13254b = 1;
                    u10.f13253a = f10;
                    this.f13238m.a(u10);
                }
                i10 = O;
            }
            if (cVar.f13277f && qVar2.f13692d == -1) {
                if (!z12) {
                    if (!(qVar2.f13693e == 1 ? n() : o())) {
                        LazySpanLookup.FullSpanItem f11 = this.f13238m.f(f10);
                        if (f11 != null) {
                            f11.f13256d = true;
                        }
                    }
                }
                this.f13246u = true;
            }
            p(b10, cVar, qVar2);
            if (!isLayoutRTL() || this.f13230e != 1) {
                int n10 = cVar.f13277f ? this.f13229d.n() : (dVar2.f13283e * this.f13231f) + this.f13229d.n();
                i13 = n10;
                i12 = this.f13229d.e(b10) + n10;
            } else {
                int i18 = cVar.f13277f ? this.f13229d.i() : this.f13229d.i() - (((this.f13226a - 1) - dVar2.f13283e) * this.f13231f);
                i12 = i18;
                i13 = i18 - this.f13229d.e(b10);
            }
            if (this.f13230e == 1) {
                staggeredGridLayoutManager = this;
                view = b10;
                i15 = i13;
                i13 = i11;
                i14 = i12;
            } else {
                staggeredGridLayoutManager = this;
                view = b10;
                i15 = i11;
                i14 = i10;
                i10 = i12;
            }
            staggeredGridLayoutManager.layoutDecoratedWithMargins(view, i15, i13, i14, i10);
            if (cVar.f13277f) {
                h0(this.f13232g.f13693e, i16);
            } else {
                n0(dVar2, this.f13232g.f13693e, i16);
            }
            a0(sVar2, this.f13232g);
            if (this.f13232g.f13696h && b10.hasFocusable()) {
                if (cVar.f13277f) {
                    this.f13235j.clear();
                } else {
                    z10 = false;
                    this.f13235j.set(dVar2.f13283e, false);
                    r92 = z10;
                    z11 = true;
                }
            }
            z10 = false;
            r92 = z10;
            z11 = true;
        }
        int i19 = r92;
        if (!z11) {
            a0(sVar2, this.f13232g);
        }
        int n11 = this.f13232g.f13693e == -1 ? this.f13228c.n() - O(this.f13228c.n()) : L(this.f13228c.i()) - this.f13228c.i();
        return n11 > 0 ? Math.min(qVar2.f13690b, n11) : i19;
    }

    private int y(int i10) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            int position = getPosition(getChildAt(i11));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    public View A(boolean z10) {
        int n10 = this.f13228c.n();
        int i10 = this.f13228c.i();
        int childCount = getChildCount();
        View view = null;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int g10 = this.f13228c.g(childAt);
            if (this.f13228c.d(childAt) > n10 && g10 < i10) {
                if (g10 >= n10 || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* access modifiers changed from: package-private */
    public int B() {
        View z10 = this.f13234i ? z(true) : A(true);
        if (z10 == null) {
            return -1;
        }
        return getPosition(z10);
    }

    public int[] C(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f13226a];
        } else if (iArr.length < this.f13226a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f13226a + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f13226a; i10++) {
            iArr[i10] = this.f13227b[i10].h();
        }
        return iArr;
    }

    public int[] D(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f13226a];
        } else if (iArr.length < this.f13226a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f13226a + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f13226a; i10++) {
            iArr[i10] = this.f13227b[i10].i();
        }
        return iArr;
    }

    public int[] F(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f13226a];
        } else if (iArr.length < this.f13226a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f13226a + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f13226a; i10++) {
            iArr[i10] = this.f13227b[i10].k();
        }
        return iArr;
    }

    /* access modifiers changed from: package-private */
    public int I() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public int J() {
        return this.f13239n;
    }

    /* access modifiers changed from: package-private */
    public int K() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public int Q() {
        return this.f13226a;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0074, code lost:
        if (r10 == r11) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0086, code lost:
        if (r10 == r11) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x008a, code lost:
        r10 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View S() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f13226a
            r2.<init>(r3)
            int r3 = r12.f13226a
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.f13230e
            r5 = -1
            if (r3 != r1) goto L_0x0020
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L_0x0020
            r3 = r1
            goto L_0x0021
        L_0x0020:
            r3 = r5
        L_0x0021:
            boolean r6 = r12.f13234i
            if (r6 == 0) goto L_0x0027
            r6 = r5
            goto L_0x002b
        L_0x0027:
            int r0 = r0 + 1
            r6 = r0
            r0 = r4
        L_0x002b:
            if (r0 >= r6) goto L_0x002e
            r5 = r1
        L_0x002e:
            if (r0 == r6) goto L_0x00ab
            android.view.View r7 = r12.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f13276e
            int r9 = r9.f13283e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L_0x0054
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f13276e
            boolean r9 = r12.s(r9)
            if (r9 == 0) goto L_0x004d
            return r7
        L_0x004d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f13276e
            int r9 = r9.f13283e
            r2.clear(r9)
        L_0x0054:
            boolean r9 = r8.f13277f
            if (r9 == 0) goto L_0x0059
            goto L_0x00a9
        L_0x0059:
            int r9 = r0 + r5
            if (r9 == r6) goto L_0x00a9
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.f13234i
            if (r10 == 0) goto L_0x0077
            androidx.recyclerview.widget.y r10 = r12.f13228c
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.y r11 = r12.f13228c
            int r11 = r11.d(r9)
            if (r10 >= r11) goto L_0x0074
            return r7
        L_0x0074:
            if (r10 != r11) goto L_0x008a
            goto L_0x0088
        L_0x0077:
            androidx.recyclerview.widget.y r10 = r12.f13228c
            int r10 = r10.g(r7)
            androidx.recyclerview.widget.y r11 = r12.f13228c
            int r11 = r11.g(r9)
            if (r10 <= r11) goto L_0x0086
            return r7
        L_0x0086:
            if (r10 != r11) goto L_0x008a
        L_0x0088:
            r10 = r1
            goto L_0x008b
        L_0x008a:
            r10 = r4
        L_0x008b:
            if (r10 == 0) goto L_0x00a9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r8 = r8.f13276e
            int r8 = r8.f13283e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r9.f13276e
            int r9 = r9.f13283e
            int r8 = r8 - r9
            if (r8 >= 0) goto L_0x00a0
            r8 = r1
            goto L_0x00a1
        L_0x00a0:
            r8 = r4
        L_0x00a1:
            if (r3 >= 0) goto L_0x00a5
            r9 = r1
            goto L_0x00a6
        L_0x00a5:
            r9 = r4
        L_0x00a6:
            if (r8 == r9) goto L_0x00a9
            return r7
        L_0x00a9:
            int r0 = r0 + r5
            goto L_0x002e
        L_0x00ab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.S():android.view.View");
    }

    public void T() {
        this.f13238m.b();
        requestLayout();
    }

    /* access modifiers changed from: package-private */
    public void Y(int i10, RecyclerView.x xVar) {
        int i11;
        int i12;
        if (i10 > 0) {
            i12 = K();
            i11 = 1;
        } else {
            i12 = I();
            i11 = -1;
        }
        this.f13232g.f13689a = true;
        l0(i12, xVar);
        f0(i11);
        q qVar = this.f13232g;
        qVar.f13691c = i12 + qVar.f13692d;
        qVar.f13690b = Math.abs(i10);
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (this.f13242q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public boolean canScrollHorizontally() {
        return this.f13230e == 0;
    }

    public boolean canScrollVertically() {
        return this.f13230e == 1;
    }

    public boolean checkLayoutParams(RecyclerView.m mVar) {
        return mVar instanceof c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.x xVar, RecyclerView.LayoutManager.c cVar) {
        int i12;
        int i13;
        if (this.f13230e != 0) {
            i10 = i11;
        }
        if (getChildCount() != 0 && i10 != 0) {
            Y(i10, xVar);
            int[] iArr = this.f13248w;
            if (iArr == null || iArr.length < this.f13226a) {
                this.f13248w = new int[this.f13226a];
            }
            int i14 = 0;
            for (int i15 = 0; i15 < this.f13226a; i15++) {
                q qVar = this.f13232g;
                if (qVar.f13692d == -1) {
                    i13 = qVar.f13694f;
                    i12 = this.f13227b[i15].u(i13);
                } else {
                    i13 = this.f13227b[i15].q(qVar.f13695g);
                    i12 = this.f13232g.f13695g;
                }
                int i16 = i13 - i12;
                if (i16 >= 0) {
                    this.f13248w[i14] = i16;
                    i14++;
                }
            }
            Arrays.sort(this.f13248w, 0, i14);
            for (int i17 = 0; i17 < i14 && this.f13232g.a(xVar); i17++) {
                cVar.a(this.f13232g.f13691c, this.f13248w[i17]);
                q qVar2 = this.f13232g;
                qVar2.f13691c += qVar2.f13692d;
            }
        }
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
        int q10 = q(i10);
        PointF pointF = new PointF();
        if (q10 == 0) {
            return null;
        }
        if (this.f13230e == 0) {
            pointF.x = (float) q10;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = (float) q10;
        }
        return pointF;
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

    public void e0(int i10) {
        assertNotInLayoutOrScroll((String) null);
        if (i10 != this.f13239n) {
            if (i10 == 0 || i10 == 2) {
                this.f13239n = i10;
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
    }

    public void g0(int i10) {
        assertNotInLayoutOrScroll((String) null);
        if (i10 != this.f13226a) {
            T();
            this.f13226a = i10;
            this.f13235j = new BitSet(this.f13226a);
            this.f13227b = new d[this.f13226a];
            for (int i11 = 0; i11 < this.f13226a; i11++) {
                this.f13227b[i11] = new d(i11);
            }
            requestLayout();
        }
    }

    public RecyclerView.m generateDefaultLayoutParams() {
        return this.f13230e == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    public RecyclerView.m generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    public RecyclerView.m generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public int getOrientation() {
        return this.f13230e;
    }

    public boolean getReverseLayout() {
        return this.f13233h;
    }

    public boolean isAutoMeasureEnabled() {
        return this.f13239n != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* access modifiers changed from: package-private */
    public boolean j0(RecyclerView.x xVar, b bVar) {
        int i10;
        int i11;
        int i12;
        boolean z10 = false;
        if (!xVar.j() && (i10 = this.f13236k) != -1) {
            if (i10 < 0 || i10 >= xVar.d()) {
                this.f13236k = -1;
                this.f13237l = Integer.MIN_VALUE;
            } else {
                SavedState savedState = this.f13242q;
                if (savedState == null || savedState.f13257a == -1 || savedState.f13259c < 1) {
                    View findViewByPosition = findViewByPosition(this.f13236k);
                    if (findViewByPosition != null) {
                        bVar.f13268a = this.f13234i ? K() : I();
                        if (this.f13237l != Integer.MIN_VALUE) {
                            if (bVar.f13270c) {
                                i12 = this.f13228c.i() - this.f13237l;
                                i11 = this.f13228c.d(findViewByPosition);
                            } else {
                                i12 = this.f13228c.n() + this.f13237l;
                                i11 = this.f13228c.g(findViewByPosition);
                            }
                            bVar.f13269b = i12 - i11;
                            return true;
                        } else if (this.f13228c.e(findViewByPosition) > this.f13228c.o()) {
                            bVar.f13269b = bVar.f13270c ? this.f13228c.i() : this.f13228c.n();
                            return true;
                        } else {
                            int g10 = this.f13228c.g(findViewByPosition) - this.f13228c.n();
                            if (g10 < 0) {
                                bVar.f13269b = -g10;
                                return true;
                            }
                            int i13 = this.f13228c.i() - this.f13228c.d(findViewByPosition);
                            if (i13 < 0) {
                                bVar.f13269b = i13;
                                return true;
                            }
                            bVar.f13269b = Integer.MIN_VALUE;
                        }
                    } else {
                        int i14 = this.f13236k;
                        bVar.f13268a = i14;
                        int i15 = this.f13237l;
                        if (i15 == Integer.MIN_VALUE) {
                            if (q(i14) == 1) {
                                z10 = true;
                            }
                            bVar.f13270c = z10;
                            bVar.a();
                        } else {
                            bVar.b(i15);
                        }
                        bVar.f13271d = true;
                    }
                } else {
                    bVar.f13269b = Integer.MIN_VALUE;
                    bVar.f13268a = this.f13236k;
                }
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void k0(RecyclerView.x xVar, b bVar) {
        if (!j0(xVar, bVar) && !i0(xVar, bVar)) {
            bVar.a();
            bVar.f13268a = 0;
        }
    }

    /* access modifiers changed from: package-private */
    public void m0(int i10) {
        this.f13231f = i10 / this.f13226a;
        this.f13243r = View.MeasureSpec.makeMeasureSpec(i10, this.f13229d.l());
    }

    /* access modifiers changed from: package-private */
    public boolean n() {
        int q10 = this.f13227b[0].q(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f13226a; i10++) {
            if (this.f13227b[i10].q(Integer.MIN_VALUE) != q10) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean o() {
        int u10 = this.f13227b[0].u(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f13226a; i10++) {
            if (this.f13227b[i10].u(Integer.MIN_VALUE) != u10) {
                return false;
            }
        }
        return true;
    }

    public void offsetChildrenHorizontal(int i10) {
        super.offsetChildrenHorizontal(i10);
        for (int i11 = 0; i11 < this.f13226a; i11++) {
            this.f13227b[i11].w(i10);
        }
    }

    public void offsetChildrenVertical(int i10) {
        super.offsetChildrenVertical(i10);
        for (int i11 = 0; i11 < this.f13226a; i11++) {
            this.f13227b[i11].w(i10);
        }
    }

    public void onAdapterChanged(@Nullable RecyclerView.Adapter adapter, @Nullable RecyclerView.Adapter adapter2) {
        this.f13238m.b();
        for (int i10 = 0; i10 < this.f13226a; i10++) {
            this.f13227b[i10].e();
        }
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.s sVar) {
        super.onDetachedFromWindow(recyclerView, sVar);
        removeCallbacks(this.f13249x);
        for (int i10 = 0; i10 < this.f13226a; i10++) {
            this.f13227b[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Nullable
    public View onFocusSearchFailed(View view, int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        View findContainingItemView;
        View r10;
        if (getChildCount() == 0 || (findContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10);
        if (convertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) findContainingItemView.getLayoutParams();
        boolean z10 = cVar.f13277f;
        d dVar = cVar.f13276e;
        int K = convertFocusDirectionToLayoutDirection == 1 ? K() : I();
        l0(K, xVar);
        f0(convertFocusDirectionToLayoutDirection);
        q qVar = this.f13232g;
        qVar.f13691c = qVar.f13692d + K;
        qVar.f13690b = (int) (((float) this.f13228c.o()) * G);
        q qVar2 = this.f13232g;
        qVar2.f13696h = true;
        qVar2.f13689a = false;
        w(sVar, qVar2, xVar);
        this.f13240o = this.f13234i;
        if (!z10 && (r10 = dVar.r(K, convertFocusDirectionToLayoutDirection)) != null && r10 != findContainingItemView) {
            return r10;
        }
        if (X(convertFocusDirectionToLayoutDirection)) {
            for (int i11 = this.f13226a - 1; i11 >= 0; i11--) {
                View r11 = this.f13227b[i11].r(K, convertFocusDirectionToLayoutDirection);
                if (r11 != null && r11 != findContainingItemView) {
                    return r11;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f13226a; i12++) {
                View r12 = this.f13227b[i12].r(K, convertFocusDirectionToLayoutDirection);
                if (r12 != null && r12 != findContainingItemView) {
                    return r12;
                }
            }
        }
        boolean z11 = (this.f13233h ^ true) == (convertFocusDirectionToLayoutDirection == -1);
        if (!z10) {
            View findViewByPosition = findViewByPosition(z11 ? dVar.g() : dVar.j());
            if (!(findViewByPosition == null || findViewByPosition == findContainingItemView)) {
                return findViewByPosition;
            }
        }
        if (X(convertFocusDirectionToLayoutDirection)) {
            for (int i13 = this.f13226a - 1; i13 >= 0; i13--) {
                if (i13 != dVar.f13283e) {
                    d[] dVarArr = this.f13227b;
                    View findViewByPosition2 = findViewByPosition(z11 ? dVarArr[i13].g() : dVarArr[i13].j());
                    if (!(findViewByPosition2 == null || findViewByPosition2 == findContainingItemView)) {
                        return findViewByPosition2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f13226a; i14++) {
                d[] dVarArr2 = this.f13227b;
                View findViewByPosition3 = findViewByPosition(z11 ? dVarArr2[i14].g() : dVarArr2[i14].j());
                if (findViewByPosition3 != null && findViewByPosition3 != findContainingItemView) {
                    return findViewByPosition3;
                }
            }
        }
        return null;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View A2 = A(false);
            View z10 = z(false);
            if (A2 != null && z10 != null) {
                int position = getPosition(A2);
                int position2 = getPosition(z10);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                    return;
                }
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        R(i10, i11, 1);
    }

    public void onItemsChanged(RecyclerView recyclerView) {
        this.f13238m.b();
        requestLayout();
    }

    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        R(i10, i11, 8);
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        R(i10, i11, 2);
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        R(i10, i11, 4);
    }

    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        W(sVar, xVar, true);
    }

    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.f13236k = -1;
        this.f13237l = Integer.MIN_VALUE;
        this.f13242q = null;
        this.f13245t.c();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f13242q = savedState;
            if (this.f13236k != -1) {
                savedState.b();
                this.f13242q.c();
            }
            requestLayout();
        }
    }

    public Parcelable onSaveInstanceState() {
        int i10;
        int i11;
        int[] iArr;
        if (this.f13242q != null) {
            return new SavedState(this.f13242q);
        }
        SavedState savedState = new SavedState();
        savedState.f13264h = this.f13233h;
        savedState.f13265i = this.f13240o;
        savedState.f13266j = this.f13241p;
        LazySpanLookup lazySpanLookup = this.f13238m;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f13251a) == null) {
            savedState.f13261e = 0;
        } else {
            savedState.f13262f = iArr;
            savedState.f13261e = iArr.length;
            savedState.f13263g = lazySpanLookup.f13252b;
        }
        if (getChildCount() > 0) {
            savedState.f13257a = this.f13240o ? K() : I();
            savedState.f13258b = B();
            int i12 = this.f13226a;
            savedState.f13259c = i12;
            savedState.f13260d = new int[i12];
            for (int i13 = 0; i13 < this.f13226a; i13++) {
                if (this.f13240o) {
                    i10 = this.f13227b[i13].q(Integer.MIN_VALUE);
                    if (i10 != Integer.MIN_VALUE) {
                        i11 = this.f13228c.i();
                    } else {
                        savedState.f13260d[i13] = i10;
                    }
                } else {
                    i10 = this.f13227b[i13].u(Integer.MIN_VALUE);
                    if (i10 != Integer.MIN_VALUE) {
                        i11 = this.f13228c.n();
                    } else {
                        savedState.f13260d[i13] = i10;
                    }
                }
                i10 -= i11;
                savedState.f13260d[i13] = i10;
            }
        } else {
            savedState.f13257a = -1;
            savedState.f13258b = -1;
            savedState.f13259c = 0;
        }
        return savedState;
    }

    public void onScrollStateChanged(int i10) {
        if (i10 == 0) {
            r();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean r() {
        int i10;
        int i11;
        if (getChildCount() == 0 || this.f13239n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f13234i) {
            i11 = K();
            i10 = I();
        } else {
            i11 = I();
            i10 = K();
        }
        if (i11 == 0 && S() != null) {
            this.f13238m.b();
        } else if (!this.f13246u) {
            return false;
        } else {
            int i12 = this.f13234i ? -1 : 1;
            int i13 = i10 + 1;
            LazySpanLookup.FullSpanItem e10 = this.f13238m.e(i11, i13, i12, true);
            if (e10 == null) {
                this.f13246u = false;
                this.f13238m.d(i13);
                return false;
            }
            LazySpanLookup.FullSpanItem e11 = this.f13238m.e(i11, e10.f13253a, i12 * -1, true);
            if (e11 == null) {
                this.f13238m.d(e10.f13253a);
            } else {
                this.f13238m.d(e11.f13253a + 1);
            }
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    /* access modifiers changed from: package-private */
    public int scrollBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        Y(i10, xVar);
        int w10 = w(sVar, this.f13232g, xVar);
        if (this.f13232g.f13690b >= w10) {
            i10 = i10 < 0 ? -w10 : w10;
        }
        this.f13228c.t(-i10);
        this.f13240o = this.f13234i;
        q qVar = this.f13232g;
        qVar.f13690b = 0;
        a0(sVar, qVar);
        return i10;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        return scrollBy(i10, sVar, xVar);
    }

    public void scrollToPosition(int i10) {
        SavedState savedState = this.f13242q;
        if (!(savedState == null || savedState.f13257a == i10)) {
            savedState.b();
        }
        this.f13236k = i10;
        this.f13237l = Integer.MIN_VALUE;
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        SavedState savedState = this.f13242q;
        if (savedState != null) {
            savedState.b();
        }
        this.f13236k = i10;
        this.f13237l = i11;
        requestLayout();
    }

    public int scrollVerticallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        return scrollBy(i10, sVar, xVar);
    }

    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int i12;
        int i13;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f13230e == 1) {
            i13 = RecyclerView.LayoutManager.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            i12 = RecyclerView.LayoutManager.chooseSize(i10, (this.f13231f * this.f13226a) + paddingLeft, getMinimumWidth());
        } else {
            i12 = RecyclerView.LayoutManager.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            i13 = RecyclerView.LayoutManager.chooseSize(i11, (this.f13231f * this.f13226a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i12, i13);
    }

    public void setOrientation(int i10) {
        if (i10 == 0 || i10 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i10 != this.f13230e) {
                this.f13230e = i10;
                y yVar = this.f13228c;
                this.f13228c = this.f13229d;
                this.f13229d = yVar;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll((String) null);
        SavedState savedState = this.f13242q;
        if (!(savedState == null || savedState.f13264h == z10)) {
            savedState.f13264h = z10;
        }
        this.f13233h = z10;
        requestLayout();
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i10) {
        r rVar = new r(recyclerView.getContext());
        rVar.q(i10);
        startSmoothScroll(rVar);
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.f13242q == null;
    }

    public int[] x(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f13226a];
        } else if (iArr.length < this.f13226a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f13226a + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f13226a; i10++) {
            iArr[i10] = this.f13227b[i10].f();
        }
        return iArr;
    }

    /* access modifiers changed from: package-private */
    public View z(boolean z10) {
        int n10 = this.f13228c.n();
        int i10 = this.f13228c.i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int g10 = this.f13228c.g(childAt);
            int d10 = this.f13228c.d(childAt);
            if (d10 > n10 && g10 < i10) {
                if (d10 <= i10 || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }
}
