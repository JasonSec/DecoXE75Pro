package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class f0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51405a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51406b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f51407c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f51408d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f51409e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f51410f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f51411g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialCardView f51412h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f51413i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f51414j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialCardView f51415k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f51416l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPListSectionView f51417m;

    private f0(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull MaterialCardView materialCardView, @NonNull TPListSectionView tPListSectionView, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull RecyclerView recyclerView, @NonNull MaterialCardView materialCardView3, @NonNull TPTextField tPTextField, @NonNull TextView textView2, @NonNull MaterialCardView materialCardView4, @NonNull TPTextField tPTextField2, @NonNull TPListSectionView tPListSectionView2) {
        this.f51405a = linearLayout;
        this.f51406b = textView;
        this.f51407c = materialCardView;
        this.f51408d = tPListSectionView;
        this.f51409e = materialCardView2;
        this.f51410f = tPTwoLineItemView;
        this.f51411g = recyclerView;
        this.f51412h = materialCardView3;
        this.f51413i = tPTextField;
        this.f51414j = textView2;
        this.f51415k = materialCardView4;
        this.f51416l = tPTextField2;
        this.f51417m = tPListSectionView2;
    }

    @NonNull
    public static f0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0358c.manager_tip_tv;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.C0358c.select_any_sensor_cv;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view2, i10);
            if (materialCardView != null) {
                i10 = c.C0358c.select_any_sensor_tv;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, i10);
                if (tPListSectionView != null) {
                    i10 = c.C0358c.sensor_list_cv;
                    MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, i10);
                    if (materialCardView2 != null) {
                        i10 = c.C0358c.sensor_list_item;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                        if (tPTwoLineItemView != null) {
                            i10 = c.C0358c.sensor_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                            if (recyclerView != null) {
                                i10 = c.C0358c.temperature_below_cv;
                                MaterialCardView materialCardView3 = (MaterialCardView) d.a(view2, i10);
                                if (materialCardView3 != null) {
                                    i10 = c.C0358c.temperature_below_edit_tv;
                                    TPTextField tPTextField = (TPTextField) d.a(view2, i10);
                                    if (tPTextField != null) {
                                        i10 = c.C0358c.temperature_limit_tv;
                                        TextView textView2 = (TextView) d.a(view2, i10);
                                        if (textView2 != null) {
                                            i10 = c.C0358c.temperature_over_cv;
                                            MaterialCardView materialCardView4 = (MaterialCardView) d.a(view2, i10);
                                            if (materialCardView4 != null) {
                                                i10 = c.C0358c.temperature_over_edit_tv;
                                                TPTextField tPTextField2 = (TPTextField) d.a(view2, i10);
                                                if (tPTextField2 != null) {
                                                    i10 = c.C0358c.temperature_tv;
                                                    TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, i10);
                                                    if (tPListSectionView2 != null) {
                                                        return new f0((LinearLayout) view2, textView, materialCardView, tPListSectionView, materialCardView2, tPTwoLineItemView, recyclerView, materialCardView3, tPTextField, textView2, materialCardView4, tPTextField2, tPListSectionView2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_trigger_sensor_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51405a;
    }
}
