package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33440a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final e0 f33441b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final e0 f33442c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final e0 f33443d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f33444e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33445f;

    private m(@NonNull NestedScrollView nestedScrollView, @NonNull e0 e0Var, @NonNull e0 e0Var2, @NonNull e0 e0Var3, @NonNull TPTextView tPTextView, @NonNull TextView textView) {
        this.f33440a = nestedScrollView;
        this.f33441b = e0Var;
        this.f33442c = e0Var2;
        this.f33443d = e0Var3;
        this.f33444e = tPTextView;
        this.f33445f = textView;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = c.e.item_custom;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            e0 a11 = e0.a(a10);
            i10 = c.e.item_smart;
            View a12 = d.a(view, i10);
            if (a12 != null) {
                e0 a13 = e0.a(a12);
                i10 = c.e.item_standby;
                View a14 = d.a(view, i10);
                if (a14 != null) {
                    e0 a15 = e0.a(a14);
                    i10 = c.e.title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        i10 = c.e.tv_tips;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            return new m((NestedScrollView) view, a11, a13, a15, tPTextView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_guide_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33440a;
    }
}
