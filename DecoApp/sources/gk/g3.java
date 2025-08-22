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
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class g3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82008a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f82009b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82010c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f82011d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f82012e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f82013f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f82014g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f82015h;

    private g3(@NonNull ConstraintLayout constraintLayout, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPBlankView tPBlankView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f82008a = constraintLayout;
        this.f82009b = tPListSectionView;
        this.f82010c = tPConstraintCardView;
        this.f82011d = tPTwoLineItemView;
        this.f82012e = tPBlankView;
        this.f82013f = tPTwoLineItemView2;
        this.f82014g = recyclerView;
        this.f82015h = gVar;
    }

    @NonNull
    public static g3 a(@NonNull View view) {
        int i10 = R.id.access_client_list;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.access_client_list);
        if (tPListSectionView != null) {
            i10 = R.id.access_permission_type;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.access_permission_type);
            if (tPConstraintCardView != null) {
                i10 = R.id.all_client_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.all_client_item);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.client_empty_view;
                    TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.client_empty_view);
                    if (tPBlankView != null) {
                        i10 = R.id.client_list_item;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.client_list_item);
                        if (tPTwoLineItemView2 != null) {
                            i10 = R.id.client_list_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_list_rv);
                            if (recyclerView != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new g3((ConstraintLayout) view, tPListSectionView, tPConstraintCardView, tPTwoLineItemView, tPBlankView, tPTwoLineItemView2, recyclerView, g.a(a10));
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
    public static g3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_internet_backup_access_permission, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82008a;
    }
}
