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
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ub implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85694a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f85695b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f85696c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f85697d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85698e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85699f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f85700g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f85701h;

    private ub(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f85694a = constraintLayout;
        this.f85695b = tPUnderlineButton;
        this.f85696c = button;
        this.f85697d = imageView;
        this.f85698e = textView;
        this.f85699f = textView2;
        this.f85700g = tPTextView;
        this.f85701h = gVar;
    }

    @NonNull
    public static ub a(@NonNull View view) {
        int i10 = R.id.btn_bottom_tip;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.btn_bottom_tip);
        if (tPUnderlineButton != null) {
            i10 = R.id.btn_have_poe_power;
            Button button = (Button) d.a(view, R.id.btn_have_poe_power);
            if (button != null) {
                i10 = R.id.device_image;
                ImageView imageView = (ImageView) d.a(view, R.id.device_image);
                if (imageView != null) {
                    i10 = R.id.poe_power_content;
                    TextView textView = (TextView) d.a(view, R.id.poe_power_content);
                    if (textView != null) {
                        i10 = R.id.poe_power_tip;
                        TextView textView2 = (TextView) d.a(view, R.id.poe_power_tip);
                        if (textView2 != null) {
                            i10 = R.id.poe_power_title;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.poe_power_title);
                            if (tPTextView != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new ub((ConstraintLayout) view, tPUnderlineButton, button, imageView, textView, textView2, tPTextView, g.a(a10));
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
    public static ub c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ub d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_poe_switch_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85694a;
    }
}
