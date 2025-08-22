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
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ya implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86642a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f86643b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86644c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f86645d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86646e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86647f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86648g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f86649h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f86650i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86651j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f86652k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f86653l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Barrier f86654m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f86655n;

    private ya(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull Button button, @NonNull Barrier barrier, @NonNull g gVar) {
        this.f86642a = constraintLayout;
        this.f86643b = constraintLayout2;
        this.f86644c = imageView;
        this.f86645d = imageView2;
        this.f86646e = textView;
        this.f86647f = textView2;
        this.f86648g = textView3;
        this.f86649h = tPTextView;
        this.f86650i = constraintLayout3;
        this.f86651j = textView4;
        this.f86652k = textView5;
        this.f86653l = button;
        this.f86654m = barrier;
        this.f86655n = gVar;
    }

    @NonNull
    public static ya a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.device_info_cv;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.device_info_cv);
        if (constraintLayout != null) {
            i10 = R.id.device_iv;
            ImageView imageView = (ImageView) d.a(view2, R.id.device_iv);
            if (imageView != null) {
                i10 = R.id.device_led_iv;
                ImageView imageView2 = (ImageView) d.a(view2, R.id.device_led_iv);
                if (imageView2 != null) {
                    i10 = R.id.device_model;
                    TextView textView = (TextView) d.a(view2, R.id.device_model);
                    if (textView != null) {
                        i10 = R.id.device_ssid;
                        TextView textView2 = (TextView) d.a(view2, R.id.device_ssid);
                        if (textView2 != null) {
                            i10 = R.id.found_device_tip;
                            TextView textView3 = (TextView) d.a(view2, R.id.found_device_tip);
                            if (textView3 != null) {
                                i10 = R.id.found_device_title;
                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.found_device_title);
                                if (tPTextView != null) {
                                    i10 = R.id.found_device_view;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.found_device_view);
                                    if (constraintLayout2 != null) {
                                        i10 = R.id.found_other_device_tip_1;
                                        TextView textView4 = (TextView) d.a(view2, R.id.found_other_device_tip_1);
                                        if (textView4 != null) {
                                            i10 = R.id.found_other_device_tip_2;
                                            TextView textView5 = (TextView) d.a(view2, R.id.found_other_device_tip_2);
                                            if (textView5 != null) {
                                                i10 = R.id.set_device_btn;
                                                Button button = (Button) d.a(view2, R.id.set_device_btn);
                                                if (button != null) {
                                                    i10 = R.id.tips_barrier;
                                                    Barrier barrier = (Barrier) d.a(view2, R.id.tips_barrier);
                                                    if (barrier != null) {
                                                        i10 = R.id.toolbar;
                                                        View a10 = d.a(view2, R.id.toolbar);
                                                        if (a10 != null) {
                                                            return new ya((ConstraintLayout) view2, constraintLayout, imageView, imageView2, textView, textView2, textView3, tPTextView, constraintLayout2, textView4, textView5, button, barrier, g.a(a10));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
    public static ya c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ya d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_device_found, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86642a;
    }
}
