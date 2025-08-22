package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bs implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80835a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f80836b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f80837c;

    private bs(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView) {
        this.f80835a = constraintLayout;
        this.f80836b = recyclerView;
        this.f80837c = tPTextView;
    }

    @NonNull
    public static bs a(@NonNull View view) {
        int i10 = R.id.recommend_dns_server_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.recommend_dns_server_list_rv);
        if (recyclerView != null) {
            i10 = R.id.recommend_dns_server_title;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.recommend_dns_server_title);
            if (tPTextView != null) {
                return new bs((ConstraintLayout) view, recyclerView, tPTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bs c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bs d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_recommend_dns_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80835a;
    }
}
