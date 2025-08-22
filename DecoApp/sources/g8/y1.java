package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.text.TPTextField;
import t1.c;

public final class y1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f47741a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPWheelView f47742b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final View f47743c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f47744d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPListSectionView f47745e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f47746f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f47747g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f47748h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f47749i;

    private y1(@NonNull NestedScrollView nestedScrollView, @NonNull TPWheelView tPWheelView, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TextView textView) {
        this.f47741a = nestedScrollView;
        this.f47742b = tPWheelView;
        this.f47743c = view;
        this.f47744d = recyclerView;
        this.f47745e = tPListSectionView;
        this.f47746f = tPConstraintCardView;
        this.f47747g = tPSingleLineItemView;
        this.f47748h = tPTextField;
        this.f47749i = textView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.anchor_view;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.y1 a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.age_picker
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            com.tplink.design.picker.TPWheelView r4 = (com.tplink.design.picker.TPWheelView) r4
            if (r4 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.anchor_view
            android.view.View r5 = t1.d.a(r12, r0)
            if (r5 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.avatar_rv
            android.view.View r1 = t1.d.a(r12, r0)
            r6 = r1
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.avatar_title
            android.view.View r1 = t1.d.a(r12, r0)
            r7 = r1
            com.tplink.design.list.TPListSectionView r7 = (com.tplink.design.list.TPListSectionView) r7
            if (r7 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.name_item_cv
            android.view.View r1 = t1.d.a(r12, r0)
            r8 = r1
            com.tplink.design.card.TPConstraintCardView r8 = (com.tplink.design.card.TPConstraintCardView) r8
            if (r8 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_age_item
            android.view.View r1 = t1.d.a(r12, r0)
            r9 = r1
            com.tplink.design.list.TPSingleLineItemView r9 = (com.tplink.design.list.TPSingleLineItemView) r9
            if (r9 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_name_text_file
            android.view.View r1 = t1.d.a(r12, r0)
            r10 = r1
            com.tplink.design.text.TPTextField r10 = (com.tplink.design.text.TPTextField) r10
            if (r10 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.tips_tv
            android.view.View r1 = t1.d.a(r12, r0)
            r11 = r1
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x005f
            g8.y1 r0 = new g8.y1
            r3 = r12
            androidx.core.widget.NestedScrollView r3 = (androidx.core.widget.NestedScrollView) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L_0x005f:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.y1.a(android.view.View):g8.y1");
    }

    @NonNull
    public static y1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_profile_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f47741a;
    }
}
