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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83687a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83688b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83689c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83690d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83691e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f83692f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f83693g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f83694h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f83695i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f83696j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPUnderlineButton f83697k;

    private mc(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull g gVar, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f83687a = constraintLayout;
        this.f83688b = imageView;
        this.f83689c = textView;
        this.f83690d = textView2;
        this.f83691e = textView3;
        this.f83692f = tPTextView;
        this.f83693g = recyclerView;
        this.f83694h = tPConstraintCardView;
        this.f83695i = button;
        this.f83696j = gVar;
        this.f83697k = tPUnderlineButton;
    }

    @NonNull
    public static mc a(@NonNull View view) {
        int i10 = R.id.device_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.device_iv);
        if (imageView != null) {
            i10 = R.id.device_mac;
            TextView textView = (TextView) d.a(view, R.id.device_mac);
            if (textView != null) {
                i10 = R.id.device_model;
                TextView textView2 = (TextView) d.a(view, R.id.device_model);
                if (textView2 != null) {
                    i10 = R.id.found_device_tip;
                    TextView textView3 = (TextView) d.a(view, R.id.found_device_tip);
                    if (textView3 != null) {
                        i10 = R.id.found_device_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.found_device_title);
                        if (tPTextView != null) {
                            i10 = R.id.found_multi_device_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.found_multi_device_rv);
                            if (recyclerView != null) {
                                i10 = R.id.found_single_device_card;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.found_single_device_card);
                                if (tPConstraintCardView != null) {
                                    i10 = R.id.set_device_btn;
                                    Button button = (Button) d.a(view, R.id.set_device_btn);
                                    if (button != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            g a11 = g.a(a10);
                                            i10 = R.id.try_again_btn;
                                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.try_again_btn);
                                            if (tPUnderlineButton != null) {
                                                return new mc((ConstraintLayout) view, imageView, textView, textView2, textView3, tPTextView, recyclerView, tPConstraintCardView, button, a11, tPUnderlineButton);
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
    public static mc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_tss_onboarding_not_found, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83687a;
    }
}
