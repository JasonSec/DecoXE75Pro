package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class e9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81577a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81578b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewStub f81579c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81580d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81581e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f81582f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f81583g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f81584h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f81585i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialCardView f81586j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f81587k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f81588l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ViewStub f81589m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ViewStub f81590n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextField f81591o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f81592p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final MaterialCardView f81593q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f81594r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final Group f81595s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTextField f81596t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ek f81597u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPTextField f81598v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTwoLineItemView f81599w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPSingleLineItemView f81600x;

    private e9(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ViewStub viewStub, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull MaterialCardView materialCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull ViewStub viewStub2, @NonNull ViewStub viewStub3, @NonNull TPTextField tPTextField2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull MaterialCardView materialCardView2, @NonNull TextView textView2, @NonNull Group group2, @NonNull TPTextField tPTextField3, @NonNull ek ekVar, @NonNull TPTextField tPTextField4, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f81577a = constraintLayout;
        this.f81578b = tPConstraintCardView;
        this.f81579c = viewStub;
        this.f81580d = tPTextField;
        this.f81581e = textView;
        this.f81582f = tPTextViewDrawable;
        this.f81583g = tPTextViewDrawable2;
        this.f81584h = tPTextViewDrawable3;
        this.f81585i = tPTwoLineItemView;
        this.f81586j = materialCardView;
        this.f81587k = tPConstraintCardView2;
        this.f81588l = group;
        this.f81589m = viewStub2;
        this.f81590n = viewStub3;
        this.f81591o = tPTextField2;
        this.f81592p = tPTwoLineItemView2;
        this.f81593q = materialCardView2;
        this.f81594r = textView2;
        this.f81595s = group2;
        this.f81596t = tPTextField3;
        this.f81597u = ekVar;
        this.f81598v = tPTextField4;
        this.f81599w = tPTwoLineItemView3;
        this.f81600x = tPSingleLineItemView;
    }

    @NonNull
    public static e9 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.ddns_advance_info_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.ddns_advance_info_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.ddns_ap_changed;
            ViewStub viewStub = (ViewStub) d.a(view2, R.id.ddns_ap_changed);
            if (viewStub != null) {
                i10 = R.id.ddns_domain_name;
                TPTextField tPTextField = (TPTextField) d.a(view2, R.id.ddns_domain_name);
                if (tPTextField != null) {
                    i10 = R.id.ddns_domain_name_tip1;
                    TextView textView = (TextView) d.a(view2, R.id.ddns_domain_name_tip1);
                    if (textView != null) {
                        i10 = R.id.ddns_domain_name_tip2;
                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.ddns_domain_name_tip2);
                        if (tPTextViewDrawable != null) {
                            i10 = R.id.ddns_domain_name_tip3;
                            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.ddns_domain_name_tip3);
                            if (tPTextViewDrawable2 != null) {
                                i10 = R.id.ddns_domain_name_tip4;
                                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, R.id.ddns_domain_name_tip4);
                                if (tPTextViewDrawable3 != null) {
                                    i10 = R.id.ddns_enable_switch;
                                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.ddns_enable_switch);
                                    if (tPTwoLineItemView != null) {
                                        i10 = R.id.ddns_enable_switch_card;
                                        MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.ddns_enable_switch_card);
                                        if (materialCardView != null) {
                                            i10 = R.id.ddns_info_card;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.ddns_info_card);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.ddns_info_group;
                                                Group group = (Group) d.a(view2, R.id.ddns_info_group);
                                                if (group != null) {
                                                    i10 = R.id.ddns_list_empty;
                                                    ViewStub viewStub2 = (ViewStub) d.a(view2, R.id.ddns_list_empty);
                                                    if (viewStub2 != null) {
                                                        i10 = R.id.ddns_list_offline;
                                                        ViewStub viewStub3 = (ViewStub) d.a(view2, R.id.ddns_list_offline);
                                                        if (viewStub3 != null) {
                                                            i10 = R.id.ddns_password;
                                                            TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.ddns_password);
                                                            if (tPTextField2 != null) {
                                                                i10 = R.id.ddns_service_provider;
                                                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.ddns_service_provider);
                                                                if (tPTwoLineItemView2 != null) {
                                                                    i10 = R.id.ddns_service_provider_card;
                                                                    MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, R.id.ddns_service_provider_card);
                                                                    if (materialCardView2 != null) {
                                                                        i10 = R.id.ddns_switch_tip;
                                                                        TextView textView2 = (TextView) d.a(view2, R.id.ddns_switch_tip);
                                                                        if (textView2 != null) {
                                                                            i10 = R.id.ddns_tips_group;
                                                                            Group group2 = (Group) d.a(view2, R.id.ddns_tips_group);
                                                                            if (group2 != null) {
                                                                                i10 = R.id.ddns_username;
                                                                                TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.ddns_username);
                                                                                if (tPTextField3 != null) {
                                                                                    i10 = R.id.manager_tip_layout;
                                                                                    View a10 = d.a(view2, R.id.manager_tip_layout);
                                                                                    if (a10 != null) {
                                                                                        ek a11 = ek.a(a10);
                                                                                        i10 = R.id.tp_ddns_domain_name_et;
                                                                                        TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.tp_ddns_domain_name_et);
                                                                                        if (tPTextField4 != null) {
                                                                                            i10 = R.id.update_interval_setting;
                                                                                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.update_interval_setting);
                                                                                            if (tPTwoLineItemView3 != null) {
                                                                                                i10 = R.id.wan_ip_bind_enable_switch;
                                                                                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.wan_ip_bind_enable_switch);
                                                                                                if (tPSingleLineItemView != null) {
                                                                                                    return new e9((ConstraintLayout) view2, tPConstraintCardView, viewStub, tPTextField, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTwoLineItemView, materialCardView, tPConstraintCardView2, group, viewStub2, viewStub3, tPTextField2, tPTwoLineItemView2, materialCardView2, textView2, group2, tPTextField3, a11, tPTextField4, tPTwoLineItemView3, tPSingleLineItemView);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_ddns_v3, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81577a;
    }
}
