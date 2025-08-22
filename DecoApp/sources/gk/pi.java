package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84456a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84457b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f84458c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f84459d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84460e;

    private pi(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f84456a = constraintLayout;
        this.f84457b = button;
        this.f84458c = button2;
        this.f84459d = imageView;
        this.f84460e = textView;
    }

    @NonNull
    public static pi a(@NonNull View view) {
        int i10 = R.id.btn_negative;
        Button button = (Button) d.a(view, R.id.btn_negative);
        if (button != null) {
            i10 = R.id.btn_positive;
            Button button2 = (Button) d.a(view, R.id.btn_positive);
            if (button2 != null) {
                i10 = R.id.dialog_ill;
                ImageView imageView = (ImageView) d.a(view, R.id.dialog_ill);
                if (imageView != null) {
                    i10 = R.id.dialog_text;
                    TextView textView = (TextView) d.a(view, R.id.dialog_text);
                    if (textView != null) {
                        return new pi((ConstraintLayout) view, button, button2, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_account_subscription_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84456a;
    }
}
