package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.j1;
import androidx.appcompat.widget.l0;
import d.a;
import sb.c;
import sb.d;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ActionMenuItemView extends AppCompatTextView implements n.a, View.OnClickListener, ActionMenuView.a {

    /* renamed from: t  reason: collision with root package name */
    private static final String f697t = "ActionMenuItemView";

    /* renamed from: u  reason: collision with root package name */
    private static final int f698u = 32;

    /* renamed from: h  reason: collision with root package name */
    i f699h;

    /* renamed from: i  reason: collision with root package name */
    private CharSequence f700i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f701j;

    /* renamed from: k  reason: collision with root package name */
    f.b f702k;

    /* renamed from: l  reason: collision with root package name */
    private l0 f703l;

    /* renamed from: m  reason: collision with root package name */
    b f704m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f705n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f706o;

    /* renamed from: p  reason: collision with root package name */
    private int f707p;

    /* renamed from: q  reason: collision with root package name */
    private int f708q;

    /* renamed from: r  reason: collision with root package name */
    private int f709r;

    /* renamed from: s  reason: collision with root package name */
    private c f710s;

    private class a extends l0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        public p b() {
            b bVar = ActionMenuItemView.this.f704m;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
            r0 = b();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean c() {
            /*
                r3 = this;
                androidx.appcompat.view.menu.ActionMenuItemView r0 = androidx.appcompat.view.menu.ActionMenuItemView.this
                androidx.appcompat.view.menu.f$b r1 = r0.f702k
                r2 = 0
                if (r1 == 0) goto L_0x001c
                androidx.appcompat.view.menu.i r0 = r0.f699h
                boolean r0 = r1.c(r0)
                if (r0 == 0) goto L_0x001c
                androidx.appcompat.view.menu.p r0 = r3.b()
                if (r0 == 0) goto L_0x001c
                boolean r0 = r0.isShowing()
                if (r0 == 0) goto L_0x001c
                r2 = 1
            L_0x001c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ActionMenuItemView.a.c():boolean");
        }
    }

    public static abstract class b {
        public abstract p a();
    }

    public ActionMenuItemView(Context context) {
        this(context, (AttributeSet) null);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f705n = w();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.ActionMenuItemView, i10, 0);
        this.f707p = obtainStyledAttributes.getDimensionPixelSize(a.m.ActionMenuItemView_android_minWidth, 0);
        obtainStyledAttributes.recycle();
        this.f709r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f708q = -1;
        setSaveEnabled(false);
    }

    private boolean w() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        return i10 >= 480 || (i10 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    private void x() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f700i);
        if (this.f701j != null && (!this.f699h.E() || (!this.f705n && !this.f706o))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        CharSequence charSequence = null;
        setText(z12 ? this.f700i : null);
        CharSequence contentDescription = this.f699h.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            contentDescription = z12 ? null : this.f699h.getTitle();
        }
        setContentDescription(contentDescription);
        CharSequence tooltipText = this.f699h.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z12) {
                charSequence = this.f699h.getTitle();
            }
            j1.a(this, charSequence);
            return;
        }
        j1.a(this, tooltipText);
    }

    public boolean a() {
        return v();
    }

    public boolean c() {
        return v() && this.f699h.getIcon() == null;
    }

    public void d(i iVar, int i10) {
        this.f699h = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.l(this));
        setId(iVar.getItemId());
        setVisibility(iVar.isVisible() ? 0 : 8);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f703l == null) {
            this.f703l = new a();
        }
    }

    public boolean f() {
        return true;
    }

    public boolean g() {
        return true;
    }

    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public i getItemData() {
        return this.f699h;
    }

    public void onClick(View view) {
        f.b bVar;
        if (this.f710s == null) {
            this.f710s = new c();
        }
        if (!this.f710s.b(d.b("androidx/appcompat/view/menu/ActionMenuItemView", "onClick", new Object[]{view})) && (bVar = this.f702k) != null) {
            bVar.c(this.f699h);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f705n = w();
        x();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        boolean v10 = v();
        if (v10 && (i12 = this.f708q) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.f707p) : this.f707p;
        if (mode != 1073741824 && this.f707p > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i11);
        }
        if (!v10 && this.f701j != null) {
            super.setPadding((getMeasuredWidth() - this.f701j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState((Parcelable) null);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        l0 l0Var;
        if (!this.f699h.hasSubMenu() || (l0Var = this.f703l) == null || !l0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f706o != z10) {
            this.f706o = z10;
            i iVar = this.f699h;
            if (iVar != null) {
                iVar.e();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f701j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f709r;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (((float) intrinsicHeight) * (((float) i10) / ((float) intrinsicWidth)));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (((float) intrinsicWidth) * (((float) i10) / ((float) intrinsicHeight)));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        x();
    }

    public void setItemInvoker(f.b bVar) {
        this.f702k = bVar;
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f708q = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f704m = bVar;
    }

    public void setShortcut(boolean z10, char c10) {
    }

    public void setTitle(CharSequence charSequence) {
        this.f700i = charSequence;
        x();
    }

    public boolean v() {
        return !TextUtils.isEmpty(getText());
    }
}
