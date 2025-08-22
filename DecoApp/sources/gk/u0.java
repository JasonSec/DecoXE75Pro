package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85588a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f85589b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f85590c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85591d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f85592e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f85593f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f85594g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f85595h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f85596i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f85597j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f85598k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f85599l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f85600m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextField f85601n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f85602o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ek f85603p;

    private u0(@NonNull LinearLayout linearLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Group group, @NonNull Group group2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull Group group3, @NonNull TextView textView, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull ek ekVar) {
        this.f85588a = linearLayout;
        this.f85589b = tPTwoLineItemView;
        this.f85590c = tPTextField;
        this.f85591d = tPConstraintCardView;
        this.f85592e = tPSingleLineItemView;
        this.f85593f = group;
        this.f85594g = group2;
        this.f85595h = tPConstraintCardView2;
        this.f85596i = tPSingleLineItemView2;
        this.f85597j = group3;
        this.f85598k = textView;
        this.f85599l = tPTextField2;
        this.f85600m = tPTextField3;
        this.f85601n = tPTextField4;
        this.f85602o = tPTwoLineItemView2;
        this.f85603p = ekVar;
    }

    @NonNull
    public static u0 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.cell_band_nr_iv;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.cell_band_nr_iv);
        if (tPTwoLineItemView != null) {
            i10 = R.id.cell_earfcn_et;
            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.cell_earfcn_et);
            if (tPTextField != null) {
                i10 = R.id.cell_lock_lte_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.cell_lock_lte_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.cell_lock_lte_enable;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.cell_lock_lte_enable);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.cell_lock_lte_info_group;
                        Group group = (Group) d.a(view2, R.id.cell_lock_lte_info_group);
                        if (group != null) {
                            i10 = R.id.cell_lock_nr_band_group;
                            Group group2 = (Group) d.a(view2, R.id.cell_lock_nr_band_group);
                            if (group2 != null) {
                                i10 = R.id.cell_lock_nr_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.cell_lock_nr_card);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.cell_lock_nr_enable;
                                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.cell_lock_nr_enable);
                                    if (tPSingleLineItemView2 != null) {
                                        i10 = R.id.cell_lock_nr_info_group;
                                        Group group3 = (Group) d.a(view2, R.id.cell_lock_nr_info_group);
                                        if (group3 != null) {
                                            i10 = R.id.cell_lock_warning_tv;
                                            TextView textView = (TextView) d.a(view2, R.id.cell_lock_warning_tv);
                                            if (textView != null) {
                                                i10 = R.id.cell_nrarfcn_et;
                                                TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.cell_nrarfcn_et);
                                                if (tPTextField2 != null) {
                                                    i10 = R.id.cell_pci_lte_et;
                                                    TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.cell_pci_lte_et);
                                                    if (tPTextField3 != null) {
                                                        i10 = R.id.cell_pci_nr_et;
                                                        TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.cell_pci_nr_et);
                                                        if (tPTextField4 != null) {
                                                            i10 = R.id.cell_scs_nr_iv;
                                                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.cell_scs_nr_iv);
                                                            if (tPTwoLineItemView2 != null) {
                                                                i10 = R.id.manager_tip_layout;
                                                                View a10 = d.a(view2, R.id.manager_tip_layout);
                                                                if (a10 != null) {
                                                                    return new u0((LinearLayout) view2, tPTwoLineItemView, tPTextField, tPConstraintCardView, tPSingleLineItemView, group, group2, tPConstraintCardView2, tPSingleLineItemView2, group3, textView, tPTextField2, tPTextField3, tPTextField4, tPTwoLineItemView2, ek.a(a10));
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
    public static u0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_cell_lock, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85588a;
    }
}
