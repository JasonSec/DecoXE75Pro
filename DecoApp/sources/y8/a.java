package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52694a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f52695b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52696c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52697d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f52698e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f52699f;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f52694a = constraintLayout;
        this.f52695b = button;
        this.f52696c = textView;
        this.f52697d = textView2;
        this.f52698e = tPConstraintCardView;
        this.f52699f = recyclerView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = c.d.add_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.hue_bridge_found_content;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.hue_bridge_found_title;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.d.hue_bridge_list_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.d.hue_bridge_list_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                        if (recyclerView != null) {
                            return new a((ConstraintLayout) view, button, textView, textView2, tPConstraintCardView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_hue_bridge_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52694a;
    }
}
