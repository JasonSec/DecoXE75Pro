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

public final class tm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85528a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85529b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f85530c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85531d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f85532e;

    private tm(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull Button button) {
        this.f85528a = constraintLayout;
        this.f85529b = textView;
        this.f85530c = imageView;
        this.f85531d = textView2;
        this.f85532e = button;
    }

    @NonNull
    public static tm a(@NonNull View view) {
        int i10 = R.id.code_limit_description;
        TextView textView = (TextView) d.a(view, R.id.code_limit_description);
        if (textView != null) {
            i10 = R.id.code_limit_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.code_limit_iv);
            if (imageView != null) {
                i10 = R.id.code_limit_title;
                TextView textView2 = (TextView) d.a(view, R.id.code_limit_title);
                if (textView2 != null) {
                    i10 = R.id.code_verify_btn;
                    Button button = (Button) d.a(view, R.id.code_verify_btn);
                    if (button != null) {
                        return new tm((ConstraintLayout) view, textView, imageView, textView2, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_cannot_request_code, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85528a;
    }
}
