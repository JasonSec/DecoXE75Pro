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

public final class un implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85755a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85756b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f85757c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f85758d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85759e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85760f;

    private un(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull Button button, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f85755a = constraintLayout;
        this.f85756b = imageView;
        this.f85757c = button;
        this.f85758d = imageView2;
        this.f85759e = textView;
        this.f85760f = tPTextView;
    }

    @NonNull
    public static un a(@NonNull View view) {
        int i10 = R.id.close_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.close_iv);
        if (imageView != null) {
            i10 = R.id.connected_button;
            Button button = (Button) d.a(view, R.id.connected_button);
            if (button != null) {
                i10 = R.id.label_iv;
                ImageView imageView2 = (ImageView) d.a(view, R.id.label_iv);
                if (imageView2 != null) {
                    i10 = R.id.subtitle_tv;
                    TextView textView = (TextView) d.a(view, R.id.subtitle_tv);
                    if (textView != null) {
                        i10 = R.id.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                        if (tPTextView != null) {
                            return new un((ConstraintLayout) view, imageView, button, imageView2, textView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static un c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static un d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_connect_modified_wifi_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85755a;
    }
}
