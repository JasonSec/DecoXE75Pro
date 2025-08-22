package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82898a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82899b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f82900c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82901d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f82902e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82903f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f82904g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f82905h;

    private jb(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull Button button, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f82898a = constraintLayout;
        this.f82899b = tPConstraintCardView;
        this.f82900c = imageView;
        this.f82901d = textView;
        this.f82902e = button;
        this.f82903f = textView2;
        this.f82904g = tPTextView;
        this.f82905h = gVar;
    }

    @NonNull
    public static jb a(@NonNull View view) {
        int i10 = R.id.device_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.device_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.device_model_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.device_model_iv);
            if (imageView != null) {
                i10 = R.id.device_model_tv;
                TextView textView = (TextView) d.a(view, R.id.device_model_tv);
                if (textView != null) {
                    i10 = R.id.set_up_btn;
                    Button button = (Button) d.a(view, R.id.set_up_btn);
                    if (button != null) {
                        i10 = R.id.ssid_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.ssid_tv);
                        if (textView2 != null) {
                            i10 = R.id.title;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title);
                            if (tPTextView != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new jb((ConstraintLayout) view, tPConstraintCardView, imageView, textView, button, textView2, tPTextView, g.a(a10));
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
    public static jb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ocr_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82898a;
    }
}
