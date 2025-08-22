package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84753a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84754b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f84755c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f84756d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f84757e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f84758f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f84759g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84760h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f84761i;

    private qj(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPListSectionView tPListSectionView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f84753a = constraintLayout;
        this.f84754b = button;
        this.f84755c = tPListSectionView;
        this.f84756d = tPTextViewDrawable;
        this.f84757e = tPTextViewDrawable2;
        this.f84758f = tPTextViewDrawable3;
        this.f84759g = recyclerView;
        this.f84760h = textView;
        this.f84761i = textView2;
    }

    @NonNull
    public static qj a(@NonNull View view) {
        int i10 = R.id.btn_sync_retry;
        Button button = (Button) d.a(view, R.id.btn_sync_retry);
        if (button != null) {
            i10 = R.id.check_fail_section;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.check_fail_section);
            if (tPListSectionView != null) {
                i10 = R.id.check_fail_tip1;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.check_fail_tip1);
                if (tPTextViewDrawable != null) {
                    i10 = R.id.check_fail_tip2;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.check_fail_tip2);
                    if (tPTextViewDrawable2 != null) {
                        i10 = R.id.check_fail_tip3;
                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.check_fail_tip3);
                        if (tPTextViewDrawable3 != null) {
                            i10 = R.id.rv_sync_list;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.rv_sync_list);
                            if (recyclerView != null) {
                                i10 = R.id.sync_fail_tip_tv;
                                TextView textView = (TextView) d.a(view, R.id.sync_fail_tip_tv);
                                if (textView != null) {
                                    i10 = R.id.sync_fail_tv;
                                    TextView textView2 = (TextView) d.a(view, R.id.sync_fail_tv);
                                    if (textView2 != null) {
                                        return new qj((ConstraintLayout) view, button, tPListSectionView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, recyclerView, textView, textView2);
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
    public static qj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firmware_sync_fail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84753a;
    }
}
