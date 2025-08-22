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

public final class jl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82993a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82994b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82995c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82996d;

    private jl(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f82993a = constraintLayout;
        this.f82994b = imageView;
        this.f82995c = textView;
        this.f82996d = textView2;
    }

    @NonNull
    public static jl a(@NonNull View view) {
        int i10 = R.id.description_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.description_iv);
        if (imageView != null) {
            i10 = R.id.description_tips_tv;
            TextView textView = (TextView) d.a(view, R.id.description_tips_tv);
            if (textView != null) {
                i10 = R.id.description_title_tv;
                TextView textView2 = (TextView) d.a(view, R.id.description_title_tv);
                if (textView2 != null) {
                    return new jl((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static jl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_top_image_dlg, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82993a;
    }
}
