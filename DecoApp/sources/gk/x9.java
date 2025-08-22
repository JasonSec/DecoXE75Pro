package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class x9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86386a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ti f86387b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final qj f86388c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final nj f86389d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final rj f86390e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final oj f86391f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final pj f86392g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ek f86393h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final mj f86394i;

    private x9(@NonNull NestedScrollView nestedScrollView, @NonNull ti tiVar, @NonNull qj qjVar, @NonNull nj njVar, @NonNull rj rjVar, @NonNull oj ojVar, @NonNull pj pjVar, @NonNull ek ekVar, @NonNull mj mjVar) {
        this.f86386a = nestedScrollView;
        this.f86387b = tiVar;
        this.f86388c = qjVar;
        this.f86389d = njVar;
        this.f86390e = rjVar;
        this.f86391f = ojVar;
        this.f86392g = pjVar;
        this.f86393h = ekVar;
        this.f86394i = mjVar;
    }

    @NonNull
    public static x9 a(@NonNull View view) {
        int i10 = R.id.ll_auto_update_entry;
        View a10 = d.a(view, R.id.ll_auto_update_entry);
        if (a10 != null) {
            ti a11 = ti.a(a10);
            i10 = R.id.ll_sync_fail;
            View a12 = d.a(view, R.id.ll_sync_fail);
            if (a12 != null) {
                qj a13 = qj.a(a12);
                i10 = R.id.ll_update_content;
                View a14 = d.a(view, R.id.ll_update_content);
                if (a14 != null) {
                    nj a15 = nj.a(a14);
                    i10 = R.id.ll_update_download;
                    View a16 = d.a(view, R.id.ll_update_download);
                    if (a16 != null) {
                        rj a17 = rj.a(a16);
                        i10 = R.id.ll_update_loading;
                        View a18 = d.a(view, R.id.ll_update_loading);
                        if (a18 != null) {
                            oj a19 = oj.a(a18);
                            i10 = R.id.ll_update_remain;
                            View a20 = d.a(view, R.id.ll_update_remain);
                            if (a20 != null) {
                                pj a21 = pj.a(a20);
                                i10 = R.id.manager_tip_layout;
                                View a22 = d.a(view, R.id.manager_tip_layout);
                                if (a22 != null) {
                                    ek a23 = ek.a(a22);
                                    i10 = R.id.rl_check_fail;
                                    View a24 = d.a(view, R.id.rl_check_fail);
                                    if (a24 != null) {
                                        return new x9((NestedScrollView) view, a11, a13, a15, a17, a19, a21, a23, mj.a(a24));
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
    public static x9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_firmware, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86386a;
    }
}
