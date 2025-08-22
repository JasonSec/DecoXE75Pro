package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82772a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82773b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82774c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f82775d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f82776e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f82777f;

    private j0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView) {
        this.f82772a = constraintLayout;
        this.f82773b = textView;
        this.f82774c = tPConstraintCardView;
        this.f82775d = tPBlankView;
        this.f82776e = recyclerView;
        this.f82777f = tPListSectionView;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        int i10 = R.id.block_when_connected_tip_tv;
        TextView textView = (TextView) d.a(view, R.id.block_when_connected_tip_tv);
        if (textView != null) {
            i10 = R.id.mobile_added_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.mobile_added_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.mobile_empty_view;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.mobile_empty_view);
                if (tPBlankView != null) {
                    i10 = R.id.mobile_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.mobile_list_rv);
                    if (recyclerView != null) {
                        i10 = R.id.sv_mobile_added;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.sv_mobile_added);
                        if (tPListSectionView != null) {
                            return new j0((ConstraintLayout) view, textView, tPConstraintCardView, tPBlankView, recyclerView, tPListSectionView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_block_when_connected, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82772a;
    }
}
