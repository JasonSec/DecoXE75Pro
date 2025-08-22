package com.google.android.material.badge;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.PluralsRes;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import androidx.annotation.XmlRes;
import com.google.android.material.internal.b0;
import com.google.android.material.resources.c;
import java.util.Locale;
import v2.a;
import y2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class BadgeState {

    /* renamed from: m  reason: collision with root package name */
    private static final int f22710m = 4;

    /* renamed from: n  reason: collision with root package name */
    private static final String f22711n = "badge";

    /* renamed from: a  reason: collision with root package name */
    private final State f22712a;

    /* renamed from: b  reason: collision with root package name */
    private final State f22713b;

    /* renamed from: c  reason: collision with root package name */
    final float f22714c;

    /* renamed from: d  reason: collision with root package name */
    final float f22715d;

    /* renamed from: e  reason: collision with root package name */
    final float f22716e;

    /* renamed from: f  reason: collision with root package name */
    final float f22717f;

    /* renamed from: g  reason: collision with root package name */
    final float f22718g;

    /* renamed from: h  reason: collision with root package name */
    final float f22719h;

    /* renamed from: i  reason: collision with root package name */
    final float f22720i;

    /* renamed from: j  reason: collision with root package name */
    final int f22721j;

    /* renamed from: k  reason: collision with root package name */
    final int f22722k;

    /* renamed from: l  reason: collision with root package name */
    int f22723l;

    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new a();

        /* renamed from: x  reason: collision with root package name */
        private static final int f22724x = -1;

        /* renamed from: y  reason: collision with root package name */
        private static final int f22725y = -2;
        /* access modifiers changed from: private */
        @XmlRes

        /* renamed from: a  reason: collision with root package name */
        public int f22726a;
        /* access modifiers changed from: private */
        @ColorInt

        /* renamed from: b  reason: collision with root package name */
        public Integer f22727b;
        /* access modifiers changed from: private */
        @ColorInt

        /* renamed from: c  reason: collision with root package name */
        public Integer f22728c;
        /* access modifiers changed from: private */
        @StyleRes

        /* renamed from: d  reason: collision with root package name */
        public Integer f22729d;
        /* access modifiers changed from: private */
        @StyleRes

        /* renamed from: e  reason: collision with root package name */
        public Integer f22730e;
        /* access modifiers changed from: private */
        @StyleRes

        /* renamed from: f  reason: collision with root package name */
        public Integer f22731f;
        /* access modifiers changed from: private */
        @StyleRes

        /* renamed from: g  reason: collision with root package name */
        public Integer f22732g;
        /* access modifiers changed from: private */
        @StyleRes

        /* renamed from: h  reason: collision with root package name */
        public Integer f22733h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public int f22734i = 255;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public int f22735j = -2;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public int f22736k = -2;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public Locale f22737l;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: m  reason: collision with root package name */
        public CharSequence f22738m;
        /* access modifiers changed from: private */
        @PluralsRes

        /* renamed from: n  reason: collision with root package name */
        public int f22739n;
        /* access modifiers changed from: private */
        @StringRes

        /* renamed from: o  reason: collision with root package name */
        public int f22740o;
        /* access modifiers changed from: private */

        /* renamed from: p  reason: collision with root package name */
        public Integer f22741p;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public Boolean f22742q = Boolean.TRUE;
        /* access modifiers changed from: private */
        @Dimension(unit = 1)

        /* renamed from: r  reason: collision with root package name */
        public Integer f22743r;
        /* access modifiers changed from: private */
        @Dimension(unit = 1)

        /* renamed from: s  reason: collision with root package name */
        public Integer f22744s;
        /* access modifiers changed from: private */
        @Dimension(unit = 1)

        /* renamed from: t  reason: collision with root package name */
        public Integer f22745t;
        /* access modifiers changed from: private */
        @Dimension(unit = 1)

        /* renamed from: u  reason: collision with root package name */
        public Integer f22746u;
        /* access modifiers changed from: private */
        @Dimension(unit = 1)

        /* renamed from: v  reason: collision with root package name */
        public Integer f22747v;
        /* access modifiers changed from: private */
        @Dimension(unit = 1)

        /* renamed from: w  reason: collision with root package name */
        public Integer f22748w;

        class a implements Parcelable.Creator<State> {
            a() {
            }

            @NonNull
            /* renamed from: a */
            public State createFromParcel(@NonNull Parcel parcel) {
                return new State(parcel);
            }

            @NonNull
            /* renamed from: b */
            public State[] newArray(int i10) {
                return new State[i10];
            }
        }

        public State() {
        }

        State(@NonNull Parcel parcel) {
            this.f22726a = parcel.readInt();
            this.f22727b = (Integer) parcel.readSerializable();
            this.f22728c = (Integer) parcel.readSerializable();
            this.f22729d = (Integer) parcel.readSerializable();
            this.f22730e = (Integer) parcel.readSerializable();
            this.f22731f = (Integer) parcel.readSerializable();
            this.f22732g = (Integer) parcel.readSerializable();
            this.f22733h = (Integer) parcel.readSerializable();
            this.f22734i = parcel.readInt();
            this.f22735j = parcel.readInt();
            this.f22736k = parcel.readInt();
            this.f22738m = parcel.readString();
            this.f22739n = parcel.readInt();
            this.f22741p = (Integer) parcel.readSerializable();
            this.f22743r = (Integer) parcel.readSerializable();
            this.f22744s = (Integer) parcel.readSerializable();
            this.f22745t = (Integer) parcel.readSerializable();
            this.f22746u = (Integer) parcel.readSerializable();
            this.f22747v = (Integer) parcel.readSerializable();
            this.f22748w = (Integer) parcel.readSerializable();
            this.f22742q = (Boolean) parcel.readSerializable();
            this.f22737l = (Locale) parcel.readSerializable();
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeInt(this.f22726a);
            parcel.writeSerializable(this.f22727b);
            parcel.writeSerializable(this.f22728c);
            parcel.writeSerializable(this.f22729d);
            parcel.writeSerializable(this.f22730e);
            parcel.writeSerializable(this.f22731f);
            parcel.writeSerializable(this.f22732g);
            parcel.writeSerializable(this.f22733h);
            parcel.writeInt(this.f22734i);
            parcel.writeInt(this.f22735j);
            parcel.writeInt(this.f22736k);
            CharSequence charSequence = this.f22738m;
            parcel.writeString(charSequence == null ? null : charSequence.toString());
            parcel.writeInt(this.f22739n);
            parcel.writeSerializable(this.f22741p);
            parcel.writeSerializable(this.f22743r);
            parcel.writeSerializable(this.f22744s);
            parcel.writeSerializable(this.f22745t);
            parcel.writeSerializable(this.f22746u);
            parcel.writeSerializable(this.f22747v);
            parcel.writeSerializable(this.f22748w);
            parcel.writeSerializable(this.f22742q);
            parcel.writeSerializable(this.f22737l);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x02e3  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02ea  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01c1  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01ca  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0233  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x023a  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x024f  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x026b  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x027a  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x028f  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02b3  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02b5  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    BadgeState(android.content.Context r6, @androidx.annotation.XmlRes int r7, @androidx.annotation.AttrRes int r8, @androidx.annotation.StyleRes int r9, @androidx.annotation.Nullable com.google.android.material.badge.BadgeState.State r10) {
        /*
            r5 = this;
            r5.<init>()
            com.google.android.material.badge.BadgeState$State r0 = new com.google.android.material.badge.BadgeState$State
            r0.<init>()
            r5.f22713b = r0
            if (r10 != 0) goto L_0x0011
            com.google.android.material.badge.BadgeState$State r10 = new com.google.android.material.badge.BadgeState$State
            r10.<init>()
        L_0x0011:
            if (r7 == 0) goto L_0x0016
            int unused = r10.f22726a = r7
        L_0x0016:
            int r7 = r10.f22726a
            android.content.res.TypedArray r7 = r5.b(r6, r7, r8, r9)
            android.content.res.Resources r8 = r6.getResources()
            int r9 = v2.a.o.Badge_badgeRadius
            r1 = -1
            int r9 = r7.getDimensionPixelSize(r9, r1)
            float r9 = (float) r9
            r5.f22714c = r9
            int r9 = v2.a.o.Badge_badgeWidePadding
            int r2 = v2.a.f.mtrl_badge_long_text_horizontal_padding
            int r2 = r8.getDimensionPixelSize(r2)
            int r9 = r7.getDimensionPixelSize(r9, r2)
            float r9 = (float) r9
            r5.f22720i = r9
            android.content.res.Resources r9 = r6.getResources()
            int r2 = v2.a.f.mtrl_badge_horizontal_edge_offset
            int r9 = r9.getDimensionPixelSize(r2)
            r5.f22721j = r9
            android.content.res.Resources r9 = r6.getResources()
            int r2 = v2.a.f.mtrl_badge_text_horizontal_edge_offset
            int r9 = r9.getDimensionPixelSize(r2)
            r5.f22722k = r9
            int r9 = v2.a.o.Badge_badgeWithTextRadius
            int r9 = r7.getDimensionPixelSize(r9, r1)
            float r9 = (float) r9
            r5.f22715d = r9
            int r9 = v2.a.o.Badge_badgeWidth
            int r2 = v2.a.f.m3_badge_size
            float r3 = r8.getDimension(r2)
            float r9 = r7.getDimension(r9, r3)
            r5.f22716e = r9
            int r9 = v2.a.o.Badge_badgeWithTextWidth
            int r3 = v2.a.f.m3_badge_with_text_size
            float r4 = r8.getDimension(r3)
            float r9 = r7.getDimension(r9, r4)
            r5.f22718g = r9
            int r9 = v2.a.o.Badge_badgeHeight
            float r2 = r8.getDimension(r2)
            float r9 = r7.getDimension(r9, r2)
            r5.f22717f = r9
            int r9 = v2.a.o.Badge_badgeWithTextHeight
            float r8 = r8.getDimension(r3)
            float r8 = r7.getDimension(r9, r8)
            r5.f22719h = r8
            int r8 = v2.a.o.Badge_offsetAlignmentMode
            r9 = 1
            int r8 = r7.getInt(r8, r9)
            r5.f22723l = r8
            int r8 = r10.f22734i
            r2 = -2
            if (r8 != r2) goto L_0x00a3
            r8 = 255(0xff, float:3.57E-43)
            goto L_0x00a7
        L_0x00a3:
            int r8 = r10.f22734i
        L_0x00a7:
            int unused = r0.f22734i = r8
            java.lang.CharSequence r8 = r10.f22738m
            if (r8 != 0) goto L_0x00b7
            int r8 = v2.a.m.mtrl_badge_numberless_content_description
            java.lang.String r8 = r6.getString(r8)
            goto L_0x00bb
        L_0x00b7:
            java.lang.CharSequence r8 = r10.f22738m
        L_0x00bb:
            java.lang.CharSequence unused = r0.f22738m = r8
            int r8 = r10.f22739n
            if (r8 != 0) goto L_0x00c7
            int r8 = v2.a.l.mtrl_badge_content_description
            goto L_0x00cb
        L_0x00c7:
            int r8 = r10.f22739n
        L_0x00cb:
            int unused = r0.f22739n = r8
            int r8 = r10.f22740o
            if (r8 != 0) goto L_0x00d7
            int r8 = v2.a.m.mtrl_exceed_max_badge_number_content_description
            goto L_0x00db
        L_0x00d7:
            int r8 = r10.f22740o
        L_0x00db:
            int unused = r0.f22740o = r8
            java.lang.Boolean r8 = r10.f22742q
            r3 = 0
            if (r8 == 0) goto L_0x00f1
            java.lang.Boolean r8 = r10.f22742q
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x00f0
            goto L_0x00f1
        L_0x00f0:
            r9 = r3
        L_0x00f1:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r9)
            java.lang.Boolean unused = r0.f22742q = r8
            int r8 = r10.f22736k
            if (r8 != r2) goto L_0x0106
            int r8 = v2.a.o.Badge_maxCharacterCount
            r9 = 4
            int r8 = r7.getInt(r8, r9)
            goto L_0x010a
        L_0x0106:
            int r8 = r10.f22736k
        L_0x010a:
            int unused = r0.f22736k = r8
            int r8 = r10.f22735j
            if (r8 == r2) goto L_0x011b
            int r8 = r10.f22735j
        L_0x0117:
            int unused = r0.f22735j = r8
            goto L_0x012b
        L_0x011b:
            int r8 = v2.a.o.Badge_number
            boolean r9 = r7.hasValue(r8)
            if (r9 == 0) goto L_0x0128
            int r8 = r7.getInt(r8, r3)
            goto L_0x0117
        L_0x0128:
            int unused = r0.f22735j = r1
        L_0x012b:
            java.lang.Integer r8 = r10.f22730e
            if (r8 != 0) goto L_0x013a
            int r8 = v2.a.o.Badge_badgeShapeAppearance
            int r9 = v2.a.n.ShapeAppearance_M3_Sys_Shape_Corner_Full
            int r8 = r7.getResourceId(r8, r9)
            goto L_0x0142
        L_0x013a:
            java.lang.Integer r8 = r10.f22730e
            int r8 = r8.intValue()
        L_0x0142:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer unused = r0.f22730e = r8
            java.lang.Integer r8 = r10.f22731f
            if (r8 != 0) goto L_0x0156
            int r8 = v2.a.o.Badge_badgeShapeAppearanceOverlay
            int r8 = r7.getResourceId(r8, r3)
            goto L_0x015e
        L_0x0156:
            java.lang.Integer r8 = r10.f22731f
            int r8 = r8.intValue()
        L_0x015e:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer unused = r0.f22731f = r8
            java.lang.Integer r8 = r10.f22732g
            if (r8 != 0) goto L_0x0174
            int r8 = v2.a.o.Badge_badgeWithTextShapeAppearance
            int r9 = v2.a.n.ShapeAppearance_M3_Sys_Shape_Corner_Full
            int r8 = r7.getResourceId(r8, r9)
            goto L_0x017c
        L_0x0174:
            java.lang.Integer r8 = r10.f22732g
            int r8 = r8.intValue()
        L_0x017c:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer unused = r0.f22732g = r8
            java.lang.Integer r8 = r10.f22733h
            if (r8 != 0) goto L_0x0190
            int r8 = v2.a.o.Badge_badgeWithTextShapeAppearanceOverlay
            int r8 = r7.getResourceId(r8, r3)
            goto L_0x0198
        L_0x0190:
            java.lang.Integer r8 = r10.f22733h
            int r8 = r8.intValue()
        L_0x0198:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer unused = r0.f22733h = r8
            java.lang.Integer r8 = r10.f22727b
            if (r8 != 0) goto L_0x01ac
            int r8 = v2.a.o.Badge_backgroundColor
            int r8 = A(r6, r7, r8)
            goto L_0x01b4
        L_0x01ac:
            java.lang.Integer r8 = r10.f22727b
            int r8 = r8.intValue()
        L_0x01b4:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer unused = r0.f22727b = r8
            java.lang.Integer r8 = r10.f22729d
            if (r8 != 0) goto L_0x01ca
            int r8 = v2.a.o.Badge_badgeTextAppearance
            int r9 = v2.a.n.TextAppearance_MaterialComponents_Badge
            int r8 = r7.getResourceId(r8, r9)
            goto L_0x01d2
        L_0x01ca:
            java.lang.Integer r8 = r10.f22729d
            int r8 = r8.intValue()
        L_0x01d2:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer unused = r0.f22729d = r8
            java.lang.Integer r8 = r10.f22728c
            if (r8 == 0) goto L_0x01e7
            java.lang.Integer r6 = r10.f22728c
        L_0x01e3:
            java.lang.Integer unused = r0.f22728c = r6
            goto L_0x020e
        L_0x01e7:
            int r8 = v2.a.o.Badge_badgeTextColor
            boolean r9 = r7.hasValue(r8)
            if (r9 == 0) goto L_0x01f4
            int r6 = A(r6, r7, r8)
            goto L_0x0209
        L_0x01f4:
            com.google.android.material.resources.d r8 = new com.google.android.material.resources.d
            java.lang.Integer r9 = r0.f22729d
            int r9 = r9.intValue()
            r8.<init>(r6, r9)
            android.content.res.ColorStateList r6 = r8.i()
            int r6 = r6.getDefaultColor()
        L_0x0209:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L_0x01e3
        L_0x020e:
            java.lang.Integer r6 = r10.f22741p
            if (r6 != 0) goto L_0x021e
            int r6 = v2.a.o.Badge_badgeGravity
            r8 = 8388661(0x800035, float:1.1755018E-38)
            int r6 = r7.getInt(r6, r8)
            goto L_0x0226
        L_0x021e:
            java.lang.Integer r6 = r10.f22741p
            int r6 = r6.intValue()
        L_0x0226:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer unused = r0.f22741p = r6
            java.lang.Integer r6 = r10.f22743r
            if (r6 != 0) goto L_0x023a
            int r6 = v2.a.o.Badge_horizontalOffset
            int r6 = r7.getDimensionPixelOffset(r6, r3)
            goto L_0x0242
        L_0x023a:
            java.lang.Integer r6 = r10.f22743r
            int r6 = r6.intValue()
        L_0x0242:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer unused = r0.f22743r = r6
            java.lang.Integer r6 = r10.f22744s
            if (r6 != 0) goto L_0x0256
            int r6 = v2.a.o.Badge_verticalOffset
            int r6 = r7.getDimensionPixelOffset(r6, r3)
            goto L_0x025e
        L_0x0256:
            java.lang.Integer r6 = r10.f22744s
            int r6 = r6.intValue()
        L_0x025e:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer unused = r0.f22744s = r6
            java.lang.Integer r6 = r10.f22745t
            if (r6 != 0) goto L_0x027a
            int r6 = v2.a.o.Badge_horizontalOffsetWithText
            java.lang.Integer r8 = r0.f22743r
            int r8 = r8.intValue()
            int r6 = r7.getDimensionPixelOffset(r6, r8)
            goto L_0x0282
        L_0x027a:
            java.lang.Integer r6 = r10.f22745t
            int r6 = r6.intValue()
        L_0x0282:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer unused = r0.f22745t = r6
            java.lang.Integer r6 = r10.f22746u
            if (r6 != 0) goto L_0x029e
            int r6 = v2.a.o.Badge_verticalOffsetWithText
            java.lang.Integer r8 = r0.f22744s
            int r8 = r8.intValue()
            int r6 = r7.getDimensionPixelOffset(r6, r8)
            goto L_0x02a6
        L_0x029e:
            java.lang.Integer r6 = r10.f22746u
            int r6 = r6.intValue()
        L_0x02a6:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer unused = r0.f22746u = r6
            java.lang.Integer r6 = r10.f22747v
            if (r6 != 0) goto L_0x02b5
            r6 = r3
            goto L_0x02bd
        L_0x02b5:
            java.lang.Integer r6 = r10.f22747v
            int r6 = r6.intValue()
        L_0x02bd:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer unused = r0.f22747v = r6
            java.lang.Integer r6 = r10.f22748w
            if (r6 != 0) goto L_0x02cb
            goto L_0x02d3
        L_0x02cb:
            java.lang.Integer r6 = r10.f22748w
            int r3 = r6.intValue()
        L_0x02d3:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            java.lang.Integer unused = r0.f22748w = r6
            r7.recycle()
            java.util.Locale r6 = r10.f22737l
            if (r6 != 0) goto L_0x02ea
            java.util.Locale$Category r6 = java.util.Locale.Category.FORMAT
            java.util.Locale r6 = java.util.Locale.getDefault(r6)
            goto L_0x02ee
        L_0x02ea:
            java.util.Locale r6 = r10.f22737l
        L_0x02ee:
            java.util.Locale unused = r0.f22737l = r6
            r5.f22712a = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.badge.BadgeState.<init>(android.content.Context, int, int, int, com.google.android.material.badge.BadgeState$State):void");
    }

    private static int A(Context context, @NonNull TypedArray typedArray, @StyleableRes int i10) {
        return c.a(context, typedArray, i10).getDefaultColor();
    }

    private TypedArray b(Context context, @XmlRes int i10, @AttrRes int i11, @StyleRes int i12) {
        AttributeSet attributeSet;
        int i13;
        if (i10 != 0) {
            AttributeSet g10 = a.g(context, i10, f22711n);
            i13 = g10.getStyleAttribute();
            attributeSet = g10;
        } else {
            attributeSet = null;
            i13 = 0;
        }
        return b0.k(context, attributeSet, a.o.Badge, i11, i13 == 0 ? i12 : i13, new int[0]);
    }

    /* access modifiers changed from: package-private */
    public void B(@Dimension(unit = 1) int i10) {
        Integer unused = this.f22712a.f22747v = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22747v = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void C(@Dimension(unit = 1) int i10) {
        Integer unused = this.f22712a.f22748w = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22748w = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void D(int i10) {
        int unused = this.f22712a.f22734i = i10;
        int unused2 = this.f22713b.f22734i = i10;
    }

    /* access modifiers changed from: package-private */
    public void E(@ColorInt int i10) {
        Integer unused = this.f22712a.f22727b = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22727b = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void F(int i10) {
        Integer unused = this.f22712a.f22741p = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22741p = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void G(int i10) {
        Integer unused = this.f22712a.f22731f = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22731f = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void H(int i10) {
        Integer unused = this.f22712a.f22730e = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22730e = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void I(@ColorInt int i10) {
        Integer unused = this.f22712a.f22728c = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22728c = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void J(int i10) {
        Integer unused = this.f22712a.f22733h = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22733h = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void K(int i10) {
        Integer unused = this.f22712a.f22732g = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22732g = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void L(@StringRes int i10) {
        int unused = this.f22712a.f22740o = i10;
        int unused2 = this.f22713b.f22740o = i10;
    }

    /* access modifiers changed from: package-private */
    public void M(CharSequence charSequence) {
        CharSequence unused = this.f22712a.f22738m = charSequence;
        CharSequence unused2 = this.f22713b.f22738m = charSequence;
    }

    /* access modifiers changed from: package-private */
    public void N(@PluralsRes int i10) {
        int unused = this.f22712a.f22739n = i10;
        int unused2 = this.f22713b.f22739n = i10;
    }

    /* access modifiers changed from: package-private */
    public void O(@Dimension(unit = 1) int i10) {
        Integer unused = this.f22712a.f22745t = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22745t = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void P(@Dimension(unit = 1) int i10) {
        Integer unused = this.f22712a.f22743r = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22743r = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void Q(int i10) {
        int unused = this.f22712a.f22736k = i10;
        int unused2 = this.f22713b.f22736k = i10;
    }

    /* access modifiers changed from: package-private */
    public void R(int i10) {
        int unused = this.f22712a.f22735j = i10;
        int unused2 = this.f22713b.f22735j = i10;
    }

    /* access modifiers changed from: package-private */
    public void S(Locale locale) {
        Locale unused = this.f22712a.f22737l = locale;
        Locale unused2 = this.f22713b.f22737l = locale;
    }

    /* access modifiers changed from: package-private */
    public void T(@StyleRes int i10) {
        Integer unused = this.f22712a.f22729d = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22729d = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void U(@Dimension(unit = 1) int i10) {
        Integer unused = this.f22712a.f22746u = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22746u = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void V(@Dimension(unit = 1) int i10) {
        Integer unused = this.f22712a.f22744s = Integer.valueOf(i10);
        Integer unused2 = this.f22713b.f22744s = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void W(boolean z10) {
        Boolean unused = this.f22712a.f22742q = Boolean.valueOf(z10);
        Boolean unused2 = this.f22713b.f22742q = Boolean.valueOf(z10);
    }

    /* access modifiers changed from: package-private */
    public void a() {
        R(-1);
    }

    /* access modifiers changed from: package-private */
    @Dimension(unit = 1)
    public int c() {
        return this.f22713b.f22747v.intValue();
    }

    /* access modifiers changed from: package-private */
    @Dimension(unit = 1)
    public int d() {
        return this.f22713b.f22748w.intValue();
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f22713b.f22734i;
    }

    /* access modifiers changed from: package-private */
    @ColorInt
    public int f() {
        return this.f22713b.f22727b.intValue();
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f22713b.f22741p.intValue();
    }

    /* access modifiers changed from: package-private */
    public int h() {
        return this.f22713b.f22731f.intValue();
    }

    /* access modifiers changed from: package-private */
    public int i() {
        return this.f22713b.f22730e.intValue();
    }

    /* access modifiers changed from: package-private */
    @ColorInt
    public int j() {
        return this.f22713b.f22728c.intValue();
    }

    /* access modifiers changed from: package-private */
    public int k() {
        return this.f22713b.f22733h.intValue();
    }

    /* access modifiers changed from: package-private */
    public int l() {
        return this.f22713b.f22732g.intValue();
    }

    /* access modifiers changed from: package-private */
    @StringRes
    public int m() {
        return this.f22713b.f22740o;
    }

    /* access modifiers changed from: package-private */
    public CharSequence n() {
        return this.f22713b.f22738m;
    }

    /* access modifiers changed from: package-private */
    @PluralsRes
    public int o() {
        return this.f22713b.f22739n;
    }

    /* access modifiers changed from: package-private */
    @Dimension(unit = 1)
    public int p() {
        return this.f22713b.f22745t.intValue();
    }

    /* access modifiers changed from: package-private */
    @Dimension(unit = 1)
    public int q() {
        return this.f22713b.f22743r.intValue();
    }

    /* access modifiers changed from: package-private */
    public int r() {
        return this.f22713b.f22736k;
    }

    /* access modifiers changed from: package-private */
    public int s() {
        return this.f22713b.f22735j;
    }

    /* access modifiers changed from: package-private */
    public Locale t() {
        return this.f22713b.f22737l;
    }

    /* access modifiers changed from: package-private */
    public State u() {
        return this.f22712a;
    }

    /* access modifiers changed from: package-private */
    @StyleRes
    public int v() {
        return this.f22713b.f22729d.intValue();
    }

    /* access modifiers changed from: package-private */
    @Dimension(unit = 1)
    public int w() {
        return this.f22713b.f22746u.intValue();
    }

    /* access modifiers changed from: package-private */
    @Dimension(unit = 1)
    public int x() {
        return this.f22713b.f22744s.intValue();
    }

    /* access modifiers changed from: package-private */
    public boolean y() {
        return this.f22713b.f22735j != -1;
    }

    /* access modifiers changed from: package-private */
    public boolean z() {
        return this.f22713b.f22742q.booleanValue();
    }
}
