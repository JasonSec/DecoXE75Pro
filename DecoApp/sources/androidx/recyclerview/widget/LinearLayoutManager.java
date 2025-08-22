package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthType;
import java.util.List;

public class LinearLayoutManager extends RecyclerView.LayoutManager implements n.j, RecyclerView.w.b {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final b mLayoutChunkResult;
    private c mLayoutState;
    int mOrientation;
    y mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f13071a;

        /* renamed from: b  reason: collision with root package name */
        int f13072b;

        /* renamed from: c  reason: collision with root package name */
        boolean f13073c;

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
            this.f13071a = parcel.readInt();
            this.f13072b = parcel.readInt();
            this.f13073c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f13071a = savedState.f13071a;
            this.f13072b = savedState.f13072b;
            this.f13073c = savedState.f13073c;
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f13071a >= 0;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f13071a = -1;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f13071a);
            parcel.writeInt(this.f13072b);
            parcel.writeInt(this.f13073c ? 1 : 0);
        }
    }

    static class a {

        /* renamed from: a  reason: collision with root package name */
        y f13074a;

        /* renamed from: b  reason: collision with root package name */
        int f13075b;

        /* renamed from: c  reason: collision with root package name */
        int f13076c;

        /* renamed from: d  reason: collision with root package name */
        boolean f13077d;

        /* renamed from: e  reason: collision with root package name */
        boolean f13078e;

        a() {
            e();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f13076c = this.f13077d ? this.f13074a.i() : this.f13074a.n();
        }

        public void b(View view, int i10) {
            this.f13076c = this.f13077d ? this.f13074a.d(view) + this.f13074a.p() : this.f13074a.g(view);
            this.f13075b = i10;
        }

        public void c(View view, int i10) {
            int p10 = this.f13074a.p();
            if (p10 >= 0) {
                b(view, i10);
                return;
            }
            this.f13075b = i10;
            if (this.f13077d) {
                int i11 = (this.f13074a.i() - p10) - this.f13074a.d(view);
                this.f13076c = this.f13074a.i() - i11;
                if (i11 > 0) {
                    int e10 = this.f13076c - this.f13074a.e(view);
                    int n10 = this.f13074a.n();
                    int min = e10 - (n10 + Math.min(this.f13074a.g(view) - n10, 0));
                    if (min < 0) {
                        this.f13076c += Math.min(i11, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g10 = this.f13074a.g(view);
            int n11 = g10 - this.f13074a.n();
            this.f13076c = g10;
            if (n11 > 0) {
                int i12 = (this.f13074a.i() - Math.min(0, (this.f13074a.i() - p10) - this.f13074a.d(view))) - (g10 + this.f13074a.e(view));
                if (i12 < 0) {
                    this.f13076c -= Math.min(n11, -i12);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean d(View view, RecyclerView.x xVar) {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            return !mVar.m() && mVar.f() >= 0 && mVar.f() < xVar.d();
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f13075b = -1;
            this.f13076c = Integer.MIN_VALUE;
            this.f13077d = false;
            this.f13078e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f13075b + ", mCoordinate=" + this.f13076c + ", mLayoutFromEnd=" + this.f13077d + ", mValid=" + this.f13078e + '}';
        }
    }

    protected static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f13079a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f13080b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f13081c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f13082d;

        protected b() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f13079a = 0;
            this.f13080b = false;
            this.f13081c = false;
            this.f13082d = false;
        }
    }

    static class c {

        /* renamed from: n  reason: collision with root package name */
        static final String f13083n = "LLM#LayoutState";

        /* renamed from: o  reason: collision with root package name */
        static final int f13084o = -1;

        /* renamed from: p  reason: collision with root package name */
        static final int f13085p = 1;

        /* renamed from: q  reason: collision with root package name */
        static final int f13086q = Integer.MIN_VALUE;

        /* renamed from: r  reason: collision with root package name */
        static final int f13087r = -1;

        /* renamed from: s  reason: collision with root package name */
        static final int f13088s = 1;

        /* renamed from: t  reason: collision with root package name */
        static final int f13089t = Integer.MIN_VALUE;

        /* renamed from: a  reason: collision with root package name */
        boolean f13090a = true;

        /* renamed from: b  reason: collision with root package name */
        int f13091b;

        /* renamed from: c  reason: collision with root package name */
        int f13092c;

        /* renamed from: d  reason: collision with root package name */
        int f13093d;

        /* renamed from: e  reason: collision with root package name */
        int f13094e;

        /* renamed from: f  reason: collision with root package name */
        int f13095f;

        /* renamed from: g  reason: collision with root package name */
        int f13096g;

        /* renamed from: h  reason: collision with root package name */
        int f13097h = 0;

        /* renamed from: i  reason: collision with root package name */
        int f13098i = 0;

        /* renamed from: j  reason: collision with root package name */
        boolean f13099j = false;

        /* renamed from: k  reason: collision with root package name */
        int f13100k;

        /* renamed from: l  reason: collision with root package name */
        List<RecyclerView.a0> f13101l = null;

        /* renamed from: m  reason: collision with root package name */
        boolean f13102m;

        c() {
        }

        private View f() {
            int size = this.f13101l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f13101l.get(i10).f13134a;
                RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
                if (!mVar.m() && this.f13093d == mVar.f()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b((View) null);
        }

        public void b(View view) {
            View g10 = g(view);
            this.f13093d = g10 == null ? -1 : ((RecyclerView.m) g10.getLayoutParams()).f();
        }

        /* access modifiers changed from: package-private */
        public boolean c(RecyclerView.x xVar) {
            int i10 = this.f13093d;
            return i10 >= 0 && i10 < xVar.d();
        }

        /* access modifiers changed from: package-private */
        public void d() {
            Log.d(f13083n, "avail:" + this.f13092c + ", ind:" + this.f13093d + ", dir:" + this.f13094e + ", offset:" + this.f13091b + ", layoutDir:" + this.f13095f);
        }

        /* access modifiers changed from: package-private */
        public View e(RecyclerView.s sVar) {
            if (this.f13101l != null) {
                return f();
            }
            View p10 = sVar.p(this.f13093d);
            this.f13093d += this.f13094e;
            return p10;
        }

        public View g(View view) {
            int f10;
            int size = this.f13101l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f13101l.get(i11).f13134a;
                RecyclerView.m mVar = (RecyclerView.m) view3.getLayoutParams();
                if (view3 != view && !mVar.m() && (f10 = (mVar.f() - this.f13093d) * this.f13094e) >= 0 && f10 < i10) {
                    view2 = view3;
                    if (f10 == 0) {
                        break;
                    }
                    i10 = f10;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new a();
        this.mLayoutChunkResult = new b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i10);
        setReverseLayout(z10);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new a();
        this.mLayoutChunkResult = new b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.orientation);
        setReverseLayout(properties.reverseLayout);
        setStackFromEnd(properties.stackFromEnd);
    }

    private int computeScrollExtent(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        y yVar = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return b0.a(xVar, yVar, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollOffset(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        y yVar = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return b0.b(xVar, yVar, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollRange(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        y yVar = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return b0.c(xVar, yVar, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        return this.mShouldReverseLayout ? findFirstPartiallyOrCompletelyInvisibleChild() : findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        return this.mShouldReverseLayout ? findLastPartiallyOrCompletelyInvisibleChild() : findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private int fixLayoutEndGap(int i10, RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int i11;
        int i12 = this.mOrientationHelper.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -scrollBy(-i12, sVar, xVar);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.mOrientationHelper.i() - i14) <= 0) {
            return i13;
        }
        this.mOrientationHelper.t(i11);
        return i11 + i13;
    }

    private int fixLayoutStartGap(int i10, RecyclerView.s sVar, RecyclerView.x xVar, boolean z10) {
        int n10;
        int n11 = i10 - this.mOrientationHelper.n();
        if (n11 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(n11, sVar, xVar);
        int i12 = i10 + i11;
        if (!z10 || (n10 = i12 - this.mOrientationHelper.n()) <= 0) {
            return i11;
        }
        this.mOrientationHelper.t(-n10);
        return i11 - n10;
    }

    private View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    private View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private void layoutForPredictiveAnimations(RecyclerView.s sVar, RecyclerView.x xVar, int i10, int i11) {
        RecyclerView.s sVar2 = sVar;
        RecyclerView.x xVar2 = xVar;
        if (xVar.n() && getChildCount() != 0 && !xVar.j() && supportsPredictiveItemAnimations()) {
            List<RecyclerView.a0> l10 = sVar.l();
            int size = l10.size();
            int position = getPosition(getChildAt(0));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < size; i14++) {
                RecyclerView.a0 a0Var = l10.get(i14);
                if (!a0Var.A()) {
                    boolean z10 = true;
                    if ((a0Var.p() < position) != this.mShouldReverseLayout) {
                        z10 = true;
                    }
                    int e10 = this.mOrientationHelper.e(a0Var.f13134a);
                    if (z10) {
                        i12 += e10;
                    } else {
                        i13 += e10;
                    }
                }
            }
            this.mLayoutState.f13101l = l10;
            if (i12 > 0) {
                updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), i10);
                c cVar = this.mLayoutState;
                cVar.f13097h = i12;
                cVar.f13092c = 0;
                cVar.a();
                fill(sVar2, this.mLayoutState, xVar2, false);
            }
            if (i13 > 0) {
                updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), i11);
                c cVar2 = this.mLayoutState;
                cVar2.f13097h = i13;
                cVar2.f13092c = 0;
                cVar2.a();
                fill(sVar2, this.mLayoutState, xVar2, false);
            }
            this.mLayoutState.f13101l = null;
        }
    }

    private void logChildren() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.g(childAt));
        }
        Log.d(TAG, "==============");
    }

    private void recycleByLayoutState(RecyclerView.s sVar, c cVar) {
        if (cVar.f13090a && !cVar.f13102m) {
            int i10 = cVar.f13096g;
            int i11 = cVar.f13098i;
            if (cVar.f13095f == -1) {
                recycleViewsFromEnd(sVar, i10, i11);
            } else {
                recycleViewsFromStart(sVar, i10, i11);
            }
        }
    }

    private void recycleChildren(RecyclerView.s sVar, int i10, int i11) {
        if (i10 != i11) {
            if (i11 > i10) {
                for (int i12 = i11 - 1; i12 >= i10; i12--) {
                    removeAndRecycleViewAt(i12, sVar);
                }
                return;
            }
            while (i10 > i11) {
                removeAndRecycleViewAt(i10, sVar);
                i10--;
            }
        }
    }

    private void recycleViewsFromEnd(RecyclerView.s sVar, int i10, int i11) {
        int childCount = getChildCount();
        if (i10 >= 0) {
            int h10 = (this.mOrientationHelper.h() - i10) + i11;
            if (this.mShouldReverseLayout) {
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (this.mOrientationHelper.g(childAt) < h10 || this.mOrientationHelper.r(childAt) < h10) {
                        recycleChildren(sVar, 0, i12);
                        return;
                    }
                }
                return;
            }
            int i13 = childCount - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                View childAt2 = getChildAt(i14);
                if (this.mOrientationHelper.g(childAt2) < h10 || this.mOrientationHelper.r(childAt2) < h10) {
                    recycleChildren(sVar, i13, i14);
                    return;
                }
            }
        }
    }

    private void recycleViewsFromStart(RecyclerView.s sVar, int i10, int i11) {
        if (i10 >= 0) {
            int i12 = i10 - i11;
            int childCount = getChildCount();
            if (this.mShouldReverseLayout) {
                int i13 = childCount - 1;
                for (int i14 = i13; i14 >= 0; i14--) {
                    View childAt = getChildAt(i14);
                    if (this.mOrientationHelper.d(childAt) > i12 || this.mOrientationHelper.q(childAt) > i12) {
                        recycleChildren(sVar, i13, i14);
                        return;
                    }
                }
                return;
            }
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt2 = getChildAt(i15);
                if (this.mOrientationHelper.d(childAt2) > i12 || this.mOrientationHelper.q(childAt2) > i12) {
                    recycleChildren(sVar, 0, i15);
                    return;
                }
            }
        }
    }

    private void resolveShouldLayoutReverse() {
        this.mShouldReverseLayout = (this.mOrientation == 1 || !isLayoutRTL()) ? this.mReverseLayout : !this.mReverseLayout;
    }

    private boolean updateAnchorFromChildren(RecyclerView.s sVar, RecyclerView.x xVar, a aVar) {
        View findReferenceChild;
        boolean z10 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild == null || !aVar.d(focusedChild, xVar)) {
            boolean z11 = this.mLastStackFromEnd;
            boolean z12 = this.mStackFromEnd;
            if (z11 != z12 || (findReferenceChild = findReferenceChild(sVar, xVar, aVar.f13077d, z12)) == null) {
                return false;
            }
            aVar.b(findReferenceChild, getPosition(findReferenceChild));
            if (!xVar.j() && supportsPredictiveItemAnimations()) {
                int g10 = this.mOrientationHelper.g(findReferenceChild);
                int d10 = this.mOrientationHelper.d(findReferenceChild);
                int n10 = this.mOrientationHelper.n();
                int i10 = this.mOrientationHelper.i();
                boolean z13 = d10 <= n10 && g10 < n10;
                if (g10 >= i10 && d10 > i10) {
                    z10 = true;
                }
                if (z13 || z10) {
                    if (aVar.f13077d) {
                        n10 = i10;
                    }
                    aVar.f13076c = n10;
                }
            }
            return true;
        }
        aVar.c(focusedChild, getPosition(focusedChild));
        return true;
    }

    private boolean updateAnchorFromPendingData(RecyclerView.x xVar, a aVar) {
        int i10;
        boolean z10 = false;
        if (!xVar.j() && (i10 = this.mPendingScrollPosition) != -1) {
            if (i10 < 0 || i10 >= xVar.d()) {
                this.mPendingScrollPosition = -1;
                this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            } else {
                aVar.f13075b = this.mPendingScrollPosition;
                SavedState savedState = this.mPendingSavedState;
                if (savedState != null && savedState.b()) {
                    boolean z11 = this.mPendingSavedState.f13073c;
                    aVar.f13077d = z11;
                    aVar.f13076c = z11 ? this.mOrientationHelper.i() - this.mPendingSavedState.f13072b : this.mOrientationHelper.n() + this.mPendingSavedState.f13072b;
                    return true;
                } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                    View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                    if (findViewByPosition == null) {
                        if (getChildCount() > 0) {
                            if ((this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout) {
                                z10 = true;
                            }
                            aVar.f13077d = z10;
                        }
                        aVar.a();
                    } else if (this.mOrientationHelper.e(findViewByPosition) > this.mOrientationHelper.o()) {
                        aVar.a();
                        return true;
                    } else if (this.mOrientationHelper.g(findViewByPosition) - this.mOrientationHelper.n() < 0) {
                        aVar.f13076c = this.mOrientationHelper.n();
                        aVar.f13077d = false;
                        return true;
                    } else if (this.mOrientationHelper.i() - this.mOrientationHelper.d(findViewByPosition) < 0) {
                        aVar.f13076c = this.mOrientationHelper.i();
                        aVar.f13077d = true;
                        return true;
                    } else {
                        aVar.f13076c = aVar.f13077d ? this.mOrientationHelper.d(findViewByPosition) + this.mOrientationHelper.p() : this.mOrientationHelper.g(findViewByPosition);
                    }
                    return true;
                } else {
                    boolean z12 = this.mShouldReverseLayout;
                    aVar.f13077d = z12;
                    aVar.f13076c = z12 ? this.mOrientationHelper.i() - this.mPendingScrollPositionOffset : this.mOrientationHelper.n() + this.mPendingScrollPositionOffset;
                    return true;
                }
            }
        }
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.s sVar, RecyclerView.x xVar, a aVar) {
        if (!updateAnchorFromPendingData(xVar, aVar) && !updateAnchorFromChildren(sVar, xVar, aVar)) {
            aVar.a();
            aVar.f13075b = this.mStackFromEnd ? xVar.d() - 1 : 0;
        }
    }

    private void updateLayoutState(int i10, int i11, boolean z10, RecyclerView.x xVar) {
        int i12;
        this.mLayoutState.f13102m = resolveIsInfinite();
        this.mLayoutState.f13095f = i10;
        int[] iArr = this.mReusableIntPair;
        boolean z11 = false;
        iArr[0] = 0;
        int i13 = 1;
        iArr[1] = 0;
        calculateExtraLayoutSpace(xVar, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]);
        int max2 = Math.max(0, this.mReusableIntPair[1]);
        if (i10 == 1) {
            z11 = true;
        }
        c cVar = this.mLayoutState;
        int i14 = z11 ? max2 : max;
        cVar.f13097h = i14;
        if (!z11) {
            max = max2;
        }
        cVar.f13098i = max;
        if (z11) {
            cVar.f13097h = i14 + this.mOrientationHelper.j();
            View childClosestToEnd = getChildClosestToEnd();
            c cVar2 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i13 = -1;
            }
            cVar2.f13094e = i13;
            int position = getPosition(childClosestToEnd);
            c cVar3 = this.mLayoutState;
            cVar2.f13093d = position + cVar3.f13094e;
            cVar3.f13091b = this.mOrientationHelper.d(childClosestToEnd);
            i12 = this.mOrientationHelper.d(childClosestToEnd) - this.mOrientationHelper.i();
        } else {
            View childClosestToStart = getChildClosestToStart();
            this.mLayoutState.f13097h += this.mOrientationHelper.n();
            c cVar4 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i13 = -1;
            }
            cVar4.f13094e = i13;
            int position2 = getPosition(childClosestToStart);
            c cVar5 = this.mLayoutState;
            cVar4.f13093d = position2 + cVar5.f13094e;
            cVar5.f13091b = this.mOrientationHelper.g(childClosestToStart);
            i12 = (-this.mOrientationHelper.g(childClosestToStart)) + this.mOrientationHelper.n();
        }
        c cVar6 = this.mLayoutState;
        cVar6.f13092c = i11;
        if (z10) {
            cVar6.f13092c = i11 - i12;
        }
        cVar6.f13096g = i12;
    }

    private void updateLayoutStateToFillEnd(int i10, int i11) {
        this.mLayoutState.f13092c = this.mOrientationHelper.i() - i11;
        c cVar = this.mLayoutState;
        cVar.f13094e = this.mShouldReverseLayout ? -1 : 1;
        cVar.f13093d = i10;
        cVar.f13095f = 1;
        cVar.f13091b = i11;
        cVar.f13096g = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillEnd(a aVar) {
        updateLayoutStateToFillEnd(aVar.f13075b, aVar.f13076c);
    }

    private void updateLayoutStateToFillStart(int i10, int i11) {
        this.mLayoutState.f13092c = i11 - this.mOrientationHelper.n();
        c cVar = this.mLayoutState;
        cVar.f13093d = i10;
        cVar.f13094e = this.mShouldReverseLayout ? 1 : -1;
        cVar.f13095f = -1;
        cVar.f13091b = i11;
        cVar.f13096g = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStart(a aVar) {
        updateLayoutStateToFillStart(aVar.f13075b, aVar.f13076c);
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* access modifiers changed from: protected */
    public void calculateExtraLayoutSpace(@NonNull RecyclerView.x xVar, @NonNull int[] iArr) {
        int i10;
        int extraLayoutSpace = getExtraLayoutSpace(xVar);
        if (this.mLayoutState.f13095f == -1) {
            i10 = 0;
        } else {
            i10 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i10;
    }

    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.x xVar, RecyclerView.LayoutManager.c cVar) {
        if (this.mOrientation != 0) {
            i10 = i11;
        }
        if (getChildCount() != 0 && i10 != 0) {
            ensureLayoutState();
            updateLayoutState(i10 > 0 ? 1 : -1, Math.abs(i10), true, xVar);
            collectPrefetchPositionsForLayoutState(xVar, this.mLayoutState, cVar);
        }
    }

    public void collectInitialPrefetchPositions(int i10, RecyclerView.LayoutManager.c cVar) {
        boolean z10;
        int i11;
        SavedState savedState = this.mPendingSavedState;
        int i12 = -1;
        if (savedState == null || !savedState.b()) {
            resolveShouldLayoutReverse();
            z10 = this.mShouldReverseLayout;
            i11 = this.mPendingScrollPosition;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.mPendingSavedState;
            z10 = savedState2.f13073c;
            i11 = savedState2.f13071a;
        }
        if (!z10) {
            i12 = 1;
        }
        for (int i13 = 0; i13 < this.mInitialPrefetchItemCount && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    /* access modifiers changed from: package-private */
    public void collectPrefetchPositionsForLayoutState(RecyclerView.x xVar, c cVar, RecyclerView.LayoutManager.c cVar2) {
        int i10 = cVar.f13093d;
        if (i10 >= 0 && i10 < xVar.d()) {
            cVar2.a(i10, Math.max(0, cVar.f13096g));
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
        if (getChildCount() == 0) {
            return null;
        }
        boolean z10 = false;
        int i11 = 1;
        if (i10 < getPosition(getChildAt(0))) {
            z10 = true;
        }
        if (z10 != this.mShouldReverseLayout) {
            i11 = -1;
        }
        return this.mOrientation == 0 ? new PointF((float) i11, 0.0f) : new PointF(0.0f, (float) i11);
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

    /* access modifiers changed from: package-private */
    public int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 66) {
            return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i10 != 130) {
            return Integer.MIN_VALUE;
        }
        return this.mOrientation == 1 ? 1 : Integer.MIN_VALUE;
    }

    /* access modifiers changed from: package-private */
    public c createLayoutState() {
        return new c();
    }

    /* access modifiers changed from: package-private */
    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    /* access modifiers changed from: package-private */
    public int fill(RecyclerView.s sVar, c cVar, RecyclerView.x xVar, boolean z10) {
        int i10 = cVar.f13092c;
        int i11 = cVar.f13096g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f13096g = i11 + i10;
            }
            recycleByLayoutState(sVar, cVar);
        }
        int i12 = cVar.f13092c + cVar.f13097h;
        b bVar = this.mLayoutChunkResult;
        while (true) {
            if ((!cVar.f13102m && i12 <= 0) || !cVar.c(xVar)) {
                break;
            }
            bVar.a();
            layoutChunk(sVar, xVar, cVar, bVar);
            if (!bVar.f13080b) {
                cVar.f13091b += bVar.f13079a * cVar.f13095f;
                if (!bVar.f13081c || cVar.f13101l != null || !xVar.j()) {
                    int i13 = cVar.f13092c;
                    int i14 = bVar.f13079a;
                    cVar.f13092c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f13096g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f13079a;
                    cVar.f13096g = i16;
                    int i17 = cVar.f13092c;
                    if (i17 < 0) {
                        cVar.f13096g = i16 + i17;
                    }
                    recycleByLayoutState(sVar, cVar);
                }
                if (z10 && bVar.f13082d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f13092c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    /* access modifiers changed from: package-private */
    public View findFirstVisibleChildClosestToEnd(boolean z10, boolean z11) {
        int childCount;
        int i10;
        if (this.mShouldReverseLayout) {
            childCount = 0;
            i10 = getChildCount();
        } else {
            childCount = getChildCount() - 1;
            i10 = -1;
        }
        return findOneVisibleChild(childCount, i10, z10, z11);
    }

    /* access modifiers changed from: package-private */
    public View findFirstVisibleChildClosestToStart(boolean z10, boolean z11) {
        int i10;
        int childCount;
        if (this.mShouldReverseLayout) {
            i10 = getChildCount() - 1;
            childCount = -1;
        } else {
            i10 = 0;
            childCount = getChildCount();
        }
        return findOneVisibleChild(i10, childCount, z10, z11);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    /* access modifiers changed from: package-private */
    public View findOnePartiallyOrCompletelyInvisibleChild(int i10, int i11) {
        int i12;
        int i13;
        ensureLayoutState();
        if ((i11 > i10 ? 1 : i11 < i10 ? (char) 65535 : 0) == 0) {
            return getChildAt(i10);
        }
        if (this.mOrientationHelper.g(getChildAt(i10)) < this.mOrientationHelper.n()) {
            i13 = 16644;
            i12 = 16388;
        } else {
            i13 = 4161;
            i12 = 4097;
        }
        return (this.mOrientation == 0 ? this.mHorizontalBoundCheck : this.mVerticalBoundCheck).a(i10, i11, i13, i12);
    }

    /* access modifiers changed from: package-private */
    public View findOneVisibleChild(int i10, int i11, boolean z10, boolean z11) {
        ensureLayoutState();
        int i12 = BandwidthType.BANDWIDTH320;
        int i13 = z10 ? 24579 : 320;
        if (!z11) {
            i12 = 0;
        }
        return (this.mOrientation == 0 ? this.mHorizontalBoundCheck : this.mVerticalBoundCheck).a(i10, i11, i13, i12);
    }

    /* access modifiers changed from: package-private */
    public View findReferenceChild(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10, boolean z11) {
        int i10;
        int i11;
        int i12;
        ensureLayoutState();
        int childCount = getChildCount();
        if (z11) {
            i12 = getChildCount() - 1;
            i11 = -1;
            i10 = -1;
        } else {
            i11 = childCount;
            i12 = 0;
            i10 = 1;
        }
        int d10 = xVar.d();
        int n10 = this.mOrientationHelper.n();
        int i13 = this.mOrientationHelper.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i12 != i11) {
            View childAt = getChildAt(i12);
            int position = getPosition(childAt);
            int g10 = this.mOrientationHelper.g(childAt);
            int d11 = this.mOrientationHelper.d(childAt);
            if (position >= 0 && position < d10) {
                if (!((RecyclerView.m) childAt.getLayoutParams()).m()) {
                    boolean z12 = d11 <= n10 && g10 < n10;
                    boolean z13 = g10 >= i13 && d11 > i13;
                    if (!z12 && !z13) {
                        return childAt;
                    }
                    if (z10) {
                        if (!z13) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                    } else if (!z12) {
                        if (view != null) {
                        }
                        view = childAt;
                    }
                    view2 = childAt;
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            i12 += i10;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    public View findViewByPosition(int i10) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i10 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i10) {
                return childAt;
            }
        }
        return super.findViewByPosition(i10);
    }

    public RecyclerView.m generateDefaultLayoutParams() {
        return new RecyclerView.m(-2, -2);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public int getExtraLayoutSpace(RecyclerView.x xVar) {
        if (xVar.h()) {
            return this.mOrientationHelper.o();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    /* access modifiers changed from: package-private */
    public void layoutChunk(RecyclerView.s sVar, RecyclerView.x xVar, c cVar, b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        View e10 = cVar.e(sVar);
        if (e10 == null) {
            bVar.f13080b = true;
            return;
        }
        RecyclerView.m mVar = (RecyclerView.m) e10.getLayoutParams();
        if (cVar.f13101l == null) {
            if (this.mShouldReverseLayout == (cVar.f13095f == -1)) {
                addView(e10);
            } else {
                addView(e10, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (cVar.f13095f == -1)) {
                addDisappearingView(e10);
            } else {
                addDisappearingView(e10, 0);
            }
        }
        measureChildWithMargins(e10, 0, 0);
        bVar.f13079a = this.mOrientationHelper.e(e10);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                i14 = getWidth() - getPaddingRight();
                i13 = i14 - this.mOrientationHelper.f(e10);
            } else {
                i13 = getPaddingLeft();
                i14 = this.mOrientationHelper.f(e10) + i13;
            }
            int i15 = cVar.f13095f;
            int i16 = cVar.f13091b;
            if (i15 == -1) {
                i10 = i16;
                i11 = i14;
                i12 = i16 - bVar.f13079a;
            } else {
                i12 = i16;
                i11 = i14;
                i10 = bVar.f13079a + i16;
            }
        } else {
            int paddingTop = getPaddingTop();
            int f10 = this.mOrientationHelper.f(e10) + paddingTop;
            int i17 = cVar.f13095f;
            int i18 = cVar.f13091b;
            if (i17 == -1) {
                i11 = i18;
                i12 = paddingTop;
                i10 = f10;
                i13 = i18 - bVar.f13079a;
            } else {
                i12 = paddingTop;
                i11 = bVar.f13079a + i18;
                i10 = f10;
                i13 = i18;
            }
        }
        layoutDecoratedWithMargins(e10, i13, i12, i11, i10);
        if (mVar.m() || mVar.k()) {
            bVar.f13081c = true;
        }
        bVar.f13082d = e10.hasFocusable();
    }

    /* access modifiers changed from: package-private */
    public void onAnchorReady(RecyclerView.s sVar, RecyclerView.x xVar, a aVar, int i10) {
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.s sVar) {
        super.onDetachedFromWindow(recyclerView, sVar);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(sVar);
            sVar.d();
        }
    }

    public View onFocusSearchFailed(View view, int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        int convertFocusDirectionToLayoutDirection;
        resolveShouldLayoutReverse();
        if (getChildCount() == 0 || (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        updateLayoutState(convertFocusDirectionToLayoutDirection, (int) (((float) this.mOrientationHelper.o()) * MAX_SCROLL_FACTOR), false, xVar);
        c cVar = this.mLayoutState;
        cVar.f13096g = Integer.MIN_VALUE;
        cVar.f13090a = false;
        fill(sVar, cVar, xVar, true);
        View findPartiallyOrCompletelyInvisibleChildClosestToStart = convertFocusDirectionToLayoutDirection == -1 ? findPartiallyOrCompletelyInvisibleChildClosestToStart() : findPartiallyOrCompletelyInvisibleChildClosestToEnd();
        View childClosestToStart = convertFocusDirectionToLayoutDirection == -1 ? getChildClosestToStart() : getChildClosestToEnd();
        if (!childClosestToStart.hasFocusable()) {
            return findPartiallyOrCompletelyInvisibleChildClosestToStart;
        }
        if (findPartiallyOrCompletelyInvisibleChildClosestToStart == null) {
            return null;
        }
        return childClosestToStart;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        View findViewByPosition;
        int i16;
        int i17;
        int i18 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && xVar.d() == 0) {
            removeAndRecycleAllViews(sVar);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.b()) {
            this.mPendingScrollPosition = this.mPendingSavedState.f13071a;
        }
        ensureLayoutState();
        this.mLayoutState.f13090a = false;
        resolveShouldLayoutReverse();
        View focusedChild = getFocusedChild();
        a aVar = this.mAnchorInfo;
        if (!aVar.f13078e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            aVar.e();
            a aVar2 = this.mAnchorInfo;
            aVar2.f13077d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            updateAnchorInfoForLayout(sVar, xVar, aVar2);
            this.mAnchorInfo.f13078e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.g(focusedChild) >= this.mOrientationHelper.i() || this.mOrientationHelper.d(focusedChild) <= this.mOrientationHelper.n())) {
            this.mAnchorInfo.c(focusedChild, getPosition(focusedChild));
        }
        c cVar = this.mLayoutState;
        cVar.f13095f = cVar.f13100k >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(xVar, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.n();
        int max2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.j();
        if (!(!xVar.j() || (i15 = this.mPendingScrollPosition) == -1 || this.mPendingScrollPositionOffset == Integer.MIN_VALUE || (findViewByPosition = findViewByPosition(i15)) == null)) {
            if (this.mShouldReverseLayout) {
                i16 = this.mOrientationHelper.i() - this.mOrientationHelper.d(findViewByPosition);
                i17 = this.mPendingScrollPositionOffset;
            } else {
                i17 = this.mOrientationHelper.g(findViewByPosition) - this.mOrientationHelper.n();
                i16 = this.mPendingScrollPositionOffset;
            }
            int i19 = i16 - i17;
            if (i19 > 0) {
                max += i19;
            } else {
                max2 -= i19;
            }
        }
        a aVar3 = this.mAnchorInfo;
        if (!aVar3.f13077d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i18 = 1;
        }
        onAnchorReady(sVar, xVar, aVar3, i18);
        detachAndScrapAttachedViews(sVar);
        this.mLayoutState.f13102m = resolveIsInfinite();
        this.mLayoutState.f13099j = xVar.j();
        this.mLayoutState.f13098i = 0;
        a aVar4 = this.mAnchorInfo;
        if (aVar4.f13077d) {
            updateLayoutStateToFillStart(aVar4);
            c cVar2 = this.mLayoutState;
            cVar2.f13097h = max;
            fill(sVar, cVar2, xVar, false);
            c cVar3 = this.mLayoutState;
            i11 = cVar3.f13091b;
            int i20 = cVar3.f13093d;
            int i21 = cVar3.f13092c;
            if (i21 > 0) {
                max2 += i21;
            }
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            c cVar4 = this.mLayoutState;
            cVar4.f13097h = max2;
            cVar4.f13093d += cVar4.f13094e;
            fill(sVar, cVar4, xVar, false);
            c cVar5 = this.mLayoutState;
            i10 = cVar5.f13091b;
            int i22 = cVar5.f13092c;
            if (i22 > 0) {
                updateLayoutStateToFillStart(i20, i11);
                c cVar6 = this.mLayoutState;
                cVar6.f13097h = i22;
                fill(sVar, cVar6, xVar, false);
                i11 = this.mLayoutState.f13091b;
            }
        } else {
            updateLayoutStateToFillEnd(aVar4);
            c cVar7 = this.mLayoutState;
            cVar7.f13097h = max2;
            fill(sVar, cVar7, xVar, false);
            c cVar8 = this.mLayoutState;
            i10 = cVar8.f13091b;
            int i23 = cVar8.f13093d;
            int i24 = cVar8.f13092c;
            if (i24 > 0) {
                max += i24;
            }
            updateLayoutStateToFillStart(this.mAnchorInfo);
            c cVar9 = this.mLayoutState;
            cVar9.f13097h = max;
            cVar9.f13093d += cVar9.f13094e;
            fill(sVar, cVar9, xVar, false);
            c cVar10 = this.mLayoutState;
            i11 = cVar10.f13091b;
            int i25 = cVar10.f13092c;
            if (i25 > 0) {
                updateLayoutStateToFillEnd(i23, i10);
                c cVar11 = this.mLayoutState;
                cVar11.f13097h = i25;
                fill(sVar, cVar11, xVar, false);
                i10 = this.mLayoutState.f13091b;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int fixLayoutEndGap = fixLayoutEndGap(i10, sVar, xVar, true);
                i13 = i11 + fixLayoutEndGap;
                i12 = i10 + fixLayoutEndGap;
                i14 = fixLayoutStartGap(i13, sVar, xVar, false);
            } else {
                int fixLayoutStartGap = fixLayoutStartGap(i11, sVar, xVar, true);
                i13 = i11 + fixLayoutStartGap;
                i12 = i10 + fixLayoutStartGap;
                i14 = fixLayoutEndGap(i12, sVar, xVar, false);
            }
            i11 = i13 + i14;
            i10 = i12 + i14;
        }
        layoutForPredictiveAnimations(sVar, xVar, i11, i10);
        if (!xVar.j()) {
            this.mOrientationHelper.u();
        } else {
            this.mAnchorInfo.e();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.e();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.c();
            }
            requestLayout();
        }
    }

    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z10 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            savedState.f13073c = z10;
            if (z10) {
                View childClosestToEnd = getChildClosestToEnd();
                savedState.f13072b = this.mOrientationHelper.i() - this.mOrientationHelper.d(childClosestToEnd);
                savedState.f13071a = getPosition(childClosestToEnd);
            } else {
                View childClosestToStart = getChildClosestToStart();
                savedState.f13071a = getPosition(childClosestToStart);
                savedState.f13072b = this.mOrientationHelper.g(childClosestToStart) - this.mOrientationHelper.n();
            }
        } else {
            savedState.c();
        }
        return savedState;
    }

    public void prepareForDrop(@NonNull View view, @NonNull View view2, int i10, int i11) {
        int i12;
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        boolean z10 = position < position2 ? true : true;
        if (this.mShouldReverseLayout) {
            if (z10) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.i() - (this.mOrientationHelper.g(view2) + this.mOrientationHelper.e(view)));
                return;
            }
            i12 = this.mOrientationHelper.i() - this.mOrientationHelper.d(view2);
        } else if (z10) {
            i12 = this.mOrientationHelper.g(view2);
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.d(view2) - this.mOrientationHelper.e(view));
            return;
        }
        scrollToPositionWithOffset(position2, i12);
    }

    /* access modifiers changed from: package-private */
    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.l() == 0 && this.mOrientationHelper.h() == 0;
    }

    /* access modifiers changed from: package-private */
    public int scrollBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f13090a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int abs = Math.abs(i10);
        updateLayoutState(i11, abs, true, xVar);
        c cVar = this.mLayoutState;
        int fill = cVar.f13096g + fill(sVar, cVar, xVar, false);
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i10 = i11 * fill;
        }
        this.mOrientationHelper.t(-i10);
        this.mLayoutState.f13100k = i10;
        return i10;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i10, sVar, xVar);
    }

    public void scrollToPosition(int i10) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.c();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = i11;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.c();
        }
        requestLayout();
    }

    public int scrollVerticallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i10, sVar, xVar);
    }

    public void setInitialPrefetchItemCount(int i10) {
        this.mInitialPrefetchItemCount = i10;
    }

    public void setOrientation(int i10) {
        if (i10 == 0 || i10 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i10 != this.mOrientation || this.mOrientationHelper == null) {
                y b10 = y.b(this, i10);
                this.mOrientationHelper = b10;
                this.mAnchorInfo.f13074a = b10;
                this.mOrientation = i10;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i10);
    }

    public void setRecycleChildrenOnDetach(boolean z10) {
        this.mRecycleChildrenOnDetach = z10;
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll((String) null);
        if (z10 != this.mReverseLayout) {
            this.mReverseLayout = z10;
            requestLayout();
        }
    }

    public void setSmoothScrollbarEnabled(boolean z10) {
        this.mSmoothScrollbarEnabled = z10;
    }

    public void setStackFromEnd(boolean z10) {
        assertNotInLayoutOrScroll((String) null);
        if (this.mStackFromEnd != z10) {
            this.mStackFromEnd = z10;
            requestLayout();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i10) {
        r rVar = new r(recyclerView.getContext());
        rVar.q(i10);
        startSmoothScroll(rVar);
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    /* access modifiers changed from: package-private */
    public void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        boolean z10 = true;
        if (getChildCount() >= 1) {
            int position = getPosition(getChildAt(0));
            int g10 = this.mOrientationHelper.g(getChildAt(0));
            if (this.mShouldReverseLayout) {
                int i10 = 1;
                while (i10 < getChildCount()) {
                    View childAt = getChildAt(i10);
                    int position2 = getPosition(childAt);
                    int g11 = this.mOrientationHelper.g(childAt);
                    if (position2 < position) {
                        logChildren();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("detected invalid position. loc invalid? ");
                        if (g11 >= g10) {
                            z10 = false;
                        }
                        sb2.append(z10);
                        throw new RuntimeException(sb2.toString());
                    } else if (g11 <= g10) {
                        i10++;
                    } else {
                        logChildren();
                        throw new RuntimeException("detected invalid location");
                    }
                }
                return;
            }
            int i11 = 1;
            while (i11 < getChildCount()) {
                View childAt2 = getChildAt(i11);
                int position3 = getPosition(childAt2);
                int g12 = this.mOrientationHelper.g(childAt2);
                if (position3 < position) {
                    logChildren();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("detected invalid position. loc invalid? ");
                    if (g12 >= g10) {
                        z10 = false;
                    }
                    sb3.append(z10);
                    throw new RuntimeException(sb3.toString());
                } else if (g12 >= g10) {
                    i11++;
                } else {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
        }
    }
}
