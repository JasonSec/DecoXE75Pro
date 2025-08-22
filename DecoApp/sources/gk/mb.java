package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83678a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f83679b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83680c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83681d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83682e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f83683f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPWheelView f83684g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageButton f83685h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f83686i;

    private mb(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TPWheelView tPWheelView, @NonNull ImageButton imageButton, @NonNull g gVar) {
        this.f83678a = constraintLayout;
        this.f83679b = tPTwoLineItemView;
        this.f83680c = tPConstraintCardView;
        this.f83681d = textView;
        this.f83682e = textView2;
        this.f83683f = tPTextView;
        this.f83684g = tPWheelView;
        this.f83685h = imageButton;
        this.f83686i = gVar;
    }

    @NonNull
    public static mb a(@NonNull View view) {
        int i10 = R.id.auto_update_time;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.auto_update_time);
        if (tPTwoLineItemView != null) {
            i10 = R.id.auto_update_time_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.auto_update_time_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.auto_update_time_note;
                TextView textView = (TextView) d.a(view, R.id.auto_update_time_note);
                if (textView != null) {
                    i10 = R.id.auto_update_time_tips_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.auto_update_time_tips_tv);
                    if (textView2 != null) {
                        i10 = R.id.auto_update_time_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.auto_update_time_title);
                        if (tPTextView != null) {
                            i10 = R.id.loop_view;
                            TPWheelView tPWheelView = (TPWheelView) d.a(view, R.id.loop_view);
                            if (tPWheelView != null) {
                                i10 = R.id.primary_button;
                                ImageButton imageButton = (ImageButton) d.a(view, R.id.primary_button);
                                if (imageButton != null) {
                                    i10 = R.id.toolbar;
                                    View a10 = d.a(view, R.id.toolbar);
                                    if (a10 != null) {
                                        return new mb((ConstraintLayout) view, tPTwoLineItemView, tPConstraintCardView, textView, textView2, tPTextView, tPWheelView, imageButton, g.a(a10));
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
    public static mb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_onboarding_auto_update, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83678a;
    }
}
