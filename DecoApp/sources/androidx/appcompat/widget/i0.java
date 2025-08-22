package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.core.os.BuildCompat;
import androidx.core.view.p3;
import androidx.core.widget.n;
import d.a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class i0 extends ListView {

    /* renamed from: n  reason: collision with root package name */
    public static final int f1491n = -1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f1492o = -1;

    /* renamed from: a  reason: collision with root package name */
    private final Rect f1493a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    private int f1494b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f1495c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f1496d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f1497e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f1498f;

    /* renamed from: g  reason: collision with root package name */
    private d f1499g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1500h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1501i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1502j;

    /* renamed from: k  reason: collision with root package name */
    private p3 f1503k;

    /* renamed from: l  reason: collision with root package name */
    private n f1504l;

    /* renamed from: m  reason: collision with root package name */
    f f1505m;

    @RequiresApi(21)
    static class a {
        private a() {
        }

        @DoNotInline
        static void a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    @RequiresApi(30)
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private static Method f1506a;

        /* renamed from: b  reason: collision with root package name */
        private static Method f1507b;

        /* renamed from: c  reason: collision with root package name */
        private static Method f1508c;

        /* renamed from: d  reason: collision with root package name */
        private static boolean f1509d = true;

        static {
            Class<AdapterView> cls = AdapterView.class;
            Class<AbsListView> cls2 = AbsListView.class;
            try {
                Class cls3 = Integer.TYPE;
                Class cls4 = Float.TYPE;
                Method declaredMethod = cls2.getDeclaredMethod("positionSelector", new Class[]{cls3, View.class, Boolean.TYPE, cls4, cls4});
                f1506a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = cls.getDeclaredMethod("setSelectedPositionInt", new Class[]{cls3});
                f1507b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = cls.getDeclaredMethod("setNextSelectedPositionInt", new Class[]{cls3});
                f1508c = declaredMethod3;
                declaredMethod3.setAccessible(true);
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        private b() {
        }

        static boolean a() {
            return f1509d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void b(i0 i0Var, int i10, View view) {
            try {
                f1506a.invoke(i0Var, new Object[]{Integer.valueOf(i10), view, Boolean.FALSE, -1, -1});
                f1507b.invoke(i0Var, new Object[]{Integer.valueOf(i10)});
                f1508c.invoke(i0Var, new Object[]{Integer.valueOf(i10)});
            } catch (IllegalAccessException | InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
    }

    @RequiresApi(33)
    static class c {
        private c() {
        }

        @DoNotInline
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        @DoNotInline
        static void b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    private static class d extends androidx.appcompat.graphics.drawable.c {

        /* renamed from: b  reason: collision with root package name */
        private boolean f1510b = true;

        d(Drawable drawable) {
            super(drawable);
        }

        /* access modifiers changed from: package-private */
        public void c(boolean z10) {
            this.f1510b = z10;
        }

        public void draw(Canvas canvas) {
            if (this.f1510b) {
                super.draw(canvas);
            }
        }

        public void setHotspot(float f10, float f11) {
            if (this.f1510b) {
                super.setHotspot(f10, f11);
            }
        }

        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f1510b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        public boolean setState(int[] iArr) {
            if (this.f1510b) {
                return super.setState(iArr);
            }
            return false;
        }

        public boolean setVisible(boolean z10, boolean z11) {
            if (this.f1510b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    static class e {

        /* renamed from: a  reason: collision with root package name */
        private static final Field f1511a;

        static {
            Field field = null;
            try {
                field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                field.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f1511a = field;
        }

        private e() {
        }

        static boolean a(AbsListView absListView) {
            Field field = f1511a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z10) {
            Field field = f1511a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z10));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    private class f implements Runnable {
        f() {
        }

        public void a() {
            i0 i0Var = i0.this;
            i0Var.f1505m = null;
            i0Var.removeCallbacks(this);
        }

        public void b() {
            i0.this.post(this);
        }

        public void run() {
            i0 i0Var = i0.this;
            i0Var.f1505m = null;
            i0Var.drawableStateChanged();
        }
    }

    i0(@NonNull Context context, boolean z10) {
        super(context, (AttributeSet) null, a.b.dropDownListViewStyle);
        this.f1501i = z10;
        setCacheColorHint(0);
    }

    private void a() {
        this.f1502j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f1498f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        p3 p3Var = this.f1503k;
        if (p3Var != null) {
            p3Var.d();
            this.f1503k = null;
        }
    }

    private void b(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (!this.f1493a.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.f1493a);
            selector.draw(canvas);
        }
    }

    private void g(int i10, View view) {
        Rect rect = this.f1493a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f1494b;
        rect.top -= this.f1495c;
        rect.right += this.f1496d;
        rect.bottom += this.f1497e;
        boolean k10 = k();
        if (view.isEnabled() != k10) {
            l(!k10);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void h(int i10, View view) {
        Drawable selector = getSelector();
        boolean z10 = true;
        boolean z11 = (selector == null || i10 == -1) ? false : true;
        if (z11) {
            selector.setVisible(false, false);
        }
        g(i10, view);
        if (z11) {
            Rect rect = this.f1493a;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            if (getVisibility() != 0) {
                z10 = false;
            }
            selector.setVisible(z10, false);
            androidx.core.graphics.drawable.d.k(selector, exactCenterX, exactCenterY);
        }
    }

    private void i(int i10, View view, float f10, float f11) {
        h(i10, view);
        Drawable selector = getSelector();
        if (selector != null && i10 != -1) {
            androidx.core.graphics.drawable.d.k(selector, f10, f11);
        }
    }

    private void j(View view, int i10, float f10, float f11) {
        View childAt;
        this.f1502j = true;
        a.a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.f1498f;
        if (!(i11 == -1 || (childAt = getChildAt(i11 - getFirstVisiblePosition())) == null || childAt == view || !childAt.isPressed())) {
            childAt.setPressed(false);
        }
        this.f1498f = i10;
        a.a(view, f10 - ((float) view.getLeft()), f11 - ((float) view.getTop()));
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        i(i10, view, f10, f11);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    private boolean k() {
        return BuildCompat.k() ? c.a(this) : e.a(this);
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    private void l(boolean z10) {
        if (BuildCompat.k()) {
            c.b(this, z10);
        } else {
            e.b(this, z10);
        }
    }

    private boolean m() {
        return this.f1502j;
    }

    private void n() {
        Drawable selector = getSelector();
        if (selector != null && m() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z10) {
        d dVar = this.f1499g;
        if (dVar != null) {
            dVar.c(z10);
        }
    }

    public int d(int i10, boolean z10) {
        int i11;
        ListAdapter adapter = getAdapter();
        if (adapter != null && !isInTouchMode()) {
            int count = adapter.getCount();
            if (!getAdapter().areAllItemsEnabled()) {
                if (z10) {
                    i11 = Math.max(0, i10);
                    while (i11 < count && !adapter.isEnabled(i11)) {
                        i11++;
                    }
                } else {
                    int min = Math.min(i10, count - 1);
                    while (i11 >= 0 && !adapter.isEnabled(i11)) {
                        min = i11 - 1;
                    }
                }
                if (i11 < 0 || i11 >= count) {
                    return -1;
                }
                return i11;
            } else if (i10 < 0 || i10 >= count) {
                return -1;
            } else {
                return i10;
            }
        }
        return -1;
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        if (this.f1505m == null) {
            super.drawableStateChanged();
            setSelectorEnabled(true);
            n();
        }
    }

    public int e(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int i15 = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return i15;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        View view = null;
        while (i16 < count) {
            int itemViewType = adapter.getItemViewType(i16);
            if (itemViewType != i17) {
                view = null;
                i17 = itemViewType;
            }
            view = adapter.getView(i16, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i19 = layoutParams.height;
            view.measure(i10, i19 > 0 ? View.MeasureSpec.makeMeasureSpec(i19, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i16 > 0) {
                i15 += dividerHeight;
            }
            i15 += view.getMeasuredHeight();
            if (i15 >= i13) {
                return (i14 < 0 || i16 <= i14 || i18 <= 0 || i15 == i13) ? i13 : i18;
            }
            if (i14 >= 0 && i16 >= i14) {
                i18 = i15;
            }
            i16++;
        }
        return i15;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000c, code lost:
        if (r0 != 3) goto L_0x000e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean f(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L_0x0016
            r3 = 2
            if (r0 == r3) goto L_0x0014
            r9 = 3
            if (r0 == r9) goto L_0x0011
        L_0x000e:
            r3 = r1
            r9 = r2
            goto L_0x0046
        L_0x0011:
            r9 = r2
            r3 = r9
            goto L_0x0046
        L_0x0014:
            r3 = r1
            goto L_0x0017
        L_0x0016:
            r3 = r2
        L_0x0017:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L_0x001e
            goto L_0x0011
        L_0x001e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L_0x0031
            r9 = r1
            goto L_0x0046
        L_0x0031:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.j(r3, r5, r4, r9)
            if (r0 != r1) goto L_0x000e
            r7.b(r3, r5)
            goto L_0x000e
        L_0x0046:
            if (r3 == 0) goto L_0x004a
            if (r9 == 0) goto L_0x004d
        L_0x004a:
            r7.a()
        L_0x004d:
            if (r3 == 0) goto L_0x0065
            androidx.core.widget.n r9 = r7.f1504l
            if (r9 != 0) goto L_0x005a
            androidx.core.widget.n r9 = new androidx.core.widget.n
            r9.<init>(r7)
            r7.f1504l = r9
        L_0x005a:
            androidx.core.widget.n r9 = r7.f1504l
            r9.o(r1)
            androidx.core.widget.n r9 = r7.f1504l
            r9.onTouch(r7, r8)
            goto L_0x006c
        L_0x0065:
            androidx.core.widget.n r8 = r7.f1504l
            if (r8 == 0) goto L_0x006c
            r8.o(r2)
        L_0x006c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.i0.f(android.view.MotionEvent, int):boolean");
    }

    public boolean hasFocus() {
        return this.f1501i || super.hasFocus();
    }

    public boolean hasWindowFocus() {
        return this.f1501i || super.hasWindowFocus();
    }

    public boolean isFocused() {
        return this.f1501i || super.isFocused();
    }

    public boolean isInTouchMode() {
        return (this.f1501i && this.f1500h) || super.isInTouchMode();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.f1505m = null;
        super.onDetachedFromWindow();
    }

    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f1505m == null) {
            f fVar = new f();
            this.f1505m = fVar;
            fVar.b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i10 < 30 || !b.a()) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        b.b(this, pointToPosition, childAt);
                    }
                }
                n();
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f1498f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f1505m;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* access modifiers changed from: package-private */
    public void setListSelectionHidden(boolean z10) {
        this.f1500h = z10;
    }

    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f1499g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f1494b = rect.left;
        this.f1495c = rect.top;
        this.f1496d = rect.right;
        this.f1497e = rect.bottom;
    }
}
