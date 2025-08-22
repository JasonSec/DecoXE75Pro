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

public final class xe implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86425a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f86426b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86427c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86428d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f86429e;

    private xe(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout3) {
        this.f86425a = constraintLayout;
        this.f86426b = constraintLayout2;
        this.f86427c = imageView;
        this.f86428d = textView;
        this.f86429e = constraintLayout3;
    }

    @NonNull
    public static xe a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R.id.client_fing_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.client_fing_iv);
        if (imageView != null) {
            i10 = R.id.client_fing_title;
            TextView textView = (TextView) d.a(view, R.id.client_fing_title);
            if (textView != null) {
                i10 = R.id.fing_type_layer;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view, R.id.fing_type_layer);
                if (constraintLayout2 != null) {
                    return new xe(constraintLayout, constraintLayout, imageView, textView, constraintLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xe c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xe d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_client_fing_type, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86425a;
    }
}
