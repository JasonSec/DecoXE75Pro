package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83786a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83787b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83788c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f83789d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83790e;

    private mp(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2) {
        this.f83786a = nestedScrollView;
        this.f83787b = textView;
        this.f83788c = tPConstraintCardView;
        this.f83789d = recyclerView;
        this.f83790e = textView2;
    }

    @NonNull
    public static mp a(@NonNull View view) {
        int i10 = R.id.led_guide_title;
        TextView textView = (TextView) d.a(view, R.id.led_guide_title);
        if (textView != null) {
            i10 = R.id.led_list_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.led_list_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.led_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.led_list_rv);
                if (recyclerView != null) {
                    i10 = R.id.reset_device_tip;
                    TextView textView2 = (TextView) d.a(view, R.id.reset_device_tip);
                    if (textView2 != null) {
                        return new mp((NestedScrollView) view, textView, tPConstraintCardView, recyclerView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static mp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_led_guide_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83786a;
    }
}
