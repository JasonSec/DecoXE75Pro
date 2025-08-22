package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class uk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85734a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85735b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f85736c;

    private uk(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull Layer layer) {
        this.f85734a = constraintLayout;
        this.f85735b = imageView;
        this.f85736c = layer;
    }

    @NonNull
    public static uk a(@NonNull View view) {
        int i10 = R.id.qos_mode_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.qos_mode_iv);
        if (imageView != null) {
            i10 = R.id.qos_mode_layer;
            Layer layer = (Layer) d.a(view, R.id.qos_mode_layer);
            if (layer != null) {
                return new uk((ConstraintLayout) view, imageView, layer);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static uk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static uk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_network_qos_mode_card_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85734a;
    }
}
