package com.tplink.design.picker.internal;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.design.picker.TPWheelView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0017B'\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004R*\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/design/picker/internal/TPWheelAmPmView;", "Lcom/tplink/design/picker/TPWheelView;", "Lkotlin/d1;", "updateData", "", "isAm", "isPm", "Luk/a;", "value", "amPmTextHandler", "Luk/a;", "getAmPmTextHandler", "()Luk/a;", "setAmPmTextHandler", "(Luk/a;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPWheelAmPmView extends TPWheelView {
    @NotNull
    private uk.a amPmTextHandler;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/design/picker/internal/TPWheelAmPmView$a;", "Luk/a;", "Landroid/content/Context;", "context", "", "a", "b", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements uk.a {
        @NotNull
        public String a(@NotNull Context context) {
            f0.p(context, "context");
            String string = context.getString(b.o.material_timepicker_am);
            f0.o(string, "context.getString(R.string.material_timepicker_am)");
            return string;
        }

        @NotNull
        public String b(@NotNull Context context) {
            f0.p(context, "context");
            String string = context.getString(b.o.material_timepicker_pm);
            f0.o(string, "context.getString(R.string.material_timepicker_pm)");
            return string;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelAmPmView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelAmPmView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelAmPmView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.amPmTextHandler = new a();
        updateData();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWheelAmPmView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void updateData() {
        ArrayList arrayList = new ArrayList();
        uk.a aVar = this.amPmTextHandler;
        Context context = getContext();
        f0.o(context, "context");
        arrayList.add(aVar.a(context));
        uk.a aVar2 = this.amPmTextHandler;
        Context context2 = getContext();
        f0.o(context2, "context");
        arrayList.add(aVar2.b(context2));
        setData(arrayList);
    }

    @NotNull
    public final uk.a getAmPmTextHandler() {
        return this.amPmTextHandler;
    }

    public final boolean isAm() {
        return getSelectedPosition() == 0;
    }

    public final boolean isPm() {
        return getSelectedPosition() == 1;
    }

    public final void setAmPmTextHandler(@NotNull uk.a aVar) {
        f0.p(aVar, "value");
        if (!f0.g(aVar, this.amPmTextHandler)) {
            this.amPmTextHandler = aVar;
            updateData();
        }
    }
}
