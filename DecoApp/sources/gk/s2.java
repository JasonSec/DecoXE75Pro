package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class s2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85173a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85174b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85175c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f85176d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f85177e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85178f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f85179g;

    private s2(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView2) {
        this.f85173a = linearLayout;
        this.f85174b = recyclerView;
        this.f85175c = tPConstraintCardView;
        this.f85176d = tPListSectionView;
        this.f85177e = recyclerView2;
        this.f85178f = tPConstraintCardView2;
        this.f85179g = tPListSectionView2;
    }

    @NonNull
    public static s2 a(@NonNull View view) {
        int i10 = R.id.dsl_status_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.dsl_status_rv);
        if (recyclerView != null) {
            i10 = R.id.dsl_status_rv_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.dsl_status_rv_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.dsl_status_title_tv;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.dsl_status_title_tv);
                if (tPListSectionView != null) {
                    i10 = R.id.link_quality_rv;
                    RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.link_quality_rv);
                    if (recyclerView2 != null) {
                        i10 = R.id.link_quality_rv_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.link_quality_rv_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.link_quality_title_tv;
                            TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view, R.id.link_quality_title_tv);
                            if (tPListSectionView2 != null) {
                                return new s2((LinearLayout) view, recyclerView, tPConstraintCardView, tPListSectionView, recyclerView2, tPConstraintCardView2, tPListSectionView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_dsl_status, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85173a;
    }
}
