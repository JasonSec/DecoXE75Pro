package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84296a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84297b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84298c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84299d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f84300e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f84301f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f84302g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84303h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f84304i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialDivider f84305j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f84306k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f84307l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f84308m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Barrier f84309n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ek f84310o;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView2, @NonNull TPTextField tPTextField, @NonNull MaterialDivider materialDivider, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTextField tPTextField2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull Barrier barrier, @NonNull ek ekVar) {
        this.f84296a = constraintLayout;
        this.f84297b = tPConstraintCardView;
        this.f84298c = tPTwoLineItemView;
        this.f84299d = textView;
        this.f84300e = tPConstraintCardView2;
        this.f84301f = tPConstraintCardView3;
        this.f84302g = tPSingleLineItemView;
        this.f84303h = textView2;
        this.f84304i = tPTextField;
        this.f84305j = materialDivider;
        this.f84306k = tPTwoLineItemView2;
        this.f84307l = tPTextField2;
        this.f84308m = tPTwoLineItemView3;
        this.f84309n = barrier;
        this.f84310o = ekVar;
    }

    @NonNull
    public static p a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.advanced_iptv_mode_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.advanced_iptv_mode_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.advanced_iptv_mode_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.advanced_iptv_mode_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.advanced_iptv_remote_tip_tv;
                TextView textView = (TextView) d.a(view2, R.id.advanced_iptv_remote_tip_tv);
                if (textView != null) {
                    i10 = R.id.advanced_iptv_setting_detail_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.advanced_iptv_setting_detail_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.advanced_iptv_setting_enable_card;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.advanced_iptv_setting_enable_card);
                        if (tPConstraintCardView3 != null) {
                            i10 = R.id.advanced_iptv_setting_enable_item;
                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.advanced_iptv_setting_enable_item);
                            if (tPSingleLineItemView != null) {
                                i10 = R.id.advanced_iptv_setting_tip_tv;
                                TextView textView2 = (TextView) d.a(view2, R.id.advanced_iptv_setting_tip_tv);
                                if (textView2 != null) {
                                    i10 = R.id.advanced_iptv_vlan_id_custom_edit;
                                    TPTextField tPTextField = (TPTextField) d.a(view2, R.id.advanced_iptv_vlan_id_custom_edit);
                                    if (tPTextField != null) {
                                        i10 = R.id.advanced_iptv_vlan_id_divider;
                                        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.advanced_iptv_vlan_id_divider);
                                        if (materialDivider != null) {
                                            i10 = R.id.advanced_iptv_vlan_id_item;
                                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.advanced_iptv_vlan_id_item);
                                            if (tPTwoLineItemView2 != null) {
                                                i10 = R.id.advanced_iptv_vlan_priority_custom_edit;
                                                TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.advanced_iptv_vlan_priority_custom_edit);
                                                if (tPTextField2 != null) {
                                                    i10 = R.id.advanced_iptv_vlan_priority_item;
                                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.advanced_iptv_vlan_priority_item);
                                                    if (tPTwoLineItemView3 != null) {
                                                        i10 = R.id.advanced_vlan_id_barrier;
                                                        Barrier barrier = (Barrier) d.a(view2, R.id.advanced_vlan_id_barrier);
                                                        if (barrier != null) {
                                                            i10 = R.id.manager_tip_layout;
                                                            View a10 = d.a(view2, R.id.manager_tip_layout);
                                                            if (a10 != null) {
                                                                return new p((ConstraintLayout) view2, tPConstraintCardView, tPTwoLineItemView, textView, tPConstraintCardView2, tPConstraintCardView3, tPSingleLineItemView, textView2, tPTextField, materialDivider, tPTwoLineItemView2, tPTextField2, tPTwoLineItemView3, barrier, ek.a(a10));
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
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_iptv_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84296a;
    }
}
