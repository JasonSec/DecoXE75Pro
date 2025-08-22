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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class b1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80639a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80640b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f80641c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f80642d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f80643e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f80644f;

    private b1(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView, @NonNull g gVar) {
        this.f80639a = constraintLayout;
        this.f80640b = tPConstraintCardView;
        this.f80641c = constraintLayout2;
        this.f80642d = recyclerView;
        this.f80643e = tPBlankView;
        this.f80644f = gVar;
    }

    @NonNull
    public static b1 a(@NonNull View view) {
        int i10 = R.id.client_block_list_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_block_list_ccv);
        if (tPConstraintCardView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = R.id.client_block_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_block_list_rv);
            if (recyclerView != null) {
                i10 = R.id.client_empty_iv;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.client_empty_iv);
                if (tPBlankView != null) {
                    i10 = R.id.toolbar;
                    View a10 = d.a(view, R.id.toolbar);
                    if (a10 != null) {
                        return new b1(constraintLayout, tPConstraintCardView, constraintLayout, recyclerView, tPBlankView, g.a(a10));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_block_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80639a;
    }
}
