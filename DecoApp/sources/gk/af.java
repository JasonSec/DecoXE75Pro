package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class af implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80536a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80537b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80538c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f80539d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f80540e;

    private af(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView) {
        this.f80536a = constraintLayout;
        this.f80537b = textView;
        this.f80538c = textView2;
        this.f80539d = tPConstraintCardView;
        this.f80540e = imageView;
    }

    @NonNull
    public static af a(@NonNull View view) {
        int i10 = R.id.client_network_card_clients_tv;
        TextView textView = (TextView) d.a(view, R.id.client_network_card_clients_tv);
        if (textView != null) {
            i10 = R.id.client_network_card_title_tv;
            TextView textView2 = (TextView) d.a(view, R.id.client_network_card_title_tv);
            if (textView2 != null) {
                i10 = R.id.client_network_ccv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_network_ccv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.client_network_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.client_network_iv);
                    if (imageView != null) {
                        return new af((ConstraintLayout) view, textView, textView2, tPConstraintCardView, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static af c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static af d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_client_network_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80536a;
    }
}
