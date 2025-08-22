package com.tplink.design.topbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.design.tooltip.c;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010,\u001a\u00020\u0016¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001d\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u0002H\u0007R\u0014\u0010$\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010&¨\u0006/"}, d2 = {"Lcom/tplink/design/topbar/TPMaterialToolBar;", "Lcom/google/android/material/appbar/MaterialToolbar;", "Lkotlin/d1;", "o0", "i0", "u0", "r0", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroid/widget/TextView;", "m0", "j0", "", "text", "", "l0", "title", "setTitle", "subtitle", "setSubtitle", "Landroid/content/Context;", "context", "", "resId", "setTitleTextAppearance", "setSubtitleTextAppearance", "", "tooltip", "setTitleZoomToolTipText", "setSubTitleZoomToolTipText", "Landroid/view/Menu;", "getMenu", "p0", "Lcom/tplink/design/topbar/f;", "y2", "Lcom/tplink/design/topbar/f;", "toolbarHelper", "O2", "I", "mTitleMarginBottom", "V2", "mTitleMarginTop", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPMaterialToolBar extends MaterialToolbar {
    private int O2;
    private int V2;
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final f f46928y2;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPMaterialToolBar(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPMaterialToolBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPMaterialToolBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        f fVar = new f(this);
        this.f46928y2 = fVar;
        fVar.f(attributeSet, i10, 0);
        this.O2 = getTitleMarginBottom();
        this.V2 = getTitleMarginBottom();
        r0();
        u0();
        i0();
        o0();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPMaterialToolBar(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.toolbarStyle : i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0011, code lost:
        if ((r0.getVisibility() == 0) == true) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void i0() {
        /*
            r5 = this;
            android.widget.TextView r0 = r5.j0(r5)
            r1 = 0
            if (r0 == 0) goto L_0x0014
            int r0 = r0.getVisibility()
            r2 = 1
            if (r0 != 0) goto L_0x0010
            r0 = r2
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            if (r0 != r2) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r2 = r1
        L_0x0015:
            android.widget.TextView r0 = r5.m0(r5)
            if (r0 == 0) goto L_0x0035
            r3 = 16
            r0.setGravity(r3)
            if (r2 == 0) goto L_0x0024
            r3 = r1
            goto L_0x0032
        L_0x0024:
            android.content.Context r3 = r5.getContext()
            android.content.res.Resources r3 = r3.getResources()
            int r4 = pb.b.f.tpds_all_dp_48
            int r3 = r3.getDimensionPixelSize(r4)
        L_0x0032:
            r0.setMinHeight(r3)
        L_0x0035:
            int r0 = r5.getTitleMarginStart()
            if (r2 == 0) goto L_0x0047
            int r1 = r5.V2
            int r2 = r5.getTitleMarginEnd()
            int r3 = r5.O2
            r5.setTitleMargin(r0, r1, r2, r3)
            goto L_0x004e
        L_0x0047:
            int r2 = r5.getTitleMarginEnd()
            r5.setTitleMargin(r0, r1, r2, r1)
        L_0x004e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.topbar.TPMaterialToolBar.i0():void");
    }

    private final TextView j0(Toolbar toolbar) {
        List<TextView> l02 = l0(toolbar, toolbar.getSubtitle());
        c cVar = new c();
        if (l02.isEmpty()) {
            return null;
        }
        return (TextView) Collections.max(l02, cVar);
    }

    /* access modifiers changed from: private */
    public static final int k0(View view, View view2) {
        return view.getTop() - view2.getTop();
    }

    private final List<TextView> l0(Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        int childCount = toolbar.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = toolbar.getChildAt(i10);
            if ((childAt instanceof TextView) && TextUtils.equals(((TextView) childAt).getText(), charSequence)) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    private final TextView m0(Toolbar toolbar) {
        List<TextView> l02 = l0(toolbar, toolbar.getTitle());
        d dVar = new d();
        if (l02.isEmpty()) {
            return null;
        }
        return (TextView) Collections.min(l02, dVar);
    }

    /* access modifiers changed from: private */
    public static final int n0(View view, View view2) {
        return view.getTop() - view2.getTop();
    }

    private final void o0() {
        TextView m02 = m0(this);
        if (m02 != null) {
            m02.setGravity(16);
            m02.setMinWidth(getContext().getResources().getDimensionPixelSize(b.f.tpds_all_dp_48));
        }
        TextView j02 = j0(this);
        if (j02 != null) {
            j02.setGravity(16);
            j02.setMinWidth(getContext().getResources().getDimensionPixelSize(b.f.tpds_all_dp_48));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0051, code lost:
        if (r7 == null) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void q0(com.tplink.design.topbar.TPMaterialToolBar r10) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r10, r0)
            int r0 = r10.getChildCount()     // Catch:{ all -> 0x005a }
            r1 = 0
            r2 = r1
        L_0x000b:
            if (r2 >= r0) goto L_0x005a
            android.view.View r3 = r10.getChildAt(r2)     // Catch:{ all -> 0x005a }
            boolean r4 = r3 instanceof androidx.appcompat.widget.ActionMenuView     // Catch:{ all -> 0x005a }
            if (r4 == 0) goto L_0x0057
            r4 = r3
            androidx.appcompat.widget.ActionMenuView r4 = (androidx.appcompat.widget.ActionMenuView) r4     // Catch:{ all -> 0x005a }
            int r4 = r4.getChildCount()     // Catch:{ all -> 0x005a }
            r5 = r1
        L_0x001d:
            if (r5 >= r4) goto L_0x0057
            r6 = r3
            androidx.appcompat.widget.ActionMenuView r6 = (androidx.appcompat.widget.ActionMenuView) r6     // Catch:{ all -> 0x005a }
            android.view.View r6 = r6.getChildAt(r5)     // Catch:{ all -> 0x005a }
            boolean r7 = r6 instanceof androidx.appcompat.view.menu.ActionMenuItemView     // Catch:{ all -> 0x005a }
            if (r7 == 0) goto L_0x0054
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x005a }
            r8 = 26
            java.lang.String r9 = ""
            if (r7 < r8) goto L_0x004a
            r7 = r6
            androidx.appcompat.view.menu.ActionMenuItemView r7 = (androidx.appcompat.view.menu.ActionMenuItemView) r7     // Catch:{ all -> 0x005a }
            java.lang.CharSequence r7 = r7.getTooltipText()     // Catch:{ all -> 0x005a }
            if (r7 != 0) goto L_0x0045
            r7 = r6
            androidx.appcompat.view.menu.ActionMenuItemView r7 = (androidx.appcompat.view.menu.ActionMenuItemView) r7     // Catch:{ all -> 0x005a }
            java.lang.CharSequence r7 = r7.getText()     // Catch:{ all -> 0x005a }
            if (r7 != 0) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r9 = r7
        L_0x0046:
            com.tplink.design.tooltip.c.h(r6, r9)     // Catch:{ all -> 0x005a }
            goto L_0x0054
        L_0x004a:
            r7 = r6
            androidx.appcompat.view.menu.ActionMenuItemView r7 = (androidx.appcompat.view.menu.ActionMenuItemView) r7     // Catch:{ all -> 0x005a }
            java.lang.CharSequence r7 = r7.getText()     // Catch:{ all -> 0x005a }
            if (r7 != 0) goto L_0x0045
            goto L_0x0046
        L_0x0054:
            int r5 = r5 + 1
            goto L_0x001d
        L_0x0057:
            int r2 = r2 + 1
            goto L_0x000b
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.topbar.TPMaterialToolBar.q0(com.tplink.design.topbar.TPMaterialToolBar):void");
    }

    private final void r0() {
        f fVar = this.f46928y2;
        if (fVar != null) {
            if (!fVar.p() || getContext().getResources().getConfiguration().fontScale <= 1.0f) {
                c.h(m0(this), (CharSequence) null);
                TextView m02 = m0(this);
                if (m02 != null) {
                    m02.post(new a(m02, this));
                }
            } else {
                TextView m03 = m0(this);
                CharSequence e10 = this.f46928y2.e();
                if (e10 == null) {
                    e10 = getTitle();
                }
                c.h(m03, e10);
            }
            if (!this.f46928y2.o() || getContext().getResources().getConfiguration().fontScale <= 1.0f) {
                c.h(j0(this), (CharSequence) null);
                TextView j02 = j0(this);
                if (j02 != null) {
                    j02.post(new b(j02, this));
                    return;
                }
                return;
            }
            TextView j03 = j0(this);
            CharSequence b10 = this.f46928y2.b();
            if (b10 == null) {
                b10 = getSubtitle();
            }
            c.h(j03, b10);
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(TextView textView, TPMaterialToolBar tPMaterialToolBar) {
        f0.p(textView, "$titleView");
        f0.p(tPMaterialToolBar, "this$0");
        if (g.r(textView)) {
            TextView m02 = tPMaterialToolBar.m0(tPMaterialToolBar);
            CharSequence e10 = tPMaterialToolBar.f46928y2.e();
            if (e10 == null) {
                e10 = tPMaterialToolBar.getTitle();
            }
            c.h(m02, e10);
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(TextView textView, TPMaterialToolBar tPMaterialToolBar) {
        f0.p(textView, "$subTitleView");
        f0.p(tPMaterialToolBar, "this$0");
        if (g.r(textView)) {
            TextView j02 = tPMaterialToolBar.j0(tPMaterialToolBar);
            CharSequence b10 = tPMaterialToolBar.f46928y2.b();
            if (b10 == null) {
                b10 = tPMaterialToolBar.getSubtitle();
            }
            c.h(j02, b10);
        }
    }

    private final void u0() {
        d g10;
        d g11;
        TextView m02 = m0(this);
        if (!(m02 == null || (g11 = g.g(m02)) == null)) {
            g11.t();
        }
        TextView j02 = j0(this);
        if (j02 != null && (g10 = g.g(j02)) != null) {
            g10.t();
        }
    }

    @NotNull
    public Menu getMenu() {
        Menu menu = super.getMenu();
        p0();
        f0.o(menu, "menu");
        return menu;
    }

    @SuppressLint({"RestrictedApi"})
    public final void p0() {
        if (this.f46928y2.n() && getContext().getResources().getConfiguration().fontScale > 1.0f) {
            post(new e(this));
        }
    }

    public final void setSubTitleZoomToolTipText(@Nullable String str) {
        this.f46928y2.j(str);
        r0();
    }

    public void setSubtitle(@Nullable CharSequence charSequence) {
        super.setSubtitle(charSequence);
        r0();
        u0();
        i0();
    }

    public void setSubtitleTextAppearance(@Nullable Context context, int i10) {
        super.setSubtitleTextAppearance(context, i10);
        f fVar = this.f46928y2;
        f0.m(context);
        fVar.h(context, i10);
        r0();
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        super.setTitle(charSequence);
        r0();
        u0();
        i0();
    }

    public void setTitleTextAppearance(@Nullable Context context, int i10) {
        super.setTitleTextAppearance(context, i10);
        f fVar = this.f46928y2;
        f0.m(context);
        fVar.k(context, i10);
        r0();
    }

    public final void setTitleZoomToolTipText(@Nullable String str) {
        this.f46928y2.m(str);
        r0();
    }
}
