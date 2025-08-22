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

public final class k6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83133a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83134b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83135c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f83136d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f83137e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f83138f;

    private k6(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView, @NonNull Button button2) {
        this.f83133a = constraintLayout;
        this.f83134b = textView;
        this.f83135c = textView2;
        this.f83136d = button;
        this.f83137e = imageView;
        this.f83138f = button2;
    }

    @NonNull
    public static k6 a(@NonNull View view) {
        int i10 = R.id.spotify_introduce_content_tv;
        TextView textView = (TextView) d.a(view, R.id.spotify_introduce_content_tv);
        if (textView != null) {
            i10 = R.id.spotify_introduce_tv;
            TextView textView2 = (TextView) d.a(view, R.id.spotify_introduce_tv);
            if (textView2 != null) {
                i10 = R.id.spotify_learn_more_tv;
                Button button = (Button) d.a(view, R.id.spotify_learn_more_tv);
                if (button != null) {
                    i10 = R.id.spotify_logo;
                    ImageView imageView = (ImageView) d.a(view, R.id.spotify_logo);
                    if (imageView != null) {
                        i10 = R.id.spotify_open_app_btn;
                        Button button2 = (Button) d.a(view, R.id.spotify_open_app_btn);
                        if (button2 != null) {
                            return new k6((ConstraintLayout) view, textView, textView2, button, imageView, button2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_spotify_introduce, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83133a;
    }
}
