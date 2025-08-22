package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class we implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86171a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86172b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86173c;

    private we(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f86171a = constraintLayout;
        this.f86172b = textView;
        this.f86173c = textView2;
    }

    @NonNull
    public static we a(@NonNull View view) {
        int i10 = R.id.add_device_tv;
        TextView textView = (TextView) d.a(view, R.id.add_device_tv);
        if (textView != null) {
            i10 = R.id.blocked_clients_tv;
            TextView textView2 = (TextView) d.a(view, R.id.blocked_clients_tv);
            if (textView2 != null) {
                return new we((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static we c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static we d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_client_access_section, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86171a;
    }
}
