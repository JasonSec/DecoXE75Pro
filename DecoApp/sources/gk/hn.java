package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82479a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82480b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82481c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f82482d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82483e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f82484f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f82485g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final NestedScrollView f82486h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f82487i;

    private hn(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView2, @NonNull NestedScrollView nestedScrollView2, @NonNull TPTextView tPTextView) {
        this.f82479a = nestedScrollView;
        this.f82480b = textView;
        this.f82481c = tPConstraintCardView;
        this.f82482d = imageView;
        this.f82483e = textView2;
        this.f82484f = button;
        this.f82485g = imageView2;
        this.f82486h = nestedScrollView2;
        this.f82487i = tPTextView;
    }

    @NonNull
    public static hn a(@NonNull View view) {
        int i10 = R.id.random_mac_guide_action;
        TextView textView = (TextView) d.a(view, R.id.random_mac_guide_action);
        if (textView != null) {
            i10 = R.id.random_mac_guide_action_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.random_mac_guide_action_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.random_mac_guide_action_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.random_mac_guide_action_iv);
                if (imageView != null) {
                    i10 = R.id.random_mac_guide_content;
                    TextView textView2 = (TextView) d.a(view, R.id.random_mac_guide_content);
                    if (textView2 != null) {
                        i10 = R.id.random_mac_guide_done;
                        Button button = (Button) d.a(view, R.id.random_mac_guide_done);
                        if (button != null) {
                            i10 = R.id.random_mac_guide_iv;
                            ImageView imageView2 = (ImageView) d.a(view, R.id.random_mac_guide_iv);
                            if (imageView2 != null) {
                                NestedScrollView nestedScrollView = (NestedScrollView) view;
                                i10 = R.id.random_mac_guide_tittle;
                                TPTextView tPTextView = (TPTextView) d.a(view, R.id.random_mac_guide_tittle);
                                if (tPTextView != null) {
                                    return new hn(nestedScrollView, textView, tPConstraintCardView, imageView, textView2, button, imageView2, nestedScrollView, tPTextView);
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
    public static hn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_random_mac_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82479a;
    }
}
