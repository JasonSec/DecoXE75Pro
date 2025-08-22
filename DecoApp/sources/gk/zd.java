package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import m8.s;
import t1.c;
import t1.d;

public final class zd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f86899a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final s f86900b;

    private zd(@NonNull LinearLayout linearLayout, @NonNull s sVar) {
        this.f86899a = linearLayout;
        this.f86900b = sVar;
    }

    @NonNull
    public static zd a(@NonNull View view) {
        View a10 = d.a(view, R.id.online_analysis);
        if (a10 != null) {
            return new zd((LinearLayout) view, s.a(a10));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.online_analysis)));
    }

    @NonNull
    public static zd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_tm_parental_control, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f86899a;
    }
}
