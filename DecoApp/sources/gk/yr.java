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

public final class yr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86749a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86750b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86751c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f86752d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86753e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f86754f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86755g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f86756h;

    private yr(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull Button button, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull Button button2, @NonNull TextView textView2, @NonNull TPTextView tPTextView) {
        this.f86749a = constraintLayout;
        this.f86750b = imageView;
        this.f86751c = button;
        this.f86752d = imageView2;
        this.f86753e = textView;
        this.f86754f = button2;
        this.f86755g = textView2;
        this.f86756h = tPTextView;
    }

    @NonNull
    public static yr a(@NonNull View view) {
        int i10 = R.id.close_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.close_iv);
        if (imageView != null) {
            i10 = R.id.continue_button;
            Button button = (Button) d.a(view, R.id.continue_button);
            if (button != null) {
                i10 = R.id.label_iv;
                ImageView imageView2 = (ImageView) d.a(view, R.id.label_iv);
                if (imageView2 != null) {
                    i10 = R.id.note_tv;
                    TextView textView = (TextView) d.a(view, R.id.note_tv);
                    if (textView != null) {
                        i10 = R.id.scan_button;
                        Button button2 = (Button) d.a(view, R.id.scan_button);
                        if (button2 != null) {
                            i10 = R.id.subtitle_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.subtitle_tv);
                            if (textView2 != null) {
                                i10 = R.id.title_tv;
                                TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                                if (tPTextView != null) {
                                    return new yr((ConstraintLayout) view, imageView, button, imageView2, textView, button2, textView2, tPTextView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static yr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_qr_code_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86749a;
    }
}
