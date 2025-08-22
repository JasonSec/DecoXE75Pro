package j8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.scaffold.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48247a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48248b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f48249c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f48250d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f48251e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48252f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f48253g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48254h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f48255i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f48256j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48257k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f48258l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f48259m;

    private e(@NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull ImageView imageView3, @NonNull TextView textView2, @NonNull Button button2, @NonNull ImageView imageView4, @NonNull TextView textView3, @NonNull ImageView imageView5, @NonNull TextView textView4) {
        this.f48247a = nestedScrollView;
        this.f48248b = imageView;
        this.f48249c = tPTextView;
        this.f48250d = button;
        this.f48251e = imageView2;
        this.f48252f = textView;
        this.f48253g = imageView3;
        this.f48254h = textView2;
        this.f48255i = button2;
        this.f48256j = imageView4;
        this.f48257k = textView3;
        this.f48258l = imageView5;
        this.f48259m = textView4;
    }

    @NonNull
    public static e a(@NonNull View view) {
        View view2 = view;
        int i10 = c.b.beta_label_iv;
        ImageView imageView = (ImageView) d.a(view2, i10);
        if (imageView != null) {
            i10 = c.b.guide_title;
            TPTextView tPTextView = (TPTextView) d.a(view2, i10);
            if (tPTextView != null) {
                i10 = c.b.home_shield_create_btn;
                Button button = (Button) d.a(view2, i10);
                if (button != null) {
                    i10 = c.b.home_shield_iv;
                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                    if (imageView2 != null) {
                        i10 = c.b.home_shield_note_tv;
                        TextView textView = (TextView) d.a(view2, i10);
                        if (textView != null) {
                            i10 = c.b.home_shield_sample_iv;
                            ImageView imageView3 = (ImageView) d.a(view2, i10);
                            if (imageView3 != null) {
                                i10 = c.b.home_shield_title_tv;
                                TextView textView2 = (TextView) d.a(view2, i10);
                                if (textView2 != null) {
                                    i10 = c.b.kid_shield_create_btn;
                                    Button button2 = (Button) d.a(view2, i10);
                                    if (button2 != null) {
                                        i10 = c.b.kid_shield_iv;
                                        ImageView imageView4 = (ImageView) d.a(view2, i10);
                                        if (imageView4 != null) {
                                            i10 = c.b.kid_shield_note_tv;
                                            TextView textView3 = (TextView) d.a(view2, i10);
                                            if (textView3 != null) {
                                                i10 = c.b.kid_shield_sample_iv;
                                                ImageView imageView5 = (ImageView) d.a(view2, i10);
                                                if (imageView5 != null) {
                                                    i10 = c.b.kid_shield_title_tv;
                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                    if (textView4 != null) {
                                                        return new e((NestedScrollView) view2, imageView, tPTextView, button, imageView2, textView, imageView3, textView2, button2, imageView4, textView3, imageView5, textView4);
                                                    }
                                                }
                                            }
                                        }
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
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0335c.sheet_parent_control_avira_guide_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48247a;
    }
}
