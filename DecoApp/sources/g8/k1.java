package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class k1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f47370a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47371b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f47372c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47373d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f47374e;

    private k1(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull Button button) {
        this.f47370a = nestedScrollView;
        this.f47371b = textView;
        this.f47372c = tPTextView;
        this.f47373d = textView2;
        this.f47374e = button;
    }

    @NonNull
    public static k1 a(@NonNull View view) {
        int i10 = c.d.block_moved_detail_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.block_moved_tv;
            TPTextView tPTextView = (TPTextView) d.a(view, i10);
            if (tPTextView != null) {
                i10 = c.d.block_moved_web_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.d.got_it_btn;
                    Button button = (Button) d.a(view, i10);
                    if (button != null) {
                        return new k1((NestedScrollView) view, textView, tPTextView, textView2, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.mp_hs_sheet_parent_control_block_feature_movement_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f47370a;
    }
}
