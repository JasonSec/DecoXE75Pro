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
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80996a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f80997b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f80998c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f80999d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f81000e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f81001f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f81002g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f81003h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81004i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextView f81005j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f81006k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f81007l;

    private cc(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull Button button, @NonNull Button button2, @NonNull Button button3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull g gVar) {
        this.f80996a = constraintLayout;
        this.f80997b = barrier;
        this.f80998c = button;
        this.f80999d = button2;
        this.f81000e = button3;
        this.f81001f = tPSingleLineItemView;
        this.f81002g = tPSingleLineItemView2;
        this.f81003h = imageView;
        this.f81004i = textView;
        this.f81005j = tPTextView;
        this.f81006k = tPConstraintCardView;
        this.f81007l = gVar;
    }

    @NonNull
    public static cc a(@NonNull View view) {
        int i10 = R.id.barrier;
        Barrier barrier = (Barrier) d.a(view, R.id.barrier);
        if (barrier != null) {
            i10 = R.id.btn_add_another;
            Button button = (Button) d.a(view, R.id.btn_add_another);
            if (button != null) {
                i10 = R.id.btn_done;
                Button button2 = (Button) d.a(view, R.id.btn_done);
                if (button2 != null) {
                    i10 = R.id.btn_mount;
                    Button button3 = (Button) d.a(view, R.id.btn_mount);
                    if (button3 != null) {
                        i10 = R.id.btn_mount_outdoor;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.btn_mount_outdoor);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.btn_mount_poe;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.btn_mount_poe);
                            if (tPSingleLineItemView2 != null) {
                                i10 = R.id.device_iv;
                                ImageView imageView = (ImageView) d.a(view, R.id.device_iv);
                                if (imageView != null) {
                                    i10 = R.id.mounting_tip;
                                    TextView textView = (TextView) d.a(view, R.id.mounting_tip);
                                    if (textView != null) {
                                        i10 = R.id.onboarding_success_title;
                                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.onboarding_success_title);
                                        if (tPTextView != null) {
                                            i10 = R.id.poe_outdoor_card;
                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.poe_outdoor_card);
                                            if (tPConstraintCardView != null) {
                                                i10 = R.id.toolbar;
                                                View a10 = d.a(view, R.id.toolbar);
                                                if (a10 != null) {
                                                    return new cc((ConstraintLayout) view, barrier, button, button2, button3, tPSingleLineItemView, tPSingleLineItemView2, imageView, textView, tPTextView, tPConstraintCardView, g.a(a10));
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
    public static cc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_re_onboarding_successful, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80996a;
    }
}
