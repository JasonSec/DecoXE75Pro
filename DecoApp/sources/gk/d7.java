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

public final class d7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81250a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f81251b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f81252c;

    private d7(@NonNull LinearLayout linearLayout, @NonNull ek ekVar, @NonNull RecyclerView recyclerView) {
        this.f81250a = linearLayout;
        this.f81251b = ekVar;
        this.f81252c = recyclerView;
    }

    @NonNull
    public static d7 a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.telephone_number_rv);
            if (recyclerView != null) {
                return new d7((LinearLayout) view, a11, recyclerView);
            }
            i10 = R.id.telephone_number_rv;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_voip_telephone_number, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81250a;
    }
}
