package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class c7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80955a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f80956b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f80957c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f80958d;

    private c7(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f80955a = constraintLayout;
        this.f80956b = ekVar;
        this.f80957c = tPBlankView;
        this.f80958d = recyclerView;
    }

    @NonNull
    public static c7 a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            int i11 = R.id.telephone_book_empty_tv;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.telephone_book_empty_tv);
            if (tPBlankView != null) {
                i11 = R.id.telephone_book_recycle_view;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.telephone_book_recycle_view);
                if (recyclerView != null) {
                    return new c7((ConstraintLayout) view, a11, tPBlankView, recyclerView);
                }
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_voip_telephone_book, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80955a;
    }
}
