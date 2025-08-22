package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class t1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85400a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f85401b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85402c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f85403d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85404e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85405f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85406g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f85407h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f85408i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f85409j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f85410k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPMaterialToolBar f85411l;

    private t1(@NonNull NestedScrollView nestedScrollView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f85400a = nestedScrollView;
        this.f85401b = tPSingleLineItemView;
        this.f85402c = tPConstraintCardView;
        this.f85403d = tPSingleLineItemView2;
        this.f85404e = textView;
        this.f85405f = textView2;
        this.f85406g = textView3;
        this.f85407h = imageView;
        this.f85408i = imageView2;
        this.f85409j = textView4;
        this.f85410k = imageView3;
        this.f85411l = tPMaterialToolBar;
    }

    @NonNull
    public static t1 a(@NonNull View view) {
        int i10 = R.id.auto_backup_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.auto_backup_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.auto_fail_cl;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.auto_fail_cl);
            if (tPConstraintCardView != null) {
                i10 = R.id.backup_btn;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.backup_btn);
                if (tPSingleLineItemView2 != null) {
                    i10 = R.id.backup_content_tv;
                    TextView textView = (TextView) d.a(view, R.id.backup_content_tv);
                    if (textView != null) {
                        i10 = R.id.backup_time_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.backup_time_tv);
                        if (textView2 != null) {
                            i10 = R.id.backup_title_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.backup_title_tv);
                            if (textView3 != null) {
                                i10 = R.id.cloud_iv;
                                ImageView imageView = (ImageView) d.a(view, R.id.cloud_iv);
                                if (imageView != null) {
                                    i10 = R.id.fail_close_iv;
                                    ImageView imageView2 = (ImageView) d.a(view, R.id.fail_close_iv);
                                    if (imageView2 != null) {
                                        i10 = R.id.fail_tip;
                                        TextView textView4 = (TextView) d.a(view, R.id.fail_tip);
                                        if (textView4 != null) {
                                            i10 = R.id.fail_warning_iv;
                                            ImageView imageView3 = (ImageView) d.a(view, R.id.fail_warning_iv);
                                            if (imageView3 != null) {
                                                i10 = R.id.toolbar;
                                                TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view, R.id.toolbar);
                                                if (tPMaterialToolBar != null) {
                                                    return new t1((NestedScrollView) view, tPSingleLineItemView, tPConstraintCardView, tPSingleLineItemView2, textView, textView2, textView3, imageView, imageView2, textView4, imageView3, tPMaterialToolBar);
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
    public static t1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_config_backup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85400a;
    }
}
