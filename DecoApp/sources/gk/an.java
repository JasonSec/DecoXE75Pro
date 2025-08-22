package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class an implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f80569a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f80570b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80571c;

    private an(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f80569a = nestedScrollView;
        this.f80570b = recyclerView;
        this.f80571c = textView;
    }

    @NonNull
    public static an a(@NonNull View view) {
        int i10 = R.id.client_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_list_rv);
        if (recyclerView != null) {
            i10 = R.id.request_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.request_tip_tv);
            if (textView != null) {
                return new an((NestedScrollView) view, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static an c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static an d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_access_request, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f80569a;
    }
}
