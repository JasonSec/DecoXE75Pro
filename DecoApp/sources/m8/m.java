package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.design.widget.NumberProgressView;
import com.tplink.apps.feature.report.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48735a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f48736b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f48737c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f48738d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NumberProgressView f48739e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48740f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48741g;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull NumberProgressView numberProgressView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f48735a = constraintLayout;
        this.f48736b = materialDivider;
        this.f48737c = imageView;
        this.f48738d = tPTextView;
        this.f48739e = numberProgressView;
        this.f48740f = textView;
        this.f48741g = textView2;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = c.e.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.e.iv_app_icon;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.e.iv_index;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    i10 = c.e.progress_app;
                    NumberProgressView numberProgressView = (NumberProgressView) d.a(view, i10);
                    if (numberProgressView != null) {
                        i10 = c.e.tv_app_name;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.e.tv_progress;
                            TextView textView2 = (TextView) d.a(view, i10);
                            if (textView2 != null) {
                                return new m((ConstraintLayout) view, materialDivider, imageView, tPTextView, numberProgressView, textView, textView2);
                            }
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
        View inflate = layoutInflater.inflate(c.f.item_report_used_app, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48735a;
    }
}
