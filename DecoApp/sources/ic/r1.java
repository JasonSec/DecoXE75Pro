package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;

public final class r1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66742a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPThreeLineItemView f66743b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final View f66744c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ProgressBar f66745d;

    private r1(@NonNull ConstraintLayout constraintLayout, @NonNull TPThreeLineItemView tPThreeLineItemView, @NonNull View view, @NonNull ProgressBar progressBar) {
        this.f66742a = constraintLayout;
        this.f66743b = tPThreeLineItemView;
        this.f66744c = view;
        this.f66745d = progressBar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = com.tplink.lib.networktoolsbox.c.i.device_item_divider;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.r1 a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.lib.networktoolsbox.c.i.device_content_tp_iv
            android.view.View r1 = t1.d.a(r4, r0)
            com.tplink.design.list.TPThreeLineItemView r1 = (com.tplink.design.list.TPThreeLineItemView) r1
            if (r1 == 0) goto L_0x0024
            int r0 = com.tplink.lib.networktoolsbox.c.i.device_item_divider
            android.view.View r2 = t1.d.a(r4, r0)
            if (r2 == 0) goto L_0x0024
            int r0 = com.tplink.lib.networktoolsbox.c.i.device_scanning_pb
            android.view.View r3 = t1.d.a(r4, r0)
            android.widget.ProgressBar r3 = (android.widget.ProgressBar) r3
            if (r3 == 0) goto L_0x0024
            ic.r1 r0 = new ic.r1
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r0.<init>(r4, r1, r2, r3)
            return r0
        L_0x0024:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.r1.a(android.view.View):ic.r1");
    }

    @NonNull
    public static r1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_layout_terminal_search_device_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66742a;
    }
}
