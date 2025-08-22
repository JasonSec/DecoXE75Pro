package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84762a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f84763b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84764c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f84765d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f84766e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f84767f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final fk f84768g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final nk f84769h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f84770i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f84771j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f84772k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f84773l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f84774m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Group f84775n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextField f84776o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f84777p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Button f84778q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final kk f84779r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final kk f84780s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final nk f84781t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPTextView f84782u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPTopBar f84783v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPConstraintCardView f84784w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPSingleLineItemView f84785x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPConstraintCardView f84786y;

    private qk(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull fk fkVar, @NonNull nk nkVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull TPTextField tPTextField6, @NonNull TextView textView, @NonNull Button button, @NonNull kk kkVar, @NonNull kk kkVar2, @NonNull nk nkVar2, @NonNull TPTextView tPTextView, @NonNull TPTopBar tPTopBar, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView4) {
        this.f84762a = constraintLayout;
        this.f84763b = materialCardView;
        this.f84764c = tPTwoLineItemView;
        this.f84765d = tPTextField;
        this.f84766e = tPTextField2;
        this.f84767f = tPTextField3;
        this.f84768g = fkVar;
        this.f84769h = nkVar;
        this.f84770i = tPConstraintCardView;
        this.f84771j = tPSingleLineItemView;
        this.f84772k = tPTextField4;
        this.f84773l = tPTextField5;
        this.f84774m = tPConstraintCardView2;
        this.f84775n = group;
        this.f84776o = tPTextField6;
        this.f84777p = textView;
        this.f84778q = button;
        this.f84779r = kkVar;
        this.f84780s = kkVar2;
        this.f84781t = nkVar2;
        this.f84782u = tPTextView;
        this.f84783v = tPTopBar;
        this.f84784w = tPConstraintCardView3;
        this.f84785x = tPSingleLineItemView2;
        this.f84786y = tPConstraintCardView4;
    }

    @NonNull
    public static qk a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.connection_type_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.connection_type_cv);
        if (materialCardView != null) {
            i10 = R.id.connection_type_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.connection_type_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.dsl_vci_tf;
                TPTextField tPTextField = (TPTextField) d.a(view2, R.id.dsl_vci_tf);
                if (tPTextField != null) {
                    i10 = R.id.dsl_vlan_id_tf;
                    TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.dsl_vlan_id_tf);
                    if (tPTextField2 != null) {
                        i10 = R.id.dsl_vpi_tf;
                        TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.dsl_vpi_tf);
                        if (tPTextField3 != null) {
                            i10 = R.id.dslite_content_layout;
                            View a10 = d.a(view2, R.id.dslite_content_layout);
                            if (a10 != null) {
                                fk a11 = fk.a(a10);
                                i10 = R.id.ipoa_content_layout;
                                View a12 = d.a(view2, R.id.ipoa_content_layout);
                                if (a12 != null) {
                                    nk a13 = nk.a(a12);
                                    i10 = R.id.mer_enable_cv;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.mer_enable_cv);
                                    if (tPConstraintCardView != null) {
                                        i10 = R.id.mer_enable_item;
                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.mer_enable_item);
                                        if (tPSingleLineItemView != null) {
                                            i10 = R.id.mer_password_tf;
                                            TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.mer_password_tf);
                                            if (tPTextField4 != null) {
                                                i10 = R.id.mer_username_tf;
                                                TPTextField tPTextField5 = (TPTextField) d.a(view2, R.id.mer_username_tf);
                                                if (tPTextField5 != null) {
                                                    i10 = R.id.mtu_size_cv;
                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.mtu_size_cv);
                                                    if (tPConstraintCardView2 != null) {
                                                        i10 = R.id.mtu_size_group;
                                                        Group group = (Group) d.a(view2, R.id.mtu_size_group);
                                                        if (group != null) {
                                                            i10 = R.id.mtu_size_tf;
                                                            TPTextField tPTextField6 = (TPTextField) d.a(view2, R.id.mtu_size_tf);
                                                            if (tPTextField6 != null) {
                                                                i10 = R.id.mtu_size_tip;
                                                                TextView textView = (TextView) d.a(view2, R.id.mtu_size_tip);
                                                                if (textView != null) {
                                                                    i10 = R.id.next_btn;
                                                                    Button button = (Button) d.a(view2, R.id.next_btn);
                                                                    if (button != null) {
                                                                        i10 = R.id.pppoa_content_layout;
                                                                        View a14 = d.a(view2, R.id.pppoa_content_layout);
                                                                        if (a14 != null) {
                                                                            kk a15 = kk.a(a14);
                                                                            i10 = R.id.pppoe_content_layout;
                                                                            View a16 = d.a(view2, R.id.pppoe_content_layout);
                                                                            if (a16 != null) {
                                                                                kk a17 = kk.a(a16);
                                                                                i10 = R.id.static_content_layout;
                                                                                View a18 = d.a(view2, R.id.static_content_layout);
                                                                                if (a18 != null) {
                                                                                    nk a19 = nk.a(a18);
                                                                                    i10 = R.id.title_tv;
                                                                                    TPTextView tPTextView = (TPTextView) d.a(view2, R.id.title_tv);
                                                                                    if (tPTextView != null) {
                                                                                        i10 = R.id.topBar;
                                                                                        TPTopBar tPTopBar = (TPTopBar) d.a(view2, R.id.topBar);
                                                                                        if (tPTopBar != null) {
                                                                                            i10 = R.id.vlan_cv;
                                                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.vlan_cv);
                                                                                            if (tPConstraintCardView3 != null) {
                                                                                                i10 = R.id.vlan_item;
                                                                                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.vlan_item);
                                                                                                if (tPSingleLineItemView2 != null) {
                                                                                                    i10 = R.id.vpi_vci_cv;
                                                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.vpi_vci_cv);
                                                                                                    if (tPConstraintCardView4 != null) {
                                                                                                        return new qk((ConstraintLayout) view2, materialCardView, tPTwoLineItemView, tPTextField, tPTextField2, tPTextField3, a11, a13, tPConstraintCardView, tPSingleLineItemView, tPTextField4, tPTextField5, tPConstraintCardView2, group, tPTextField6, textView, button, a15, a17, a19, tPTextView, tPTopBar, tPConstraintCardView3, tPSingleLineItemView2, tPConstraintCardView4);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static qk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_wan_setting_dsl, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84762a;
    }
}
