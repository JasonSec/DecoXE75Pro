package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class om implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84227a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f84228b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84229c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f84230d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPListSectionView f84231e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f84232f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f84233g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f84234h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f84235i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPBlankView f84236j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RecyclerView f84237k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPListSectionView f84238l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final RecyclerView f84239m;

    private om(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPListSectionView tPListSectionView, @NonNull TPListSectionView tPListSectionView2, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView3, @NonNull RecyclerView recyclerView2) {
        this.f84227a = nestedScrollView;
        this.f84228b = tPTwoLineItemView;
        this.f84229c = tPTwoLineItemView2;
        this.f84230d = tPTwoLineItemView3;
        this.f84231e = tPListSectionView;
        this.f84232f = tPListSectionView2;
        this.f84233g = tPTwoLineItemView4;
        this.f84234h = tPConstraintCardView;
        this.f84235i = tPConstraintCardView2;
        this.f84236j = tPBlankView;
        this.f84237k = recyclerView;
        this.f84238l = tPListSectionView3;
        this.f84239m = recyclerView2;
    }

    @NonNull
    public static om a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.condition;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.condition);
        if (tPTwoLineItemView != null) {
            i10 = R.id.forward_to;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.forward_to);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.forward_via;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.forward_via);
                if (tPTwoLineItemView3 != null) {
                    i10 = R.id.forwarded_title_tv;
                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.forwarded_title_tv);
                    if (tPListSectionView != null) {
                        i10 = R.id.forwarding_rule_title_tv;
                        TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.forwarding_rule_title_tv);
                        if (tPListSectionView2 != null) {
                            i10 = R.id.incoming_type;
                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.incoming_type);
                            if (tPTwoLineItemView4 != null) {
                                i10 = R.id.incoming_type_card;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.incoming_type_card);
                                if (tPConstraintCardView != null) {
                                    i10 = R.id.list_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.list_card);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.person_number_empty_tv;
                                        TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.person_number_empty_tv);
                                        if (tPBlankView != null) {
                                            i10 = R.id.specify_number_list_rv;
                                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.specify_number_list_rv);
                                            if (recyclerView != null) {
                                                i10 = R.id.specify_number_title_tv;
                                                TPListSectionView tPListSectionView3 = (TPListSectionView) d.a(view2, R.id.specify_number_title_tv);
                                                if (tPListSectionView3 != null) {
                                                    i10 = R.id.specify_person_number_list_rv;
                                                    RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.specify_person_number_list_rv);
                                                    if (recyclerView2 != null) {
                                                        return new om((NestedScrollView) view2, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPListSectionView, tPListSectionView2, tPTwoLineItemView4, tPConstraintCardView, tPConstraintCardView2, tPBlankView, recyclerView, tPListSectionView3, recyclerView2);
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
    public static om c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static om d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_call_forwarding_new, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84227a;
    }
}
