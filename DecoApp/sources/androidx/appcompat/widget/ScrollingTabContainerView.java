package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.LinearLayoutCompat;
import d.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: l  reason: collision with root package name */
    private static final String f1192l = "ScrollingTabContainerView";

    /* renamed from: m  reason: collision with root package name */
    private static final Interpolator f1193m = new DecelerateInterpolator();

    /* renamed from: n  reason: collision with root package name */
    private static final int f1194n = 200;

    /* renamed from: a  reason: collision with root package name */
    Runnable f1195a;

    /* renamed from: b  reason: collision with root package name */
    private c f1196b;

    /* renamed from: c  reason: collision with root package name */
    LinearLayoutCompat f1197c;

    /* renamed from: d  reason: collision with root package name */
    private Spinner f1198d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1199e;

    /* renamed from: f  reason: collision with root package name */
    int f1200f;

    /* renamed from: g  reason: collision with root package name */
    int f1201g;

    /* renamed from: h  reason: collision with root package name */
    private int f1202h;

    /* renamed from: i  reason: collision with root package name */
    private int f1203i;

    /* renamed from: j  reason: collision with root package name */
    protected ViewPropertyAnimator f1204j;

    /* renamed from: k  reason: collision with root package name */
    protected final e f1205k = new e();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f1206a;

        a(View view) {
            this.f1206a = view;
        }

        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f1206a.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f1206a.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f1195a = null;
        }
    }

    private class b extends BaseAdapter {
        b() {
        }

        public int getCount() {
            return ScrollingTabContainerView.this.f1197c.getChildCount();
        }

        public Object getItem(int i10) {
            return ((d) ScrollingTabContainerView.this.f1197c.getChildAt(i10)).b();
        }

        public long getItemId(int i10) {
            return (long) i10;
        }

        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.g((ActionBar.d) getItem(i10), true);
            }
            ((d) view).a((ActionBar.d) getItem(i10));
            return view;
        }
    }

    private class c implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f1210b;

        c() {
        }

        public void onClick(View view) {
            if (this.f1210b == null) {
                this.f1210b = new sb.c();
            }
            if (!this.f1210b.b(sb.d.b("androidx/appcompat/widget/ScrollingTabContainerView$TabClickListener", "onClick", new Object[]{view}))) {
                ((d) view).b().g();
                int childCount = ScrollingTabContainerView.this.f1197c.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = ScrollingTabContainerView.this.f1197c.getChildAt(i10);
                    childAt.setSelected(childAt == view);
                }
            }
        }
    }

    private class d extends LinearLayout {

        /* renamed from: g  reason: collision with root package name */
        private static final String f1211g = "androidx.appcompat.app.ActionBar$Tab";

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1212a;

        /* renamed from: b  reason: collision with root package name */
        private ActionBar.d f1213b;

        /* renamed from: c  reason: collision with root package name */
        private TextView f1214c;

        /* renamed from: d  reason: collision with root package name */
        private ImageView f1215d;

        /* renamed from: e  reason: collision with root package name */
        private View f1216e;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public d(android.content.Context r6, androidx.appcompat.app.ActionBar.d r7, boolean r8) {
            /*
                r4 = this;
                androidx.appcompat.widget.ScrollingTabContainerView.this = r5
                int r5 = d.a.b.actionBarTabStyle
                r0 = 0
                r4.<init>(r6, r0, r5)
                r1 = 1
                int[] r1 = new int[r1]
                r2 = 16842964(0x10100d4, float:2.3694152E-38)
                r3 = 0
                r1[r3] = r2
                r4.f1212a = r1
                r4.f1213b = r7
                androidx.appcompat.widget.e1 r5 = androidx.appcompat.widget.e1.G(r6, r0, r1, r5, r3)
                boolean r6 = r5.C(r3)
                if (r6 == 0) goto L_0x0026
                android.graphics.drawable.Drawable r6 = r5.h(r3)
                r4.setBackgroundDrawable(r6)
            L_0x0026:
                r5.I()
                if (r8 == 0) goto L_0x0031
                r5 = 8388627(0x800013, float:1.175497E-38)
                r4.setGravity(r5)
            L_0x0031:
                r4.c()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ScrollingTabContainerView.d.<init>(androidx.appcompat.widget.ScrollingTabContainerView, android.content.Context, androidx.appcompat.app.ActionBar$d, boolean):void");
        }

        public void a(ActionBar.d dVar) {
            this.f1213b = dVar;
            c();
        }

        public ActionBar.d b() {
            return this.f1213b;
        }

        public void c() {
            ActionBar.d dVar = this.f1213b;
            View b10 = dVar.b();
            CharSequence charSequence = null;
            if (b10 != null) {
                ViewParent parent = b10.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b10);
                    }
                    addView(b10);
                }
                this.f1216e = b10;
                TextView textView = this.f1214c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1215d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1215d.setImageDrawable((Drawable) null);
                    return;
                }
                return;
            }
            View view = this.f1216e;
            if (view != null) {
                removeView(view);
                this.f1216e = null;
            }
            Drawable c10 = dVar.c();
            CharSequence f10 = dVar.f();
            if (c10 != null) {
                if (this.f1215d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1215d = appCompatImageView;
                }
                this.f1215d.setImageDrawable(c10);
                this.f1215d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1215d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1215d.setImageDrawable((Drawable) null);
                }
            }
            boolean z10 = !TextUtils.isEmpty(f10);
            if (z10) {
                if (this.f1214c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null, a.b.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1214c = appCompatTextView;
                }
                this.f1214c.setText(f10);
                this.f1214c.setVisibility(0);
            } else {
                TextView textView2 = this.f1214c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1214c.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1215d;
            if (imageView3 != null) {
                imageView3.setContentDescription(dVar.a());
            }
            if (!z10) {
                charSequence = dVar.a();
            }
            j1.a(this, charSequence);
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(f1211g);
        }

        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(f1211g);
        }

        public void onMeasure(int i10, int i11) {
            int i12;
            super.onMeasure(i10, i11);
            if (ScrollingTabContainerView.this.f1200f > 0 && getMeasuredWidth() > (i12 = ScrollingTabContainerView.this.f1200f)) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
            }
        }

        public void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    protected class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1218a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f1219b;

        protected e() {
        }

        public e a(ViewPropertyAnimator viewPropertyAnimator, int i10) {
            this.f1219b = i10;
            ScrollingTabContainerView.this.f1204j = viewPropertyAnimator;
            return this;
        }

        public void onAnimationCancel(Animator animator) {
            this.f1218a = true;
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f1218a) {
                ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
                scrollingTabContainerView.f1204j = null;
                scrollingTabContainerView.setVisibility(this.f1219b);
            }
        }

        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f1218a = false;
        }
    }

    public ScrollingTabContainerView(@NonNull Context context) {
        super(context);
        setHorizontalScrollBarEnabled(false);
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(context);
        setContentHeight(b10.f());
        this.f1201g = b10.e();
        LinearLayoutCompat f10 = f();
        this.f1197c = f10;
        addView(f10, new ViewGroup.LayoutParams(-2, -1));
    }

    private Spinner e() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), (AttributeSet) null, a.b.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private LinearLayoutCompat f() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), (AttributeSet) null, a.b.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        return linearLayoutCompat;
    }

    private boolean h() {
        Spinner spinner = this.f1198d;
        return spinner != null && spinner.getParent() == this;
    }

    private void i() {
        if (!h()) {
            if (this.f1198d == null) {
                this.f1198d = e();
            }
            removeView(this.f1197c);
            addView(this.f1198d, new ViewGroup.LayoutParams(-2, -1));
            if (this.f1198d.getAdapter() == null) {
                this.f1198d.setAdapter(new b());
            }
            Runnable runnable = this.f1195a;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.f1195a = null;
            }
            this.f1198d.setSelection(this.f1203i);
        }
    }

    private boolean j() {
        if (!h()) {
            return false;
        }
        removeView(this.f1198d);
        addView(this.f1197c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1198d.getSelectedItemPosition());
        return false;
    }

    public void a(ActionBar.d dVar, int i10, boolean z10) {
        d g10 = g(dVar, false);
        this.f1197c.addView(g10, i10, new LinearLayoutCompat.a(0, -1, 1.0f));
        Spinner spinner = this.f1198d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z10) {
            g10.setSelected(true);
        }
        if (this.f1199e) {
            requestLayout();
        }
    }

    public void b(ActionBar.d dVar, boolean z10) {
        d g10 = g(dVar, false);
        this.f1197c.addView(g10, new LinearLayoutCompat.a(0, -1, 1.0f));
        Spinner spinner = this.f1198d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z10) {
            g10.setSelected(true);
        }
        if (this.f1199e) {
            requestLayout();
        }
    }

    public void c(int i10) {
        View childAt = this.f1197c.getChildAt(i10);
        Runnable runnable = this.f1195a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1195a = aVar;
        post(aVar);
    }

    public void d(int i10) {
        ViewPropertyAnimator viewPropertyAnimator;
        ViewPropertyAnimator viewPropertyAnimator2 = this.f1204j;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        if (i10 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            viewPropertyAnimator = animate().alpha(1.0f);
        } else {
            viewPropertyAnimator = animate().alpha(0.0f);
        }
        viewPropertyAnimator.setDuration(200);
        viewPropertyAnimator.setInterpolator(f1193m);
        viewPropertyAnimator.setListener(this.f1205k.a(viewPropertyAnimator, i10));
        viewPropertyAnimator.start();
    }

    /* access modifiers changed from: package-private */
    public d g(ActionBar.d dVar, boolean z10) {
        d dVar2 = new d(getContext(), dVar, z10);
        if (z10) {
            dVar2.setBackgroundDrawable((Drawable) null);
            dVar2.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1202h));
        } else {
            dVar2.setFocusable(true);
            if (this.f1196b == null) {
                this.f1196b = new c();
            }
            dVar2.setOnClickListener(this.f1196b);
        }
        return dVar2;
    }

    public void k() {
        this.f1197c.removeAllViews();
        Spinner spinner = this.f1198d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1199e) {
            requestLayout();
        }
    }

    public void l(int i10) {
        this.f1197c.removeViewAt(i10);
        Spinner spinner = this.f1198d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1199e) {
            requestLayout();
        }
    }

    public void m(int i10) {
        ((d) this.f1197c.getChildAt(i10)).c();
        Spinner spinner = this.f1198d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1199e) {
            requestLayout();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1195a;
        if (runnable != null) {
            post(runnable);
        }
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(getContext());
        setContentHeight(b10.f());
        this.f1201g = b10.e();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1195a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((d) view).b().g();
    }

    public void onMeasure(int i10, int i11) {
        int i12;
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = true;
        boolean z11 = mode == 1073741824;
        setFillViewport(z11);
        int childCount = this.f1197c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            i12 = -1;
        } else {
            if (childCount > 2) {
                this.f1200f = (int) (((float) View.MeasureSpec.getSize(i10)) * 0.4f);
            } else {
                this.f1200f = View.MeasureSpec.getSize(i10) / 2;
            }
            i12 = Math.min(this.f1200f, this.f1201g);
        }
        this.f1200f = i12;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1202h, 1073741824);
        if (z11 || !this.f1199e) {
            z10 = false;
        }
        if (z10) {
            this.f1197c.measure(0, makeMeasureSpec);
            if (this.f1197c.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                i();
                int measuredWidth = getMeasuredWidth();
                super.onMeasure(i10, makeMeasureSpec);
                int measuredWidth2 = getMeasuredWidth();
                if (z11 && measuredWidth != measuredWidth2) {
                    setTabSelected(this.f1203i);
                    return;
                }
            }
        }
        j();
        int measuredWidth3 = getMeasuredWidth();
        super.onMeasure(i10, makeMeasureSpec);
        int measuredWidth22 = getMeasuredWidth();
        if (z11) {
        }
    }

    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z10) {
        this.f1199e = z10;
    }

    public void setContentHeight(int i10) {
        this.f1202h = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f1203i = i10;
        int childCount = this.f1197c.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f1197c.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                c(i10);
            }
            i11++;
        }
        Spinner spinner = this.f1198d;
        if (spinner != null && i10 >= 0) {
            spinner.setSelection(i10);
        }
    }
}
