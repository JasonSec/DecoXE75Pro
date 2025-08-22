package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85985a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85986b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f85987c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85988d;

    private vk(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull Layer layer, @NonNull TextView textView) {
        this.f85985a = constraintLayout;
        this.f85986b = imageView;
        this.f85987c = layer;
        this.f85988d = textView;
    }

    @NonNull
    public static vk a(@NonNull View view) {
        int i10 = R.id.qos_mode_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.qos_mode_iv);
        if (imageView != null) {
            i10 = R.id.qos_mode_layer;
            Layer layer = (Layer) d.a(view, R.id.qos_mode_layer);
            if (layer != null) {
                i10 = R.id.qos_mode_tv;
                TextView textView = (TextView) d.a(view, R.id.qos_mode_tv);
                if (textView != null) {
                    return new vk((ConstraintLayout) view, imageView, layer, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_network_qos_mode_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85985a;
    }
}
