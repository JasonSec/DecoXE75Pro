package com.tplink.design.picker.internal;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.design.picker.TPWheelView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0004R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/tplink/design/picker/internal/Wheel60View;", "Lcom/tplink/design/picker/TPWheelView;", "", "item", "", "isCompareFormatText", "", "indexOf", "Lkotlin/d1;", "updateData", "Lkotlin/ranges/l;", "range", "Lkotlin/ranges/l;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class Wheel60View extends TPWheelView {
    @NotNull
    private final l range;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Wheel60View(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Wheel60View(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Wheel60View(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.range = u.n2(0, 60);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Wheel60View(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public int indexOf(@Nullable Object obj, boolean z10) {
        if (obj instanceof Integer) {
            l lVar = this.range;
            int m10 = lVar.m();
            int n10 = lVar.n();
            Number number = (Number) obj;
            int intValue = number.intValue();
            boolean z11 = false;
            if (m10 <= intValue && intValue <= n10) {
                z11 = true;
            }
            if (z11) {
                return number.intValue();
            }
        }
        return -1;
    }

    /* access modifiers changed from: protected */
    public final void updateData() {
        ArrayList arrayList = new ArrayList();
        l lVar = this.range;
        int m10 = lVar.m();
        int n10 = lVar.n();
        if (m10 <= n10) {
            while (true) {
                arrayList.add(Integer.valueOf(m10));
                if (m10 == n10) {
                    break;
                }
                m10++;
            }
        }
        setData(arrayList);
    }
}
