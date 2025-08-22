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

public final class o5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84086a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f84087b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84088c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f84089d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f84090e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f84091f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f84092g;

    private o5(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView2) {
        this.f84086a = linearLayout;
        this.f84087b = recyclerView;
        this.f84088c = tPConstraintCardView;
        this.f84089d = tPListSectionView;
        this.f84090e = recyclerView2;
        this.f84091f = tPConstraintCardView2;
        this.f84092g = tPListSectionView2;
    }

    @NonNull
    public static o5 a(@NonNull View view) {
        int i10 = R.id.qcainfo_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.qcainfo_rv);
        if (recyclerView != null) {
            i10 = R.id.qcainfo_rv_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.qcainfo_rv_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.qcainfo_title_tv;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.qcainfo_title_tv);
                if (tPListSectionView != null) {
                    i10 = R.id.queng_rv;
                    RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.queng_rv);
                    if (recyclerView2 != null) {
                        i10 = R.id.queng_rv_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.queng_rv_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.queng_title_tv;
                            TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view, R.id.queng_title_tv);
                            if (tPListSectionView2 != null) {
                                return new o5((LinearLayout) view, recyclerView, tPConstraintCardView, tPListSectionView, recyclerView2, tPConstraintCardView2, tPListSectionView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_radio_frequency, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84086a;
    }
}
