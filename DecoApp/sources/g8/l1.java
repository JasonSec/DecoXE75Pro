package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class l1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47396a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f47397b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final j1 f47398c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47399d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final j1 f47400e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47401f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f47402g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f47403h;

    private l1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull j1 j1Var, @NonNull TextView textView, @NonNull j1 j1Var2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView) {
        this.f47396a = constraintLayout;
        this.f47397b = button;
        this.f47398c = j1Var;
        this.f47399d = textView;
        this.f47400e = j1Var2;
        this.f47401f = textView2;
        this.f47402g = textView3;
        this.f47403h = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekdays_cv;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0022, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekends_cv;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.l1 a(@androidx.annotation.NonNull android.view.View r11) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.done_btn
            android.view.View r1 = t1.d.a(r11, r0)
            r4 = r1
            android.widget.Button r4 = (android.widget.Button) r4
            if (r4 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekdays_cv
            android.view.View r1 = t1.d.a(r11, r0)
            if (r1 == 0) goto L_0x0059
            g8.j1 r5 = g8.j1.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekdays_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekends_cv
            android.view.View r1 = t1.d.a(r11, r0)
            if (r1 == 0) goto L_0x0059
            g8.j1 r7 = g8.j1.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekends_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.workday_edit_tips
            android.view.View r1 = t1.d.a(r11, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.workday_title_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r10 = r1
            com.tplink.design.text.TPTextView r10 = (com.tplink.design.text.TPTextView) r10
            if (r10 == 0) goto L_0x0059
            g8.l1 r0 = new g8.l1
            r3 = r11
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L_0x0059:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.l1.a(android.view.View):g8.l1");
    }

    @NonNull
    public static l1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.mp_hs_sheet_parent_control_homecare_workday_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47396a;
    }
}
