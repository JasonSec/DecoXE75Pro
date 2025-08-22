package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47631a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f47632b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47633c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47634d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final SlideTimePickerView f47635e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f47636f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialCardView f47637g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f47638h;

    private u(@NonNull LinearLayout linearLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull SlideTimePickerView slideTimePickerView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull MaterialCardView materialCardView, @NonNull g gVar) {
        this.f47631a = linearLayout;
        this.f47632b = tPUnderlineButton;
        this.f47633c = tPSingleLineItemView;
        this.f47634d = textView;
        this.f47635e = slideTimePickerView;
        this.f47636f = tPSingleLineItemView2;
        this.f47637g = materialCardView;
        this.f47638h = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0042, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.u a(@androidx.annotation.NonNull android.view.View r11) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.deselect_all_btn
            android.view.View r1 = t1.d.a(r11, r0)
            r4 = r1
            com.tplink.design.button.TPUnderlineButton r4 = (com.tplink.design.button.TPUnderlineButton) r4
            if (r4 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.item_sync
            android.view.View r1 = t1.d.a(r11, r0)
            r5 = r1
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.off_time_tip_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.slide_time_picker_view
            android.view.View r1 = t1.d.a(r11, r0)
            r7 = r1
            com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView r7 = (com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView) r7
            if (r7 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.switch_item
            android.view.View r1 = t1.d.a(r11, r0)
            r8 = r1
            com.tplink.design.list.TPSingleLineItemView r8 = (com.tplink.design.list.TPSingleLineItemView) r8
            if (r8 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.sync_cv
            android.view.View r1 = t1.d.a(r11, r0)
            r9 = r1
            com.google.android.material.card.MaterialCardView r9 = (com.google.android.material.card.MaterialCardView) r9
            if (r9 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r11, r0)
            if (r1 == 0) goto L_0x0058
            a7.g r10 = a7.g.a(r1)
            g8.u r0 = new g8.u
            r3 = r11
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L_0x0058:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.u.a(android.view.View):g8.u");
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_offtime_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47631a;
    }
}
