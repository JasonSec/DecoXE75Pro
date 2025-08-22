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

public final class hm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82474a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82475b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82476c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f82477d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f82478e;

    private hm(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f82474a = constraintLayout;
        this.f82475b = imageView;
        this.f82476c = textView;
        this.f82477d = tPTextView;
        this.f82478e = button;
    }

    @NonNull
    public static hm a(@NonNull View view) {
        int i10 = R.id.open_ble_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.open_ble_iv);
        if (imageView != null) {
            i10 = R.id.open_ble_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.open_ble_tip_tv);
            if (textView != null) {
                i10 = R.id.open_ble_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.open_ble_tv);
                if (tPTextView != null) {
                    i10 = R.id.turn_on_btn;
                    Button button = (Button) d.a(view, R.id.turn_on_btn);
                    if (button != null) {
                        return new hm((ConstraintLayout) view, imageView, textView, tPTextView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static hm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_ble_off, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82474a;
    }
}
