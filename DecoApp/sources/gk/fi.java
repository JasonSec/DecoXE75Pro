package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f81896a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f81897b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81898c;

    private fi(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f81896a = tPConstraintCardView;
        this.f81897b = imageView;
        this.f81898c = textView;
    }

    @NonNull
    public static fi a(@NonNull View view) {
        int i10 = R.id.vpn_client_icon_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.vpn_client_icon_iv);
        if (imageView != null) {
            i10 = R.id.vpn_client_name_tv;
            TextView textView = (TextView) d.a(view, R.id.vpn_client_name_tv);
            if (textView != null) {
                return new fi((TPConstraintCardView) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_vpn_client_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f81896a;
    }
}
