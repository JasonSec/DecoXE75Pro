package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83818a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83819b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f83820c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f83821d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f83822e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f83823f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83824g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83825h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f83826i;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ek ekVar, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull g gVar) {
        this.f83818a = constraintLayout;
        this.f83819b = tPConstraintCardView;
        this.f83820c = tPSingleLineItemView;
        this.f83821d = ekVar;
        this.f83822e = tPTextViewDrawable;
        this.f83823f = tPTextViewDrawable2;
        this.f83824g = textView;
        this.f83825h = textView2;
        this.f83826i = gVar;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = R.id.beamforming_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.beamforming_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.beamforming_status_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.beamforming_status_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.manager_tip_layout;
                View a10 = d.a(view, R.id.manager_tip_layout);
                if (a10 != null) {
                    ek a11 = ek.a(a10);
                    i10 = R.id.note_tip1;
                    TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.note_tip1);
                    if (tPTextViewDrawable != null) {
                        i10 = R.id.note_tip2;
                        TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.note_tip2);
                        if (tPTextViewDrawable2 != null) {
                            i10 = R.id.note_tv;
                            TextView textView = (TextView) d.a(view, R.id.note_tv);
                            if (textView != null) {
                                i10 = R.id.tip_tv;
                                TextView textView2 = (TextView) d.a(view, R.id.tip_tv);
                                if (textView2 != null) {
                                    i10 = R.id.toolbar;
                                    View a12 = d.a(view, R.id.toolbar);
                                    if (a12 != null) {
                                        return new n((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, a11, tPTextViewDrawable, tPTextViewDrawable2, textView, textView2, g.a(a12));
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
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_beamforming, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83818a;
    }
}
