package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f80838a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f80839b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f80840c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f80841d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f80842e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80843f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f80844g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f80845h;

    private bt(@NonNull NestedScrollView nestedScrollView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TextView textView2) {
        this.f80838a = nestedScrollView;
        this.f80839b = tPSingleLineItemView;
        this.f80840c = tPConstraintCardView;
        this.f80841d = tPSingleLineItemView2;
        this.f80842e = imageView;
        this.f80843f = textView;
        this.f80844g = tPTextView;
        this.f80845h = textView2;
    }

    @NonNull
    public static bt a(@NonNull View view) {
        int i10 = R.id.time_machine_name;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.time_machine_name);
        if (tPSingleLineItemView != null) {
            i10 = R.id.time_machine_name_card_tv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.time_machine_name_card_tv);
            if (tPConstraintCardView != null) {
                i10 = R.id.time_machine_password;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.time_machine_password);
                if (tPSingleLineItemView2 != null) {
                    i10 = R.id.time_machine_step_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.time_machine_step_iv);
                    if (imageView != null) {
                        i10 = R.id.time_machine_step_text_tv;
                        TextView textView = (TextView) d.a(view, R.id.time_machine_step_text_tv);
                        if (textView != null) {
                            i10 = R.id.time_machine_step_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.time_machine_step_tv);
                            if (tPTextView != null) {
                                i10 = R.id.time_machine_tip_tv;
                                TextView textView2 = (TextView) d.a(view, R.id.time_machine_tip_tv);
                                if (textView2 != null) {
                                    return new bt((NestedScrollView) view, tPSingleLineItemView, tPConstraintCardView, tPSingleLineItemView2, imageView, textView, tPTextView, textView2);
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
    public static bt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_time_machine_guide_page, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f80838a;
    }
}
