package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81295a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f81296b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f81297c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f81298d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f81299e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81300f;

    private dd(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageView imageView2, @NonNull TextView textView) {
        this.f81295a = constraintLayout;
        this.f81296b = imageView;
        this.f81297c = constraintLayout2;
        this.f81298d = tPUnderlineButton;
        this.f81299e = imageView2;
        this.f81300f = textView;
    }

    @NonNull
    public static dd a(@NonNull View view) {
        int i10 = R.id.close_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.close_iv);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = R.id.status_help;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.status_help);
            if (tPUnderlineButton != null) {
                i10 = R.id.status_iv;
                ImageView imageView2 = (ImageView) d.a(view, R.id.status_iv);
                if (imageView2 != null) {
                    i10 = R.id.status_title;
                    TextView textView = (TextView) d.a(view, R.id.status_title);
                    if (textView != null) {
                        return new dd(constraintLayout, imageView, constraintLayout, tPUnderlineButton, imageView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static dd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_status_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81295a;
    }
}
