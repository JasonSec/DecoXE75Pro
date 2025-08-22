package androidx.appcompat.widget;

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
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.r0;
import androidx.core.graphics.q1;
import d.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class g {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1439b = "AppCompatDrawableManag";

    /* renamed from: c  reason: collision with root package name */
    private static final boolean f1440c = false;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final PorterDuff.Mode f1441d = PorterDuff.Mode.SRC_IN;

    /* renamed from: e  reason: collision with root package name */
    private static g f1442e;

    /* renamed from: a  reason: collision with root package name */
    private r0 f1443a;

    class a implements r0.f {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1444a = {a.f.abc_textfield_search_default_mtrl_alpha, a.f.abc_textfield_default_mtrl_alpha, a.f.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b  reason: collision with root package name */
        private final int[] f1445b = {a.f.abc_ic_commit_search_api_mtrl_alpha, a.f.abc_seekbar_tick_mark_material, a.f.abc_ic_menu_share_mtrl_alpha, a.f.abc_ic_menu_copy_mtrl_am_alpha, a.f.abc_ic_menu_cut_mtrl_alpha, a.f.abc_ic_menu_selectall_mtrl_alpha, a.f.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c  reason: collision with root package name */
        private final int[] f1446c = {a.f.abc_textfield_activated_mtrl_alpha, a.f.abc_textfield_search_activated_mtrl_alpha, a.f.abc_cab_background_top_mtrl_alpha, a.f.abc_text_cursor_material, a.f.abc_text_select_handle_left_mtrl, a.f.abc_text_select_handle_middle_mtrl, a.f.abc_text_select_handle_right_mtrl};

        /* renamed from: d  reason: collision with root package name */
        private final int[] f1447d = {a.f.abc_popup_background_mtrl_mult, a.f.abc_cab_background_internal_bg, a.f.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: e  reason: collision with root package name */
        private final int[] f1448e = {a.f.abc_tab_indicator_material, a.f.abc_textfield_search_material};

        /* renamed from: f  reason: collision with root package name */
        private final int[] f1449f = {a.f.abc_btn_check_material, a.f.abc_btn_radio_material, a.f.abc_btn_check_material_anim, a.f.abc_btn_radio_material_anim};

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
            int d10 = z0.d(context, a.b.colorControlHighlight);
            int c10 = z0.c(context, a.b.colorButtonNormal);
            return new ColorStateList(new int[][]{z0.f1706c, z0.f1709f, z0.f1707d, z0.f1713j}, new int[]{c10, q1.t(d10, i10), q1.t(d10, i10), i10});
        }

        private ColorStateList i(@NonNull Context context) {
            return h(context, z0.d(context, a.b.colorAccent));
        }

        private ColorStateList j(@NonNull Context context) {
            return h(context, z0.d(context, a.b.colorButtonNormal));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i10 = a.b.colorSwitchThumbNormal;
            ColorStateList f10 = z0.f(context, i10);
            if (f10 == null || !f10.isStateful()) {
                iArr[0] = z0.f1706c;
                iArr2[0] = z0.c(context, i10);
                iArr[1] = z0.f1710g;
                iArr2[1] = z0.d(context, a.b.colorControlActivated);
                iArr[2] = z0.f1713j;
                iArr2[2] = z0.d(context, i10);
            } else {
                int[] iArr3 = z0.f1706c;
                iArr[0] = iArr3;
                iArr2[0] = f10.getColorForState(iArr3, 0);
                iArr[1] = z0.f1710g;
                iArr2[1] = z0.d(context, a.b.colorControlActivated);
                iArr[2] = z0.f1713j;
                iArr2[2] = f10.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(@NonNull r0 r0Var, @NonNull Context context, @DimenRes int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable j10 = r0Var.j(context, a.f.abc_star_black_48dp);
            Drawable j11 = r0Var.j(context, a.f.abc_star_half_black_48dp);
            if ((j10 instanceof BitmapDrawable) && j10.getIntrinsicWidth() == dimensionPixelSize && j10.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable2 = (BitmapDrawable) j10;
                bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j10.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j10.draw(canvas);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
            if ((j11 instanceof BitmapDrawable) && j11.getIntrinsicWidth() == dimensionPixelSize && j11.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j11;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j11.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j11.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
            layerDrawable.setId(0, 16908288);
            layerDrawable.setId(1, 16908303);
            layerDrawable.setId(2, 16908301);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = g.f1441d;
            }
            drawable.setColorFilter(g.e(i10, mode));
        }

        public ColorStateList a(@NonNull Context context, int i10) {
            if (i10 == a.f.abc_edit_text_material) {
                return e.a.a(context, a.d.abc_tint_edittext);
            }
            if (i10 == a.f.abc_switch_track_mtrl_alpha) {
                return e.a.a(context, a.d.abc_tint_switch_track);
            }
            if (i10 == a.f.abc_switch_thumb_material) {
                return k(context);
            }
            if (i10 == a.f.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i10 == a.f.abc_btn_borderless_material) {
                return g(context);
            }
            if (i10 == a.f.abc_btn_colored_material) {
                return i(context);
            }
            if (i10 == a.f.abc_spinner_mtrl_am_alpha || i10 == a.f.abc_spinner_textfield_background_material) {
                return e.a.a(context, a.d.abc_tint_spinner);
            }
            if (f(this.f1445b, i10)) {
                return z0.f(context, a.b.colorControlNormal);
            }
            if (f(this.f1448e, i10)) {
                return e.a.a(context, a.d.abc_tint_default);
            }
            if (f(this.f1449f, i10)) {
                return e.a.a(context, a.d.abc_tint_btn_checkable);
            }
            if (i10 == a.f.abc_seekbar_thumb_material) {
                return e.a.a(context, a.d.abc_tint_seek_thumb);
            }
            return null;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x006c A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean b(@androidx.annotation.NonNull android.content.Context r8, int r9, @androidx.annotation.NonNull android.graphics.drawable.Drawable r10) {
            /*
                r7 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.g.f1441d
                int[] r1 = r7.f1444a
                boolean r1 = r7.f(r1, r9)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L_0x0015
                int r9 = d.a.b.colorControlNormal
            L_0x0011:
                r1 = r0
                r5 = r2
            L_0x0013:
                r0 = r4
                goto L_0x004f
            L_0x0015:
                int[] r1 = r7.f1446c
                boolean r1 = r7.f(r1, r9)
                if (r1 == 0) goto L_0x0020
                int r9 = d.a.b.colorControlActivated
                goto L_0x0011
            L_0x0020:
                int[] r1 = r7.f1447d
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
                int r1 = d.a.f.abc_list_divider_mtrl_alpha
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
                int r1 = d.a.f.abc_dialog_material_background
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
                int r8 = androidx.appcompat.widget.z0.d(r8, r9)
                android.graphics.PorterDuffColorFilter r8 = androidx.appcompat.widget.g.e(r8, r1)
                r10.setColorFilter(r8)
                if (r0 == r4) goto L_0x006b
                r10.setAlpha(r0)
            L_0x006b:
                return r2
            L_0x006c:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.g.a.b(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        public PorterDuff.Mode c(int i10) {
            if (i10 == a.f.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        public boolean d(@NonNull Context context, int i10, @NonNull Drawable drawable) {
            Drawable findDrawableByLayerId;
            int d10;
            if (i10 == a.f.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(16908288);
                int i11 = a.b.colorControlNormal;
                m(findDrawableByLayerId2, z0.d(context, i11), g.f1441d);
                m(layerDrawable.findDrawableByLayerId(16908303), z0.d(context, i11), g.f1441d);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                d10 = z0.d(context, a.b.colorControlActivated);
            } else if (i10 != a.f.abc_ratingbar_material && i10 != a.f.abc_ratingbar_indicator_material && i10 != a.f.abc_ratingbar_small_material) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m(layerDrawable2.findDrawableByLayerId(16908288), z0.c(context, a.b.colorControlNormal), g.f1441d);
                Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(16908303);
                int i12 = a.b.colorControlActivated;
                m(findDrawableByLayerId3, z0.d(context, i12), g.f1441d);
                findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(16908301);
                d10 = z0.d(context, i12);
            }
            m(findDrawableByLayerId, d10, g.f1441d);
            return true;
        }

        public Drawable e(@NonNull r0 r0Var, @NonNull Context context, int i10) {
            int i11;
            if (i10 == a.f.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{r0Var.j(context, a.f.abc_cab_background_internal_bg), r0Var.j(context, a.f.abc_cab_background_top_mtrl_alpha)});
            }
            if (i10 == a.f.abc_ratingbar_material) {
                i11 = a.e.abc_star_big;
            } else if (i10 == a.f.abc_ratingbar_indicator_material) {
                i11 = a.e.abc_star_medium;
            } else if (i10 != a.f.abc_ratingbar_small_material) {
                return null;
            } else {
                i11 = a.e.abc_star_small;
            }
            return l(r0Var, context, i11);
        }
    }

    public static synchronized g b() {
        g gVar;
        synchronized (g.class) {
            if (f1442e == null) {
                i();
            }
            gVar = f1442e;
        }
        return gVar;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter l10;
        synchronized (g.class) {
            l10 = r0.l(i10, mode);
        }
        return l10;
    }

    public static synchronized void i() {
        synchronized (g.class) {
            if (f1442e == null) {
                g gVar = new g();
                f1442e = gVar;
                gVar.f1443a = r0.h();
                f1442e.f1443a.u(new a());
            }
        }
    }

    static void j(Drawable drawable, c1 c1Var, int[] iArr) {
        r0.w(drawable, c1Var, iArr);
    }

    public synchronized Drawable c(@NonNull Context context, @DrawableRes int i10) {
        return this.f1443a.j(context, i10);
    }

    /* access modifiers changed from: package-private */
    public synchronized Drawable d(@NonNull Context context, @DrawableRes int i10, boolean z10) {
        return this.f1443a.k(context, i10, z10);
    }

    /* access modifiers changed from: package-private */
    public synchronized ColorStateList f(@NonNull Context context, @DrawableRes int i10) {
        return this.f1443a.m(context, i10);
    }

    public synchronized void g(@NonNull Context context) {
        this.f1443a.s(context);
    }

    /* access modifiers changed from: package-private */
    public synchronized Drawable h(@NonNull Context context, @NonNull o1 o1Var, @DrawableRes int i10) {
        return this.f1443a.t(context, o1Var, i10);
    }

    /* access modifiers changed from: package-private */
    public boolean k(@NonNull Context context, @DrawableRes int i10, @NonNull Drawable drawable) {
        return this.f1443a.x(context, i10, drawable);
    }
}
