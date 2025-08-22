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

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86310a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86311b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86312c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86313d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f86314e;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Button button, @NonNull TextView textView2, @NonNull ImageView imageView) {
        this.f86310a = constraintLayout;
        this.f86311b = textView;
        this.f86312c = button;
        this.f86313d = textView2;
        this.f86314e = imageView;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = R.id.content_tv;
        TextView textView = (TextView) d.a(view, R.id.content_tv);
        if (textView != null) {
            i10 = R.id.got_it_btn;
            Button button = (Button) d.a(view, R.id.got_it_btn);
            if (button != null) {
                i10 = R.id.title_tv;
                TextView textView2 = (TextView) d.a(view, R.id.title_tv);
                if (textView2 != null) {
                    i10 = R.id.upgrade_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.upgrade_iv);
                    if (imageView != null) {
                        return new x((ConstraintLayout) view, textView, button, textView2, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_app_upgrade_2fa, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86310a;
    }
}
