package com.tplink.apps.design.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tplink.apps.design.c;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0018B)\b\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/design/widget/PswStrengthView;", "Landroid/widget/LinearLayout;", "Lcom/tplink/apps/design/widget/PswStrengthView$Strength;", "strength", "Lkotlin/d1;", "b", "", "score", "a", "", "setStrength", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "leftView", "middleView", "c", "rightView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Strength", "design_release"}, k = 1, mv = {1, 7, 1})
public class PswStrengthView extends LinearLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f29699a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ImageView f29700b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ImageView f29701c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/design/widget/PswStrengthView$Strength;", "", "(Ljava/lang/String;I)V", "LOW", "MIDDLE", "HIGH", "design_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Strength {
        LOW,
        MIDDLE,
        HIGH
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f29702a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.tplink.apps.design.widget.PswStrengthView$Strength[] r0 = com.tplink.apps.design.widget.PswStrengthView.Strength.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.design.widget.PswStrengthView$Strength r1 = com.tplink.apps.design.widget.PswStrengthView.Strength.LOW     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.design.widget.PswStrengthView$Strength r1 = com.tplink.apps.design.widget.PswStrengthView.Strength.MIDDLE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.design.widget.PswStrengthView$Strength r1 = com.tplink.apps.design.widget.PswStrengthView.Strength.HIGH     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f29702a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.design.widget.PswStrengthView.a.<clinit>():void");
        }
    }

    @JvmOverloads
    public PswStrengthView(@Nullable Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
    }

    @JvmOverloads
    public PswStrengthView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
    }

    @JvmOverloads
    public PswStrengthView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(c.h.mp_view_signal_intensity, this);
        View findViewById = findViewById(c.g.strength_left);
        f0.o(findViewById, "findViewById(R.id.strength_left)");
        this.f29699a = (ImageView) findViewById;
        View findViewById2 = findViewById(c.g.strength_middle);
        f0.o(findViewById2, "findViewById(R.id.strength_middle)");
        this.f29700b = (ImageView) findViewById2;
        View findViewById3 = findViewById(c.g.strength_right);
        f0.o(findViewById3, "findViewById(R.id.strength_right)");
        this.f29701c = (ImageView) findViewById3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PswStrengthView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final Strength a(int i10) {
        return i10 <= 20 ? Strength.LOW : i10 <= 40 ? Strength.MIDDLE : Strength.HIGH;
    }

    private final void b(Strength strength) {
        int i10 = a.f29702a[strength.ordinal()];
        if (i10 == 1) {
            this.f29699a.getDrawable().setLevel(2);
            this.f29700b.getDrawable().setLevel(1);
        } else if (i10 == 2) {
            this.f29699a.getDrawable().setLevel(3);
            this.f29700b.getDrawable().setLevel(2);
        } else if (i10 == 3) {
            this.f29699a.getDrawable().setLevel(4);
            this.f29700b.getDrawable().setLevel(3);
            this.f29701c.getDrawable().setLevel(2);
            return;
        } else {
            return;
        }
        this.f29701c.getDrawable().setLevel(1);
    }

    public final void setStrength(int i10) {
        b(a(i10));
    }

    public final void setStrength(@NotNull String str) {
        f0.p(str, "score");
        try {
            setStrength(Integer.parseInt(str));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
