package com.tplink.design.tooltip;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import pb.b;
import sb.c;
import sb.d;

public class e {

    /* renamed from: i  reason: collision with root package name */
    private static final String f46915i = "TPTooltipPopup";

    /* renamed from: a  reason: collision with root package name */
    private final Context f46916a;

    /* renamed from: b  reason: collision with root package name */
    private final View f46917b;

    /* renamed from: c  reason: collision with root package name */
    private final TextView f46918c;

    /* renamed from: d  reason: collision with root package name */
    private final TPConstraintCardView f46919d;

    /* renamed from: e  reason: collision with root package name */
    private final WindowManager.LayoutParams f46920e;

    /* renamed from: f  reason: collision with root package name */
    private final Rect f46921f = new Rect();

    /* renamed from: g  reason: collision with root package name */
    private final int[] f46922g = new int[2];

    /* renamed from: h  reason: collision with root package name */
    private final int[] f46923h = new int[2];

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private c f46925b;

        a() {
        }

        public void onClick(View view) {
            if (this.f46925b == null) {
                this.f46925b = new c();
            }
            if (!this.f46925b.b(d.b("com/tplink/design/tooltip/TPTooltipPopup$1", "onClick", new Object[]{view}))) {
                e.this.e();
            }
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private c f46927b;

        b() {
        }

        public void onClick(View view) {
            if (this.f46927b == null) {
                this.f46927b = new c();
            }
            this.f46927b.b(d.b("com/tplink/design/tooltip/TPTooltipPopup$2", "onClick", new Object[]{view}));
        }
    }

    public e(@NonNull Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f46920e = layoutParams;
        this.f46916a = context;
        View inflate = LayoutInflater.from(context).inflate(b.k.tpds_tooltip_popup, (ViewGroup) null);
        this.f46917b = inflate;
        TextView textView = (TextView) inflate.findViewById(b.h.message);
        this.f46918c = textView;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) inflate.findViewById(b.h.card);
        this.f46919d = tPConstraintCardView;
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        layoutParams.setTitle(c(context));
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.windowAnimations = b.p.Animation_AppCompat_Tooltip;
        inflate.setOnClickListener(new a());
        tPConstraintCardView.setOnClickListener(new b());
        textView.setLongClickable(false);
        textView.setClickable(false);
        tPConstraintCardView.setLongClickable(false);
        tPConstraintCardView.setClickable(false);
        g.g(tPConstraintCardView).r(new d(this)).n(ViewGroup.class.getCanonicalName());
    }

    private void b(View view, int i10, int i11, boolean z10, WindowManager.LayoutParams layoutParams) {
        int i12;
        int i13;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f46916a.getResources().getDimensionPixelOffset(b.f.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i10 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f46916a.getResources().getDimensionPixelOffset(b.f.tooltip_precise_anchor_extra_offset);
            i13 = i11 + dimensionPixelOffset2;
            i12 = i11 - dimensionPixelOffset2;
        } else {
            i13 = view.getHeight();
            i12 = 0;
        }
        layoutParams.gravity = 16;
        int dimensionPixelOffset3 = this.f46916a.getResources().getDimensionPixelOffset(z10 ? b.f.tooltip_y_offset_touch : b.f.tooltip_y_offset_non_touch);
        View d10 = d(view);
        if (d10 == null) {
            Log.e(f46915i, "Cannot find app view");
            return;
        }
        d10.getWindowVisibleDisplayFrame(this.f46921f);
        Rect rect = this.f46921f;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f46916a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID);
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f46921f.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        d10.getLocationOnScreen(this.f46923h);
        view.getLocationOnScreen(this.f46922g);
        int[] iArr = this.f46922g;
        int i14 = iArr[0];
        int[] iArr2 = this.f46923h;
        int i15 = i14 - iArr2[0];
        iArr[0] = i15;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i15 + i10) - (d10.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f46917b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f46917b.getMeasuredHeight();
        int i16 = this.f46922g[1];
        int i17 = ((i12 + i16) - dimensionPixelOffset3) - measuredHeight;
        int i18 = i16 + i13 + dimensionPixelOffset3;
        if (!z10 ? measuredHeight + i18 > this.f46921f.height() : i17 >= 0) {
            layoutParams.y = i17;
        } else {
            layoutParams.y = i18;
        }
    }

    private String c(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static View d(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g() {
        return this.f46918c.getText().toString();
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (f()) {
            ((WindowManager) this.f46916a.getSystemService("window")).removeView(this.f46917b);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f46917b.getParent() != null;
    }

    /* access modifiers changed from: package-private */
    public void h(View view, int i10, int i11, boolean z10, CharSequence charSequence) {
        if (f()) {
            e();
        }
        this.f46918c.setText(charSequence);
        b(view, i10, i11, z10, this.f46920e);
        ((WindowManager) this.f46916a.getSystemService("window")).addView(this.f46917b, this.f46920e);
    }
}
