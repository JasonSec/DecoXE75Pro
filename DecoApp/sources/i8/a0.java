package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class a0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f47991a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f47992b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f47993c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f47994d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f47995e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f47996f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f47997g;

    private a0(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextView tPTextView) {
        this.f47991a = nestedScrollView;
        this.f47992b = button;
        this.f47993c = textView;
        this.f47994d = tPTextViewDrawable;
        this.f47995e = tPTextViewDrawable2;
        this.f47996f = tPTextViewDrawable3;
        this.f47997g = tPTextView;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        int i10 = c.C0331c.btn_got_it;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0331c.offline_content;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0331c.offline_tip_1;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
                if (tPTextViewDrawable != null) {
                    i10 = c.C0331c.offline_tip_2;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
                    if (tPTextViewDrawable2 != null) {
                        i10 = c.C0331c.offline_tip_3;
                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                        if (tPTextViewDrawable3 != null) {
                            i10 = c.C0331c.offline_title;
                            TPTextView tPTextView = (TPTextView) d.a(view, i10);
                            if (tPTextView != null) {
                                return new a0((NestedScrollView) view, button, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_profile_offline, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f47991a;
    }
}
