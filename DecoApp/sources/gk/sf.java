package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85291a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85292b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85293c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85294d;

    private sf(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f85291a = constraintLayout;
        this.f85292b = imageView;
        this.f85293c = textView;
        this.f85294d = textView2;
    }

    @NonNull
    public static sf a(@NonNull View view) {
        int i10 = R.id.device_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.device_iv);
        if (imageView != null) {
            i10 = R.id.device_mac;
            TextView textView = (TextView) d.a(view, R.id.device_mac);
            if (textView != null) {
                i10 = R.id.device_model;
                TextView textView2 = (TextView) d.a(view, R.id.device_model);
                if (textView2 != null) {
                    return new sf((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static sf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_iot_tss_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85291a;
    }
}
