package skin.support.tpdesign.switchmaterial;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.google.android.material.color.n;
import com.google.android.material.internal.j0;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.tplink.design.extentions.e;
import com.tplink.design.switchmaterial.TPSwitch;
import fq.b;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.design.widget.b;
import skin.support.widget.c;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.k;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB'\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D\u0012\b\b\u0002\u0010F\u001a\u00020\n¢\u0006\u0004\bG\u0010HJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0014J\u0012\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0016J\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0016J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0014J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016J0\u0010\u001b\u001a\u00020\b2\b\b\u0001\u0010\u0017\u001a\u00020\n2\b\b\u0001\u0010\u0018\u001a\u00020\n2\b\b\u0001\u0010\u0019\u001a\u00020\n2\b\b\u0001\u0010\u001a\u001a\u00020\nH\u0016J0\u0010\u001e\u001a\u00020\b2\b\b\u0001\u0010\u001c\u001a\u00020\n2\b\b\u0001\u0010\u0018\u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\n2\b\b\u0001\u0010\u001a\u001a\u00020\nH\u0016J\u001c\u0010#\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010$\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0012\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010*\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\u0012\u0010+\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\b\u0010,\u001a\u00020\bH\u0016R\u0016\u0010/\u001a\u0004\u0018\u00010\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006K"}, d2 = {"Lskin/support/tpdesign/switchmaterial/SkinTPSwitch;", "Lcom/tplink/design/switchmaterial/TPSwitch;", "Lskin/support/widget/h;", "Lz2/a;", "getElevationOverlayProvider", "Landroid/content/res/ColorStateList;", "getSkinColorsThumbTintList", "getSkinColorsTrackTintList", "Lkotlin/d1;", "onAttachedToWindow", "", "resId", "setButtonDrawable", "tint", "setButtonTintList", "setBackgroundResource", "setBackgroundTintList", "setThumbTintList", "setTrackTintList", "drawableStateChanged", "setTextAppearance", "Landroid/content/Context;", "context", "start", "top", "end", "bottom", "setCompoundDrawablesRelativeWithIntrinsicBounds", "left", "right", "setCompoundDrawablesWithIntrinsicBounds", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "setLoadingDrawableResource", "Landroid/graphics/drawable/Drawable;", "loadingDrawable", "setLoadingDrawable", "Landroid/graphics/PorterDuff$Mode;", "tintMode", "setTrackTintMode", "setThumbTintMode", "applySkin", "M5", "Lz2/a;", "elevationOverlayProviderProxy", "Lskin/support/widget/k;", "G6", "Lskin/support/widget/k;", "textHelper", "Lskin/support/design/widget/b;", "P7", "Lskin/support/design/widget/b;", "compatSwitchHelper", "Lskin/support/widget/a;", "S7", "Lskin/support/widget/a;", "backgroundTintHelper", "Lskin/support/widget/c;", "P9", "Lskin/support/widget/c;", "compoundButtonHelper", "Lgq/a;", "sa", "Lgq/a;", "loadingCompoundButtonHelper", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cc", "a", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPSwitch extends TPSwitch implements h {
    @NotNull

    /* renamed from: cc  reason: collision with root package name */
    private static final a f104215cc = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull
    @Deprecated

    /* renamed from: dc  reason: collision with root package name */
    public static final int[][] f104216dc = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    @Nullable
    private k G6;
    @Nullable
    private final z2.a M5;
    @NotNull
    private final b P7;
    @Nullable
    private c P9;
    @Nullable
    private skin.support.widget.a S7;
    @NotNull

    /* renamed from: sa  reason: collision with root package name */
    private final gq.a f104217sa;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lskin/support/tpdesign/switchmaterial/SkinTPSwitch$a;", "", "", "", "SKIN_ENABLED_CHECKED_STATES", "[[I", "a", "()[[I", "<init>", "()V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final int[][] a() {
            return SkinTPSwitch.f104216dc;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSwitch(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSwitch(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSwitch(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.G6 = new k(this);
        b bVar = new b(this);
        this.P7 = bVar;
        this.S7 = new skin.support.widget.a(this);
        this.P9 = new c(this);
        e switchHelper = getSwitchHelper();
        f0.m(switchHelper);
        gq.a aVar = new gq.a(switchHelper);
        this.f104217sa = aVar;
        this.M5 = getElevationOverlayProvider();
        c cVar = this.P9;
        if (cVar != null) {
            cVar.d(attributeSet, i10);
        }
        skin.support.widget.a aVar2 = this.S7;
        if (aVar2 != null) {
            aVar2.d(attributeSet, i10);
        }
        bVar.g(attributeSet, i10);
        k kVar = this.G6;
        if (kVar != null) {
            kVar.l(attributeSet, i10);
        }
        aVar.c(attributeSet, i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPSwitch(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.switchStyle : i10);
    }

    private final z2.a getElevationOverlayProvider() {
        try {
            Field declaredField = SwitchMaterial.class.getDeclaredField("y2");
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            return (z2.a) (declaredField != null ? declaredField.get(this) : null);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    @SuppressLint({"RestrictedApi"})
    private final ColorStateList getSkinColorsThumbTintList() {
        if (this.M5 == null) {
            return null;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{b.c.colorOnPrimary, b.c.colorControlActivated});
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…r.colorControlActivated))");
        int b10 = d.b(obtainStyledAttributes.getResourceId(0, 0));
        int b11 = d.b(obtainStyledAttributes.getResourceId(1, 0));
        if (b10 == 0 || b11 == 0) {
            return null;
        }
        obtainStyledAttributes.recycle();
        int e10 = skin.support.content.res.e.e(getContext(), b10);
        int e11 = skin.support.content.res.e.e(getContext(), b11);
        float dimension = getResources().getDimension(b.f.mtrl_switch_thumb_elevation);
        if (this.M5.l()) {
            dimension += j0.n(this);
        }
        int e12 = this.M5.e(e10, dimension);
        int[][] iArr = f104216dc;
        int[] iArr2 = new int[iArr.length];
        iArr2[0] = n.o(e10, e11, 1.0f);
        iArr2[1] = e12;
        iArr2[2] = n.o(e10, e11, 0.38f);
        iArr2[3] = e12;
        return new ColorStateList(iArr, iArr2);
    }

    private final ColorStateList getSkinColorsTrackTintList() {
        int[][] iArr = f104216dc;
        int[] iArr2 = new int[iArr.length];
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{b.c.colorSurface, b.c.colorControlActivated, b.c.colorOnSurface});
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…e\n            )\n        )");
        int b10 = d.b(obtainStyledAttributes.getResourceId(0, 0));
        int b11 = d.b(obtainStyledAttributes.getResourceId(1, 0));
        int b12 = d.b(obtainStyledAttributes.getResourceId(2, 0));
        if (b10 == 0 || b11 == 0 || b12 == 0) {
            return null;
        }
        obtainStyledAttributes.recycle();
        int e10 = skin.support.content.res.e.e(getContext(), b10);
        int e11 = skin.support.content.res.e.e(getContext(), b11);
        int e12 = skin.support.content.res.e.e(getContext(), b12);
        iArr2[0] = n.o(e10, e11, 0.54f);
        iArr2[1] = n.o(e10, e12, 0.32f);
        iArr2[2] = n.o(e10, e11, 0.12f);
        iArr2[3] = n.o(e10, e12, 0.12f);
        return new ColorStateList(iArr, iArr2);
    }

    public void applySkin() {
        c cVar = this.P9;
        if (cVar != null) {
            cVar.a();
        }
        skin.support.widget.a aVar = this.S7;
        if (aVar != null) {
            aVar.a();
        }
        this.P7.a();
        k kVar = this.G6;
        if (kVar != null) {
            kVar.a();
        }
        this.f104217sa.a();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c cVar = this.P9;
        if (cVar != null) {
            cVar.c();
        }
        skin.support.widget.a aVar = this.S7;
        if (aVar != null) {
            aVar.c();
        }
        k kVar = this.G6;
        if (kVar != null) {
            kVar.e();
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q() && !this.P7.e()) {
            setThumbTintList(getSkinColorsThumbTintList());
        }
        if (q() && !this.P7.f()) {
            setTrackTintList(getSkinColorsTrackTintList());
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        skin.support.widget.a aVar = this.S7;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        skin.support.widget.a aVar = this.S7;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setButtonDrawable(@DrawableRes int i10) {
        super.setButtonDrawable(i10);
        c cVar = this.P9;
        if (cVar != null) {
            cVar.e(i10);
        }
    }

    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        super.setButtonTintList(colorStateList);
        c cVar = this.P9;
        if (cVar != null) {
            cVar.f(colorStateList);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.G6;
        if (kVar != null) {
            kVar.n(i10, i11, i12, i13);
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        k kVar = this.G6;
        if (kVar != null) {
            kVar.o(i10, i11, i12, i13);
        }
    }

    public void setLoadingDrawable(@Nullable Drawable drawable) {
        super.setLoadingDrawable(drawable);
        this.f104217sa.d(0);
    }

    public void setLoadingDrawableResource(int i10) {
        super.setLoadingDrawableResource(i10);
        this.f104217sa.d(i10);
    }

    public void setText(@Nullable CharSequence charSequence, @Nullable TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        k kVar = this.G6;
        if (kVar != null) {
            kVar.p();
        }
    }

    public void setTextAppearance(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextAppearance(@Nullable Context context, int i10) {
        super.setTextAppearance(context, i10);
        k kVar = this.G6;
        if (kVar != null) {
            kVar.q(context, i10);
        }
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        super.setThumbTintList(colorStateList);
        this.P7.h(colorStateList);
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        this.P7.a();
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        super.setTrackTintList(colorStateList);
        this.P7.i(colorStateList);
    }

    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        this.P7.a();
    }
}
