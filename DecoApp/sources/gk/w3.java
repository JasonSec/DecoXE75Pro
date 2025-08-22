package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f86093a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f86094b;

    private w3(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView) {
        this.f86093a = linearLayout;
        this.f86094b = recyclerView;
    }

    @NonNull
    public static w3 a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.licenses_list);
        if (recyclerView != null) {
            return new w3((LinearLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.licenses_list)));
    }

    @NonNull
    public static w3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_licenses, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f86093a;
    }
}
