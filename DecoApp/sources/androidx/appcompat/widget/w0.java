package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.x0;
import androidx.core.graphics.q1;
import org.xmlpull.v1.XmlPullParser;
import skin.support.b;
import skin.support.content.res.e;
import skin.support.content.res.i;

public final class w0 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1642b = "SkinCompatDrawableManager";

    /* renamed from: c  reason: collision with root package name */
    private static final boolean f1643c = false;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final PorterDuff.Mode f1644d = PorterDuff.Mode.SRC_IN;

    /* renamed from: e  reason: collision with root package name */
    private static w0 f1645e;

    /* renamed from: a  reason: collision with root package name */
    private x0 f1646a;

    class a implements x0.g {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1647a = {b.g.abc_textfield_search_default_mtrl_alpha, b.g.abc_textfield_default_mtrl_alpha, b.g.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b  reason: collision with root package name */
        private final int[] f1648b = {b.g.abc_ic_commit_search_api_mtrl_alpha, b.g.abc_seekbar_tick_mark_material, b.g.abc_ic_menu_share_mtrl_alpha, b.g.abc_ic_menu_copy_mtrl_am_alpha, b.g.abc_ic_menu_cut_mtrl_alpha, b.g.abc_ic_menu_selectall_mtrl_alpha, b.g.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c  reason: collision with root package name */
        private final int[] f1649c = {b.g.abc_textfield_activated_mtrl_alpha, b.g.abc_textfield_search_activated_mtrl_alpha, b.g.abc_cab_background_top_mtrl_alpha, b.g.abc_text_cursor_material, b.g.abc_text_select_handle_left_mtrl, b.g.abc_text_select_handle_middle_mtrl, b.g.abc_text_select_handle_right_mtrl};

        /* renamed from: d  reason: collision with root package name */
        private final int[] f1650d = {b.g.abc_popup_background_mtrl_mult, b.g.abc_cab_background_internal_bg, b.g.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: e  reason: collision with root package name */
        private final int[] f1651e = {b.g.abc_tab_indicator_material, b.g.abc_textfield_search_material};

        /* renamed from: f  reason: collision with root package name */
        private final int[] f1652f = {b.g.abc_btn_check_material, b.g.abc_btn_radio_material, b.g.abc_btn_check_material_anim, b.g.abc_btn_radio_material_anim};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(@NonNull Context context) {
            return h(context, 0);
        }

        private ColorStateList h(@NonNull Context context, @ColorInt int i10) {
            int g10 = i.g(context, b.c.colorControlHighlight);
            int d10 = i.d(context, b.c.colorButtonNormal);
            return new ColorStateList(new int[][]{i.f103976b, i.f103985k, i.f103979e, i.f103989o}, new int[]{d10, q1.t(g10, i10), q1.t(g10, i10), i10});
        }

        private ColorStateList i(@NonNull Context context) {
            return h(context, i.g(context, b.c.colorAccent));
        }

        private ColorStateList j(@NonNull Context context) {
            return h(context, i.g(context, b.c.colorButtonNormal));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i10 = b.c.colorSwitchThumbNormal;
            ColorStateList i11 = i.i(context, i10);
            if (i11 == null || !i11.isStateful()) {
                iArr[0] = i.f103976b;
                iArr2[0] = i.d(context, i10);
                iArr[1] = i.f103986l;
                iArr2[1] = i.g(context, b.c.colorControlActivated);
                iArr[2] = i.f103989o;
                iArr2[2] = i.g(context, i10);
            } else {
                int[] iArr3 = i.f103976b;
                iArr[0] = iArr3;
                iArr2[0] = i11.getColorForState(iArr3, 0);
                iArr[1] = i.f103986l;
                iArr2[1] = i.g(context, b.c.colorControlActivated);
                iArr[2] = i.f103989o;
                iArr2[2] = i11.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(@NonNull x0 x0Var, @NonNull Context context, @DimenRes int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable k10 = x0Var.k(context, b.g.abc_star_black_48dp);
            Drawable k11 = x0Var.k(context, b.g.abc_star_half_black_48dp);
            if ((k10 instanceof BitmapDrawable) && k10.getIntrinsicWidth() == dimensionPixelSize && k10.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable2 = (BitmapDrawable) k10;
                bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                k10.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                k10.draw(canvas);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
            if ((k11 instanceof BitmapDrawable) && k11.getIntrinsicWidth() == dimensionPixelSize && k11.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) k11;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                k11.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                k11.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
            layerDrawable.setId(0, 16908288);
            layerDrawable.setId(1, 16908303);
            layerDrawable.setId(2, 16908301);
            return layerDrawable;
        }

        @SuppressLint({"RestrictedApi"})
        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = w0.f1644d;
            }
            drawable.setColorFilter(w0.f(i10, mode));
        }

        public ColorStateList a(@NonNull Context context, int i10) {
            if (i10 == b.g.abc_edit_text_material) {
                return e.f(context, b.e.abc_tint_edittext);
            }
            if (i10 == b.g.abc_switch_track_mtrl_alpha) {
                return e.f(context, b.e.abc_tint_switch_track);
            }
            if (i10 == b.g.abc_switch_thumb_material) {
                return k(context);
            }
            if (i10 == b.g.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i10 == b.g.abc_btn_borderless_material) {
                return g(context);
            }
            if (i10 == b.g.abc_btn_colored_material) {
                return i(context);
            }
            if (i10 == b.g.abc_spinner_mtrl_am_alpha || i10 == b.g.abc_spinner_textfield_background_material) {
                return e.f(context, b.e.abc_tint_spinner);
            }
            if (f(this.f1648b, i10)) {
                return i.i(context, b.c.colorControlNormal);
            }
            if (f(this.f1651e, i10)) {
                return e.f(context, b.e.abc_tint_default);
            }
            if (f(this.f1652f, i10)) {
                return e.f(context, b.e.abc_tint_btn_checkable);
            }
            if (i10 == b.g.abc_seekbar_thumb_material) {
                return e.f(context, b.e.abc_tint_seek_thumb);
            }
            return null;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x006c A[RETURN] */
        @android.annotation.SuppressLint({"RestrictedApi"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean b(@androidx.annotation.NonNull android.content.Context r8, int r9, @androidx.annotation.NonNull android.graphics.drawable.Drawable r10) {
            /*
                r7 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.w0.f1644d
                int[] r1 = r7.f1647a
                boolean r1 = r7.f(r1, r9)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L_0x0015
                int r9 = skin.support.b.c.colorControlNormal
            L_0x0011:
                r1 = r0
                r5 = r2
            L_0x0013:
                r0 = r4
                goto L_0x004f
            L_0x0015:
                int[] r1 = r7.f1649c
                boolean r1 = r7.f(r1, r9)
                if (r1 == 0) goto L_0x0020
                int r9 = skin.support.b.c.colorControlActivated
                goto L_0x0011
            L_0x0020:
                int[] r1 = r7.f1650d
                boolean r1 = r7.f(r1, r9)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L_0x0032
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L_0x002d:
                r1 = r0
                r0 = r4
                r9 = r5
                r5 = r2
                goto L_0x004f
            L_0x0032:
                int r1 = skin.support.b.g.abc_list_divider_mtrl_alpha
                if (r9 != r1) goto L_0x0046
                r9 = 1109603123(0x42233333, float:40.8)
                int r9 = java.lang.Math.round(r9)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r5 = r2
                r6 = r0
                r0 = r9
                r9 = r1
                r1 = r6
                goto L_0x004f
            L_0x0046:
                int r1 = skin.support.b.g.abc_dialog_material_background
                if (r9 != r1) goto L_0x004b
                goto L_0x002d
            L_0x004b:
                r1 = r0
                r9 = r3
                r5 = r9
                goto L_0x0013
            L_0x004f:
                if (r5 == 0) goto L_0x006c
                boolean r3 = androidx.appcompat.widget.g0.a(r10)
                if (r3 == 0) goto L_0x005b
                android.graphics.drawable.Drawable r10 = r10.mutate()
            L_0x005b:
                int r8 = skin.support.content.res.i.g(r8, r9)
                android.graphics.PorterDuffColorFilter r8 = androidx.appcompat.widget.w0.f(r8, r1)
                r10.setColorFilter(r8)
                if (r0 == r4) goto L_0x006b
                r10.setAlpha(r0)
            L_0x006b:
                return r2
            L_0x006c:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.w0.a.b(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        public PorterDuff.Mode c(int i10) {
            if (i10 == b.g.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        public boolean d(@NonNull Context context, int i10, @NonNull Drawable drawable) {
            Drawable findDrawableByLayerId;
            int g10;
            if (i10 == b.g.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(16908288);
                int i11 = b.c.colorControlNormal;
                m(findDrawableByLayerId2, i.g(context, i11), w0.f1644d);
                m(layerDrawable.findDrawableByLayerId(16908303), i.g(context, i11), w0.f1644d);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                g10 = i.g(context, b.c.colorControlActivated);
            } else if (i10 != b.g.abc_ratingbar_material && i10 != b.g.abc_ratingbar_indicator_material && i10 != b.g.abc_ratingbar_small_material) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m(layerDrawable2.findDrawableByLayerId(16908288), i.d(context, b.c.colorControlNormal), w0.f1644d);
                Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(16908303);
                int i12 = b.c.colorControlActivated;
                m(findDrawableByLayerId3, i.g(context, i12), w0.f1644d);
                findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(16908301);
                g10 = i.g(context, i12);
            }
            m(findDrawableByLayerId, g10, w0.f1644d);
            return true;
        }

        public Drawable e(@NonNull x0 x0Var, @NonNull Context context, int i10) {
            int i11;
            if (i10 == b.g.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{x0Var.k(context, b.g.abc_cab_background_internal_bg), x0Var.k(context, b.g.abc_cab_background_top_mtrl_alpha)});
            }
            if (i10 == b.g.abc_ratingbar_material) {
                i11 = b.f.abc_star_big;
            } else if (i10 == b.g.abc_ratingbar_indicator_material) {
                i11 = b.f.abc_star_medium;
            } else if (i10 != b.g.abc_ratingbar_small_material) {
                return null;
            } else {
                i11 = b.f.abc_star_small;
            }
            return l(x0Var, context, i11);
        }
    }

    public static synchronized w0 c() {
        w0 w0Var;
        synchronized (w0.class) {
            if (f1645e == null) {
                j();
            }
            w0Var = f1645e;
        }
        return w0Var;
    }

    public static synchronized PorterDuffColorFilter f(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter m10;
        synchronized (w0.class) {
            m10 = x0.m(i10, mode);
        }
        return m10;
    }

    @SuppressLint({"PrivateResource"})
    public static synchronized void j() {
        synchronized (w0.class) {
            if (f1645e == null) {
                w0 w0Var = new w0();
                f1645e = w0Var;
                w0Var.f1646a = x0.i();
                f1645e.f1646a.w(new a());
            }
        }
    }

    public void b() {
        this.f1646a.f();
    }

    public synchronized Drawable d(@NonNull Context context, @DrawableRes int i10) {
        return this.f1646a.k(context, i10);
    }

    /* access modifiers changed from: package-private */
    public synchronized Drawable e(@NonNull Context context, @DrawableRes int i10, boolean z10) {
        return this.f1646a.l(context, i10, z10);
    }

    public synchronized Drawable g(@NonNull Context context, @DrawableRes int i10) {
        return this.f1646a.n(context, i10);
    }

    public synchronized Drawable h(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        return this.f1646a.o(context, xmlPullParser, attributeSet);
    }

    public synchronized void i(@NonNull Context context) {
        this.f1646a.v(context);
    }
}
