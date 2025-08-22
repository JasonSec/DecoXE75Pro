package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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

public final class uq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85780a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f85781b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85782c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f85783d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPListSectionView f85784e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f85785f;

    private uq(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull ImageView imageView) {
        this.f85780a = constraintLayout;
        this.f85781b = tPBlankView;
        this.f85782c = tPConstraintCardView;
        this.f85783d = recyclerView;
        this.f85784e = tPListSectionView;
        this.f85785f = imageView;
    }

    @NonNull
    public static uq a(@NonNull View view) {
        int i10 = R.id.loading_blank;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.loading_blank);
        if (tPBlankView != null) {
            i10 = R.id.network_list_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.network_list_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.network_search_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.network_search_rv);
                if (recyclerView != null) {
                    i10 = R.id.network_search_selected_tips_tv;
                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.network_search_selected_tips_tv);
                    if (tPListSectionView != null) {
                        i10 = R.id.refresh_iv;
                        ImageView imageView = (ImageView) d.a(view, R.id.refresh_iv);
                        if (imageView != null) {
                            return new uq((ConstraintLayout) view, tPBlankView, tPConstraintCardView, recyclerView, tPListSectionView, imageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static uq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static uq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_network_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85780a;
    }
}
