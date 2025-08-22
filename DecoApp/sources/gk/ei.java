package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ei implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f81666a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f81667b;

    private ei(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView) {
        this.f81666a = tPConstraintCardView;
        this.f81667b = imageView;
    }

    @NonNull
    public static ei a(@NonNull View view) {
        ImageView imageView = (ImageView) d.a(view, R.id.vpn_client_add_iv);
        if (imageView != null) {
            return new ei((TPConstraintCardView) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.vpn_client_add_iv)));
    }

    @NonNull
    public static ei c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ei d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_vpn_client_list_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f81666a;
    }
}
