package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class d4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81219a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81220b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f81221c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f81222d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f81223e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f81224f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f81225g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPUnderlineButton f81226h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f81227i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPUnderlineButton f81228j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f81229k;

    private d4(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPBlankView tPBlankView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull RecyclerView recyclerView, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull g gVar) {
        this.f81219a = constraintLayout;
        this.f81220b = tPConstraintCardView;
        this.f81221c = tPSingleLineItemView;
        this.f81222d = tPBlankView;
        this.f81223e = tPTwoLineItemView;
        this.f81224f = tPConstraintCardView2;
        this.f81225g = tPListSectionView;
        this.f81226h = tPUnderlineButton;
        this.f81227i = recyclerView;
        this.f81228j = tPUnderlineButton2;
        this.f81229k = gVar;
    }

    @NonNull
    public static d4 a(@NonNull View view) {
        int i10 = R.id.add_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.add_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.add_single_line;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.add_single_line);
            if (tPSingleLineItemView != null) {
                i10 = R.id.admin_empty_tv;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.admin_empty_tv);
                if (tPBlankView != null) {
                    i10 = R.id.manager_info_owner;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.manager_info_owner);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.manager_info_owner_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.manager_info_owner_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.manager_info_type;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.manager_info_type);
                            if (tPListSectionView != null) {
                                i10 = R.id.manager_user_function_tip;
                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.manager_user_function_tip);
                                if (tPUnderlineButton != null) {
                                    i10 = R.id.manager_user_list_rv;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.manager_user_list_rv);
                                    if (recyclerView != null) {
                                        i10 = R.id.manager_view_permissions_tv;
                                        TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view, R.id.manager_view_permissions_tv);
                                        if (tPUnderlineButton2 != null) {
                                            i10 = R.id.toolbar;
                                            View a10 = d.a(view, R.id.toolbar);
                                            if (a10 != null) {
                                                return new d4((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tPBlankView, tPTwoLineItemView, tPConstraintCardView2, tPListSectionView, tPUnderlineButton, recyclerView, tPUnderlineButton2, g.a(a10));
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
    public static d4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_managers, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81219a;
    }
}
