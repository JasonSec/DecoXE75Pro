package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.widget.c;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import d.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ActivityChooserView extends ViewGroup implements c.a {

    /* renamed from: a  reason: collision with root package name */
    final f f990a;

    /* renamed from: b  reason: collision with root package name */
    private final g f991b;

    /* renamed from: c  reason: collision with root package name */
    private final View f992c;

    /* renamed from: d  reason: collision with root package name */
    private final Drawable f993d;

    /* renamed from: e  reason: collision with root package name */
    final FrameLayout f994e;

    /* renamed from: f  reason: collision with root package name */
    private final ImageView f995f;

    /* renamed from: g  reason: collision with root package name */
    final FrameLayout f996g;

    /* renamed from: h  reason: collision with root package name */
    private final ImageView f997h;

    /* renamed from: i  reason: collision with root package name */
    private final int f998i;

    /* renamed from: j  reason: collision with root package name */
    androidx.core.view.b f999j;

    /* renamed from: k  reason: collision with root package name */
    final DataSetObserver f1000k;

    /* renamed from: l  reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f1001l;

    /* renamed from: m  reason: collision with root package name */
    private ListPopupWindow f1002m;

    /* renamed from: n  reason: collision with root package name */
    PopupWindow.OnDismissListener f1003n;

    /* renamed from: o  reason: collision with root package name */
    boolean f1004o;

    /* renamed from: p  reason: collision with root package name */
    int f1005p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1006q;

    /* renamed from: r  reason: collision with root package name */
    private int f1007r;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static class InnerLayout extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        private static final int[] f1008a = {16842964};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            e1 F = e1.F(context, attributeSet, f1008a);
            setBackgroundDrawable(F.h(0));
            F.I();
        }
    }

    class a extends DataSetObserver {
        a() {
        }

        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f990a.notifyDataSetChanged();
        }

        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f990a.notifyDataSetInvalidated();
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        public void onGlobalLayout() {
            if (!ActivityChooserView.this.b()) {
                return;
            }
            if (!ActivityChooserView.this.isShown()) {
                ActivityChooserView.this.getListPopupWindow().dismiss();
                return;
            }
            ActivityChooserView.this.getListPopupWindow().a();
            androidx.core.view.b bVar = ActivityChooserView.this.f999j;
            if (bVar != null) {
                bVar.m(true);
            }
        }
    }

    class c extends View.AccessibilityDelegate {
        c() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            f0.c2(accessibilityNodeInfo).W0(true);
        }
    }

    class d extends l0 {
        d(View view) {
            super(view);
        }

        public p b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        /* access modifiers changed from: protected */
        public boolean c() {
            ActivityChooserView.this.c();
            return true;
        }

        /* access modifiers changed from: protected */
        public boolean d() {
            ActivityChooserView.this.a();
            return true;
        }
    }

    class e extends DataSetObserver {
        e() {
        }

        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.e();
        }
    }

    private class f extends BaseAdapter {

        /* renamed from: g  reason: collision with root package name */
        public static final int f1014g = Integer.MAX_VALUE;

        /* renamed from: h  reason: collision with root package name */
        public static final int f1015h = 4;

        /* renamed from: i  reason: collision with root package name */
        private static final int f1016i = 0;

        /* renamed from: j  reason: collision with root package name */
        private static final int f1017j = 1;

        /* renamed from: k  reason: collision with root package name */
        private static final int f1018k = 3;

        /* renamed from: a  reason: collision with root package name */
        private c f1019a;

        /* renamed from: b  reason: collision with root package name */
        private int f1020b = 4;

        /* renamed from: c  reason: collision with root package name */
        private boolean f1021c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f1022d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f1023e;

        f() {
        }

        public int a() {
            return this.f1019a.f();
        }

        public c b() {
            return this.f1019a;
        }

        public ResolveInfo c() {
            return this.f1019a.h();
        }

        public int d() {
            return this.f1019a.j();
        }

        public boolean e() {
            return this.f1021c;
        }

        public int f() {
            int i10 = this.f1020b;
            this.f1020b = Integer.MAX_VALUE;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            int i11 = 0;
            View view = null;
            for (int i12 = 0; i12 < count; i12++) {
                view = getView(i12, view, (ViewGroup) null);
                view.measure(makeMeasureSpec, makeMeasureSpec2);
                i11 = Math.max(i11, view.getMeasuredWidth());
            }
            this.f1020b = i10;
            return i11;
        }

        public void g(c cVar) {
            c b10 = ActivityChooserView.this.f990a.b();
            if (b10 != null && ActivityChooserView.this.isShown()) {
                b10.unregisterObserver(ActivityChooserView.this.f1000k);
            }
            this.f1019a = cVar;
            if (cVar != null && ActivityChooserView.this.isShown()) {
                cVar.registerObserver(ActivityChooserView.this.f1000k);
            }
            notifyDataSetChanged();
        }

        public int getCount() {
            int f10 = this.f1019a.f();
            if (!this.f1021c && this.f1019a.h() != null) {
                f10--;
            }
            int min = Math.min(f10, this.f1020b);
            return this.f1023e ? min + 1 : min;
        }

        public Object getItem(int i10) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType == 0) {
                if (!this.f1021c && this.f1019a.h() != null) {
                    i10++;
                }
                return this.f1019a.e(i10);
            } else if (itemViewType == 1) {
                return null;
            } else {
                throw new IllegalArgumentException();
            }
        }

        public long getItemId(int i10) {
            return (long) i10;
        }

        public int getItemViewType(int i10) {
            return (!this.f1023e || i10 != getCount() - 1) ? 0 : 1;
        }

        public View getView(int i10, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType == 0) {
                if (view == null || view.getId() != a.g.list_item) {
                    view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(a.j.abc_activity_chooser_view_list_item, viewGroup, false);
                }
                PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
                ResolveInfo resolveInfo = (ResolveInfo) getItem(i10);
                ((ImageView) view.findViewById(a.g.icon)).setImageDrawable(resolveInfo.loadIcon(packageManager));
                ((TextView) view.findViewById(a.g.title)).setText(resolveInfo.loadLabel(packageManager));
                if (!this.f1021c || i10 != 0 || !this.f1022d) {
                    view.setActivated(false);
                } else {
                    view.setActivated(true);
                }
                return view;
            } else if (itemViewType != 1) {
                throw new IllegalArgumentException();
            } else if (view != null && view.getId() == 1) {
                return view;
            } else {
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(a.j.abc_activity_chooser_view_list_item, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(a.g.title)).setText(ActivityChooserView.this.getContext().getString(a.k.abc_activity_chooser_view_see_all));
                return inflate;
            }
        }

        public int getViewTypeCount() {
            return 3;
        }

        public void h(int i10) {
            if (this.f1020b != i10) {
                this.f1020b = i10;
                notifyDataSetChanged();
            }
        }

        public void i(boolean z10, boolean z11) {
            if (this.f1021c != z10 || this.f1022d != z11) {
                this.f1021c = z10;
                this.f1022d = z11;
                notifyDataSetChanged();
            }
        }

        public void j(boolean z10) {
            if (this.f1023e != z10) {
                this.f1023e = z10;
                notifyDataSetChanged();
            }
        }
    }

    private class g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f1026b;

        g() {
        }

        private void a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f1003n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        public void onClick(View view) {
            if (this.f1026b == null) {
                this.f1026b = new sb.c();
            }
            if (!this.f1026b.b(sb.d.b("androidx/appcompat/widget/ActivityChooserView$Callbacks", "onClick", new Object[]{view}))) {
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                if (view == activityChooserView.f996g) {
                    activityChooserView.a();
                    Intent b10 = ActivityChooserView.this.f990a.b().b(ActivityChooserView.this.f990a.b().g(ActivityChooserView.this.f990a.c()));
                    if (b10 != null) {
                        b10.addFlags(524288);
                        ActivityChooserView.this.getContext().startActivity(b10);
                    }
                } else if (view == activityChooserView.f994e) {
                    activityChooserView.f1004o = false;
                    activityChooserView.d(activityChooserView.f1005p);
                } else {
                    throw new IllegalArgumentException();
                }
            }
        }

        public void onDismiss() {
            a();
            androidx.core.view.b bVar = ActivityChooserView.this.f999j;
            if (bVar != null) {
                bVar.m(false);
            }
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            int itemViewType = ((f) adapterView.getAdapter()).getItemViewType(i10);
            if (itemViewType == 0) {
                ActivityChooserView.this.a();
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                if (!activityChooserView.f1004o) {
                    if (!activityChooserView.f990a.e()) {
                        i10++;
                    }
                    Intent b10 = ActivityChooserView.this.f990a.b().b(i10);
                    if (b10 != null) {
                        b10.addFlags(524288);
                        ActivityChooserView.this.getContext().startActivity(b10);
                    }
                } else if (i10 > 0) {
                    activityChooserView.f990a.b().r(i10);
                }
            } else if (itemViewType == 1) {
                ActivityChooserView.this.d(Integer.MAX_VALUE);
            } else {
                throw new IllegalArgumentException();
            }
        }

        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f996g) {
                if (activityChooserView.f990a.getCount() > 0) {
                    ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                    activityChooserView2.f1004o = true;
                    activityChooserView2.d(activityChooserView2.f1005p);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }
    }

    public ActivityChooserView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1000k = new a();
        this.f1001l = new b();
        this.f1005p = 4;
        int[] iArr = a.m.ActivityChooserView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        ViewCompat.z1(this, context, iArr, attributeSet, obtainStyledAttributes, i10, 0);
        this.f1005p = obtainStyledAttributes.getInt(a.m.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(a.m.ActivityChooserView_expandActivityOverflowButtonDrawable);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(a.j.abc_activity_chooser_view, this, true);
        g gVar = new g();
        this.f991b = gVar;
        View findViewById = findViewById(a.g.activity_chooser_view_content);
        this.f992c = findViewById;
        this.f993d = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(a.g.default_activity_button);
        this.f996g = frameLayout;
        frameLayout.setOnClickListener(gVar);
        frameLayout.setOnLongClickListener(gVar);
        int i11 = a.g.image;
        this.f997h = (ImageView) frameLayout.findViewById(i11);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(a.g.expand_activities_button);
        frameLayout2.setOnClickListener(gVar);
        frameLayout2.setAccessibilityDelegate(new c());
        frameLayout2.setOnTouchListener(new d(frameLayout2));
        this.f994e = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i11);
        this.f995f = imageView;
        imageView.setImageDrawable(drawable);
        f fVar = new f();
        this.f990a = fVar;
        fVar.registerDataSetObserver(new e());
        Resources resources = context.getResources();
        this.f998i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(a.e.abc_config_prefDialogWidth));
    }

    public boolean a() {
        if (!b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f1001l);
        return true;
    }

    public boolean b() {
        return getListPopupWindow().isShowing();
    }

    public boolean c() {
        if (b() || !this.f1006q) {
            return false;
        }
        this.f1004o = false;
        d(this.f1005p);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void d(int i10) {
        f fVar;
        if (this.f990a.b() != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.f1001l);
            boolean z10 = this.f996g.getVisibility() == 0;
            int a10 = this.f990a.a();
            if (i10 == Integer.MAX_VALUE || a10 <= i10 + (z10 ? 1 : 0)) {
                this.f990a.j(false);
                fVar = this.f990a;
            } else {
                this.f990a.j(true);
                fVar = this.f990a;
                i10--;
            }
            fVar.h(i10);
            ListPopupWindow listPopupWindow = getListPopupWindow();
            if (!listPopupWindow.isShowing()) {
                if (this.f1004o || !z10) {
                    this.f990a.i(true, z10);
                } else {
                    this.f990a.i(false, false);
                }
                listPopupWindow.T(Math.min(this.f990a.f(), this.f998i));
                listPopupWindow.a();
                androidx.core.view.b bVar = this.f999j;
                if (bVar != null) {
                    bVar.m(true);
                }
                listPopupWindow.p().setContentDescription(getContext().getString(a.k.abc_activitychooserview_choose_application));
                listPopupWindow.p().setSelector(new ColorDrawable(0));
                return;
            }
            return;
        }
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    /* access modifiers changed from: package-private */
    public void e() {
        Drawable drawable;
        View view;
        if (this.f990a.getCount() > 0) {
            this.f994e.setEnabled(true);
        } else {
            this.f994e.setEnabled(false);
        }
        int a10 = this.f990a.a();
        int d10 = this.f990a.d();
        if (a10 == 1 || (a10 > 1 && d10 > 0)) {
            this.f996g.setVisibility(0);
            ResolveInfo c10 = this.f990a.c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f997h.setImageDrawable(c10.loadIcon(packageManager));
            if (this.f1007r != 0) {
                CharSequence loadLabel = c10.loadLabel(packageManager);
                this.f996g.setContentDescription(getContext().getString(this.f1007r, new Object[]{loadLabel}));
            }
        } else {
            this.f996g.setVisibility(8);
        }
        if (this.f996g.getVisibility() == 0) {
            view = this.f992c;
            drawable = this.f993d;
        } else {
            view = this.f992c;
            drawable = null;
        }
        view.setBackgroundDrawable(drawable);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public c getDataModel() {
        return this.f990a.b();
    }

    /* access modifiers changed from: package-private */
    public ListPopupWindow getListPopupWindow() {
        if (this.f1002m == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.f1002m = listPopupWindow;
            listPopupWindow.n(this.f990a);
            this.f1002m.R(this);
            this.f1002m.c0(true);
            this.f1002m.e0(this.f991b);
            this.f1002m.d0(this.f991b);
        }
        return this.f1002m;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c b10 = this.f990a.b();
        if (b10 != null) {
            b10.registerObserver(this.f1000k);
        }
        this.f1006q = true;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c b10 = this.f990a.b();
        if (b10 != null) {
            b10.unregisterObserver(this.f1000k);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f1001l);
        }
        if (b()) {
            a();
        }
        this.f1006q = false;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f992c.layout(0, 0, i12 - i10, i13 - i11);
        if (!b()) {
            a();
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        View view = this.f992c;
        if (this.f996g.getVisibility() != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), 1073741824);
        }
        measureChild(view, i10, i11);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setActivityChooserModel(c cVar) {
        this.f990a.g(cVar);
        if (b()) {
            a();
            c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i10) {
        this.f1007r = i10;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i10) {
        this.f995f.setContentDescription(getContext().getString(i10));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f995f.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i10) {
        this.f1005p = i10;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f1003n = onDismissListener;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setProvider(androidx.core.view.b bVar) {
        this.f999j = bVar;
    }
}
