package gk;

import a7.g;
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
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ce implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81025a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f81026b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81027c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f81028d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f81029e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81030f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f81031g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f81032h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f81033i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialDivider f81034j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f81035k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f81036l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f81037m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPSingleLineItemView f81038n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPSingleLineItemView f81039o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPListSectionView f81040p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ek f81041q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final g f81042r;

    private ce(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull TPTextField tPTextField, @NonNull MaterialDivider materialDivider, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTextField tPTextField2, @NonNull MaterialDivider materialDivider2, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPListSectionView tPListSectionView, @NonNull ek ekVar, @NonNull g gVar) {
        this.f81025a = constraintLayout;
        this.f81026b = barrier;
        this.f81027c = tPTextField;
        this.f81028d = materialDivider;
        this.f81029e = tPTwoLineItemView;
        this.f81030f = textView;
        this.f81031g = tPConstraintCardView;
        this.f81032h = tPTwoLineItemView2;
        this.f81033i = tPTextField2;
        this.f81034j = materialDivider2;
        this.f81035k = textView2;
        this.f81036l = tPConstraintCardView2;
        this.f81037m = tPConstraintCardView3;
        this.f81038n = tPSingleLineItemView;
        this.f81039o = tPSingleLineItemView2;
        this.f81040p = tPListSectionView;
        this.f81041q = ekVar;
        this.f81042r = gVar;
    }

    @NonNull
    public static ce a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.advanced_vlan_id_barrier;
        Barrier barrier = (Barrier) d.a(view2, R.id.advanced_vlan_id_barrier);
        if (barrier != null) {
            i10 = R.id.advanced_vlan_id_custom_edit;
            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.advanced_vlan_id_custom_edit);
            if (tPTextField != null) {
                i10 = R.id.advanced_vlan_id_divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.advanced_vlan_id_divider);
                if (materialDivider != null) {
                    i10 = R.id.advanced_vlan_id_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.advanced_vlan_id_item);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.advanced_vlan_id_tip_tv;
                        TextView textView = (TextView) d.a(view2, R.id.advanced_vlan_id_tip_tv);
                        if (textView != null) {
                            i10 = R.id.advanced_vlan_mode_card;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.advanced_vlan_mode_card);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.advanced_vlan_mode_item;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.advanced_vlan_mode_item);
                                if (tPTwoLineItemView2 != null) {
                                    i10 = R.id.advanced_vlan_priority_custom_edit;
                                    TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.advanced_vlan_priority_custom_edit);
                                    if (tPTextField2 != null) {
                                        i10 = R.id.advanced_vlan_priority_divider;
                                        MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.advanced_vlan_priority_divider);
                                        if (materialDivider2 != null) {
                                            i10 = R.id.advanced_vlan_remote_tip_tv;
                                            TextView textView2 = (TextView) d.a(view2, R.id.advanced_vlan_remote_tip_tv);
                                            if (textView2 != null) {
                                                i10 = R.id.advanced_vlan_setting_detail_card;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.advanced_vlan_setting_detail_card);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.advanced_vlan_setting_enable_card;
                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.advanced_vlan_setting_enable_card);
                                                    if (tPConstraintCardView3 != null) {
                                                        i10 = R.id.advanced_vlan_setting_enable_item;
                                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.advanced_vlan_setting_enable_item);
                                                        if (tPSingleLineItemView != null) {
                                                            i10 = R.id.advanced_vlan_tag_item;
                                                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.advanced_vlan_tag_item);
                                                            if (tPSingleLineItemView2 != null) {
                                                                i10 = R.id.advanced_vlan_title_sv;
                                                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.advanced_vlan_title_sv);
                                                                if (tPListSectionView != null) {
                                                                    i10 = R.id.manager_tip_layout;
                                                                    View a10 = d.a(view2, R.id.manager_tip_layout);
                                                                    if (a10 != null) {
                                                                        ek a11 = ek.a(a10);
                                                                        i10 = R.id.toolbar;
                                                                        View a12 = d.a(view2, R.id.toolbar);
                                                                        if (a12 != null) {
                                                                            return new ce((ConstraintLayout) view2, barrier, tPTextField, materialDivider, tPTwoLineItemView, textView, tPConstraintCardView, tPTwoLineItemView2, tPTextField2, materialDivider2, textView2, tPConstraintCardView2, tPConstraintCardView3, tPSingleLineItemView, tPSingleLineItemView2, tPListSectionView, a11, g.a(a12));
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
    public static ce c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ce d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_vlan_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81025a;
    }
}
