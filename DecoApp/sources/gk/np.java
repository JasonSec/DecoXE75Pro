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

public final class np implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83956a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83957b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f83958c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83959d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f83960e;

    private np(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull TextView textView, @NonNull Button button) {
        this.f83956a = constraintLayout;
        this.f83957b = imageView;
        this.f83958c = tPTextView;
        this.f83959d = textView;
        this.f83960e = button;
    }

    @NonNull
    public static np a(@NonNull View view) {
        int i10 = R.id.open_location_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.open_location_iv);
        if (imageView != null) {
            i10 = R.id.open_location_tv1;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.open_location_tv1);
            if (tPTextView != null) {
                i10 = R.id.open_location_tv2;
                TextView textView = (TextView) d.a(view, R.id.open_location_tv2);
                if (textView != null) {
                    i10 = R.id.turn_on_btn;
                    Button button = (Button) d.a(view, R.id.turn_on_btn);
                    if (button != null) {
                        return new np((ConstraintLayout) view, imageView, tPTextView, textView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static np c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static np d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_location_off, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83956a;
    }
}
