package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81137a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f81138b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81139c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81140d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f81141e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f81142f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f81143g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f81144h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f81145i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f81146j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPListSectionView f81147k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f81148l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f81149m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPListSectionView f81150n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextField f81151o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextField f81152p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTextField f81153q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTextField f81154r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final NestedScrollView f81155s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f81156t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPTextField f81157u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPConstraintCardView f81158v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPConstraintCardView f81159w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPConstraintCardView f81160x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPConstraintCardView f81161y;

    private cu(@NonNull NestedScrollView nestedScrollView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull Button button, @NonNull TPTextField tPTextField5, @NonNull TPTextField tPTextField6, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPListSectionView tPListSectionView, @NonNull TPTextField tPTextField7, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPListSectionView tPListSectionView2, @NonNull TPTextField tPTextField8, @NonNull TPTextField tPTextField9, @NonNull TPTextField tPTextField10, @NonNull TPTextField tPTextField11, @NonNull NestedScrollView nestedScrollView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField12, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPConstraintCardView tPConstraintCardView5) {
        this.f81137a = nestedScrollView;
        this.f81138b = tPTextField;
        this.f81139c = tPTextField2;
        this.f81140d = tPTextField3;
        this.f81141e = tPTextField4;
        this.f81142f = button;
        this.f81143g = tPTextField5;
        this.f81144h = tPTextField6;
        this.f81145i = tPSingleLineItemView;
        this.f81146j = tPSingleLineItemView2;
        this.f81147k = tPListSectionView;
        this.f81148l = tPTextField7;
        this.f81149m = tPSingleLineItemView3;
        this.f81150n = tPListSectionView2;
        this.f81151o = tPTextField8;
        this.f81152p = tPTextField9;
        this.f81153q = tPTextField10;
        this.f81154r = tPTextField11;
        this.f81155s = nestedScrollView2;
        this.f81156t = tPConstraintCardView;
        this.f81157u = tPTextField12;
        this.f81158v = tPConstraintCardView2;
        this.f81159w = tPConstraintCardView3;
        this.f81160x = tPConstraintCardView4;
        this.f81161y = tPConstraintCardView5;
    }

    @NonNull
    public static cu a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.address_tf;
        TPTextField tPTextField = (TPTextField) d.a(view2, R.id.address_tf);
        if (tPTextField != null) {
            i10 = R.id.allowed_ips_tf;
            TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.allowed_ips_tf);
            if (tPTextField2 != null) {
                i10 = R.id.dns_server_1_tf;
                TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.dns_server_1_tf);
                if (tPTextField3 != null) {
                    i10 = R.id.dns_server_2_tf;
                    TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.dns_server_2_tf);
                    if (tPTextField4 != null) {
                        i10 = R.id.edit_server_delete_btn;
                        Button button = (Button) d.a(view2, R.id.edit_server_delete_btn);
                        if (button != null) {
                            i10 = R.id.endpoint_address_tf;
                            TPTextField tPTextField5 = (TPTextField) d.a(view2, R.id.endpoint_address_tf);
                            if (tPTextField5 != null) {
                                i10 = R.id.endpoint_port_tf;
                                TPTextField tPTextField6 = (TPTextField) d.a(view2, R.id.endpoint_port_tf);
                                if (tPTextField6 != null) {
                                    i10 = R.id.function_import;
                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.function_import);
                                    if (tPSingleLineItemView != null) {
                                        i10 = R.id.function_ocr;
                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.function_ocr);
                                        if (tPSingleLineItemView2 != null) {
                                            i10 = R.id.interface_section;
                                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.interface_section);
                                            if (tPListSectionView != null) {
                                                i10 = R.id.mtu_size_tf;
                                                TPTextField tPTextField7 = (TPTextField) d.a(view2, R.id.mtu_size_tf);
                                                if (tPTextField7 != null) {
                                                    i10 = R.id.nat_switch;
                                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.nat_switch);
                                                    if (tPSingleLineItemView3 != null) {
                                                        i10 = R.id.peer_section;
                                                        TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.peer_section);
                                                        if (tPListSectionView2 != null) {
                                                            i10 = R.id.persistent_keep_alive_tf;
                                                            TPTextField tPTextField8 = (TPTextField) d.a(view2, R.id.persistent_keep_alive_tf);
                                                            if (tPTextField8 != null) {
                                                                i10 = R.id.pre_shared_key_tf;
                                                                TPTextField tPTextField9 = (TPTextField) d.a(view2, R.id.pre_shared_key_tf);
                                                                if (tPTextField9 != null) {
                                                                    i10 = R.id.private_key_tf;
                                                                    TPTextField tPTextField10 = (TPTextField) d.a(view2, R.id.private_key_tf);
                                                                    if (tPTextField10 != null) {
                                                                        i10 = R.id.public_key_tf;
                                                                        TPTextField tPTextField11 = (TPTextField) d.a(view2, R.id.public_key_tf);
                                                                        if (tPTextField11 != null) {
                                                                            NestedScrollView nestedScrollView = (NestedScrollView) view2;
                                                                            i10 = R.id.server_description_card;
                                                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.server_description_card);
                                                                            if (tPConstraintCardView != null) {
                                                                                i10 = R.id.server_description_tf;
                                                                                TPTextField tPTextField12 = (TPTextField) d.a(view2, R.id.server_description_tf);
                                                                                if (tPTextField12 != null) {
                                                                                    i10 = R.id.server_function_card;
                                                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.server_function_card);
                                                                                    if (tPConstraintCardView2 != null) {
                                                                                        i10 = R.id.server_interface_card;
                                                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.server_interface_card);
                                                                                        if (tPConstraintCardView3 != null) {
                                                                                            i10 = R.id.server_nat_card;
                                                                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.server_nat_card);
                                                                                            if (tPConstraintCardView4 != null) {
                                                                                                i10 = R.id.server_peer_card;
                                                                                                TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.server_peer_card);
                                                                                                if (tPConstraintCardView5 != null) {
                                                                                                    return new cu(nestedScrollView, tPTextField, tPTextField2, tPTextField3, tPTextField4, button, tPTextField5, tPTextField6, tPSingleLineItemView, tPSingleLineItemView2, tPListSectionView, tPTextField7, tPSingleLineItemView3, tPListSectionView2, tPTextField8, tPTextField9, tPTextField10, tPTextField11, nestedScrollView, tPConstraintCardView, tPTextField12, tPConstraintCardView2, tPConstraintCardView3, tPConstraintCardView4, tPConstraintCardView5);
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
    public static cu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wire_guard_vpn, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81137a;
    }
}
