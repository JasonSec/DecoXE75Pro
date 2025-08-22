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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ap implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80576a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f80577b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f80578c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80579d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f80580e;

    private ap(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f80576a = constraintLayout;
        this.f80577b = button;
        this.f80578c = imageView;
        this.f80579d = textView;
        this.f80580e = tPTextView;
    }

    @NonNull
    public static ap a(@NonNull View view) {
        int i10 = R.id.begin_button;
        Button button = (Button) d.a(view, R.id.begin_button);
        if (button != null) {
            i10 = R.id.found_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.found_iv);
            if (imageView != null) {
                i10 = R.id.subtitle_tv;
                TextView textView = (TextView) d.a(view, R.id.subtitle_tv);
                if (textView != null) {
                    i10 = R.id.title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                    if (tPTextView != null) {
                        return new ap((ConstraintLayout) view, button, imageView, textView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ap c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ap d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_found_nearby_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80576a;
    }
}
