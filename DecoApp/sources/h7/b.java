package h7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.account.accessibility.c;
import com.tplink.design.text.TPTextView;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33174a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final NestedScrollView f33175b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final PAGView f33176c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PAGView f33177d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33178e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33179f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33180g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f33181h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f33182i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextView f33183j;

    private b(@NonNull NestedScrollView nestedScrollView, @NonNull NestedScrollView nestedScrollView2, @NonNull PAGView pAGView, @NonNull PAGView pAGView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2, @NonNull TPTextView tPTextView3) {
        this.f33174a = nestedScrollView;
        this.f33175b = nestedScrollView2;
        this.f33176c = pAGView;
        this.f33177d = pAGView2;
        this.f33178e = textView;
        this.f33179f = textView2;
        this.f33180g = textView3;
        this.f33181h = tPTextView;
        this.f33182i = tPTextView2;
        this.f33183j = tPTextView3;
    }

    @NonNull
    public static b a(@NonNull View view) {
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        int i10 = c.a.pag_view_increase;
        PAGView pAGView = (PAGView) d.a(view, i10);
        if (pAGView != null) {
            i10 = c.a.pag_view_zoom_feature;
            PAGView pAGView2 = (PAGView) d.a(view, i10);
            if (pAGView2 != null) {
                i10 = c.a.tv_content1;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.a.tv_content2;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.a.tv_note;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.a.tv_subtitle1;
                            TPTextView tPTextView = (TPTextView) d.a(view, i10);
                            if (tPTextView != null) {
                                i10 = c.a.tv_subtitle2;
                                TPTextView tPTextView2 = (TPTextView) d.a(view, i10);
                                if (tPTextView2 != null) {
                                    i10 = c.a.tv_title;
                                    TPTextView tPTextView3 = (TPTextView) d.a(view, i10);
                                    if (tPTextView3 != null) {
                                        return new b(nestedScrollView, nestedScrollView, pAGView, pAGView2, textView, textView2, textView3, tPTextView, tPTextView2, tPTextView3);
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
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.md_ad_fragment_font_zoom_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33174a;
    }
}
