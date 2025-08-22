package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class o9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84149a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f84150b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f84151c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84152d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84153e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84154f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f84155g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f84156h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPIndeterminateProgressButton f84157i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f84158j;

    private o9(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull g gVar) {
        this.f84149a = constraintLayout;
        this.f84150b = imageView;
        this.f84151c = imageView2;
        this.f84152d = textView;
        this.f84153e = textView2;
        this.f84154f = textView3;
        this.f84155g = tPTextView;
        this.f84156h = constraintLayout2;
        this.f84157i = tPIndeterminateProgressButton;
        this.f84158j = gVar;
    }

    @NonNull
    public static o9 a(@NonNull View view) {
        int i10 = R.id.device_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.device_iv);
        if (imageView != null) {
            i10 = R.id.device_led_iv;
            ImageView imageView2 = (ImageView) d.a(view, R.id.device_led_iv);
            if (imageView2 != null) {
                i10 = R.id.device_model;
                TextView textView = (TextView) d.a(view, R.id.device_model);
                if (textView != null) {
                    i10 = R.id.device_ssid;
                    TextView textView2 = (TextView) d.a(view, R.id.device_ssid);
                    if (textView2 != null) {
                        i10 = R.id.found_device_tip;
                        TextView textView3 = (TextView) d.a(view, R.id.found_device_tip);
                        if (textView3 != null) {
                            i10 = R.id.found_device_title;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.found_device_title);
                            if (tPTextView != null) {
                                i10 = R.id.found_device_view;
                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.found_device_view);
                                if (constraintLayout != null) {
                                    i10 = R.id.next_btn;
                                    TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.next_btn);
                                    if (tPIndeterminateProgressButton != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            return new o9((ConstraintLayout) view, imageView, imageView2, textView, textView2, textView3, tPTextView, constraintLayout, tPIndeterminateProgressButton, g.a(a10));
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
    public static o9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_agent_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84149a;
    }
}
