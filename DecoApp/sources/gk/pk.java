package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84471a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84472b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f84473c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f84474d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialDivider f84475e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f84476f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f84477g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f84478h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialDivider f84479i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextField f84480j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f84481k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f84482l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f84483m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f84484n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final MaterialDivider f84485o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextField f84486p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f84487q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPSingleLineItemView f84488r;

    private pk(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull MaterialDivider materialDivider, @NonNull TPTextField tPTextField, @NonNull MaterialDivider materialDivider2, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialDivider materialDivider3, @NonNull TPTextField tPTextField3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull MaterialDivider materialDivider4, @NonNull TPTextField tPTextField4, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f84471a = nestedScrollView;
        this.f84472b = textView;
        this.f84473c = materialDivider;
        this.f84474d = tPTextField;
        this.f84475e = materialDivider2;
        this.f84476f = tPTextField2;
        this.f84477g = tPConstraintCardView;
        this.f84478h = tPSingleLineItemView;
        this.f84479i = materialDivider3;
        this.f84480j = tPTextField3;
        this.f84481k = tPTwoLineItemView;
        this.f84482l = tPTwoLineItemView2;
        this.f84483m = tPTwoLineItemView3;
        this.f84484n = tPConstraintCardView2;
        this.f84485o = materialDivider4;
        this.f84486p = tPTextField4;
        this.f84487q = tPConstraintCardView3;
        this.f84488r = tPSingleLineItemView2;
    }

    @NonNull
    public static pk a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.iptv_port_note_tv;
        TextView textView = (TextView) d.a(view2, R.id.iptv_port_note_tv);
        if (textView != null) {
            i10 = R.id.iptv_vlan_id_divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.iptv_vlan_id_divider);
            if (materialDivider != null) {
                i10 = R.id.iptv_vlan_id_tf;
                TPTextField tPTextField = (TPTextField) d.a(view2, R.id.iptv_vlan_id_tf);
                if (tPTextField != null) {
                    i10 = R.id.iptv_vlan_priority_divider;
                    MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.iptv_vlan_priority_divider);
                    if (materialDivider2 != null) {
                        i10 = R.id.iptv_vlan_priority_tf;
                        TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.iptv_vlan_priority_tf);
                        if (tPTextField2 != null) {
                            i10 = R.id.iptv_vlan_setting_cv;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.iptv_vlan_setting_cv);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.iptv_vlan_tag_item;
                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.iptv_vlan_tag_item);
                                if (tPSingleLineItemView != null) {
                                    i10 = R.id.vlan_id_divider;
                                    MaterialDivider materialDivider3 = (MaterialDivider) d.a(view2, R.id.vlan_id_divider);
                                    if (materialDivider3 != null) {
                                        i10 = R.id.vlan_id_tf;
                                        TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.vlan_id_tf);
                                        if (tPTextField3 != null) {
                                            i10 = R.id.vlan_port_1;
                                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.vlan_port_1);
                                            if (tPTwoLineItemView != null) {
                                                i10 = R.id.vlan_port_2;
                                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.vlan_port_2);
                                                if (tPTwoLineItemView2 != null) {
                                                    i10 = R.id.vlan_port_3;
                                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.vlan_port_3);
                                                    if (tPTwoLineItemView3 != null) {
                                                        i10 = R.id.vlan_port_cv;
                                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.vlan_port_cv);
                                                        if (tPConstraintCardView2 != null) {
                                                            i10 = R.id.vlan_priority_divider;
                                                            MaterialDivider materialDivider4 = (MaterialDivider) d.a(view2, R.id.vlan_priority_divider);
                                                            if (materialDivider4 != null) {
                                                                i10 = R.id.vlan_priority_tf;
                                                                TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.vlan_priority_tf);
                                                                if (tPTextField4 != null) {
                                                                    i10 = R.id.vlan_setting_cv;
                                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.vlan_setting_cv);
                                                                    if (tPConstraintCardView3 != null) {
                                                                        i10 = R.id.vlan_tag_item;
                                                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.vlan_tag_item);
                                                                        if (tPSingleLineItemView2 != null) {
                                                                            return new pk((NestedScrollView) view2, textView, materialDivider, tPTextField, materialDivider2, tPTextField2, tPConstraintCardView, tPSingleLineItemView, materialDivider3, tPTextField3, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPConstraintCardView2, materialDivider4, tPTextField4, tPConstraintCardView3, tPSingleLineItemView2);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_vlan_v3, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84471a;
    }
}
