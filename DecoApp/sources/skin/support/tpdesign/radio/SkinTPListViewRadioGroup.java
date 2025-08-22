package skin.support.tpdesign.radio;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.tplink.design.radio.TPListViewRadioGroup;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\u0013"}, d2 = {"Lskin/support/tpdesign/radio/SkinTPListViewRadioGroup;", "Lcom/tplink/design/radio/TPListViewRadioGroup;", "Lskin/support/widget/h;", "Lkotlin/d1;", "j", "applySkin", "", "h", "I", "mBackgroundColorResId", "i", "mThemeColorBackgroundResId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPListViewRadioGroup extends TPListViewRadioGroup implements h {

    /* renamed from: h  reason: collision with root package name */
    private int f104207h;

    /* renamed from: i  reason: collision with root package name */
    private int f104208i;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPListViewRadioGroup(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPListViewRadioGroup(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPListViewRadioGroup(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        m E = m.E(getContext(), attributeSet, b.q.SkinTPListViewRadioGroup, i10, b.p.Widget_TPDesign_TPListViewRadioGroup);
        int i11 = b.q.SkinTPListViewRadioGroup_cardBackgroundColor;
        if (E.A(i11)) {
            this.f104207h = E.s(i11, 0);
        } else {
            this.f104208i = E.s(b.q.SkinTPListViewRadioGroup_android_colorBackground, 0);
        }
        E.G();
        applySkin();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPListViewRadioGroup(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.cardViewStyle : i10);
    }

    private final void j() {
        ColorStateList colorStateList;
        int i10;
        Context context;
        this.f104207h = d.b(this.f104207h);
        int b10 = d.b(this.f104208i);
        this.f104208i = b10;
        if (this.f104207h != 0) {
            colorStateList = e.f(getContext(), this.f104207h);
        } else if (b10 != 0) {
            float[] fArr = new float[3];
            Color.colorToHSV(e.e(getContext(), this.f104208i), fArr);
            if (fArr[2] > 0.5f) {
                context = getContext();
                i10 = b.e.cardview_light_background;
            } else {
                context = getContext();
                i10 = b.e.cardview_dark_background;
            }
            colorStateList = ColorStateList.valueOf(ContextCompat.getColor(context, i10));
        } else {
            colorStateList = null;
        }
        setBackgroundColorResource(colorStateList);
    }

    public void applySkin() {
        j();
    }
}
