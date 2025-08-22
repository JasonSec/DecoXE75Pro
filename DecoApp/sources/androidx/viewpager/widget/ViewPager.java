package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.o1;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ViewPager extends ViewGroup {
    private static final boolean E3 = false;
    private static final int E4 = 1;
    private static final int G5 = 16;
    static final int[] G6 = {16842931};
    private static final boolean M3 = false;
    private static final int M4 = 600;
    private static final int M5 = 400;
    private static final Comparator<e> P7 = new a();
    private static final int P9 = -1;
    private static final int S4 = 25;
    private static final Interpolator S7 = new b();

    /* renamed from: ad  reason: collision with root package name */
    private static final m f15033ad = new m();

    /* renamed from: cc  reason: collision with root package name */
    private static final int f15034cc = 0;

    /* renamed from: dc  reason: collision with root package name */
    private static final int f15035dc = 1;

    /* renamed from: ed  reason: collision with root package name */
    public static final int f15036ed = 0;

    /* renamed from: fd  reason: collision with root package name */
    public static final int f15037fd = 1;

    /* renamed from: gd  reason: collision with root package name */
    public static final int f15038gd = 2;

    /* renamed from: pc  reason: collision with root package name */
    private static final int f15039pc = 2;

    /* renamed from: sa  reason: collision with root package name */
    private static final int f15040sa = 2;

    /* renamed from: w3  reason: collision with root package name */
    private static final String f15041w3 = "ViewPager";
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private float F;
    private float G;
    private int H = -1;
    private VelocityTracker I;
    private int J;
    private int K;
    private int L;
    private int M;
    private final Runnable O2 = new c();
    private boolean P;
    private long Q;
    private EdgeEffect S;
    private i V1;
    private int V2 = 0;
    private EdgeEffect W;

    /* renamed from: a  reason: collision with root package name */
    private int f15042a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<e> f15043b = new ArrayList<>();

    /* renamed from: b1  reason: collision with root package name */
    private boolean f15044b1 = true;

    /* renamed from: b2  reason: collision with root package name */
    private i f15045b2;

    /* renamed from: c  reason: collision with root package name */
    private final e f15046c = new e();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f15047d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    a f15048e;

    /* renamed from: f  reason: collision with root package name */
    int f15049f;

    /* renamed from: g  reason: collision with root package name */
    private int f15050g = -1;

    /* renamed from: h  reason: collision with root package name */
    private Parcelable f15051h = null;

    /* renamed from: i  reason: collision with root package name */
    private ClassLoader f15052i = null;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f15053i1 = false;

    /* renamed from: i2  reason: collision with root package name */
    private List<h> f15054i2;

    /* renamed from: j  reason: collision with root package name */
    private Scroller f15055j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f15056k;

    /* renamed from: l  reason: collision with root package name */
    private k f15057l;

    /* renamed from: m  reason: collision with root package name */
    private int f15058m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f15059n;

    /* renamed from: o  reason: collision with root package name */
    private int f15060o;

    /* renamed from: p  reason: collision with root package name */
    private int f15061p;

    /* renamed from: q  reason: collision with root package name */
    private float f15062q = -3.4028235E38f;

    /* renamed from: r  reason: collision with root package name */
    private float f15063r = Float.MAX_VALUE;

    /* renamed from: s  reason: collision with root package name */
    private int f15064s;

    /* renamed from: t  reason: collision with root package name */
    private int f15065t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f15066u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f15067v;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f15068v1;

    /* renamed from: v2  reason: collision with root package name */
    private j f15069v2;

    /* renamed from: w  reason: collision with root package name */
    private boolean f15070w;

    /* renamed from: w2  reason: collision with root package name */
    private int f15071w2;

    /* renamed from: x  reason: collision with root package name */
    private int f15072x = 1;

    /* renamed from: x1  reason: collision with root package name */
    private int f15073x1;

    /* renamed from: x2  reason: collision with root package name */
    private int f15074x2;

    /* renamed from: y  reason: collision with root package name */
    private boolean f15075y;

    /* renamed from: y1  reason: collision with root package name */
    private List<i> f15076y1;

    /* renamed from: y2  reason: collision with root package name */
    private ArrayList<View> f15077y2;

    /* renamed from: z  reason: collision with root package name */
    private boolean f15078z;

    @Inherited
    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        int f15079c;

        /* renamed from: d  reason: collision with root package name */
        Parcelable f15080d;

        /* renamed from: e  reason: collision with root package name */
        ClassLoader f15081e;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f15079c = parcel.readInt();
            this.f15080d = parcel.readParcelable(classLoader);
            this.f15081e = classLoader;
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f15079c + "}";
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f15079c);
            parcel.writeParcelable(this.f15080d, i10);
        }
    }

    static class a implements Comparator<e> {
        a() {
        }

        /* renamed from: a */
        public int compare(e eVar, e eVar2) {
            return eVar.f15086b - eVar2.f15086b;
        }
    }

    static class b implements Interpolator {
        b() {
        }

        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.J();
        }
    }

    class d implements o1 {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f15083a = new Rect();

        d() {
        }

        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            WindowInsetsCompat g12 = ViewCompat.g1(view, windowInsetsCompat);
            if (g12.A()) {
                return g12;
            }
            Rect rect = this.f15083a;
            rect.left = g12.p();
            rect.top = g12.r();
            rect.right = g12.q();
            rect.bottom = g12.o();
            int childCount = ViewPager.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                WindowInsetsCompat p10 = ViewCompat.p(ViewPager.this.getChildAt(i10), g12);
                rect.left = Math.min(p10.p(), rect.left);
                rect.top = Math.min(p10.r(), rect.top);
                rect.right = Math.min(p10.q(), rect.right);
                rect.bottom = Math.min(p10.o(), rect.bottom);
            }
            return g12.D(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    static class e {

        /* renamed from: a  reason: collision with root package name */
        Object f15085a;

        /* renamed from: b  reason: collision with root package name */
        int f15086b;

        /* renamed from: c  reason: collision with root package name */
        boolean f15087c;

        /* renamed from: d  reason: collision with root package name */
        float f15088d;

        /* renamed from: e  reason: collision with root package name */
        float f15089e;

        e() {
        }
    }

    public static class f extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15090a;

        /* renamed from: b  reason: collision with root package name */
        public int f15091b;

        /* renamed from: c  reason: collision with root package name */
        float f15092c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        boolean f15093d;

        /* renamed from: e  reason: collision with root package name */
        int f15094e;

        /* renamed from: f  reason: collision with root package name */
        int f15095f;

        public f() {
            super(-1, -1);
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.G6);
            this.f15091b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    class g extends androidx.core.view.a {
        g() {
        }

        private boolean J() {
            a aVar = ViewPager.this.f15048e;
            return aVar != null && aVar.e() > 1;
        }

        public void B(View view, AccessibilityEvent accessibilityEvent) {
            a aVar;
            super.B(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(J());
            if (accessibilityEvent.getEventType() == 4096 && (aVar = ViewPager.this.f15048e) != null) {
                accessibilityEvent.setItemCount(aVar.e());
                accessibilityEvent.setFromIndex(ViewPager.this.f15049f);
                accessibilityEvent.setToIndex(ViewPager.this.f15049f);
            }
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            f0Var.Z0(ViewPager.class.getName());
            f0Var.I1(J());
            if (ViewPager.this.canScrollHorizontally(1)) {
                f0Var.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                f0Var.a(8192);
            }
        }

        public boolean F(View view, int i10, Bundle bundle) {
            ViewPager viewPager;
            int i11;
            if (super.F(view, i10, bundle)) {
                return true;
            }
            if (i10 != 4096) {
                if (i10 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i11 = viewPager.f15049f - 1;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                viewPager = ViewPager.this;
                i11 = viewPager.f15049f + 1;
            }
            viewPager.setCurrentItem(i11);
            return true;
        }
    }

    public interface h {
        void d(@NonNull ViewPager viewPager, @Nullable a aVar, @Nullable a aVar2);
    }

    public interface i {
        void a(int i10);

        void b(int i10, float f10, @Px int i11);

        void c(int i10);
    }

    public interface j {
        void transformPage(@NonNull View view, float f10);
    }

    private class k extends DataSetObserver {
        k() {
        }

        public void onChanged() {
            ViewPager.this.j();
        }

        public void onInvalidated() {
            ViewPager.this.j();
        }
    }

    public static class l implements i {
        public void a(int i10) {
        }

        public void b(int i10, float f10, int i11) {
        }

        public void c(int i10) {
        }
    }

    static class m implements Comparator<View> {
        m() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            f fVar = (f) view.getLayoutParams();
            f fVar2 = (f) view2.getLayoutParams();
            boolean z10 = fVar.f15090a;
            return z10 != fVar2.f15090a ? z10 ? 1 : -1 : fVar.f15094e - fVar2.f15094e;
        }
    }

    public ViewPager(@NonNull Context context) {
        super(context);
        z();
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        z();
    }

    private static boolean A(@NonNull View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    private boolean C(float f10, float f11) {
        return (f10 < ((float) this.B) && f11 > 0.0f) || (f10 > ((float) (getWidth() - this.B)) && f11 < 0.0f);
    }

    private void E(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.D = motionEvent.getX(i10);
            this.H = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean H(int i10) {
        if (this.f15043b.size() != 0) {
            e x10 = x();
            int clientWidth = getClientWidth();
            int i11 = this.f15058m;
            int i12 = clientWidth + i11;
            float f10 = (float) clientWidth;
            int i13 = x10.f15086b;
            float f11 = ((((float) i10) / f10) - x10.f15089e) / (x10.f15088d + (((float) i11) / f10));
            this.f15068v1 = false;
            D(i13, f11, (int) (((float) i12) * f11));
            if (this.f15068v1) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f15044b1) {
            return false;
        } else {
            this.f15068v1 = false;
            D(0, 0.0f, 0);
            if (this.f15068v1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    private boolean I(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.D - f10;
        this.D = f10;
        float scrollX = ((float) getScrollX()) + f11;
        float clientWidth = (float) getClientWidth();
        float f12 = this.f15062q * clientWidth;
        float f13 = this.f15063r * clientWidth;
        boolean z12 = false;
        e eVar = this.f15043b.get(0);
        ArrayList<e> arrayList = this.f15043b;
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f15086b != 0) {
            f12 = eVar.f15089e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (eVar2.f15086b != this.f15048e.e() - 1) {
            f13 = eVar2.f15089e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.S.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.W.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.D += scrollX - ((float) i10);
        scrollTo(i10, getScrollY());
        H(i10);
        return z12;
    }

    private void L(int i10, int i11, int i12, int i13) {
        int min;
        if (i11 <= 0 || this.f15043b.isEmpty()) {
            e y10 = y(this.f15049f);
            min = (int) ((y10 != null ? Math.min(y10.f15089e, this.f15063r) : 0.0f) * ((float) ((i10 - getPaddingLeft()) - getPaddingRight())));
            if (min != getScrollX()) {
                i(false);
            } else {
                return;
            }
        } else if (!this.f15055j.isFinished()) {
            this.f15055j.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((((float) getScrollX()) / ((float) (((i11 - getPaddingLeft()) - getPaddingRight()) + i13))) * ((float) (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)));
        }
        scrollTo(min, getScrollY());
    }

    private void M() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((f) getChildAt(i10).getLayoutParams()).f15090a) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    private void P(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    private boolean Q() {
        this.H = -1;
        q();
        this.S.onRelease();
        this.W.onRelease();
        return this.S.isFinished() || this.W.isFinished();
    }

    private void R(int i10, boolean z10, int i11, boolean z11) {
        e y10 = y(i10);
        int clientWidth = y10 != null ? (int) (((float) getClientWidth()) * Math.max(this.f15062q, Math.min(y10.f15089e, this.f15063r))) : 0;
        if (z10) {
            W(clientWidth, 0, i11);
            if (z11) {
                m(i10);
                return;
            }
            return;
        }
        if (z11) {
            m(i10);
        }
        i(false);
        scrollTo(clientWidth, 0);
        H(clientWidth);
    }

    private void X() {
        if (this.f15074x2 != 0) {
            ArrayList<View> arrayList = this.f15077y2;
            if (arrayList == null) {
                this.f15077y2 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f15077y2.add(getChildAt(i10));
            }
            Collections.sort(this.f15077y2, f15033ad);
        }
    }

    private void f(e eVar, int i10, e eVar2) {
        int i11;
        int i12;
        e eVar3;
        e eVar4;
        int e10 = this.f15048e.e();
        int clientWidth = getClientWidth();
        float f10 = clientWidth > 0 ? ((float) this.f15058m) / ((float) clientWidth) : 0.0f;
        if (eVar2 != null) {
            int i13 = eVar2.f15086b;
            int i14 = eVar.f15086b;
            if (i13 < i14) {
                float f11 = eVar2.f15089e + eVar2.f15088d + f10;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= eVar.f15086b && i16 < this.f15043b.size()) {
                    while (true) {
                        eVar4 = this.f15043b.get(i16);
                        if (i15 > eVar4.f15086b && i16 < this.f15043b.size() - 1) {
                            i16++;
                        }
                    }
                    while (i15 < eVar4.f15086b) {
                        f11 += this.f15048e.h(i15) + f10;
                        i15++;
                    }
                    eVar4.f15089e = f11;
                    f11 += eVar4.f15088d + f10;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.f15043b.size() - 1;
                float f12 = eVar2.f15089e;
                while (true) {
                    i13--;
                    if (i13 < eVar.f15086b || size < 0) {
                        break;
                    }
                    while (true) {
                        eVar3 = this.f15043b.get(size);
                        if (i13 < eVar3.f15086b && size > 0) {
                            size--;
                        }
                    }
                    while (i13 > eVar3.f15086b) {
                        f12 -= this.f15048e.h(i13) + f10;
                        i13--;
                    }
                    f12 -= eVar3.f15088d + f10;
                    eVar3.f15089e = f12;
                }
            }
        }
        int size2 = this.f15043b.size();
        float f13 = eVar.f15089e;
        int i17 = eVar.f15086b;
        int i18 = i17 - 1;
        this.f15062q = i17 == 0 ? f13 : -3.4028235E38f;
        int i19 = e10 - 1;
        this.f15063r = i17 == i19 ? (eVar.f15088d + f13) - 1.0f : Float.MAX_VALUE;
        int i20 = i10 - 1;
        while (i20 >= 0) {
            e eVar5 = this.f15043b.get(i20);
            while (true) {
                i12 = eVar5.f15086b;
                if (i18 <= i12) {
                    break;
                }
                f13 -= this.f15048e.h(i18) + f10;
                i18--;
            }
            f13 -= eVar5.f15088d + f10;
            eVar5.f15089e = f13;
            if (i12 == 0) {
                this.f15062q = f13;
            }
            i20--;
            i18--;
        }
        float f14 = eVar.f15089e + eVar.f15088d + f10;
        int i21 = eVar.f15086b + 1;
        int i22 = i10 + 1;
        while (i22 < size2) {
            e eVar6 = this.f15043b.get(i22);
            while (true) {
                i11 = eVar6.f15086b;
                if (i21 >= i11) {
                    break;
                }
                f14 += this.f15048e.h(i21) + f10;
                i21++;
            }
            if (i11 == i19) {
                this.f15063r = (eVar6.f15088d + f14) - 1.0f;
            }
            eVar6.f15089e = f14;
            f14 += eVar6.f15088d + f10;
            i22++;
            i21++;
        }
        this.f15053i1 = false;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void i(boolean z10) {
        boolean z11 = this.V2 == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f15055j.isFinished()) {
                this.f15055j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f15055j.getCurrX();
                int currY = this.f15055j.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        H(currX);
                    }
                }
            }
        }
        this.f15070w = false;
        for (int i10 = 0; i10 < this.f15043b.size(); i10++) {
            e eVar = this.f15043b.get(i10);
            if (eVar.f15087c) {
                eVar.f15087c = false;
                z11 = true;
            }
        }
        if (!z11) {
            return;
        }
        if (z10) {
            ViewCompat.p1(this, this.O2);
        } else {
            this.O2.run();
        }
    }

    private int k(int i10, float f10, int i11, int i12) {
        if (Math.abs(i12) <= this.L || Math.abs(i11) <= this.J) {
            i10 += (int) (f10 + (i10 >= this.f15049f ? 0.4f : 0.6f));
        } else if (i11 <= 0) {
            i10++;
        }
        if (this.f15043b.size() <= 0) {
            return i10;
        }
        ArrayList<e> arrayList = this.f15043b;
        return Math.max(this.f15043b.get(0).f15086b, Math.min(i10, arrayList.get(arrayList.size() - 1).f15086b));
    }

    private void l(int i10, float f10, int i11) {
        i iVar = this.V1;
        if (iVar != null) {
            iVar.b(i10, f10, i11);
        }
        List<i> list = this.f15076y1;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                i iVar2 = this.f15076y1.get(i12);
                if (iVar2 != null) {
                    iVar2.b(i10, f10, i11);
                }
            }
        }
        i iVar3 = this.f15045b2;
        if (iVar3 != null) {
            iVar3.b(i10, f10, i11);
        }
    }

    private void m(int i10) {
        i iVar = this.V1;
        if (iVar != null) {
            iVar.a(i10);
        }
        List<i> list = this.f15076y1;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar2 = this.f15076y1.get(i11);
                if (iVar2 != null) {
                    iVar2.a(i10);
                }
            }
        }
        i iVar3 = this.f15045b2;
        if (iVar3 != null) {
            iVar3.a(i10);
        }
    }

    private void n(int i10) {
        i iVar = this.V1;
        if (iVar != null) {
            iVar.c(i10);
        }
        List<i> list = this.f15076y1;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar2 = this.f15076y1.get(i11);
                if (iVar2 != null) {
                    iVar2.c(i10);
                }
            }
        }
        i iVar3 = this.f15045b2;
        if (iVar3 != null) {
            iVar3.c(i10);
        }
    }

    private void p(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).setLayerType(z10 ? this.f15071w2 : 0, (Paint) null);
        }
    }

    private void q() {
        this.f15075y = false;
        this.f15078z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.f15067v != z10) {
            this.f15067v = z10;
        }
    }

    private Rect u(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        int bottom = view.getBottom();
        while (true) {
            rect.bottom = bottom;
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup) || parent == this) {
                return rect;
            }
            view = (ViewGroup) parent;
            rect.left += view.getLeft();
            rect.right += view.getRight();
            rect.top += view.getTop();
            bottom = rect.bottom + view.getBottom();
        }
        return rect;
    }

    private e x() {
        int i10;
        int clientWidth = getClientWidth();
        float f10 = 0.0f;
        float scrollX = clientWidth > 0 ? ((float) getScrollX()) / ((float) clientWidth) : 0.0f;
        float f11 = clientWidth > 0 ? ((float) this.f15058m) / ((float) clientWidth) : 0.0f;
        int i11 = 0;
        boolean z10 = true;
        e eVar = null;
        int i12 = -1;
        float f12 = 0.0f;
        while (i11 < this.f15043b.size()) {
            e eVar2 = this.f15043b.get(i11);
            if (!z10 && eVar2.f15086b != (i10 = i12 + 1)) {
                eVar2 = this.f15046c;
                eVar2.f15089e = f10 + f12 + f11;
                eVar2.f15086b = i10;
                eVar2.f15088d = this.f15048e.h(i10);
                i11--;
            }
            e eVar3 = eVar2;
            f10 = eVar3.f15089e;
            float f13 = eVar3.f15088d + f10 + f11;
            if (!z10 && scrollX < f10) {
                return eVar;
            }
            if (scrollX < f13 || i11 == this.f15043b.size() - 1) {
                return eVar3;
            }
            int i13 = eVar3.f15086b;
            float f14 = eVar3.f15088d;
            i11++;
            z10 = false;
            e eVar4 = eVar3;
            i12 = i13;
            f12 = f14;
            eVar = eVar4;
        }
        return eVar;
    }

    public boolean B() {
        return this.P;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0064  */
    @androidx.annotation.CallSuper
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void D(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.f15073x1
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L_0x001b:
            if (r7 >= r6) goto L_0x006b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$f r9 = (androidx.viewpager.widget.ViewPager.f) r9
            boolean r10 = r9.f15090a
            if (r10 != 0) goto L_0x002c
            goto L_0x0068
        L_0x002c:
            int r9 = r9.f15091b
            r9 = r9 & 7
            if (r9 == r2) goto L_0x004d
            r10 = 3
            if (r9 == r10) goto L_0x0047
            r10 = 5
            if (r9 == r10) goto L_0x003a
            r9 = r3
            goto L_0x005c
        L_0x003a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L_0x0059
        L_0x0047:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L_0x005c
        L_0x004d:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L_0x0059:
            r11 = r9
            r9 = r3
            r3 = r11
        L_0x005c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L_0x0067
            r8.offsetLeftAndRight(r3)
        L_0x0067:
            r3 = r9
        L_0x0068:
            int r7 = r7 + 1
            goto L_0x001b
        L_0x006b:
            r12.l(r13, r14, r15)
            androidx.viewpager.widget.ViewPager$j r13 = r12.f15069v2
            if (r13 == 0) goto L_0x009f
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L_0x007a:
            if (r1 >= r14) goto L_0x009f
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.ViewPager$f r0 = (androidx.viewpager.widget.ViewPager.f) r0
            boolean r0 = r0.f15090a
            if (r0 == 0) goto L_0x008b
            goto L_0x009c
        L_0x008b:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.ViewPager$j r3 = r12.f15069v2
            r3.transformPage(r15, r0)
        L_0x009c:
            int r1 = r1 + 1
            goto L_0x007a
        L_0x009f:
            r12.f15068v1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.D(int, float, int):void");
    }

    /* access modifiers changed from: package-private */
    public boolean F() {
        int i10 = this.f15049f;
        if (i10 <= 0) {
            return false;
        }
        setCurrentItem(i10 - 1, true);
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean G() {
        a aVar = this.f15048e;
        if (aVar == null || this.f15049f >= aVar.e() - 1) {
            return false;
        }
        setCurrentItem(this.f15049f + 1, true);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void J() {
        K(this.f15049f);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0060, code lost:
        if (r9 == r10) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0066, code lost:
        r8 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00c0, code lost:
        if (r10 >= 0) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00ce, code lost:
        if (r10 >= 0) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00dc, code lost:
        if (r10 >= 0) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00e7, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x013c, code lost:
        if (r4 < r0.f15043b.size()) goto L_0x013e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0147, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x015a, code lost:
        if (r4 < r0.f15043b.size()) goto L_0x013e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x016c, code lost:
        if (r4 < r0.f15043b.size()) goto L_0x013e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K(int r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.f15049f
            if (r2 == r1) goto L_0x000f
            androidx.viewpager.widget.ViewPager$e r2 = r0.y(r2)
            r0.f15049f = r1
            goto L_0x0010
        L_0x000f:
            r2 = 0
        L_0x0010:
            androidx.viewpager.widget.a r1 = r0.f15048e
            if (r1 != 0) goto L_0x0018
            r17.X()
            return
        L_0x0018:
            boolean r1 = r0.f15070w
            if (r1 == 0) goto L_0x0020
            r17.X()
            return
        L_0x0020:
            android.os.IBinder r1 = r17.getWindowToken()
            if (r1 != 0) goto L_0x0027
            return
        L_0x0027:
            androidx.viewpager.widget.a r1 = r0.f15048e
            r1.t(r0)
            int r1 = r0.f15072x
            int r4 = r0.f15049f
            int r4 = r4 - r1
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            androidx.viewpager.widget.a r6 = r0.f15048e
            int r6 = r6.e()
            int r7 = r6 + -1
            int r8 = r0.f15049f
            int r8 = r8 + r1
            int r1 = java.lang.Math.min(r7, r8)
            int r7 = r0.f15042a
            if (r6 != r7) goto L_0x01ef
            r7 = r5
        L_0x004a:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r8 = r0.f15043b
            int r8 = r8.size()
            if (r7 >= r8) goto L_0x0066
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r8 = r0.f15043b
            java.lang.Object r8 = r8.get(r7)
            androidx.viewpager.widget.ViewPager$e r8 = (androidx.viewpager.widget.ViewPager.e) r8
            int r9 = r8.f15086b
            int r10 = r0.f15049f
            if (r9 < r10) goto L_0x0063
            if (r9 != r10) goto L_0x0066
            goto L_0x0067
        L_0x0063:
            int r7 = r7 + 1
            goto L_0x004a
        L_0x0066:
            r8 = 0
        L_0x0067:
            if (r8 != 0) goto L_0x0071
            if (r6 <= 0) goto L_0x0071
            int r8 = r0.f15049f
            androidx.viewpager.widget.ViewPager$e r8 = r0.a(r8, r7)
        L_0x0071:
            r9 = 0
            if (r8 == 0) goto L_0x017c
            int r10 = r7 + -1
            if (r10 < 0) goto L_0x0081
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r11 = r0.f15043b
            java.lang.Object r11 = r11.get(r10)
            androidx.viewpager.widget.ViewPager$e r11 = (androidx.viewpager.widget.ViewPager.e) r11
            goto L_0x0082
        L_0x0081:
            r11 = 0
        L_0x0082:
            int r12 = r17.getClientWidth()
            r13 = 1073741824(0x40000000, float:2.0)
            if (r12 > 0) goto L_0x008c
            r14 = r9
            goto L_0x0098
        L_0x008c:
            float r14 = r8.f15088d
            float r14 = r13 - r14
            int r15 = r17.getPaddingLeft()
            float r15 = (float) r15
            float r3 = (float) r12
            float r15 = r15 / r3
            float r14 = r14 + r15
        L_0x0098:
            int r3 = r0.f15049f
            int r3 = r3 + -1
            r15 = r9
        L_0x009d:
            if (r3 < 0) goto L_0x00ed
            int r16 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
            if (r16 < 0) goto L_0x00c3
            if (r3 >= r4) goto L_0x00c3
            if (r11 != 0) goto L_0x00a8
            goto L_0x00ed
        L_0x00a8:
            int r5 = r11.f15086b
            if (r3 != r5) goto L_0x00e9
            boolean r5 = r11.f15087c
            if (r5 != 0) goto L_0x00e9
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            r5.remove(r10)
            androidx.viewpager.widget.a r5 = r0.f15048e
            java.lang.Object r11 = r11.f15085a
            r5.b(r0, r3, r11)
            int r10 = r10 + -1
            int r7 = r7 + -1
            if (r10 < 0) goto L_0x00e7
            goto L_0x00de
        L_0x00c3:
            if (r11 == 0) goto L_0x00d1
            int r5 = r11.f15086b
            if (r3 != r5) goto L_0x00d1
            float r5 = r11.f15088d
            float r15 = r15 + r5
            int r10 = r10 + -1
            if (r10 < 0) goto L_0x00e7
            goto L_0x00de
        L_0x00d1:
            int r5 = r10 + 1
            androidx.viewpager.widget.ViewPager$e r5 = r0.a(r3, r5)
            float r5 = r5.f15088d
            float r15 = r15 + r5
            int r7 = r7 + 1
            if (r10 < 0) goto L_0x00e7
        L_0x00de:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            java.lang.Object r5 = r5.get(r10)
            androidx.viewpager.widget.ViewPager$e r5 = (androidx.viewpager.widget.ViewPager.e) r5
            goto L_0x00e8
        L_0x00e7:
            r5 = 0
        L_0x00e8:
            r11 = r5
        L_0x00e9:
            int r3 = r3 + -1
            r5 = 0
            goto L_0x009d
        L_0x00ed:
            float r3 = r8.f15088d
            int r4 = r7 + 1
            int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r5 >= 0) goto L_0x0170
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0106
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            java.lang.Object r5 = r5.get(r4)
            androidx.viewpager.widget.ViewPager$e r5 = (androidx.viewpager.widget.ViewPager.e) r5
            goto L_0x0107
        L_0x0106:
            r5 = 0
        L_0x0107:
            if (r12 > 0) goto L_0x010b
            r10 = r9
            goto L_0x0113
        L_0x010b:
            int r10 = r17.getPaddingRight()
            float r10 = (float) r10
            float r11 = (float) r12
            float r10 = r10 / r11
            float r10 = r10 + r13
        L_0x0113:
            int r11 = r0.f15049f
        L_0x0115:
            int r11 = r11 + 1
            if (r11 >= r6) goto L_0x0170
            int r12 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r12 < 0) goto L_0x0149
            if (r11 <= r1) goto L_0x0149
            if (r5 != 0) goto L_0x0122
            goto L_0x0170
        L_0x0122:
            int r12 = r5.f15086b
            if (r11 != r12) goto L_0x016f
            boolean r12 = r5.f15087c
            if (r12 != 0) goto L_0x016f
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r12 = r0.f15043b
            r12.remove(r4)
            androidx.viewpager.widget.a r12 = r0.f15048e
            java.lang.Object r5 = r5.f15085a
            r12.b(r0, r11, r5)
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0147
        L_0x013e:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            java.lang.Object r5 = r5.get(r4)
            androidx.viewpager.widget.ViewPager$e r5 = (androidx.viewpager.widget.ViewPager.e) r5
            goto L_0x016f
        L_0x0147:
            r5 = 0
            goto L_0x016f
        L_0x0149:
            if (r5 == 0) goto L_0x015d
            int r12 = r5.f15086b
            if (r11 != r12) goto L_0x015d
            float r5 = r5.f15088d
            float r3 = r3 + r5
            int r4 = r4 + 1
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0147
            goto L_0x013e
        L_0x015d:
            androidx.viewpager.widget.ViewPager$e r5 = r0.a(r11, r4)
            int r4 = r4 + 1
            float r5 = r5.f15088d
            float r3 = r3 + r5
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0147
            goto L_0x013e
        L_0x016f:
            goto L_0x0115
        L_0x0170:
            r0.f(r8, r7, r2)
            androidx.viewpager.widget.a r1 = r0.f15048e
            int r2 = r0.f15049f
            java.lang.Object r3 = r8.f15085a
            r1.q(r0, r2, r3)
        L_0x017c:
            androidx.viewpager.widget.a r1 = r0.f15048e
            r1.d(r0)
            int r1 = r17.getChildCount()
            r2 = 0
        L_0x0186:
            if (r2 >= r1) goto L_0x01af
            android.view.View r3 = r0.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            androidx.viewpager.widget.ViewPager$f r4 = (androidx.viewpager.widget.ViewPager.f) r4
            r4.f15095f = r2
            boolean r5 = r4.f15090a
            if (r5 != 0) goto L_0x01ac
            float r5 = r4.f15092c
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x01ac
            androidx.viewpager.widget.ViewPager$e r3 = r0.w(r3)
            if (r3 == 0) goto L_0x01ac
            float r5 = r3.f15088d
            r4.f15092c = r5
            int r3 = r3.f15086b
            r4.f15094e = r3
        L_0x01ac:
            int r2 = r2 + 1
            goto L_0x0186
        L_0x01af:
            r17.X()
            boolean r1 = r17.hasFocus()
            if (r1 == 0) goto L_0x01ee
            android.view.View r1 = r17.findFocus()
            if (r1 == 0) goto L_0x01c3
            androidx.viewpager.widget.ViewPager$e r3 = r0.v(r1)
            goto L_0x01c4
        L_0x01c3:
            r3 = 0
        L_0x01c4:
            if (r3 == 0) goto L_0x01cc
            int r1 = r3.f15086b
            int r2 = r0.f15049f
            if (r1 == r2) goto L_0x01ee
        L_0x01cc:
            r5 = 0
        L_0x01cd:
            int r1 = r17.getChildCount()
            if (r5 >= r1) goto L_0x01ee
            android.view.View r1 = r0.getChildAt(r5)
            androidx.viewpager.widget.ViewPager$e r2 = r0.w(r1)
            if (r2 == 0) goto L_0x01eb
            int r2 = r2.f15086b
            int r3 = r0.f15049f
            if (r2 != r3) goto L_0x01eb
            r2 = 2
            boolean r1 = r1.requestFocus(r2)
            if (r1 == 0) goto L_0x01eb
            goto L_0x01ee
        L_0x01eb:
            int r5 = r5 + 1
            goto L_0x01cd
        L_0x01ee:
            return
        L_0x01ef:
            android.content.res.Resources r1 = r17.getResources()     // Catch:{ NotFoundException -> 0x01fc }
            int r2 = r17.getId()     // Catch:{ NotFoundException -> 0x01fc }
            java.lang.String r1 = r1.getResourceName(r2)     // Catch:{ NotFoundException -> 0x01fc }
            goto L_0x0204
        L_0x01fc:
            int r1 = r17.getId()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
        L_0x0204:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: "
            r3.append(r4)
            int r4 = r0.f15042a
            r3.append(r4)
            java.lang.String r4 = ", found: "
            r3.append(r4)
            r3.append(r6)
            java.lang.String r4 = " Pager id: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = " Pager class: "
            r3.append(r1)
            java.lang.Class r1 = r17.getClass()
            r3.append(r1)
            java.lang.String r1 = " Problematic adapter: "
            r3.append(r1)
            androidx.viewpager.widget.a r1 = r0.f15048e
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.K(int):void");
    }

    public void N(@NonNull h hVar) {
        List<h> list = this.f15054i2;
        if (list != null) {
            list.remove(hVar);
        }
    }

    public void O(@NonNull i iVar) {
        List<i> list = this.f15076y1;
        if (list != null) {
            list.remove(iVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void S(int i10, boolean z10, boolean z11) {
        T(i10, z10, z11, 0);
    }

    /* access modifiers changed from: package-private */
    public void T(int i10, boolean z10, boolean z11, int i11) {
        a aVar = this.f15048e;
        boolean z12 = false;
        if (aVar == null || aVar.e() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z11 || this.f15049f != i10 || this.f15043b.size() == 0) {
            if (i10 < 0) {
                i10 = 0;
            } else if (i10 >= this.f15048e.e()) {
                i10 = this.f15048e.e() - 1;
            }
            int i12 = this.f15072x;
            int i13 = this.f15049f;
            if (i10 > i13 + i12 || i10 < i13 - i12) {
                for (int i14 = 0; i14 < this.f15043b.size(); i14++) {
                    this.f15043b.get(i14).f15087c = true;
                }
            }
            if (this.f15049f != i10) {
                z12 = true;
            }
            if (this.f15044b1) {
                this.f15049f = i10;
                if (z12) {
                    m(i10);
                }
                requestLayout();
                return;
            }
            K(i10);
            R(i10, z10, i11, z12);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* access modifiers changed from: package-private */
    public i U(i iVar) {
        i iVar2 = this.f15045b2;
        this.f15045b2 = iVar;
        return iVar2;
    }

    /* access modifiers changed from: package-private */
    public void V(int i10, int i11) {
        W(i10, i11, 0);
    }

    /* access modifiers changed from: package-private */
    public void W(int i10, int i11, int i12) {
        int i13;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f15055j;
        if (scroller != null && !scroller.isFinished()) {
            i13 = this.f15056k ? this.f15055j.getCurrX() : this.f15055j.getStartX();
            this.f15055j.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i13 = getScrollX();
        }
        int i14 = i13;
        int scrollY = getScrollY();
        int i15 = i10 - i14;
        int i16 = i11 - scrollY;
        if (i15 == 0 && i16 == 0) {
            i(false);
            J();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i17 = clientWidth / 2;
        float f10 = (float) clientWidth;
        float f11 = (float) i17;
        float o10 = f11 + (o(Math.min(1.0f, (((float) Math.abs(i15)) * 1.0f) / f10)) * f11);
        int abs = Math.abs(i12);
        int min = Math.min(abs > 0 ? Math.round(Math.abs(o10 / ((float) abs)) * 1000.0f) * 4 : (int) (((((float) Math.abs(i15)) / ((f10 * this.f15048e.h(this.f15049f)) + ((float) this.f15058m))) + 1.0f) * 100.0f), 600);
        this.f15056k = false;
        this.f15055j.startScroll(i14, scrollY, i15, i16, min);
        ViewCompat.n1(this);
    }

    /* access modifiers changed from: package-private */
    public e a(int i10, int i11) {
        e eVar = new e();
        eVar.f15086b = i10;
        eVar.f15085a = this.f15048e.j(this, i10);
        eVar.f15088d = this.f15048e.h(i10);
        if (i11 < 0 || i11 >= this.f15043b.size()) {
            this.f15043b.add(eVar);
        } else {
            this.f15043b.add(i11, eVar);
        }
        return eVar;
    }

    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        e w10;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (w10 = w(childAt)) != null && w10.f15086b == this.f15049f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i11 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    public void addTouchables(ArrayList<View> arrayList) {
        e w10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (w10 = w(childAt)) != null && w10.f15086b == this.f15049f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        f fVar = (f) layoutParams;
        boolean A2 = fVar.f15090a | A(view);
        fVar.f15090a = A2;
        if (!this.f15066u) {
            super.addView(view, i10, layoutParams);
        } else if (!A2) {
            fVar.f15093d = true;
            addViewInLayout(view, i10, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    public void b(@NonNull h hVar) {
        if (this.f15054i2 == null) {
            this.f15054i2 = new ArrayList();
        }
        this.f15054i2.add(hVar);
    }

    public void c(@NonNull i iVar) {
        if (this.f15076y1 == null) {
            this.f15076y1 = new ArrayList();
        }
        this.f15076y1.add(iVar);
    }

    public boolean canScrollHorizontally(int i10) {
        if (this.f15048e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i10 < 0 ? scrollX > ((int) (((float) clientWidth) * this.f15062q)) : i10 > 0 && scrollX < ((int) (((float) clientWidth) * this.f15063r));
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public void computeScroll() {
        this.f15056k = true;
        if (this.f15055j.isFinished() || !this.f15055j.computeScrollOffset()) {
            i(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f15055j.getCurrX();
        int currY = this.f15055j.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!H(currX)) {
                this.f15055j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.n1(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ca  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto L_0x000b
        L_0x0009:
            r0 = r3
            goto L_0x0069
        L_0x000b:
            if (r0 == 0) goto L_0x0069
            android.view.ViewParent r4 = r0.getParent()
        L_0x0011:
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x001e
            if (r4 != r6) goto L_0x0019
            r4 = r1
            goto L_0x001f
        L_0x0019:
            android.view.ViewParent r4 = r4.getParent()
            goto L_0x0011
        L_0x001e:
            r4 = r2
        L_0x001f:
            if (r4 != 0) goto L_0x0069
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L_0x0035:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x004e
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x0035
        L_0x004e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "ViewPager"
            android.util.Log.e(r4, r0)
            goto L_0x0009
        L_0x0069:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto L_0x00b5
            if (r3 == r0) goto L_0x00b5
            if (r7 != r5) goto L_0x009a
            android.graphics.Rect r1 = r6.f15047d
            android.graphics.Rect r1 = r6.u(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f15047d
            android.graphics.Rect r2 = r6.u(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L_0x0094
            if (r1 < r2) goto L_0x0094
            boolean r0 = r6.F()
            goto L_0x0098
        L_0x0094:
            boolean r0 = r3.requestFocus()
        L_0x0098:
            r2 = r0
            goto L_0x00c8
        L_0x009a:
            if (r7 != r4) goto L_0x00c8
            android.graphics.Rect r1 = r6.f15047d
            android.graphics.Rect r1 = r6.u(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f15047d
            android.graphics.Rect r2 = r6.u(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L_0x0094
            if (r1 > r2) goto L_0x0094
            boolean r0 = r6.G()
            goto L_0x0098
        L_0x00b5:
            if (r7 == r5) goto L_0x00c4
            if (r7 != r1) goto L_0x00ba
            goto L_0x00c4
        L_0x00ba:
            if (r7 == r4) goto L_0x00bf
            r0 = 2
            if (r7 != r0) goto L_0x00c8
        L_0x00bf:
            boolean r2 = r6.G()
            goto L_0x00c8
        L_0x00c4:
            boolean r2 = r6.F()
        L_0x00c8:
            if (r2 == 0) goto L_0x00d1
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        L_0x00d1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.d(int):boolean");
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || s(keyEvent);
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e w10;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (w10 = w(childAt)) != null && w10.f15086b == this.f15049f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public void draw(Canvas canvas) {
        a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z10 = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f15048e) != null && aVar.e() > 1)) {
            if (!this.S.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((float) ((-height) + getPaddingTop()), this.f15062q * ((float) width));
                this.S.setSize(height, width);
                z10 = false | this.S.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.W.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate((float) (-getPaddingTop()), (-(this.f15063r + 1.0f)) * ((float) width2));
                this.W.setSize(height2, width2);
                z10 |= this.W.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.S.finish();
            this.W.finish();
        }
        if (z10) {
            ViewCompat.n1(this);
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f15059n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public boolean e() {
        if (this.f15075y) {
            return false;
        }
        this.P = true;
        setScrollState(1);
        this.D = 0.0f;
        this.F = 0.0f;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker == null) {
            this.I = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.I.addMovement(obtain);
        obtain.recycle();
        this.Q = uptimeMillis;
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean g(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        View view2 = view;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom()) {
                    if (g(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i10);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public a getAdapter() {
        return this.f15048e;
    }

    /* access modifiers changed from: protected */
    public int getChildDrawingOrder(int i10, int i11) {
        if (this.f15074x2 == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((f) this.f15077y2.get(i11).getLayoutParams()).f15095f;
    }

    public int getCurrentItem() {
        return this.f15049f;
    }

    public int getOffscreenPageLimit() {
        return this.f15072x;
    }

    public int getPageMargin() {
        return this.f15058m;
    }

    public void h() {
        List<i> list = this.f15076y1;
        if (list != null) {
            list.clear();
        }
    }

    /* access modifiers changed from: package-private */
    public void j() {
        int e10 = this.f15048e.e();
        this.f15042a = e10;
        boolean z10 = this.f15043b.size() < (this.f15072x * 2) + 1 && this.f15043b.size() < e10;
        int i10 = this.f15049f;
        int i11 = 0;
        boolean z11 = false;
        while (i11 < this.f15043b.size()) {
            e eVar = this.f15043b.get(i11);
            int f10 = this.f15048e.f(eVar.f15085a);
            if (f10 != -1) {
                if (f10 == -2) {
                    this.f15043b.remove(i11);
                    i11--;
                    if (!z11) {
                        this.f15048e.t(this);
                        z11 = true;
                    }
                    this.f15048e.b(this, eVar.f15086b, eVar.f15085a);
                    int i12 = this.f15049f;
                    if (i12 == eVar.f15086b) {
                        i10 = Math.max(0, Math.min(i12, e10 - 1));
                    }
                } else {
                    int i13 = eVar.f15086b;
                    if (i13 != f10) {
                        if (i13 == this.f15049f) {
                            i10 = f10;
                        }
                        eVar.f15086b = f10;
                    }
                }
                z10 = true;
            }
            i11++;
        }
        if (z11) {
            this.f15048e.d(this);
        }
        Collections.sort(this.f15043b, P7);
        if (z10) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                f fVar = (f) getChildAt(i14).getLayoutParams();
                if (!fVar.f15090a) {
                    fVar.f15092c = 0.0f;
                }
            }
            S(i10, false, true);
            requestLayout();
        }
    }

    /* access modifiers changed from: package-private */
    public float o(float f10) {
        return (float) Math.sin((double) ((f10 - 0.5f) * 0.47123894f));
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15044b1 = true;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        removeCallbacks(this.O2);
        Scroller scroller = this.f15055j;
        if (scroller != null && !scroller.isFinished()) {
            this.f15055j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r18) {
        /*
            r17 = this;
            r0 = r17
            super.onDraw(r18)
            int r1 = r0.f15058m
            if (r1 <= 0) goto L_0x00a8
            android.graphics.drawable.Drawable r1 = r0.f15059n
            if (r1 == 0) goto L_0x00a8
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r1 = r0.f15043b
            int r1 = r1.size()
            if (r1 <= 0) goto L_0x00a8
            androidx.viewpager.widget.a r1 = r0.f15048e
            if (r1 == 0) goto L_0x00a8
            int r1 = r17.getScrollX()
            int r2 = r17.getWidth()
            int r3 = r0.f15058m
            float r3 = (float) r3
            float r4 = (float) r2
            float r3 = r3 / r4
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            androidx.viewpager.widget.ViewPager$e r5 = (androidx.viewpager.widget.ViewPager.e) r5
            float r7 = r5.f15089e
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r8 = r0.f15043b
            int r8 = r8.size()
            int r9 = r5.f15086b
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r10 = r0.f15043b
            int r11 = r8 + -1
            java.lang.Object r10 = r10.get(r11)
            androidx.viewpager.widget.ViewPager$e r10 = (androidx.viewpager.widget.ViewPager.e) r10
            int r10 = r10.f15086b
        L_0x0045:
            if (r9 >= r10) goto L_0x00a8
        L_0x0047:
            int r11 = r5.f15086b
            if (r9 <= r11) goto L_0x0058
            if (r6 >= r8) goto L_0x0058
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$e> r5 = r0.f15043b
            int r6 = r6 + 1
            java.lang.Object r5 = r5.get(r6)
            androidx.viewpager.widget.ViewPager$e r5 = (androidx.viewpager.widget.ViewPager.e) r5
            goto L_0x0047
        L_0x0058:
            if (r9 != r11) goto L_0x0064
            float r7 = r5.f15089e
            float r11 = r5.f15088d
            float r12 = r7 + r11
            float r12 = r12 * r4
            float r7 = r7 + r11
            float r7 = r7 + r3
            goto L_0x006f
        L_0x0064:
            androidx.viewpager.widget.a r11 = r0.f15048e
            float r11 = r11.h(r9)
            float r12 = r7 + r11
            float r12 = r12 * r4
            float r11 = r11 + r3
            float r7 = r7 + r11
        L_0x006f:
            int r11 = r0.f15058m
            float r11 = (float) r11
            float r11 = r11 + r12
            float r13 = (float) r1
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto L_0x0097
            android.graphics.drawable.Drawable r11 = r0.f15059n
            int r13 = java.lang.Math.round(r12)
            int r14 = r0.f15060o
            int r15 = r0.f15058m
            float r15 = (float) r15
            float r15 = r15 + r12
            int r15 = java.lang.Math.round(r15)
            r16 = r3
            int r3 = r0.f15061p
            r11.setBounds(r13, r14, r15, r3)
            android.graphics.drawable.Drawable r3 = r0.f15059n
            r11 = r18
            r3.draw(r11)
            goto L_0x009b
        L_0x0097:
            r11 = r18
            r16 = r3
        L_0x009b:
            int r3 = r1 + r2
            float r3 = (float) r3
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x00a3
            goto L_0x00a8
        L_0x00a3:
            int r9 = r9 + 1
            r3 = r16
            goto L_0x0045
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onDraw(android.graphics.Canvas):void");
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = motionEvent;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            Q();
            return false;
        }
        if (action != 0) {
            if (this.f15075y) {
                return true;
            }
            if (this.f15078z) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.F = x10;
            this.D = x10;
            float y10 = motionEvent.getY();
            this.G = y10;
            this.E = y10;
            this.H = motionEvent2.getPointerId(0);
            this.f15078z = false;
            this.f15056k = true;
            this.f15055j.computeScrollOffset();
            if (this.V2 != 2 || Math.abs(this.f15055j.getFinalX() - this.f15055j.getCurrX()) <= this.M) {
                i(false);
                this.f15075y = false;
            } else {
                this.f15055j.abortAnimation();
                this.f15070w = false;
                J();
                this.f15075y = true;
                P(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.H;
            if (i10 != -1) {
                int findPointerIndex = motionEvent2.findPointerIndex(i10);
                float x11 = motionEvent2.getX(findPointerIndex);
                float f10 = x11 - this.D;
                float abs = Math.abs(f10);
                float y11 = motionEvent2.getY(findPointerIndex);
                float abs2 = Math.abs(y11 - this.G);
                int i11 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
                if (i11 != 0 && !C(this.D, f10)) {
                    if (g(this, false, (int) f10, (int) x11, (int) y11)) {
                        this.D = x11;
                        this.E = y11;
                        this.f15078z = true;
                        return false;
                    }
                }
                int i12 = this.C;
                if (abs > ((float) i12) && abs * 0.5f > abs2) {
                    this.f15075y = true;
                    P(true);
                    setScrollState(1);
                    float f11 = this.F;
                    float f12 = (float) this.C;
                    this.D = i11 > 0 ? f11 + f12 : f11 - f12;
                    this.E = y11;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > ((float) i12)) {
                    this.f15078z = true;
                }
                if (this.f15075y && I(x11)) {
                    ViewCompat.n1(this);
                }
            }
        } else if (action == 6) {
            E(motionEvent);
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent2);
        return this.f15075y;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r18.getChildCount()
            int r2 = r22 - r20
            int r3 = r23 - r21
            int r4 = r18.getPaddingLeft()
            int r5 = r18.getPaddingTop()
            int r6 = r18.getPaddingRight()
            int r7 = r18.getPaddingBottom()
            int r8 = r18.getScrollX()
            r10 = 0
            r11 = 0
        L_0x0020:
            r12 = 8
            if (r10 >= r1) goto L_0x00b6
            android.view.View r13 = r0.getChildAt(r10)
            int r14 = r13.getVisibility()
            if (r14 == r12) goto L_0x00b2
            android.view.ViewGroup$LayoutParams r12 = r13.getLayoutParams()
            androidx.viewpager.widget.ViewPager$f r12 = (androidx.viewpager.widget.ViewPager.f) r12
            boolean r14 = r12.f15090a
            if (r14 == 0) goto L_0x00b2
            int r12 = r12.f15091b
            r14 = r12 & 7
            r12 = r12 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r14 == r15) goto L_0x005c
            r15 = 3
            if (r14 == r15) goto L_0x0056
            r15 = 5
            if (r14 == r15) goto L_0x0049
            r14 = r4
            goto L_0x006d
        L_0x0049:
            int r14 = r2 - r6
            int r15 = r13.getMeasuredWidth()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredWidth()
            int r6 = r6 + r15
            goto L_0x0068
        L_0x0056:
            int r14 = r13.getMeasuredWidth()
            int r14 = r14 + r4
            goto L_0x006d
        L_0x005c:
            int r14 = r13.getMeasuredWidth()
            int r14 = r2 - r14
            int r14 = r14 / 2
            int r14 = java.lang.Math.max(r14, r4)
        L_0x0068:
            r17 = r14
            r14 = r4
            r4 = r17
        L_0x006d:
            r15 = 16
            if (r12 == r15) goto L_0x008e
            r15 = 48
            if (r12 == r15) goto L_0x0088
            r15 = 80
            if (r12 == r15) goto L_0x007b
            r12 = r5
            goto L_0x009f
        L_0x007b:
            int r12 = r3 - r7
            int r15 = r13.getMeasuredHeight()
            int r12 = r12 - r15
            int r15 = r13.getMeasuredHeight()
            int r7 = r7 + r15
            goto L_0x009a
        L_0x0088:
            int r12 = r13.getMeasuredHeight()
            int r12 = r12 + r5
            goto L_0x009f
        L_0x008e:
            int r12 = r13.getMeasuredHeight()
            int r12 = r3 - r12
            int r12 = r12 / 2
            int r12 = java.lang.Math.max(r12, r5)
        L_0x009a:
            r17 = r12
            r12 = r5
            r5 = r17
        L_0x009f:
            int r4 = r4 + r8
            int r15 = r13.getMeasuredWidth()
            int r15 = r15 + r4
            int r16 = r13.getMeasuredHeight()
            int r9 = r5 + r16
            r13.layout(r4, r5, r15, r9)
            int r11 = r11 + 1
            r5 = r12
            r4 = r14
        L_0x00b2:
            int r10 = r10 + 1
            goto L_0x0020
        L_0x00b6:
            int r2 = r2 - r4
            int r2 = r2 - r6
            r6 = 0
        L_0x00b9:
            if (r6 >= r1) goto L_0x0106
            android.view.View r8 = r0.getChildAt(r6)
            int r9 = r8.getVisibility()
            if (r9 == r12) goto L_0x0103
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$f r9 = (androidx.viewpager.widget.ViewPager.f) r9
            boolean r10 = r9.f15090a
            if (r10 != 0) goto L_0x0103
            androidx.viewpager.widget.ViewPager$e r10 = r0.w(r8)
            if (r10 == 0) goto L_0x0103
            float r13 = (float) r2
            float r10 = r10.f15089e
            float r10 = r10 * r13
            int r10 = (int) r10
            int r10 = r10 + r4
            boolean r14 = r9.f15093d
            if (r14 == 0) goto L_0x00f6
            r14 = 0
            r9.f15093d = r14
            float r9 = r9.f15092c
            float r13 = r13 * r9
            int r9 = (int) r13
            r13 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r13)
            int r14 = r3 - r5
            int r14 = r14 - r7
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r13)
            r8.measure(r9, r13)
        L_0x00f6:
            int r9 = r8.getMeasuredWidth()
            int r9 = r9 + r10
            int r13 = r8.getMeasuredHeight()
            int r13 = r13 + r5
            r8.layout(r10, r5, r9, r13)
        L_0x0103:
            int r6 = r6 + 1
            goto L_0x00b9
        L_0x0106:
            r0.f15060o = r5
            int r3 = r3 - r7
            r0.f15061p = r3
            r0.f15073x1 = r11
            boolean r1 = r0.f15044b1
            if (r1 == 0) goto L_0x0118
            int r1 = r0.f15049f
            r2 = 0
            r0.R(r1, r2, r2, r2)
            goto L_0x0119
        L_0x0118:
            r2 = 0
        L_0x0119:
            r0.f15044b1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        f fVar;
        f fVar2;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.B = Math.min(measuredWidth / 10, this.A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z10 = true;
            int i14 = 1073741824;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (!(childAt.getVisibility() == 8 || (fVar2 = (f) childAt.getLayoutParams()) == null || !fVar2.f15090a)) {
                int i15 = fVar2.f15091b;
                int i16 = i15 & 7;
                int i17 = i15 & 112;
                boolean z11 = i17 == 48 || i17 == 80;
                if (!(i16 == 3 || i16 == 5)) {
                    z10 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z11) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else {
                    i12 = z10 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i19 = fVar2.width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = fVar2.height;
                if (i20 == -2) {
                    i20 = measuredHeight;
                    i14 = i12;
                } else if (i20 == -1) {
                    i20 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z10) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        this.f15064s = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f15065t = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f15066u = true;
        J();
        this.f15066u = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((fVar = (f) childAt2.getLayoutParams()) == null || !fVar.f15090a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (((float) paddingLeft) * fVar.f15092c), 1073741824), this.f15065t);
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        e w10;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i13 = 0;
            i11 = 1;
        } else {
            i13 = childCount - 1;
            i12 = -1;
            i11 = -1;
        }
        while (i13 != i12) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() == 0 && (w10 = w(childAt)) != null && w10.f15086b == this.f15049f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i13 += i11;
        }
        return false;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        a aVar = this.f15048e;
        if (aVar != null) {
            aVar.n(savedState.f15080d, savedState.f15081e);
            S(savedState.f15079c, false, true);
            return;
        }
        this.f15050g = savedState.f15079c;
        this.f15051h = savedState.f15080d;
        this.f15052i = savedState.f15081e;
    }

    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15079c = this.f15049f;
        a aVar = this.f15048e;
        if (aVar != null) {
            savedState.f15080d = aVar.o();
        }
        return savedState;
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f15058m;
            L(i10, i12, i14, i14);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x0151  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.P
            r1 = 1
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r8.getAction()
            r2 = 0
            if (r0 != 0) goto L_0x0014
            int r0 = r8.getEdgeFlags()
            if (r0 == 0) goto L_0x0014
            return r2
        L_0x0014:
            androidx.viewpager.widget.a r0 = r7.f15048e
            if (r0 == 0) goto L_0x0155
            int r0 = r0.e()
            if (r0 != 0) goto L_0x0020
            goto L_0x0155
        L_0x0020:
            android.view.VelocityTracker r0 = r7.I
            if (r0 != 0) goto L_0x002a
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r7.I = r0
        L_0x002a:
            android.view.VelocityTracker r0 = r7.I
            r0.addMovement(r8)
            int r0 = r8.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 == 0) goto L_0x012f
            if (r0 == r1) goto L_0x00e2
            r3 = 2
            if (r0 == r3) goto L_0x0073
            r3 = 3
            if (r0 == r3) goto L_0x0068
            r3 = 5
            if (r0 == r3) goto L_0x0058
            r3 = 6
            if (r0 == r3) goto L_0x0047
            goto L_0x014f
        L_0x0047:
            r7.E(r8)
            int r0 = r7.H
            int r0 = r8.findPointerIndex(r0)
            float r8 = r8.getX(r0)
            r7.D = r8
            goto L_0x014f
        L_0x0058:
            int r0 = r8.getActionIndex()
            float r3 = r8.getX(r0)
            r7.D = r3
            int r8 = r8.getPointerId(r0)
            goto L_0x014d
        L_0x0068:
            boolean r8 = r7.f15075y
            if (r8 == 0) goto L_0x014f
            int r8 = r7.f15049f
            r7.R(r8, r1, r2, r2)
            goto L_0x012a
        L_0x0073:
            boolean r0 = r7.f15075y
            if (r0 != 0) goto L_0x00ce
            int r0 = r7.H
            int r0 = r8.findPointerIndex(r0)
            r3 = -1
            if (r0 != r3) goto L_0x0082
            goto L_0x012a
        L_0x0082:
            float r3 = r8.getX(r0)
            float r4 = r7.D
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            float r0 = r8.getY(r0)
            float r5 = r7.E
            float r5 = r0 - r5
            float r5 = java.lang.Math.abs(r5)
            int r6 = r7.C
            float r6 = (float) r6
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x00ce
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x00ce
            r7.f15075y = r1
            r7.P(r1)
            float r4 = r7.F
            float r3 = r3 - r4
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x00b7
            int r3 = r7.C
            float r3 = (float) r3
            float r4 = r4 + r3
            goto L_0x00bb
        L_0x00b7:
            int r3 = r7.C
            float r3 = (float) r3
            float r4 = r4 - r3
        L_0x00bb:
            r7.D = r4
            r7.E = r0
            r7.setScrollState(r1)
            r7.setScrollingCacheEnabled(r1)
            android.view.ViewParent r0 = r7.getParent()
            if (r0 == 0) goto L_0x00ce
            r0.requestDisallowInterceptTouchEvent(r1)
        L_0x00ce:
            boolean r0 = r7.f15075y
            if (r0 == 0) goto L_0x014f
            int r0 = r7.H
            int r0 = r8.findPointerIndex(r0)
            float r8 = r8.getX(r0)
            boolean r8 = r7.I(r8)
            r2 = r2 | r8
            goto L_0x014f
        L_0x00e2:
            boolean r0 = r7.f15075y
            if (r0 == 0) goto L_0x014f
            android.view.VelocityTracker r0 = r7.I
            int r2 = r7.K
            float r2 = (float) r2
            r3 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r3, r2)
            int r2 = r7.H
            float r0 = r0.getXVelocity(r2)
            int r0 = (int) r0
            r7.f15070w = r1
            int r2 = r7.getClientWidth()
            int r3 = r7.getScrollX()
            androidx.viewpager.widget.ViewPager$e r4 = r7.x()
            int r5 = r7.f15058m
            float r5 = (float) r5
            float r2 = (float) r2
            float r5 = r5 / r2
            int r6 = r4.f15086b
            float r3 = (float) r3
            float r3 = r3 / r2
            float r2 = r4.f15089e
            float r3 = r3 - r2
            float r2 = r4.f15088d
            float r2 = r2 + r5
            float r3 = r3 / r2
            int r2 = r7.H
            int r2 = r8.findPointerIndex(r2)
            float r8 = r8.getX(r2)
            float r2 = r7.F
            float r8 = r8 - r2
            int r8 = (int) r8
            int r8 = r7.k(r6, r3, r0, r8)
            r7.T(r8, r1, r1, r0)
        L_0x012a:
            boolean r2 = r7.Q()
            goto L_0x014f
        L_0x012f:
            android.widget.Scroller r0 = r7.f15055j
            r0.abortAnimation()
            r7.f15070w = r2
            r7.J()
            float r0 = r8.getX()
            r7.F = r0
            r7.D = r0
            float r0 = r8.getY()
            r7.G = r0
            r7.E = r0
            int r8 = r8.getPointerId(r2)
        L_0x014d:
            r7.H = r8
        L_0x014f:
            if (r2 == 0) goto L_0x0154
            androidx.core.view.ViewCompat.n1(r7)
        L_0x0154:
            return r1
        L_0x0155:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void r() {
        if (this.P) {
            if (this.f15048e != null) {
                VelocityTracker velocityTracker = this.I;
                velocityTracker.computeCurrentVelocity(1000, (float) this.K);
                int xVelocity = (int) velocityTracker.getXVelocity(this.H);
                this.f15070w = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                e x10 = x();
                T(k(x10.f15086b, ((((float) scrollX) / ((float) clientWidth)) - x10.f15089e) / x10.f15088d, xVelocity, (int) (this.D - this.F)), true, true, xVelocity);
            }
            q();
            this.P = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public void removeView(View view) {
        if (this.f15066u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public boolean s(@NonNull KeyEvent keyEvent) {
        int i10;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return d(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return d(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return G();
                } else {
                    i10 = 66;
                }
            } else if (keyEvent.hasModifiers(2)) {
                return F();
            } else {
                i10 = 17;
            }
            return d(i10);
        }
        return false;
    }

    public void setAdapter(@Nullable a aVar) {
        a aVar2 = this.f15048e;
        if (aVar2 != null) {
            aVar2.r((DataSetObserver) null);
            this.f15048e.t(this);
            for (int i10 = 0; i10 < this.f15043b.size(); i10++) {
                e eVar = this.f15043b.get(i10);
                this.f15048e.b(this, eVar.f15086b, eVar.f15085a);
            }
            this.f15048e.d(this);
            this.f15043b.clear();
            M();
            this.f15049f = 0;
            scrollTo(0, 0);
        }
        a aVar3 = this.f15048e;
        this.f15048e = aVar;
        this.f15042a = 0;
        if (aVar != null) {
            if (this.f15057l == null) {
                this.f15057l = new k();
            }
            this.f15048e.r(this.f15057l);
            this.f15070w = false;
            boolean z10 = this.f15044b1;
            this.f15044b1 = true;
            this.f15042a = this.f15048e.e();
            if (this.f15050g >= 0) {
                this.f15048e.n(this.f15051h, this.f15052i);
                S(this.f15050g, false, true);
                this.f15050g = -1;
                this.f15051h = null;
                this.f15052i = null;
            } else if (!z10) {
                J();
            } else {
                requestLayout();
            }
        }
        List<h> list = this.f15054i2;
        if (list != null && !list.isEmpty()) {
            int size = this.f15054i2.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f15054i2.get(i11).d(this, aVar3, aVar);
            }
        }
    }

    public void setCurrentItem(int i10) {
        this.f15070w = false;
        S(i10, !this.f15044b1, false);
    }

    public void setCurrentItem(int i10, boolean z10) {
        this.f15070w = false;
        S(i10, z10, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            Log.w(f15041w3, "Requested offscreen page limit " + i10 + " too small; defaulting to " + 1);
            i10 = 1;
        }
        if (i10 != this.f15072x) {
            this.f15072x = i10;
            J();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(i iVar) {
        this.V1 = iVar;
    }

    public void setPageMargin(int i10) {
        int i11 = this.f15058m;
        this.f15058m = i10;
        int width = getWidth();
        L(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(@DrawableRes int i10) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), i10));
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f15059n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z10, @Nullable j jVar) {
        setPageTransformer(z10, jVar, 2);
    }

    public void setPageTransformer(boolean z10, @Nullable j jVar, int i10) {
        int i11 = 1;
        boolean z11 = jVar != null;
        boolean z12 = z11 != (this.f15069v2 != null);
        this.f15069v2 = jVar;
        setChildrenDrawingOrderEnabled(z11);
        if (z11) {
            if (z10) {
                i11 = 2;
            }
            this.f15074x2 = i11;
            this.f15071w2 = i10;
        } else {
            this.f15074x2 = 0;
        }
        if (z12) {
            J();
        }
    }

    /* access modifiers changed from: package-private */
    public void setScrollState(int i10) {
        if (this.V2 != i10) {
            this.V2 = i10;
            if (this.f15069v2 != null) {
                p(i10 != 0);
            }
            n(i10);
        }
    }

    public void t(float f10) {
        if (!this.P) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        } else if (this.f15048e != null) {
            this.D += f10;
            float scrollX = ((float) getScrollX()) - f10;
            float clientWidth = (float) getClientWidth();
            float f11 = this.f15062q * clientWidth;
            float f12 = this.f15063r * clientWidth;
            e eVar = this.f15043b.get(0);
            ArrayList<e> arrayList = this.f15043b;
            e eVar2 = arrayList.get(arrayList.size() - 1);
            if (eVar.f15086b != 0) {
                f11 = eVar.f15089e * clientWidth;
            }
            if (eVar2.f15086b != this.f15048e.e() - 1) {
                f12 = eVar2.f15089e * clientWidth;
            }
            if (scrollX < f11) {
                scrollX = f11;
            } else if (scrollX > f12) {
                scrollX = f12;
            }
            int i10 = (int) scrollX;
            this.D += scrollX - ((float) i10);
            scrollTo(i10, getScrollY());
            H(i10);
            MotionEvent obtain = MotionEvent.obtain(this.Q, SystemClock.uptimeMillis(), 2, this.D, 0.0f, 0);
            this.I.addMovement(obtain);
            obtain.recycle();
        }
    }

    /* access modifiers changed from: package-private */
    public e v(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return w(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f15059n;
    }

    /* access modifiers changed from: package-private */
    public e w(View view) {
        for (int i10 = 0; i10 < this.f15043b.size(); i10++) {
            e eVar = this.f15043b.get(i10);
            if (this.f15048e.k(view, eVar.f15085a)) {
                return eVar;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public e y(int i10) {
        for (int i11 = 0; i11 < this.f15043b.size(); i11++) {
            e eVar = this.f15043b.get(i11);
            if (eVar.f15086b == i10) {
                return eVar;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void z() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f15055j = new Scroller(context, S7);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration.getScaledPagingTouchSlop();
        this.J = (int) (400.0f * f10);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.S = new EdgeEffect(context);
        this.W = new EdgeEffect(context);
        this.L = (int) (25.0f * f10);
        this.M = (int) (2.0f * f10);
        this.A = (int) (f10 * 16.0f);
        ViewCompat.B1(this, new g());
        if (ViewCompat.V(this) == 0) {
            ViewCompat.R1(this, 1);
        }
        ViewCompat.a2(this, new d());
    }
}
