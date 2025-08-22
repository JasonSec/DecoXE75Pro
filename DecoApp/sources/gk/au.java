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

public final class au implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80601a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f80602b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80603c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f80604d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f80605e;

    private au(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f80601a = constraintLayout;
        this.f80602b = imageView;
        this.f80603c = textView;
        this.f80604d = tPTextView;
        this.f80605e = button;
    }

    @NonNull
    public static au a(@NonNull View view) {
        int i10 = R.id.open_wifi_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.open_wifi_iv);
        if (imageView != null) {
            i10 = R.id.open_wifi_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.open_wifi_tip_tv);
            if (textView != null) {
                i10 = R.id.open_wifi_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.open_wifi_tv);
                if (tPTextView != null) {
                    i10 = R.id.turn_on_btn;
                    Button button = (Button) d.a(view, R.id.turn_on_btn);
                    if (button != null) {
                        return new au((ConstraintLayout) view, imageView, textView, tPTextView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static au c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static au d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wifi_off, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80601a;
    }
}
