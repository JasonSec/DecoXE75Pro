package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85661a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85662b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f85663c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f85664d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85665e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85666f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f85667g;

    private u9(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull Button button, @NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull ImageView imageView2) {
        this.f85661a = constraintLayout;
        this.f85662b = imageView;
        this.f85663c = button;
        this.f85664d = frameLayout;
        this.f85665e = textView;
        this.f85666f = tPTextView;
        this.f85667g = imageView2;
    }

    @NonNull
    public static u9 a(@NonNull View view) {
        int i10 = R.id.device_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.device_iv);
        if (imageView != null) {
            i10 = R.id.finish_button;
            Button button = (Button) d.a(view, R.id.finish_button);
            if (button != null) {
                i10 = R.id.result_device_view;
                FrameLayout frameLayout = (FrameLayout) d.a(view, R.id.result_device_view);
                if (frameLayout != null) {
                    i10 = R.id.result_note;
                    TextView textView = (TextView) d.a(view, R.id.result_note);
                    if (textView != null) {
                        i10 = R.id.result_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.result_title);
                        if (tPTextView != null) {
                            i10 = R.id.status_iv;
                            ImageView imageView2 = (ImageView) d.a(view, R.id.status_iv);
                            if (imageView2 != null) {
                                return new u9((ConstraintLayout) view, imageView, button, frameLayout, textView, tPTextView, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_tss_successful, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85661a;
    }
}
