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

public final class m0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33446a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f33447b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33448c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33449d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f33450e;

    private m0(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView) {
        this.f33446a = nestedScrollView;
        this.f33447b = textView;
        this.f33448c = textView2;
        this.f33449d = textView3;
        this.f33450e = tPTextView;
    }

    @NonNull
    public static m0 a(@NonNull View view) {
        int i10 = c.e.tips_1_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.tips_2_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.e.tips_3_tv;
                TextView textView3 = (TextView) d.a(view, i10);
                if (textView3 != null) {
                    i10 = c.e.title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        return new m0((NestedScrollView) view, textView, textView2, textView3, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_mode_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33446a;
    }
}
