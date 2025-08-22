package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83517a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f83518b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final NestedScrollView f83519c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83520d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83521e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f83522f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83523g;

    private lj(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TextView textView3) {
        this.f83517a = constraintLayout;
        this.f83518b = button;
        this.f83519c = nestedScrollView;
        this.f83520d = textView;
        this.f83521e = textView2;
        this.f83522f = tPTextView;
        this.f83523g = textView3;
    }

    @NonNull
    public static lj a(@NonNull View view) {
        int i10 = R.id.got_it_btn;
        Button button = (Button) d.a(view, R.id.got_it_btn);
        if (button != null) {
            i10 = R.id.new_content_nsv;
            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.new_content_nsv);
            if (nestedScrollView != null) {
                i10 = R.id.new_content_title_tv;
                TextView textView = (TextView) d.a(view, R.id.new_content_title_tv);
                if (textView != null) {
                    i10 = R.id.new_content_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.new_content_tv);
                    if (textView2 != null) {
                        i10 = R.id.update_title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.update_title_tv);
                        if (tPTextView != null) {
                            i10 = R.id.version_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.version_tv);
                            if (textView3 != null) {
                                return new lj((ConstraintLayout) view, button, nestedScrollView, textView, textView2, tPTextView, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firmware_auto_update_success, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83517a;
    }
}
