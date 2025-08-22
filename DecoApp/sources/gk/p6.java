package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84366a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84367b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f84368c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f84369d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f84370e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f84371f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f84372g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f84373h;

    private p6(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull Group group, @NonNull TPListSectionView tPListSectionView, @NonNull TPTextField tPTextField) {
        this.f84366a = constraintLayout;
        this.f84367b = tPConstraintCardView;
        this.f84368c = recyclerView;
        this.f84369d = tPTwoLineItemView;
        this.f84370e = tPTwoLineItemView2;
        this.f84371f = group;
        this.f84372g = tPListSectionView;
        this.f84373h = tPTextField;
    }

    @NonNull
    public static p6 a(@NonNull View view) {
        int i10 = R.id.content_card_btm;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.content_card_btm);
        if (tPConstraintCardView != null) {
            i10 = R.id.disk_recyclerview;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.disk_recyclerview);
            if (recyclerView != null) {
                i10 = R.id.no_limit;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.no_limit);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.set_storage_limit;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.set_storage_limit);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.storage_group;
                        Group group = (Group) d.a(view, R.id.storage_group);
                        if (group != null) {
                            i10 = R.id.storage_limit_title;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.storage_limit_title);
                            if (tPListSectionView != null) {
                                i10 = R.id.storage_mtv;
                                TPTextField tPTextField = (TPTextField) d.a(view, R.id.storage_mtv);
                                if (tPTextField != null) {
                                    return new p6((ConstraintLayout) view, tPConstraintCardView, recyclerView, tPTwoLineItemView, tPTwoLineItemView2, group, tPListSectionView, tPTextField);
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
    public static p6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_time_machine_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84366a;
    }
}
