package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.lib.networktoolsbox.c;
import t1.c;

public final class e1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66385a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f66386b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66387c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66388d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f66389e;

    private e1(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view) {
        this.f66385a = constraintLayout;
        this.f66386b = constraintLayout2;
        this.f66387c = textView;
        this.f66388d = textView2;
        this.f66389e = view;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0019, code lost:
        r0 = com.tplink.lib.networktoolsbox.c.i.vivider;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.e1 a(@androidx.annotation.NonNull android.view.View r6) {
        /*
            r2 = r6
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            int r0 = com.tplink.lib.networktoolsbox.c.i.tv_port_desc
            android.view.View r1 = t1.d.a(r6, r0)
            r3 = r1
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0029
            int r0 = com.tplink.lib.networktoolsbox.c.i.tv_port_name
            android.view.View r1 = t1.d.a(r6, r0)
            r4 = r1
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x0029
            int r0 = com.tplink.lib.networktoolsbox.c.i.vivider
            android.view.View r5 = t1.d.a(r6, r0)
            if (r5 == 0) goto L_0x0029
            ic.e1 r6 = new ic.e1
            r0 = r6
            r1 = r2
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
        L_0x0029:
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r6 = r6.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.e1.a(android.view.View):ic.e1");
    }

    @NonNull
    public static e1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_port_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66385a;
    }
}
