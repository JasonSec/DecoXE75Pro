package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class so implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85324a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f85325b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f85326c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f85327d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f85328e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f85329f;

    private so(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull ImageView imageView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull Button button) {
        this.f85324a = constraintLayout;
        this.f85325b = barrier;
        this.f85326c = imageView;
        this.f85327d = tPTextViewDrawable;
        this.f85328e = tPTextViewDrawable2;
        this.f85329f = button;
    }

    @NonNull
    public static so a(@NonNull View view) {
        int i10 = R.id.barrier;
        Barrier barrier = (Barrier) d.a(view, R.id.barrier);
        if (barrier != null) {
            i10 = R.id.external_antennas_guide_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.external_antennas_guide_iv);
            if (imageView != null) {
                i10 = R.id.guide_illusion_1;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.guide_illusion_1);
                if (tPTextViewDrawable != null) {
                    i10 = R.id.guide_illusion_2;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.guide_illusion_2);
                    if (tPTextViewDrawable2 != null) {
                        i10 = R.id.guide_next;
                        Button button = (Button) d.a(view, R.id.guide_next);
                        if (button != null) {
                            return new so((ConstraintLayout) view, barrier, imageView, tPTextViewDrawable, tPTextViewDrawable2, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static so c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static so d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_external_antennas_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85324a;
    }
}
