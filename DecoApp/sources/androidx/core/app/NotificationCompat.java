package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.widget.RemoteViews;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.u3;
import androidx.core.content.i0;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t.a;

public class NotificationCompat {
    @SuppressLint({"ActionValue"})
    public static final String A = "android.title";
    public static final String A0 = "transport";
    @SuppressLint({"ActionValue"})
    public static final String B = "android.title.big";
    public static final String B0 = "sys";
    @SuppressLint({"ActionValue"})
    public static final String C = "android.text";
    public static final String C0 = "service";
    @SuppressLint({"ActionValue"})
    public static final String D = "android.subText";
    public static final String D0 = "reminder";
    @SuppressLint({"ActionValue"})
    public static final String E = "android.remoteInputHistory";
    public static final String E0 = "recommendation";
    @SuppressLint({"ActionValue"})
    public static final String F = "android.infoText";
    public static final String F0 = "status";
    @SuppressLint({"ActionValue"})
    public static final String G = "android.summaryText";
    public static final String G0 = "workout";
    @SuppressLint({"ActionValue"})
    public static final String H = "android.bigText";
    public static final String H0 = "location_sharing";
    @SuppressLint({"ActionValue"})
    public static final String I = "android.icon";
    public static final String I0 = "stopwatch";
    @SuppressLint({"ActionValue"})
    public static final String J = "android.largeIcon";
    public static final String J0 = "missed_call";
    @SuppressLint({"ActionValue"})
    public static final String K = "android.largeIcon.big";
    public static final int K0 = 0;
    @SuppressLint({"ActionValue"})
    public static final String L = "android.progress";
    public static final int L0 = 1;
    @SuppressLint({"ActionValue"})
    public static final String M = "android.progressMax";
    public static final int M0 = 2;
    @SuppressLint({"ActionValue"})
    public static final String N = "android.progressIndeterminate";
    public static final int N0 = 0;
    @SuppressLint({"ActionValue"})
    public static final String O = "android.showChronometer";
    public static final int O0 = 1;
    @SuppressLint({"ActionValue"})
    public static final String P = "android.chronometerCountDown";
    public static final int P0 = 2;
    @SuppressLint({"ActionValue"})
    public static final String Q = "android.colorized";
    public static final String Q0 = "silent";
    @SuppressLint({"ActionValue"})
    public static final String R = "android.showWhen";
    public static final int R0 = 0;
    @SuppressLint({"ActionValue"})
    public static final String S = "android.picture";
    public static final int S0 = 1;
    @SuppressLint({"ActionValue"})
    public static final String T = "android.pictureIcon";
    public static final int T0 = 2;
    @SuppressLint({"ActionValue"})
    public static final String U = "android.pictureContentDescription";
    @SuppressLint({"ActionValue"})
    public static final String V = "android.showBigPictureWhenCollapsed";
    @SuppressLint({"ActionValue"})
    public static final String W = "android.textLines";
    @SuppressLint({"ActionValue"})
    public static final String X = "android.template";
    public static final String Y = "androidx.core.app.extra.COMPAT_TEMPLATE";
    @SuppressLint({"ActionValue"})
    @Deprecated
    public static final String Z = "android.people";
    @SuppressLint({"ActionValue"})

    /* renamed from: a  reason: collision with root package name */
    public static final String f8151a = "android.intent.category.NOTIFICATION_PREFERENCES";
    @SuppressLint({"ActionValue"})

    /* renamed from: a0  reason: collision with root package name */
    public static final String f8152a0 = "android.people.list";
    @SuppressLint({"ActionValue"})

    /* renamed from: b  reason: collision with root package name */
    public static final String f8153b = "android.intent.extra.CHANNEL_ID";
    @SuppressLint({"ActionValue"})

    /* renamed from: b0  reason: collision with root package name */
    public static final String f8154b0 = "android.backgroundImageUri";
    @SuppressLint({"ActionValue"})

    /* renamed from: c  reason: collision with root package name */
    public static final String f8155c = "android.intent.extra.CHANNEL_GROUP_ID";
    @SuppressLint({"ActionValue"})

    /* renamed from: c0  reason: collision with root package name */
    public static final String f8156c0 = "android.mediaSession";
    @SuppressLint({"ActionValue"})

    /* renamed from: d  reason: collision with root package name */
    public static final String f8157d = "android.intent.extra.NOTIFICATION_TAG";
    @SuppressLint({"ActionValue"})

    /* renamed from: d0  reason: collision with root package name */
    public static final String f8158d0 = "android.compactActions";
    @SuppressLint({"ActionValue"})

    /* renamed from: e  reason: collision with root package name */
    public static final String f8159e = "android.intent.extra.NOTIFICATION_ID";
    @SuppressLint({"ActionValue"})

    /* renamed from: e0  reason: collision with root package name */
    public static final String f8160e0 = "android.selfDisplayName";

    /* renamed from: f  reason: collision with root package name */
    public static final int f8161f = -1;
    @SuppressLint({"ActionValue"})

    /* renamed from: f0  reason: collision with root package name */
    public static final String f8162f0 = "android.messagingStyleUser";

    /* renamed from: g  reason: collision with root package name */
    public static final int f8163g = 1;
    @SuppressLint({"ActionValue"})

    /* renamed from: g0  reason: collision with root package name */
    public static final String f8164g0 = "android.conversationTitle";

    /* renamed from: h  reason: collision with root package name */
    public static final int f8165h = 2;
    @SuppressLint({"ActionValue"})

    /* renamed from: h0  reason: collision with root package name */
    public static final String f8166h0 = "android.messages";

    /* renamed from: i  reason: collision with root package name */
    public static final int f8167i = 4;
    @SuppressLint({"ActionValue"})

    /* renamed from: i0  reason: collision with root package name */
    public static final String f8168i0 = "android.messages.historic";

    /* renamed from: j  reason: collision with root package name */
    public static final int f8169j = -1;
    @SuppressLint({"ActionValue"})

    /* renamed from: j0  reason: collision with root package name */
    public static final String f8170j0 = "android.isGroupConversation";

    /* renamed from: k  reason: collision with root package name */
    public static final int f8171k = 1;
    @SuppressLint({"ActionValue"})

    /* renamed from: k0  reason: collision with root package name */
    public static final String f8172k0 = "android.hiddenConversationTitle";

    /* renamed from: l  reason: collision with root package name */
    public static final int f8173l = 2;
    @SuppressLint({"ActionValue"})

    /* renamed from: l0  reason: collision with root package name */
    public static final String f8174l0 = "android.audioContents";

    /* renamed from: m  reason: collision with root package name */
    public static final int f8175m = 4;
    @ColorInt

    /* renamed from: m0  reason: collision with root package name */
    public static final int f8176m0 = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f8177n = 8;

    /* renamed from: n0  reason: collision with root package name */
    public static final int f8178n0 = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f8179o = 16;

    /* renamed from: o0  reason: collision with root package name */
    public static final int f8180o0 = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f8181p = 32;

    /* renamed from: p0  reason: collision with root package name */
    public static final int f8182p0 = -1;

    /* renamed from: q  reason: collision with root package name */
    public static final int f8183q = 64;

    /* renamed from: q0  reason: collision with root package name */
    public static final String f8184q0 = "call";
    @Deprecated

    /* renamed from: r  reason: collision with root package name */
    public static final int f8185r = 128;

    /* renamed from: r0  reason: collision with root package name */
    public static final String f8186r0 = "navigation";

    /* renamed from: s  reason: collision with root package name */
    public static final int f8187s = 256;

    /* renamed from: s0  reason: collision with root package name */
    public static final String f8188s0 = "msg";

    /* renamed from: t  reason: collision with root package name */
    public static final int f8189t = 512;

    /* renamed from: t0  reason: collision with root package name */
    public static final String f8190t0 = "email";

    /* renamed from: u  reason: collision with root package name */
    public static final int f8191u = 4096;

    /* renamed from: u0  reason: collision with root package name */
    public static final String f8192u0 = "event";

    /* renamed from: v  reason: collision with root package name */
    public static final int f8193v = 0;

    /* renamed from: v0  reason: collision with root package name */
    public static final String f8194v0 = "promo";

    /* renamed from: w  reason: collision with root package name */
    public static final int f8195w = -1;

    /* renamed from: w0  reason: collision with root package name */
    public static final String f8196w0 = "alarm";

    /* renamed from: x  reason: collision with root package name */
    public static final int f8197x = -2;

    /* renamed from: x0  reason: collision with root package name */
    public static final String f8198x0 = "progress";

    /* renamed from: y  reason: collision with root package name */
    public static final int f8199y = 1;

    /* renamed from: y0  reason: collision with root package name */
    public static final String f8200y0 = "social";

    /* renamed from: z  reason: collision with root package name */
    public static final int f8201z = 2;

    /* renamed from: z0  reason: collision with root package name */
    public static final String f8202z0 = "err";

    public static class Action {

        /* renamed from: m  reason: collision with root package name */
        public static final int f8203m = 0;

        /* renamed from: n  reason: collision with root package name */
        public static final int f8204n = 1;

        /* renamed from: o  reason: collision with root package name */
        public static final int f8205o = 2;

        /* renamed from: p  reason: collision with root package name */
        public static final int f8206p = 3;

        /* renamed from: q  reason: collision with root package name */
        public static final int f8207q = 4;

        /* renamed from: r  reason: collision with root package name */
        public static final int f8208r = 5;

        /* renamed from: s  reason: collision with root package name */
        public static final int f8209s = 6;

        /* renamed from: t  reason: collision with root package name */
        public static final int f8210t = 7;

        /* renamed from: u  reason: collision with root package name */
        public static final int f8211u = 8;

        /* renamed from: v  reason: collision with root package name */
        public static final int f8212v = 9;

        /* renamed from: w  reason: collision with root package name */
        public static final int f8213w = 10;

        /* renamed from: x  reason: collision with root package name */
        static final String f8214x = "android.support.action.showsUserInterface";

        /* renamed from: y  reason: collision with root package name */
        static final String f8215y = "android.support.action.semanticAction";

        /* renamed from: a  reason: collision with root package name */
        final Bundle f8216a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private IconCompat f8217b;

        /* renamed from: c  reason: collision with root package name */
        private final RemoteInput[] f8218c;

        /* renamed from: d  reason: collision with root package name */
        private final RemoteInput[] f8219d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f8220e;

        /* renamed from: f  reason: collision with root package name */
        boolean f8221f;

        /* renamed from: g  reason: collision with root package name */
        private final int f8222g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f8223h;
        @Deprecated

        /* renamed from: i  reason: collision with root package name */
        public int f8224i;

        /* renamed from: j  reason: collision with root package name */
        public CharSequence f8225j;

        /* renamed from: k  reason: collision with root package name */
        public PendingIntent f8226k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f8227l;

        @Retention(RetentionPolicy.SOURCE)
        public @interface SemanticAction {
        }

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final IconCompat f8228a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f8229b;

            /* renamed from: c  reason: collision with root package name */
            private final PendingIntent f8230c;

            /* renamed from: d  reason: collision with root package name */
            private boolean f8231d;

            /* renamed from: e  reason: collision with root package name */
            private final Bundle f8232e;

            /* renamed from: f  reason: collision with root package name */
            private ArrayList<RemoteInput> f8233f;

            /* renamed from: g  reason: collision with root package name */
            private int f8234g;

            /* renamed from: h  reason: collision with root package name */
            private boolean f8235h;

            /* renamed from: i  reason: collision with root package name */
            private boolean f8236i;

            /* renamed from: j  reason: collision with root package name */
            private boolean f8237j;

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public a(int i10, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
                this(i10 != 0 ? IconCompat.w((Resources) null, "", i10) : null, charSequence, pendingIntent, new Bundle(), (RemoteInput[]) null, true, 0, true, false, false);
            }

            public a(@NonNull Action action) {
                this(action.f(), action.f8225j, action.f8226k, new Bundle(action.f8216a), action.g(), action.b(), action.h(), action.f8221f, action.l(), action.k());
            }

            public a(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), (RemoteInput[]) null, true, 0, true, false, false);
            }

            private a(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent, @NonNull Bundle bundle, @Nullable RemoteInput[] remoteInputArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.f8231d = true;
                this.f8235h = true;
                this.f8228a = iconCompat;
                this.f8229b = e.A(charSequence);
                this.f8230c = pendingIntent;
                this.f8232e = bundle;
                this.f8233f = remoteInputArr == null ? null : new ArrayList<>(Arrays.asList(remoteInputArr));
                this.f8231d = z10;
                this.f8234g = i10;
                this.f8235h = z11;
                this.f8236i = z12;
                this.f8237j = z13;
            }

            private void d() {
                if (this.f8236i && this.f8230c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            @RequiresApi(19)
            @NonNull
            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
            public static a f(@NonNull Notification.Action action) {
                a aVar = action.getIcon() != null ? new a(IconCompat.l(action.getIcon()), action.title, action.actionIntent) : new a(action.icon, action.title, action.actionIntent);
                RemoteInput[] remoteInputs = action.getRemoteInputs();
                if (!(remoteInputs == null || remoteInputs.length == 0)) {
                    for (RemoteInput e10 : remoteInputs) {
                        aVar.b(RemoteInput.e(e10));
                    }
                }
                int i10 = Build.VERSION.SDK_INT;
                aVar.f8231d = action.getAllowGeneratedReplies();
                if (i10 >= 28) {
                    aVar.k(action.getSemanticAction());
                }
                if (i10 >= 29) {
                    aVar.j(action.isContextual());
                }
                if (i10 >= 31) {
                    aVar.i(action.isAuthenticationRequired());
                }
                return aVar;
            }

            @NonNull
            public a a(@Nullable Bundle bundle) {
                if (bundle != null) {
                    this.f8232e.putAll(bundle);
                }
                return this;
            }

            @NonNull
            public a b(@Nullable RemoteInput remoteInput) {
                if (this.f8233f == null) {
                    this.f8233f = new ArrayList<>();
                }
                if (remoteInput != null) {
                    this.f8233f.add(remoteInput);
                }
                return this;
            }

            /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.Object[]] */
            /* JADX WARNING: Multi-variable type inference failed */
            @androidx.annotation.NonNull
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public androidx.core.app.NotificationCompat.Action c() {
                /*
                    r17 = this;
                    r0 = r17
                    r17.d()
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.ArrayList<androidx.core.app.RemoteInput> r3 = r0.f8233f
                    if (r3 == 0) goto L_0x0031
                    java.util.Iterator r3 = r3.iterator()
                L_0x0017:
                    boolean r4 = r3.hasNext()
                    if (r4 == 0) goto L_0x0031
                    java.lang.Object r4 = r3.next()
                    androidx.core.app.RemoteInput r4 = (androidx.core.app.RemoteInput) r4
                    boolean r5 = r4.r()
                    if (r5 == 0) goto L_0x002d
                    r1.add(r4)
                    goto L_0x0017
                L_0x002d:
                    r2.add(r4)
                    goto L_0x0017
                L_0x0031:
                    boolean r3 = r1.isEmpty()
                    r4 = 0
                    if (r3 == 0) goto L_0x003a
                    r11 = r4
                    goto L_0x0047
                L_0x003a:
                    int r3 = r1.size()
                    androidx.core.app.RemoteInput[] r3 = new androidx.core.app.RemoteInput[r3]
                    java.lang.Object[] r1 = r1.toArray(r3)
                    androidx.core.app.RemoteInput[] r1 = (androidx.core.app.RemoteInput[]) r1
                    r11 = r1
                L_0x0047:
                    boolean r1 = r2.isEmpty()
                    if (r1 == 0) goto L_0x004e
                    goto L_0x005b
                L_0x004e:
                    int r1 = r2.size()
                    androidx.core.app.RemoteInput[] r1 = new androidx.core.app.RemoteInput[r1]
                    java.lang.Object[] r1 = r2.toArray(r1)
                    r4 = r1
                    androidx.core.app.RemoteInput[] r4 = (androidx.core.app.RemoteInput[]) r4
                L_0x005b:
                    r10 = r4
                    androidx.core.app.NotificationCompat$Action r1 = new androidx.core.app.NotificationCompat$Action
                    androidx.core.graphics.drawable.IconCompat r6 = r0.f8228a
                    java.lang.CharSequence r7 = r0.f8229b
                    android.app.PendingIntent r8 = r0.f8230c
                    android.os.Bundle r9 = r0.f8232e
                    boolean r12 = r0.f8231d
                    int r13 = r0.f8234g
                    boolean r14 = r0.f8235h
                    boolean r15 = r0.f8236i
                    boolean r2 = r0.f8237j
                    r5 = r1
                    r16 = r2
                    r5.<init>((androidx.core.graphics.drawable.IconCompat) r6, (java.lang.CharSequence) r7, (android.app.PendingIntent) r8, (android.os.Bundle) r9, (androidx.core.app.RemoteInput[]) r10, (androidx.core.app.RemoteInput[]) r11, (boolean) r12, (int) r13, (boolean) r14, (boolean) r15, (boolean) r16)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.Action.a.c():androidx.core.app.NotificationCompat$Action");
            }

            @NonNull
            public a e(@NonNull b bVar) {
                bVar.a(this);
                return this;
            }

            @NonNull
            public Bundle g() {
                return this.f8232e;
            }

            @NonNull
            public a h(boolean z10) {
                this.f8231d = z10;
                return this;
            }

            @NonNull
            public a i(boolean z10) {
                this.f8237j = z10;
                return this;
            }

            @NonNull
            public a j(boolean z10) {
                this.f8236i = z10;
                return this;
            }

            @NonNull
            public a k(int i10) {
                this.f8234g = i10;
                return this;
            }

            @NonNull
            public a l(boolean z10) {
                this.f8235h = z10;
                return this;
            }
        }

        public interface b {
            @NonNull
            a a(@NonNull a aVar);
        }

        public static final class c implements b {

            /* renamed from: e  reason: collision with root package name */
            private static final String f8238e = "android.wearable.EXTENSIONS";

            /* renamed from: f  reason: collision with root package name */
            private static final String f8239f = "flags";

            /* renamed from: g  reason: collision with root package name */
            private static final String f8240g = "inProgressLabel";

            /* renamed from: h  reason: collision with root package name */
            private static final String f8241h = "confirmLabel";

            /* renamed from: i  reason: collision with root package name */
            private static final String f8242i = "cancelLabel";

            /* renamed from: j  reason: collision with root package name */
            private static final int f8243j = 1;

            /* renamed from: k  reason: collision with root package name */
            private static final int f8244k = 2;

            /* renamed from: l  reason: collision with root package name */
            private static final int f8245l = 4;

            /* renamed from: m  reason: collision with root package name */
            private static final int f8246m = 1;

            /* renamed from: a  reason: collision with root package name */
            private int f8247a = 1;

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f8248b;

            /* renamed from: c  reason: collision with root package name */
            private CharSequence f8249c;

            /* renamed from: d  reason: collision with root package name */
            private CharSequence f8250d;

            public c() {
            }

            public c(@NonNull Action action) {
                Bundle bundle = action.d().getBundle(f8238e);
                if (bundle != null) {
                    this.f8247a = bundle.getInt(f8239f, 1);
                    this.f8248b = bundle.getCharSequence(f8240g);
                    this.f8249c = bundle.getCharSequence(f8241h);
                    this.f8250d = bundle.getCharSequence(f8242i);
                }
            }

            private void l(int i10, boolean z10) {
                int i11;
                if (z10) {
                    i11 = i10 | this.f8247a;
                } else {
                    i11 = (~i10) & this.f8247a;
                }
                this.f8247a = i11;
            }

            @NonNull
            public a a(@NonNull a aVar) {
                Bundle bundle = new Bundle();
                int i10 = this.f8247a;
                if (i10 != 1) {
                    bundle.putInt(f8239f, i10);
                }
                CharSequence charSequence = this.f8248b;
                if (charSequence != null) {
                    bundle.putCharSequence(f8240g, charSequence);
                }
                CharSequence charSequence2 = this.f8249c;
                if (charSequence2 != null) {
                    bundle.putCharSequence(f8241h, charSequence2);
                }
                CharSequence charSequence3 = this.f8250d;
                if (charSequence3 != null) {
                    bundle.putCharSequence(f8242i, charSequence3);
                }
                aVar.g().putBundle(f8238e, bundle);
                return aVar;
            }

            @NonNull
            /* renamed from: b */
            public c clone() {
                c cVar = new c();
                cVar.f8247a = this.f8247a;
                cVar.f8248b = this.f8248b;
                cVar.f8249c = this.f8249c;
                cVar.f8250d = this.f8250d;
                return cVar;
            }

            @Deprecated
            @Nullable
            public CharSequence c() {
                return this.f8250d;
            }

            @Deprecated
            @Nullable
            public CharSequence d() {
                return this.f8249c;
            }

            public boolean e() {
                return (this.f8247a & 4) != 0;
            }

            public boolean f() {
                return (this.f8247a & 2) != 0;
            }

            @Deprecated
            @Nullable
            public CharSequence g() {
                return this.f8248b;
            }

            public boolean h() {
                return (this.f8247a & 1) != 0;
            }

            @NonNull
            public c i(boolean z10) {
                l(1, z10);
                return this;
            }

            @NonNull
            @Deprecated
            public c j(@Nullable CharSequence charSequence) {
                this.f8250d = charSequence;
                return this;
            }

            @NonNull
            @Deprecated
            public c k(@Nullable CharSequence charSequence) {
                this.f8249c = charSequence;
                return this;
            }

            @NonNull
            public c m(boolean z10) {
                l(4, z10);
                return this;
            }

            @NonNull
            public c n(boolean z10) {
                l(2, z10);
                return this;
            }

            @NonNull
            @Deprecated
            public c o(@Nullable CharSequence charSequence) {
                this.f8248b = charSequence;
                return this;
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public Action(int i10, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.w((Resources) null, "", i10) : null, charSequence, pendingIntent);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        Action(int i10, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent, @Nullable Bundle bundle, @Nullable RemoteInput[] remoteInputArr, @Nullable RemoteInput[] remoteInputArr2, boolean z10, int i11, boolean z11, boolean z12, boolean z13) {
            this(i10 != 0 ? IconCompat.w((Resources) null, "", i10) : null, charSequence, pendingIntent, bundle, remoteInputArr, remoteInputArr2, z10, i11, z11, z12, z13);
        }

        public Action(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (RemoteInput[]) null, (RemoteInput[]) null, true, 0, true, false, false);
        }

        Action(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent, @Nullable Bundle bundle, @Nullable RemoteInput[] remoteInputArr, @Nullable RemoteInput[] remoteInputArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f8221f = true;
            this.f8217b = iconCompat;
            if (iconCompat != null && iconCompat.B() == 2) {
                this.f8224i = iconCompat.y();
            }
            this.f8225j = e.A(charSequence);
            this.f8226k = pendingIntent;
            this.f8216a = bundle == null ? new Bundle() : bundle;
            this.f8218c = remoteInputArr;
            this.f8219d = remoteInputArr2;
            this.f8220e = z10;
            this.f8222g = i10;
            this.f8221f = z11;
            this.f8223h = z12;
            this.f8227l = z13;
        }

        @Nullable
        public PendingIntent a() {
            return this.f8226k;
        }

        public boolean b() {
            return this.f8220e;
        }

        @Nullable
        public RemoteInput[] c() {
            return this.f8219d;
        }

        @NonNull
        public Bundle d() {
            return this.f8216a;
        }

        @Deprecated
        public int e() {
            return this.f8224i;
        }

        @Nullable
        public IconCompat f() {
            int i10;
            if (this.f8217b == null && (i10 = this.f8224i) != 0) {
                this.f8217b = IconCompat.w((Resources) null, "", i10);
            }
            return this.f8217b;
        }

        @Nullable
        public RemoteInput[] g() {
            return this.f8218c;
        }

        public int h() {
            return this.f8222g;
        }

        public boolean i() {
            return this.f8221f;
        }

        @Nullable
        public CharSequence j() {
            return this.f8225j;
        }

        public boolean k() {
            return this.f8227l;
        }

        public boolean l() {
            return this.f8223h;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface BadgeIconType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface GroupAlertBehavior {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface NotificationVisibility {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ServiceNotificationBehavior {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamType {
    }

    public static class b extends k {

        /* renamed from: j  reason: collision with root package name */
        private static final String f8251j = "androidx.core.app.NotificationCompat$BigPictureStyle";

        /* renamed from: e  reason: collision with root package name */
        private IconCompat f8252e;

        /* renamed from: f  reason: collision with root package name */
        private IconCompat f8253f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f8254g;

        /* renamed from: h  reason: collision with root package name */
        private CharSequence f8255h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f8256i;

        @RequiresApi(16)
        private static class a {
            private a() {
            }

            @RequiresApi(16)
            static void a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            @RequiresApi(16)
            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        @RequiresApi(23)
        /* renamed from: androidx.core.app.NotificationCompat$b$b  reason: collision with other inner class name */
        private static class C0055b {
            private C0055b() {
            }

            @RequiresApi(23)
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        @RequiresApi(31)
        private static class c {
            private c() {
            }

            @RequiresApi(31)
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                Notification.BigPictureStyle unused = bigPictureStyle.bigPicture(icon);
            }

            @RequiresApi(31)
            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                Notification.BigPictureStyle unused = bigPictureStyle.setContentDescription(charSequence);
            }

            @RequiresApi(31)
            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                Notification.BigPictureStyle unused = bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        public b() {
        }

        public b(@Nullable e eVar) {
            z(eVar);
        }

        @Nullable
        private static IconCompat A(@Nullable Parcelable parcelable) {
            if (parcelable == null) {
                return null;
            }
            if (parcelable instanceof Icon) {
                return IconCompat.l((Icon) parcelable);
            }
            if (parcelable instanceof Bitmap) {
                return IconCompat.r((Bitmap) parcelable);
            }
            return null;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public static IconCompat E(@Nullable Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            Parcelable parcelable = bundle.getParcelable(NotificationCompat.S);
            return parcelable != null ? A(parcelable) : A(bundle.getParcelable(NotificationCompat.T));
        }

        @NonNull
        public b B(@Nullable Bitmap bitmap) {
            this.f8253f = bitmap == null ? null : IconCompat.r(bitmap);
            this.f8254g = true;
            return this;
        }

        @NonNull
        public b C(@Nullable Bitmap bitmap) {
            this.f8252e = bitmap == null ? null : IconCompat.r(bitmap);
            return this;
        }

        @RequiresApi(31)
        @NonNull
        public b D(@Nullable Icon icon) {
            this.f8252e = IconCompat.l(icon);
            return this;
        }

        @NonNull
        public b F(@Nullable CharSequence charSequence) {
            this.f8355b = e.A(charSequence);
            return this;
        }

        @RequiresApi(31)
        @NonNull
        public b G(@Nullable CharSequence charSequence) {
            this.f8255h = charSequence;
            return this;
        }

        @NonNull
        public b H(@Nullable CharSequence charSequence) {
            this.f8356c = e.A(charSequence);
            this.f8357d = true;
            return this;
        }

        @RequiresApi(31)
        @NonNull
        public b I(boolean z10) {
            this.f8256i = z10;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void b(z zVar) {
            int i10 = Build.VERSION.SDK_INT;
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(zVar.a()).setBigContentTitle(this.f8355b);
            IconCompat iconCompat = this.f8252e;
            Context context = null;
            if (iconCompat != null) {
                if (i10 >= 31) {
                    c.a(bigContentTitle, this.f8252e.K(zVar instanceof e3 ? ((e3) zVar).f() : null));
                } else if (iconCompat.B() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f8252e.x());
                }
            }
            if (this.f8254g) {
                if (this.f8253f == null) {
                    a.a(bigContentTitle, (Bitmap) null);
                } else {
                    if (zVar instanceof e3) {
                        context = ((e3) zVar).f();
                    }
                    C0055b.a(bigContentTitle, this.f8253f.K(context));
                }
            }
            if (this.f8357d) {
                a.b(bigContentTitle, this.f8356c);
            }
            if (i10 >= 31) {
                c.c(bigContentTitle, this.f8256i);
                c.b(bigContentTitle, this.f8255h);
            }
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void g(@NonNull Bundle bundle) {
            super.g(bundle);
            bundle.remove(NotificationCompat.K);
            bundle.remove(NotificationCompat.S);
            bundle.remove(NotificationCompat.T);
            bundle.remove(NotificationCompat.V);
        }

        /* access modifiers changed from: protected */
        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public String t() {
            return f8251j;
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void y(@NonNull Bundle bundle) {
            super.y(bundle);
            if (bundle.containsKey(NotificationCompat.K)) {
                this.f8253f = A(bundle.getParcelable(NotificationCompat.K));
                this.f8254g = true;
            }
            this.f8252e = E(bundle);
            this.f8256i = bundle.getBoolean(NotificationCompat.V);
        }
    }

    public static class c extends k {

        /* renamed from: f  reason: collision with root package name */
        private static final String f8257f = "androidx.core.app.NotificationCompat$BigTextStyle";

        /* renamed from: e  reason: collision with root package name */
        private CharSequence f8258e;

        public c() {
        }

        public c(@Nullable e eVar) {
            z(eVar);
        }

        @NonNull
        public c A(@Nullable CharSequence charSequence) {
            this.f8258e = e.A(charSequence);
            return this;
        }

        @NonNull
        public c B(@Nullable CharSequence charSequence) {
            this.f8355b = e.A(charSequence);
            return this;
        }

        @NonNull
        public c C(@Nullable CharSequence charSequence) {
            this.f8356c = e.A(charSequence);
            this.f8357d = true;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(@NonNull Bundle bundle) {
            super.a(bundle);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void b(z zVar) {
            Notification.BigTextStyle bigText = new Notification.BigTextStyle(zVar.a()).setBigContentTitle(this.f8355b).bigText(this.f8258e);
            if (this.f8357d) {
                bigText.setSummaryText(this.f8356c);
            }
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void g(@NonNull Bundle bundle) {
            super.g(bundle);
            bundle.remove(NotificationCompat.H);
        }

        /* access modifiers changed from: protected */
        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public String t() {
            return f8257f;
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void y(@NonNull Bundle bundle) {
            super.y(bundle);
            this.f8258e = bundle.getCharSequence(NotificationCompat.H);
        }
    }

    public static final class d {

        /* renamed from: h  reason: collision with root package name */
        private static final int f8259h = 1;

        /* renamed from: i  reason: collision with root package name */
        private static final int f8260i = 2;

        /* renamed from: a  reason: collision with root package name */
        private PendingIntent f8261a;

        /* renamed from: b  reason: collision with root package name */
        private PendingIntent f8262b;

        /* renamed from: c  reason: collision with root package name */
        private IconCompat f8263c;

        /* renamed from: d  reason: collision with root package name */
        private int f8264d;
        @DimenRes

        /* renamed from: e  reason: collision with root package name */
        private int f8265e;

        /* renamed from: f  reason: collision with root package name */
        private int f8266f;

        /* renamed from: g  reason: collision with root package name */
        private String f8267g;

        @RequiresApi(29)
        private static class a {
            private a() {
            }

            @RequiresApi(29)
            @Nullable
            static d a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
                    return null;
                }
                c i10 = new c(bubbleMetadata.getIntent(), IconCompat.l(bubbleMetadata.getIcon())).b(bubbleMetadata.getAutoExpandBubble()).c(bubbleMetadata.getDeleteIntent()).i(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    i10.d(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    i10.e(bubbleMetadata.getDesiredHeightResId());
                }
                return i10.a();
            }

            @RequiresApi(29)
            @Nullable
            static Notification.BubbleMetadata b(@Nullable d dVar) {
                if (dVar == null || dVar.g() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder a10 = new Notification.BubbleMetadata.Builder().setIcon(dVar.f().J()).setIntent(dVar.g()).setDeleteIntent(dVar.c()).setAutoExpandBubble(dVar.b()).setSuppressNotification(dVar.i());
                if (dVar.d() != 0) {
                    Notification.BubbleMetadata.Builder unused = a10.setDesiredHeight(dVar.d());
                }
                if (dVar.e() != 0) {
                    Notification.BubbleMetadata.Builder unused2 = a10.setDesiredHeightResId(dVar.e());
                }
                return a10.build();
            }
        }

        @RequiresApi(30)
        private static class b {
            private b() {
            }

            @RequiresApi(30)
            @Nullable
            static d a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null) {
                    return null;
                }
                c cVar = bubbleMetadata.getShortcutId() != null ? new c(bubbleMetadata.getShortcutId()) : new c(bubbleMetadata.getIntent(), IconCompat.l(bubbleMetadata.getIcon()));
                cVar.b(bubbleMetadata.getAutoExpandBubble()).c(bubbleMetadata.getDeleteIntent()).i(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    cVar.d(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    cVar.e(bubbleMetadata.getDesiredHeightResId());
                }
                return cVar.a();
            }

            @RequiresApi(30)
            @Nullable
            static Notification.BubbleMetadata b(@Nullable d dVar) {
                if (dVar == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder builder = dVar.h() != null ? new Notification.BubbleMetadata.Builder(dVar.h()) : new Notification.BubbleMetadata.Builder(dVar.g(), dVar.f().J());
                Notification.BubbleMetadata.Builder unused = builder.setDeleteIntent(dVar.c()).setAutoExpandBubble(dVar.b()).setSuppressNotification(dVar.i());
                if (dVar.d() != 0) {
                    Notification.BubbleMetadata.Builder unused2 = builder.setDesiredHeight(dVar.d());
                }
                if (dVar.e() != 0) {
                    Notification.BubbleMetadata.Builder unused3 = builder.setDesiredHeightResId(dVar.e());
                }
                return builder.build();
            }
        }

        public static final class c {

            /* renamed from: a  reason: collision with root package name */
            private PendingIntent f8268a;

            /* renamed from: b  reason: collision with root package name */
            private IconCompat f8269b;

            /* renamed from: c  reason: collision with root package name */
            private int f8270c;
            @DimenRes

            /* renamed from: d  reason: collision with root package name */
            private int f8271d;

            /* renamed from: e  reason: collision with root package name */
            private int f8272e;

            /* renamed from: f  reason: collision with root package name */
            private PendingIntent f8273f;

            /* renamed from: g  reason: collision with root package name */
            private String f8274g;

            @Deprecated
            public c() {
            }

            public c(@NonNull PendingIntent pendingIntent, @NonNull IconCompat iconCompat) {
                if (pendingIntent == null) {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                } else if (iconCompat != null) {
                    this.f8268a = pendingIntent;
                    this.f8269b = iconCompat;
                } else {
                    throw new NullPointerException("Bubbles require non-null icon");
                }
            }

            @RequiresApi(30)
            public c(@NonNull String str) {
                if (!TextUtils.isEmpty(str)) {
                    this.f8274g = str;
                    return;
                }
                throw new NullPointerException("Bubble requires a non-null shortcut id");
            }

            @NonNull
            private c f(int i10, boolean z10) {
                int i11;
                if (z10) {
                    i11 = i10 | this.f8272e;
                } else {
                    i11 = (~i10) & this.f8272e;
                }
                this.f8272e = i11;
                return this;
            }

            @SuppressLint({"SyntheticAccessor"})
            @NonNull
            public d a() {
                String str = this.f8274g;
                if (str == null && this.f8268a == null) {
                    throw new NullPointerException("Must supply pending intent or shortcut to bubble");
                } else if (str == null && this.f8269b == null) {
                    throw new NullPointerException("Must supply an icon or shortcut for the bubble");
                } else {
                    d dVar = new d(this.f8268a, this.f8273f, this.f8269b, this.f8270c, this.f8271d, this.f8272e, str);
                    dVar.j(this.f8272e);
                    return dVar;
                }
            }

            @NonNull
            public c b(boolean z10) {
                f(1, z10);
                return this;
            }

            @NonNull
            public c c(@Nullable PendingIntent pendingIntent) {
                this.f8273f = pendingIntent;
                return this;
            }

            @NonNull
            public c d(@Dimension(unit = 0) int i10) {
                this.f8270c = Math.max(i10, 0);
                this.f8271d = 0;
                return this;
            }

            @NonNull
            public c e(@DimenRes int i10) {
                this.f8271d = i10;
                this.f8270c = 0;
                return this;
            }

            @NonNull
            public c g(@NonNull IconCompat iconCompat) {
                if (this.f8274g != null) {
                    throw new IllegalStateException("Created as a shortcut bubble, cannot set an Icon. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
                } else if (iconCompat != null) {
                    this.f8269b = iconCompat;
                    return this;
                } else {
                    throw new NullPointerException("Bubbles require non-null icon");
                }
            }

            @NonNull
            public c h(@NonNull PendingIntent pendingIntent) {
                if (this.f8274g != null) {
                    throw new IllegalStateException("Created as a shortcut bubble, cannot set a PendingIntent. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
                } else if (pendingIntent != null) {
                    this.f8268a = pendingIntent;
                    return this;
                } else {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                }
            }

            @NonNull
            public c i(boolean z10) {
                f(2, z10);
                return this;
            }
        }

        private d(@Nullable PendingIntent pendingIntent, @Nullable PendingIntent pendingIntent2, @Nullable IconCompat iconCompat, int i10, @DimenRes int i11, int i12, @Nullable String str) {
            this.f8261a = pendingIntent;
            this.f8263c = iconCompat;
            this.f8264d = i10;
            this.f8265e = i11;
            this.f8262b = pendingIntent2;
            this.f8266f = i12;
            this.f8267g = str;
        }

        @Nullable
        public static d a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return b.a(bubbleMetadata);
            }
            if (i10 == 29) {
                return a.a(bubbleMetadata);
            }
            return null;
        }

        @Nullable
        public static Notification.BubbleMetadata k(@Nullable d dVar) {
            if (dVar == null) {
                return null;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return b.b(dVar);
            }
            if (i10 == 29) {
                return a.b(dVar);
            }
            return null;
        }

        public boolean b() {
            return (this.f8266f & 1) != 0;
        }

        @Nullable
        public PendingIntent c() {
            return this.f8262b;
        }

        @Dimension(unit = 0)
        public int d() {
            return this.f8264d;
        }

        @DimenRes
        public int e() {
            return this.f8265e;
        }

        @SuppressLint({"InvalidNullConversion"})
        @Nullable
        public IconCompat f() {
            return this.f8263c;
        }

        @SuppressLint({"InvalidNullConversion"})
        @Nullable
        public PendingIntent g() {
            return this.f8261a;
        }

        @Nullable
        public String h() {
            return this.f8267g;
        }

        public boolean i() {
            return (this.f8266f & 2) != 0;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void j(int i10) {
            this.f8266f = i10;
        }
    }

    public static class e {
        private static final int Y = 5120;
        boolean A;
        boolean B;
        boolean C;
        String D;
        Bundle E;
        int F;
        int G;
        Notification H;
        RemoteViews I;
        RemoteViews J;
        RemoteViews K;
        String L;
        int M;
        String N;
        i0 O;
        long P;
        int Q;
        int R;
        boolean S;
        d T;
        Notification U;
        boolean V;
        Icon W;
        @Deprecated
        public ArrayList<String> X;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a  reason: collision with root package name */
        public Context f8275a;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<Action> f8276b;
        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: c  reason: collision with root package name */
        public ArrayList<u3> f8277c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<Action> f8278d;

        /* renamed from: e  reason: collision with root package name */
        CharSequence f8279e;

        /* renamed from: f  reason: collision with root package name */
        CharSequence f8280f;

        /* renamed from: g  reason: collision with root package name */
        PendingIntent f8281g;

        /* renamed from: h  reason: collision with root package name */
        PendingIntent f8282h;

        /* renamed from: i  reason: collision with root package name */
        RemoteViews f8283i;

        /* renamed from: j  reason: collision with root package name */
        Bitmap f8284j;

        /* renamed from: k  reason: collision with root package name */
        CharSequence f8285k;

        /* renamed from: l  reason: collision with root package name */
        int f8286l;

        /* renamed from: m  reason: collision with root package name */
        int f8287m;

        /* renamed from: n  reason: collision with root package name */
        boolean f8288n;

        /* renamed from: o  reason: collision with root package name */
        boolean f8289o;

        /* renamed from: p  reason: collision with root package name */
        boolean f8290p;

        /* renamed from: q  reason: collision with root package name */
        k f8291q;

        /* renamed from: r  reason: collision with root package name */
        CharSequence f8292r;

        /* renamed from: s  reason: collision with root package name */
        CharSequence f8293s;

        /* renamed from: t  reason: collision with root package name */
        CharSequence[] f8294t;

        /* renamed from: u  reason: collision with root package name */
        int f8295u;

        /* renamed from: v  reason: collision with root package name */
        int f8296v;

        /* renamed from: w  reason: collision with root package name */
        boolean f8297w;

        /* renamed from: x  reason: collision with root package name */
        String f8298x;

        /* renamed from: y  reason: collision with root package name */
        boolean f8299y;

        /* renamed from: z  reason: collision with root package name */
        String f8300z;

        @Deprecated
        public e(@NonNull Context context) {
            this(context, (String) null);
        }

        @RequiresApi(19)
        public e(@NonNull Context context, @NonNull Notification notification) {
            this(context, NotificationCompat.i(notification));
            ArrayList parcelableArrayList;
            Bundle bundle = notification.extras;
            k s10 = k.s(notification);
            P(NotificationCompat.m(notification)).O(NotificationCompat.l(notification)).M(NotificationCompat.k(notification)).A0(NotificationCompat.D(notification)).o0(NotificationCompat.z(notification)).z0(s10).N(notification.contentIntent).Z(NotificationCompat.o(notification)).b0(NotificationCompat.H(notification)).f0(NotificationCompat.t(notification)).H0(notification.when).r0(NotificationCompat.B(notification)).E0(NotificationCompat.F(notification)).D(NotificationCompat.e(notification)).j0(NotificationCompat.w(notification)).i0(NotificationCompat.v(notification)).e0(NotificationCompat.s(notification)).c0(notification.largeIcon).E(NotificationCompat.f(notification)).G(NotificationCompat.h(notification)).F(NotificationCompat.g(notification)).h0(notification.number).B0(notification.tickerText).N(notification.contentIntent).U(notification.deleteIntent).Y(notification.fullScreenIntent, NotificationCompat.q(notification)).y0(notification.sound, notification.audioStreamType).F0(notification.vibrate).d0(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).T(notification.defaults).k0(notification.priority).J(NotificationCompat.j(notification)).G0(NotificationCompat.G(notification)).m0(NotificationCompat.y(notification)).w0(NotificationCompat.C(notification)).D0(NotificationCompat.E(notification)).p0(NotificationCompat.A(notification)).l0(bundle.getInt(NotificationCompat.M), bundle.getInt(NotificationCompat.L), bundle.getBoolean(NotificationCompat.N)).C(NotificationCompat.d(notification)).u0(notification.icon, notification.iconLevel).c(u(notification, s10));
            this.W = notification.getSmallIcon();
            Notification.Action[] actionArr = notification.actions;
            if (!(actionArr == null || actionArr.length == 0)) {
                for (Notification.Action f10 : actionArr) {
                    b(Action.a.f(f10).c());
                }
            }
            List<Action> r10 = NotificationCompat.r(notification);
            if (!r10.isEmpty()) {
                for (Action e10 : r10) {
                    e(e10);
                }
            }
            String[] stringArray = notification.extras.getStringArray(NotificationCompat.Z);
            if (!(stringArray == null || stringArray.length == 0)) {
                for (String g10 : stringArray) {
                    g(g10);
                }
            }
            if (Build.VERSION.SDK_INT >= 28 && (parcelableArrayList = notification.extras.getParcelableArrayList(NotificationCompat.f8152a0)) != null && !parcelableArrayList.isEmpty()) {
                Iterator it2 = parcelableArrayList.iterator();
                while (it2.hasNext()) {
                    f(u3.a((Person) it2.next()));
                }
            }
            int i10 = Build.VERSION.SDK_INT;
            if (bundle.containsKey(NotificationCompat.P)) {
                I(bundle.getBoolean(NotificationCompat.P));
            }
            if (i10 >= 26 && bundle.containsKey(NotificationCompat.Q)) {
                K(bundle.getBoolean(NotificationCompat.Q));
            }
        }

        public e(@NonNull Context context, @NonNull String str) {
            this.f8276b = new ArrayList<>();
            this.f8277c = new ArrayList<>();
            this.f8278d = new ArrayList<>();
            this.f8288n = true;
            this.A = false;
            this.F = 0;
            this.G = 0;
            this.M = 0;
            this.Q = 0;
            this.R = 0;
            Notification notification = new Notification();
            this.U = notification;
            this.f8275a = context;
            this.L = str;
            notification.when = System.currentTimeMillis();
            this.U.audioStreamType = -1;
            this.f8287m = 0;
            this.X = new ArrayList<>();
            this.S = true;
        }

        @Nullable
        protected static CharSequence A(@Nullable CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        @Nullable
        private Bitmap B(@Nullable Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f8275a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(a.c.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(a.c.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double min = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * min), (int) Math.ceil(((double) bitmap.getHeight()) * min), true);
        }

        private boolean I0() {
            k kVar = this.f8291q;
            return kVar == null || !kVar.r();
        }

        private void W(int i10, boolean z10) {
            Notification notification;
            int i11;
            if (z10) {
                notification = this.U;
                i11 = i10 | notification.flags;
            } else {
                notification = this.U;
                i11 = (~i10) & notification.flags;
            }
            notification.flags = i11;
        }

        @RequiresApi(19)
        @Nullable
        private static Bundle u(@NonNull Notification notification, @Nullable k kVar) {
            if (notification.extras == null) {
                return null;
            }
            Bundle bundle = new Bundle(notification.extras);
            bundle.remove(NotificationCompat.A);
            bundle.remove(NotificationCompat.C);
            bundle.remove(NotificationCompat.F);
            bundle.remove(NotificationCompat.D);
            bundle.remove(NotificationCompat.f8153b);
            bundle.remove(NotificationCompat.f8155c);
            bundle.remove(NotificationCompat.R);
            bundle.remove(NotificationCompat.L);
            bundle.remove(NotificationCompat.M);
            bundle.remove(NotificationCompat.N);
            bundle.remove(NotificationCompat.P);
            bundle.remove(NotificationCompat.Q);
            bundle.remove(NotificationCompat.f8152a0);
            bundle.remove(NotificationCompat.Z);
            bundle.remove(f3.f8460d);
            bundle.remove(f3.f8458b);
            bundle.remove(f3.f8459c);
            bundle.remove(f3.f8457a);
            bundle.remove(f3.f8461e);
            Bundle bundle2 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle2 != null) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.remove("invisible_actions");
                bundle.putBundle("android.car.EXTENSIONS", bundle3);
            }
            if (kVar != null) {
                kVar.g(bundle);
            }
            return bundle;
        }

        @NonNull
        public e A0(@Nullable CharSequence charSequence) {
            this.f8292r = A(charSequence);
            return this;
        }

        @NonNull
        public e B0(@Nullable CharSequence charSequence) {
            this.U.tickerText = A(charSequence);
            return this;
        }

        @NonNull
        public e C(boolean z10) {
            this.S = z10;
            return this;
        }

        @NonNull
        @Deprecated
        public e C0(@Nullable CharSequence charSequence, @Nullable RemoteViews remoteViews) {
            this.U.tickerText = A(charSequence);
            this.f8283i = remoteViews;
            return this;
        }

        @NonNull
        public e D(boolean z10) {
            W(16, z10);
            return this;
        }

        @NonNull
        public e D0(long j10) {
            this.P = j10;
            return this;
        }

        @NonNull
        public e E(int i10) {
            this.M = i10;
            return this;
        }

        @NonNull
        public e E0(boolean z10) {
            this.f8289o = z10;
            return this;
        }

        @NonNull
        public e F(@Nullable d dVar) {
            this.T = dVar;
            return this;
        }

        @NonNull
        public e F0(@Nullable long[] jArr) {
            this.U.vibrate = jArr;
            return this;
        }

        @NonNull
        public e G(@Nullable String str) {
            this.D = str;
            return this;
        }

        @NonNull
        public e G0(int i10) {
            this.G = i10;
            return this;
        }

        @NonNull
        public e H(@NonNull String str) {
            this.L = str;
            return this;
        }

        @NonNull
        public e H0(long j10) {
            this.U.when = j10;
            return this;
        }

        @RequiresApi(24)
        @NonNull
        public e I(boolean z10) {
            this.f8290p = z10;
            t().putBoolean(NotificationCompat.P, z10);
            return this;
        }

        @NonNull
        public e J(@ColorInt int i10) {
            this.F = i10;
            return this;
        }

        @NonNull
        public e K(boolean z10) {
            this.B = z10;
            this.C = true;
            return this;
        }

        @NonNull
        public e L(@Nullable RemoteViews remoteViews) {
            this.U.contentView = remoteViews;
            return this;
        }

        @NonNull
        public e M(@Nullable CharSequence charSequence) {
            this.f8285k = A(charSequence);
            return this;
        }

        @NonNull
        public e N(@Nullable PendingIntent pendingIntent) {
            this.f8281g = pendingIntent;
            return this;
        }

        @NonNull
        public e O(@Nullable CharSequence charSequence) {
            this.f8280f = A(charSequence);
            return this;
        }

        @NonNull
        public e P(@Nullable CharSequence charSequence) {
            this.f8279e = A(charSequence);
            return this;
        }

        @NonNull
        public e Q(@Nullable RemoteViews remoteViews) {
            this.J = remoteViews;
            return this;
        }

        @NonNull
        public e R(@Nullable RemoteViews remoteViews) {
            this.I = remoteViews;
            return this;
        }

        @NonNull
        public e S(@Nullable RemoteViews remoteViews) {
            this.K = remoteViews;
            return this;
        }

        @NonNull
        public e T(int i10) {
            Notification notification = this.U;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        @NonNull
        public e U(@Nullable PendingIntent pendingIntent) {
            this.U.deleteIntent = pendingIntent;
            return this;
        }

        @NonNull
        public e V(@Nullable Bundle bundle) {
            this.E = bundle;
            return this;
        }

        @NonNull
        public e X(int i10) {
            this.R = i10;
            return this;
        }

        @NonNull
        public e Y(@Nullable PendingIntent pendingIntent, boolean z10) {
            this.f8282h = pendingIntent;
            W(128, z10);
            return this;
        }

        @NonNull
        public e Z(@Nullable String str) {
            this.f8298x = str;
            return this;
        }

        @NonNull
        public e a(int i10, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this.f8276b.add(new Action(i10, charSequence, pendingIntent));
            return this;
        }

        @NonNull
        public e a0(int i10) {
            this.Q = i10;
            return this;
        }

        @NonNull
        public e b(@Nullable Action action) {
            if (action != null) {
                this.f8276b.add(action);
            }
            return this;
        }

        @NonNull
        public e b0(boolean z10) {
            this.f8299y = z10;
            return this;
        }

        @NonNull
        public e c(@Nullable Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.E;
                if (bundle2 == null) {
                    this.E = new Bundle(bundle);
                } else {
                    bundle2.putAll(bundle);
                }
            }
            return this;
        }

        @NonNull
        public e c0(@Nullable Bitmap bitmap) {
            this.f8284j = B(bitmap);
            return this;
        }

        @RequiresApi(21)
        @NonNull
        public e d(int i10, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this.f8278d.add(new Action(i10, charSequence, pendingIntent));
            return this;
        }

        @NonNull
        public e d0(@ColorInt int i10, int i11, int i12) {
            Notification notification = this.U;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & -2);
            return this;
        }

        @RequiresApi(21)
        @NonNull
        public e e(@Nullable Action action) {
            if (action != null) {
                this.f8278d.add(action);
            }
            return this;
        }

        @NonNull
        public e e0(boolean z10) {
            this.A = z10;
            return this;
        }

        @NonNull
        public e f(@Nullable u3 u3Var) {
            if (u3Var != null) {
                this.f8277c.add(u3Var);
            }
            return this;
        }

        @NonNull
        public e f0(@Nullable i0 i0Var) {
            this.O = i0Var;
            return this;
        }

        @NonNull
        @Deprecated
        public e g(@Nullable String str) {
            if (str != null && !str.isEmpty()) {
                this.X.add(str);
            }
            return this;
        }

        @NonNull
        @Deprecated
        public e g0() {
            this.V = true;
            return this;
        }

        @NonNull
        public Notification h() {
            return new e3(this).c();
        }

        @NonNull
        public e h0(int i10) {
            this.f8286l = i10;
            return this;
        }

        @NonNull
        public e i() {
            this.f8276b.clear();
            return this;
        }

        @NonNull
        public e i0(boolean z10) {
            W(2, z10);
            return this;
        }

        @NonNull
        public e j() {
            this.f8278d.clear();
            Bundle bundle = this.E.getBundle("android.car.EXTENSIONS");
            if (bundle != null) {
                Bundle bundle2 = new Bundle(bundle);
                bundle2.remove("invisible_actions");
                this.E.putBundle("android.car.EXTENSIONS", bundle2);
            }
            return this;
        }

        @NonNull
        public e j0(boolean z10) {
            W(8, z10);
            return this;
        }

        @NonNull
        public e k() {
            this.f8277c.clear();
            this.X.clear();
            return this;
        }

        @NonNull
        public e k0(int i10) {
            this.f8287m = i10;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        @Nullable
        public RemoteViews l() {
            RemoteViews v10;
            if (this.J != null && I0()) {
                return this.J;
            }
            e3 e3Var = new e3(this);
            k kVar = this.f8291q;
            if (kVar != null && (v10 = kVar.v(e3Var)) != null) {
                return v10;
            }
            return Notification.Builder.recoverBuilder(this.f8275a, e3Var.c()).createBigContentView();
        }

        @NonNull
        public e l0(int i10, int i11, boolean z10) {
            this.f8295u = i10;
            this.f8296v = i11;
            this.f8297w = z10;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        @Nullable
        public RemoteViews m() {
            RemoteViews w10;
            if (this.I != null && I0()) {
                return this.I;
            }
            e3 e3Var = new e3(this);
            k kVar = this.f8291q;
            if (kVar != null && (w10 = kVar.w(e3Var)) != null) {
                return w10;
            }
            return Notification.Builder.recoverBuilder(this.f8275a, e3Var.c()).createContentView();
        }

        @NonNull
        public e m0(@Nullable Notification notification) {
            this.H = notification;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        @Nullable
        public RemoteViews n() {
            RemoteViews x10;
            if (this.K != null && I0()) {
                return this.K;
            }
            e3 e3Var = new e3(this);
            k kVar = this.f8291q;
            if (kVar != null && (x10 = kVar.x(e3Var)) != null) {
                return x10;
            }
            return Notification.Builder.recoverBuilder(this.f8275a, e3Var.c()).createHeadsUpContentView();
        }

        @NonNull
        public e n0(@Nullable CharSequence[] charSequenceArr) {
            this.f8294t = charSequenceArr;
            return this;
        }

        @NonNull
        public e o(@NonNull h hVar) {
            hVar.a(this);
            return this;
        }

        @NonNull
        public e o0(@Nullable CharSequence charSequence) {
            this.f8293s = A(charSequence);
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews p() {
            return this.J;
        }

        @NonNull
        public e p0(@Nullable String str) {
            this.N = str;
            return this;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public d q() {
            return this.T;
        }

        @NonNull
        public e q0(@Nullable ShortcutInfoCompat shortcutInfoCompat) {
            i0 i0Var;
            if (shortcutInfoCompat == null) {
                return this;
            }
            this.N = shortcutInfoCompat.k();
            if (this.O == null) {
                if (shortcutInfoCompat.o() != null) {
                    i0Var = shortcutInfoCompat.o();
                } else if (shortcutInfoCompat.k() != null) {
                    i0Var = new i0(shortcutInfoCompat.k());
                }
                this.O = i0Var;
            }
            if (this.f8279e == null) {
                P(shortcutInfoCompat.w());
            }
            return this;
        }

        @ColorInt
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public int r() {
            return this.F;
        }

        @NonNull
        public e r0(boolean z10) {
            this.f8288n = z10;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews s() {
            return this.I;
        }

        @NonNull
        public e s0(boolean z10) {
            this.V = z10;
            return this;
        }

        @NonNull
        public Bundle t() {
            if (this.E == null) {
                this.E = new Bundle();
            }
            return this.E;
        }

        @NonNull
        public e t0(int i10) {
            this.U.icon = i10;
            return this;
        }

        @NonNull
        public e u0(int i10, int i11) {
            Notification notification = this.U;
            notification.icon = i10;
            notification.iconLevel = i11;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public int v() {
            return this.R;
        }

        @RequiresApi(23)
        @NonNull
        public e v0(@NonNull IconCompat iconCompat) {
            this.W = iconCompat.K(this.f8275a);
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews w() {
            return this.K;
        }

        @NonNull
        public e w0(@Nullable String str) {
            this.f8300z = str;
            return this;
        }

        @NonNull
        @Deprecated
        public Notification x() {
            return h();
        }

        @NonNull
        public e x0(@Nullable Uri uri) {
            Notification notification = this.U;
            notification.sound = uri;
            notification.audioStreamType = -1;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public int y() {
            return this.f8287m;
        }

        @NonNull
        public e y0(@Nullable Uri uri, int i10) {
            Notification notification = this.U;
            notification.sound = uri;
            notification.audioStreamType = i10;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(i10).build();
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public long z() {
            if (this.f8288n) {
                return this.U.when;
            }
            return 0;
        }

        @NonNull
        public e z0(@Nullable k kVar) {
            if (this.f8291q != kVar) {
                this.f8291q = kVar;
                if (kVar != null) {
                    kVar.z(this);
                }
            }
            return this;
        }
    }

    public static final class f implements h {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: d  reason: collision with root package name */
        static final String f8301d = "android.car.EXTENSIONS";

        /* renamed from: e  reason: collision with root package name */
        private static final String f8302e = "large_icon";

        /* renamed from: f  reason: collision with root package name */
        private static final String f8303f = "car_conversation";

        /* renamed from: g  reason: collision with root package name */
        private static final String f8304g = "app_color";
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: h  reason: collision with root package name */
        static final String f8305h = "invisible_actions";

        /* renamed from: i  reason: collision with root package name */
        private static final String f8306i = "author";

        /* renamed from: j  reason: collision with root package name */
        private static final String f8307j = "text";

        /* renamed from: k  reason: collision with root package name */
        private static final String f8308k = "messages";

        /* renamed from: l  reason: collision with root package name */
        private static final String f8309l = "remote_input";

        /* renamed from: m  reason: collision with root package name */
        private static final String f8310m = "on_reply";

        /* renamed from: n  reason: collision with root package name */
        private static final String f8311n = "on_read";

        /* renamed from: o  reason: collision with root package name */
        private static final String f8312o = "participants";

        /* renamed from: p  reason: collision with root package name */
        private static final String f8313p = "timestamp";

        /* renamed from: a  reason: collision with root package name */
        private Bitmap f8314a;

        /* renamed from: b  reason: collision with root package name */
        private a f8315b;

        /* renamed from: c  reason: collision with root package name */
        private int f8316c = 0;

        @Deprecated
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private final String[] f8317a;

            /* renamed from: b  reason: collision with root package name */
            private final RemoteInput f8318b;

            /* renamed from: c  reason: collision with root package name */
            private final PendingIntent f8319c;

            /* renamed from: d  reason: collision with root package name */
            private final PendingIntent f8320d;

            /* renamed from: e  reason: collision with root package name */
            private final String[] f8321e;

            /* renamed from: f  reason: collision with root package name */
            private final long f8322f;

            /* renamed from: androidx.core.app.NotificationCompat$f$a$a  reason: collision with other inner class name */
            public static class C0056a {

                /* renamed from: a  reason: collision with root package name */
                private final List<String> f8323a = new ArrayList();

                /* renamed from: b  reason: collision with root package name */
                private final String f8324b;

                /* renamed from: c  reason: collision with root package name */
                private RemoteInput f8325c;

                /* renamed from: d  reason: collision with root package name */
                private PendingIntent f8326d;

                /* renamed from: e  reason: collision with root package name */
                private PendingIntent f8327e;

                /* renamed from: f  reason: collision with root package name */
                private long f8328f;

                public C0056a(@NonNull String str) {
                    this.f8324b = str;
                }

                @NonNull
                public C0056a a(@Nullable String str) {
                    if (str != null) {
                        this.f8323a.add(str);
                    }
                    return this;
                }

                @NonNull
                public a b() {
                    List<String> list = this.f8323a;
                    return new a((String[]) list.toArray(new String[list.size()]), this.f8325c, this.f8327e, this.f8326d, new String[]{this.f8324b}, this.f8328f);
                }

                @NonNull
                public C0056a c(long j10) {
                    this.f8328f = j10;
                    return this;
                }

                @NonNull
                public C0056a d(@Nullable PendingIntent pendingIntent) {
                    this.f8326d = pendingIntent;
                    return this;
                }

                @NonNull
                public C0056a e(@Nullable PendingIntent pendingIntent, @Nullable RemoteInput remoteInput) {
                    this.f8325c = remoteInput;
                    this.f8327e = pendingIntent;
                    return this;
                }
            }

            a(@Nullable String[] strArr, @Nullable RemoteInput remoteInput, @Nullable PendingIntent pendingIntent, @Nullable PendingIntent pendingIntent2, @Nullable String[] strArr2, long j10) {
                this.f8317a = strArr;
                this.f8318b = remoteInput;
                this.f8320d = pendingIntent2;
                this.f8319c = pendingIntent;
                this.f8321e = strArr2;
                this.f8322f = j10;
            }

            public long a() {
                return this.f8322f;
            }

            @Nullable
            public String[] b() {
                return this.f8317a;
            }

            @Nullable
            public String c() {
                String[] strArr = this.f8321e;
                if (strArr.length > 0) {
                    return strArr[0];
                }
                return null;
            }

            @Nullable
            public String[] d() {
                return this.f8321e;
            }

            @Nullable
            public PendingIntent e() {
                return this.f8320d;
            }

            @Nullable
            public RemoteInput f() {
                return this.f8318b;
            }

            @Nullable
            public PendingIntent g() {
                return this.f8319c;
            }
        }

        public f() {
        }

        public f(@NonNull Notification notification) {
            Bundle bundle = NotificationCompat.n(notification) == null ? null : NotificationCompat.n(notification).getBundle(f8301d);
            if (bundle != null) {
                this.f8314a = (Bitmap) bundle.getParcelable(f8302e);
                this.f8316c = bundle.getInt(f8304g, 0);
                this.f8315b = f(bundle.getBundle(f8303f));
            }
        }

        @RequiresApi(21)
        private static Bundle b(@NonNull a aVar) {
            Bundle bundle = new Bundle();
            String str = (aVar.d() == null || aVar.d().length <= 1) ? null : aVar.d()[0];
            int length = aVar.b().length;
            Parcelable[] parcelableArr = new Parcelable[length];
            for (int i10 = 0; i10 < length; i10++) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("text", aVar.b()[i10]);
                bundle2.putString(f8306i, str);
                parcelableArr[i10] = bundle2;
            }
            bundle.putParcelableArray(f8308k, parcelableArr);
            RemoteInput f10 = aVar.f();
            if (f10 != null) {
                bundle.putParcelable(f8309l, new RemoteInput.Builder(f10.o()).setLabel(f10.n()).setChoices(f10.h()).setAllowFreeFormInput(f10.f()).addExtras(f10.m()).build());
            }
            bundle.putParcelable(f8310m, aVar.g());
            bundle.putParcelable(f8311n, aVar.e());
            bundle.putStringArray(f8312o, aVar.d());
            bundle.putLong(f8313p, aVar.a());
            return bundle;
        }

        @RequiresApi(21)
        private static a f(@Nullable Bundle bundle) {
            String[] strArr;
            boolean z10;
            Bundle bundle2 = bundle;
            RemoteInput remoteInput = null;
            if (bundle2 == null) {
                return null;
            }
            Parcelable[] parcelableArray = bundle2.getParcelableArray(f8308k);
            int i10 = 0;
            if (parcelableArray != null) {
                int length = parcelableArray.length;
                String[] strArr2 = new String[length];
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z10 = true;
                        break;
                    }
                    Parcelable parcelable = parcelableArray[i11];
                    if (!(parcelable instanceof Bundle)) {
                        break;
                    }
                    String string = ((Bundle) parcelable).getString("text");
                    strArr2[i11] = string;
                    if (string == null) {
                        break;
                    }
                    i11++;
                }
                z10 = false;
                if (!z10) {
                    return null;
                }
                strArr = strArr2;
            } else {
                strArr = null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle2.getParcelable(f8311n);
            PendingIntent pendingIntent2 = (PendingIntent) bundle2.getParcelable(f8310m);
            RemoteInput remoteInput2 = (RemoteInput) bundle2.getParcelable(f8309l);
            String[] stringArray = bundle2.getStringArray(f8312o);
            if (stringArray == null || stringArray.length != 1) {
                return null;
            }
            if (remoteInput2 != null) {
                String resultKey = remoteInput2.getResultKey();
                CharSequence label = remoteInput2.getLabel();
                CharSequence[] choices = remoteInput2.getChoices();
                boolean allowFreeFormInput = remoteInput2.getAllowFreeFormInput();
                if (Build.VERSION.SDK_INT >= 29) {
                    i10 = remoteInput2.getEditChoicesBeforeSending();
                }
                remoteInput = new RemoteInput(resultKey, label, choices, allowFreeFormInput, i10, remoteInput2.getExtras(), (Set<String>) null);
            }
            return new a(strArr, remoteInput, pendingIntent2, pendingIntent, stringArray, bundle2.getLong(f8313p));
        }

        @NonNull
        public e a(@NonNull e eVar) {
            Bundle bundle = new Bundle();
            Bitmap bitmap = this.f8314a;
            if (bitmap != null) {
                bundle.putParcelable(f8302e, bitmap);
            }
            int i10 = this.f8316c;
            if (i10 != 0) {
                bundle.putInt(f8304g, i10);
            }
            a aVar = this.f8315b;
            if (aVar != null) {
                bundle.putBundle(f8303f, b(aVar));
            }
            eVar.t().putBundle(f8301d, bundle);
            return eVar;
        }

        @ColorInt
        public int c() {
            return this.f8316c;
        }

        @Nullable
        public Bitmap d() {
            return this.f8314a;
        }

        @Deprecated
        @Nullable
        public a e() {
            return this.f8315b;
        }

        @NonNull
        public f g(@ColorInt int i10) {
            this.f8316c = i10;
            return this;
        }

        @NonNull
        public f h(@Nullable Bitmap bitmap) {
            this.f8314a = bitmap;
            return this;
        }

        @NonNull
        @Deprecated
        public f i(@Nullable a aVar) {
            this.f8315b = aVar;
            return this;
        }
    }

    public static class g extends k {

        /* renamed from: e  reason: collision with root package name */
        private static final String f8329e = "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";

        /* renamed from: f  reason: collision with root package name */
        private static final int f8330f = 3;

        private RemoteViews A(RemoteViews remoteViews, boolean z10) {
            int min;
            boolean z11 = true;
            int i10 = 0;
            RemoteViews c10 = c(true, a.g.notification_template_custom_big, false);
            c10.removeAllViews(a.e.actions);
            List<Action> C = C(this.f8354a.f8276b);
            if (!z10 || C == null || (min = Math.min(C.size(), 3)) <= 0) {
                z11 = false;
            } else {
                for (int i11 = 0; i11 < min; i11++) {
                    c10.addView(a.e.actions, B(C.get(i11)));
                }
            }
            if (!z11) {
                i10 = 8;
            }
            c10.setViewVisibility(a.e.actions, i10);
            c10.setViewVisibility(a.e.action_divider, i10);
            e(c10, remoteViews);
            return c10;
        }

        private RemoteViews B(Action action) {
            boolean z10 = action.f8226k == null;
            RemoteViews remoteViews = new RemoteViews(this.f8354a.f8275a.getPackageName(), z10 ? a.g.notification_action_tombstone : a.g.notification_action);
            IconCompat f10 = action.f();
            if (f10 != null) {
                remoteViews.setImageViewBitmap(a.e.action_image, o(f10, this.f8354a.f8275a.getResources().getColor(a.b.notification_action_color_filter)));
            }
            remoteViews.setTextViewText(a.e.action_text, action.f8225j);
            if (!z10) {
                remoteViews.setOnClickPendingIntent(a.e.action_container, action.f8226k);
            }
            remoteViews.setContentDescription(a.e.action_container, action.f8225j);
            return remoteViews;
        }

        private static List<Action> C(List<Action> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Action next : list) {
                if (!next.l()) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void b(z zVar) {
            zVar.a().setStyle(new Notification.DecoratedCustomViewStyle());
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public boolean r() {
            return true;
        }

        /* access modifiers changed from: protected */
        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public String t() {
            return f8329e;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews v(z zVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews w(z zVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews x(z zVar) {
            return null;
        }
    }

    public interface h {
        @NonNull
        e a(@NonNull e eVar);
    }

    public static class i extends k {

        /* renamed from: f  reason: collision with root package name */
        private static final String f8331f = "androidx.core.app.NotificationCompat$InboxStyle";

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<CharSequence> f8332e = new ArrayList<>();

        public i() {
        }

        public i(@Nullable e eVar) {
            z(eVar);
        }

        @NonNull
        public i A(@Nullable CharSequence charSequence) {
            if (charSequence != null) {
                this.f8332e.add(e.A(charSequence));
            }
            return this;
        }

        @NonNull
        public i B(@Nullable CharSequence charSequence) {
            this.f8355b = e.A(charSequence);
            return this;
        }

        @NonNull
        public i C(@Nullable CharSequence charSequence) {
            this.f8356c = e.A(charSequence);
            this.f8357d = true;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void b(z zVar) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(zVar.a()).setBigContentTitle(this.f8355b);
            if (this.f8357d) {
                bigContentTitle.setSummaryText(this.f8356c);
            }
            Iterator<CharSequence> it2 = this.f8332e.iterator();
            while (it2.hasNext()) {
                bigContentTitle.addLine(it2.next());
            }
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void g(@NonNull Bundle bundle) {
            super.g(bundle);
            bundle.remove(NotificationCompat.W);
        }

        /* access modifiers changed from: protected */
        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public String t() {
            return f8331f;
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void y(@NonNull Bundle bundle) {
            super.y(bundle);
            this.f8332e.clear();
            if (bundle.containsKey(NotificationCompat.W)) {
                Collections.addAll(this.f8332e, bundle.getCharSequenceArray(NotificationCompat.W));
            }
        }
    }

    public static class j extends k {

        /* renamed from: j  reason: collision with root package name */
        private static final String f8333j = "androidx.core.app.NotificationCompat$MessagingStyle";

        /* renamed from: k  reason: collision with root package name */
        public static final int f8334k = 25;

        /* renamed from: e  reason: collision with root package name */
        private final List<a> f8335e = new ArrayList();

        /* renamed from: f  reason: collision with root package name */
        private final List<a> f8336f = new ArrayList();

        /* renamed from: g  reason: collision with root package name */
        private u3 f8337g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private CharSequence f8338h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        private Boolean f8339i;

        public static final class a {

            /* renamed from: g  reason: collision with root package name */
            static final String f8340g = "text";

            /* renamed from: h  reason: collision with root package name */
            static final String f8341h = "time";

            /* renamed from: i  reason: collision with root package name */
            static final String f8342i = "sender";

            /* renamed from: j  reason: collision with root package name */
            static final String f8343j = "type";

            /* renamed from: k  reason: collision with root package name */
            static final String f8344k = "uri";

            /* renamed from: l  reason: collision with root package name */
            static final String f8345l = "extras";

            /* renamed from: m  reason: collision with root package name */
            static final String f8346m = "person";

            /* renamed from: n  reason: collision with root package name */
            static final String f8347n = "sender_person";

            /* renamed from: a  reason: collision with root package name */
            private final CharSequence f8348a;

            /* renamed from: b  reason: collision with root package name */
            private final long f8349b;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private final u3 f8350c;

            /* renamed from: d  reason: collision with root package name */
            private Bundle f8351d;
            @Nullable

            /* renamed from: e  reason: collision with root package name */
            private String f8352e;
            @Nullable

            /* renamed from: f  reason: collision with root package name */
            private Uri f8353f;

            public a(@Nullable CharSequence charSequence, long j10, @Nullable u3 u3Var) {
                this.f8351d = new Bundle();
                this.f8348a = charSequence;
                this.f8349b = j10;
                this.f8350c = u3Var;
            }

            @Deprecated
            public a(@Nullable CharSequence charSequence, long j10, @Nullable CharSequence charSequence2) {
                this(charSequence, j10, new u3.c().f(charSequence2).a());
            }

            @NonNull
            static Bundle[] a(@NonNull List<a> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bundleArr[i10] = list.get(i10).m();
                }
                return bundleArr;
            }

            @Nullable
            static a e(@NonNull Bundle bundle) {
                try {
                    if (bundle.containsKey("text")) {
                        if (bundle.containsKey("time")) {
                            a aVar = new a(bundle.getCharSequence("text"), bundle.getLong("time"), bundle.containsKey(f8346m) ? u3.b(bundle.getBundle(f8346m)) : (!bundle.containsKey(f8347n) || Build.VERSION.SDK_INT < 28) ? bundle.containsKey(f8342i) ? new u3.c().f(bundle.getCharSequence(f8342i)).a() : null : u3.a((Person) bundle.getParcelable(f8347n)));
                            if (bundle.containsKey("type") && bundle.containsKey(f8344k)) {
                                aVar.k(bundle.getString("type"), (Uri) bundle.getParcelable(f8344k));
                            }
                            if (bundle.containsKey(f8345l)) {
                                aVar.d().putAll(bundle.getBundle(f8345l));
                            }
                            return aVar;
                        }
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            @NonNull
            static List<a> f(@NonNull Parcelable[] parcelableArr) {
                a e10;
                ArrayList arrayList = new ArrayList(parcelableArr.length);
                for (Bundle bundle : parcelableArr) {
                    if ((bundle instanceof Bundle) && (e10 = e(bundle)) != null) {
                        arrayList.add(e10);
                    }
                }
                return arrayList;
            }

            @NonNull
            private Bundle m() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f8348a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f8349b);
                u3 u3Var = this.f8350c;
                if (u3Var != null) {
                    bundle.putCharSequence(f8342i, u3Var.f());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable(f8347n, this.f8350c.k());
                    } else {
                        bundle.putBundle(f8346m, this.f8350c.m());
                    }
                }
                String str = this.f8352e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f8353f;
                if (uri != null) {
                    bundle.putParcelable(f8344k, uri);
                }
                Bundle bundle2 = this.f8351d;
                if (bundle2 != null) {
                    bundle.putBundle(f8345l, bundle2);
                }
                return bundle;
            }

            @Nullable
            public String b() {
                return this.f8352e;
            }

            @Nullable
            public Uri c() {
                return this.f8353f;
            }

            @NonNull
            public Bundle d() {
                return this.f8351d;
            }

            @Nullable
            public u3 g() {
                return this.f8350c;
            }

            @Deprecated
            @Nullable
            public CharSequence h() {
                u3 u3Var = this.f8350c;
                if (u3Var == null) {
                    return null;
                }
                return u3Var.f();
            }

            @Nullable
            public CharSequence i() {
                return this.f8348a;
            }

            public long j() {
                return this.f8349b;
            }

            @NonNull
            public a k(@Nullable String str, @Nullable Uri uri) {
                this.f8352e = str;
                this.f8353f = uri;
                return this;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: android.app.Person} */
            /* JADX WARNING: type inference failed for: r3v0 */
            /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.CharSequence] */
            /* JADX WARNING: type inference failed for: r3v5 */
            /* JADX WARNING: type inference failed for: r3v6 */
            /* access modifiers changed from: package-private */
            /* JADX WARNING: Multi-variable type inference failed */
            @androidx.annotation.RequiresApi(24)
            @androidx.annotation.NonNull
            @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public android.app.Notification.MessagingStyle.Message l() {
                /*
                    r6 = this;
                    androidx.core.app.u3 r0 = r6.g()
                    int r1 = android.os.Build.VERSION.SDK_INT
                    r2 = 28
                    r3 = 0
                    if (r1 < r2) goto L_0x0020
                    android.app.Notification$MessagingStyle$Message r1 = new android.app.Notification$MessagingStyle$Message
                    java.lang.CharSequence r2 = r6.i()
                    long r4 = r6.j()
                    if (r0 != 0) goto L_0x0018
                    goto L_0x001c
                L_0x0018:
                    android.app.Person r3 = r0.k()
                L_0x001c:
                    r1.<init>(r2, r4, r3)
                    goto L_0x0034
                L_0x0020:
                    android.app.Notification$MessagingStyle$Message r1 = new android.app.Notification$MessagingStyle$Message
                    java.lang.CharSequence r2 = r6.i()
                    long r4 = r6.j()
                    if (r0 != 0) goto L_0x002d
                    goto L_0x0031
                L_0x002d:
                    java.lang.CharSequence r3 = r0.f()
                L_0x0031:
                    r1.<init>(r2, r4, r3)
                L_0x0034:
                    java.lang.String r0 = r6.b()
                    if (r0 == 0) goto L_0x0045
                    java.lang.String r0 = r6.b()
                    android.net.Uri r2 = r6.c()
                    r1.setData(r0, r2)
                L_0x0045:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.j.a.l():android.app.Notification$MessagingStyle$Message");
            }
        }

        j() {
        }

        public j(@NonNull u3 u3Var) {
            if (!TextUtils.isEmpty(u3Var.f())) {
                this.f8337g = u3Var;
                return;
            }
            throw new IllegalArgumentException("User's name must not be empty.");
        }

        @Deprecated
        public j(@NonNull CharSequence charSequence) {
            this.f8337g = new u3.c().f(charSequence).a();
        }

        @Nullable
        public static j E(@NonNull Notification notification) {
            k s10 = k.s(notification);
            if (s10 instanceof j) {
                return (j) s10;
            }
            return null;
        }

        @Nullable
        private a F() {
            for (int size = this.f8335e.size() - 1; size >= 0; size--) {
                a aVar = this.f8335e.get(size);
                if (aVar.g() != null && !TextUtils.isEmpty(aVar.g().f())) {
                    return aVar;
                }
            }
            if (this.f8335e.isEmpty()) {
                return null;
            }
            List<a> list = this.f8335e;
            return list.get(list.size() - 1);
        }

        private boolean L() {
            for (int size = this.f8335e.size() - 1; size >= 0; size--) {
                a aVar = this.f8335e.get(size);
                if (aVar.g() != null && aVar.g().f() == null) {
                    return true;
                }
            }
            return false;
        }

        @NonNull
        private TextAppearanceSpan N(int i10) {
            return new TextAppearanceSpan((String) null, 0, 0, ColorStateList.valueOf(i10), (ColorStateList) null);
        }

        private CharSequence O(@NonNull a aVar) {
            androidx.core.text.a c10 = androidx.core.text.a.c();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence charSequence = "";
            CharSequence f10 = aVar.g() == null ? charSequence : aVar.g().f();
            int i10 = -16777216;
            if (TextUtils.isEmpty(f10)) {
                f10 = this.f8337g.f();
                if (this.f8354a.r() != 0) {
                    i10 = this.f8354a.r();
                }
            }
            CharSequence m10 = c10.m(f10);
            spannableStringBuilder.append(m10);
            spannableStringBuilder.setSpan(N(i10), spannableStringBuilder.length() - m10.length(), spannableStringBuilder.length(), 33);
            if (aVar.i() != null) {
                charSequence = aVar.i();
            }
            spannableStringBuilder.append("  ").append(c10.m(charSequence));
            return spannableStringBuilder;
        }

        @NonNull
        public j A(@Nullable a aVar) {
            if (aVar != null) {
                this.f8336f.add(aVar);
                if (this.f8336f.size() > 25) {
                    this.f8336f.remove(0);
                }
            }
            return this;
        }

        @NonNull
        public j B(@Nullable a aVar) {
            if (aVar != null) {
                this.f8335e.add(aVar);
                if (this.f8335e.size() > 25) {
                    this.f8335e.remove(0);
                }
            }
            return this;
        }

        @NonNull
        public j C(@Nullable CharSequence charSequence, long j10, @Nullable u3 u3Var) {
            B(new a(charSequence, j10, u3Var));
            return this;
        }

        @NonNull
        @Deprecated
        public j D(@Nullable CharSequence charSequence, long j10, @Nullable CharSequence charSequence2) {
            this.f8335e.add(new a(charSequence, j10, new u3.c().f(charSequence2).a()));
            if (this.f8335e.size() > 25) {
                this.f8335e.remove(0);
            }
            return this;
        }

        @Nullable
        public CharSequence G() {
            return this.f8338h;
        }

        @NonNull
        public List<a> H() {
            return this.f8336f;
        }

        @NonNull
        public List<a> I() {
            return this.f8335e;
        }

        @NonNull
        public u3 J() {
            return this.f8337g;
        }

        @Deprecated
        @Nullable
        public CharSequence K() {
            return this.f8337g.f();
        }

        public boolean M() {
            e eVar = this.f8354a;
            if (eVar != null && eVar.f8275a.getApplicationInfo().targetSdkVersion < 28 && this.f8339i == null) {
                return this.f8338h != null;
            }
            Boolean bool = this.f8339i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @NonNull
        public j P(@Nullable CharSequence charSequence) {
            this.f8338h = charSequence;
            return this;
        }

        @NonNull
        public j Q(boolean z10) {
            this.f8339i = Boolean.valueOf(z10);
            return this;
        }

        public void a(@NonNull Bundle bundle) {
            super.a(bundle);
            bundle.putCharSequence(NotificationCompat.f8160e0, this.f8337g.f());
            bundle.putBundle(NotificationCompat.f8162f0, this.f8337g.m());
            bundle.putCharSequence(NotificationCompat.f8172k0, this.f8338h);
            if (this.f8338h != null && this.f8339i.booleanValue()) {
                bundle.putCharSequence(NotificationCompat.f8164g0, this.f8338h);
            }
            if (!this.f8335e.isEmpty()) {
                bundle.putParcelableArray(NotificationCompat.f8166h0, a.a(this.f8335e));
            }
            if (!this.f8336f.isEmpty()) {
                bundle.putParcelableArray(NotificationCompat.f8168i0, a.a(this.f8336f));
            }
            Boolean bool = this.f8339i;
            if (bool != null) {
                bundle.putBoolean(NotificationCompat.f8170j0, bool.booleanValue());
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void b(z zVar) {
            Q(M());
            Notification.MessagingStyle messagingStyle = Build.VERSION.SDK_INT >= 28 ? new Notification.MessagingStyle(this.f8337g.k()) : new Notification.MessagingStyle(this.f8337g.f());
            for (a l10 : this.f8335e) {
                messagingStyle.addMessage(l10.l());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                for (a l11 : this.f8336f) {
                    Notification.MessagingStyle unused = messagingStyle.addHistoricMessage(l11.l());
                }
            }
            if (this.f8339i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                messagingStyle.setConversationTitle(this.f8338h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                Notification.MessagingStyle unused2 = messagingStyle.setGroupConversation(this.f8339i.booleanValue());
            }
            messagingStyle.setBuilder(zVar.a());
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void g(@NonNull Bundle bundle) {
            super.g(bundle);
            bundle.remove(NotificationCompat.f8162f0);
            bundle.remove(NotificationCompat.f8160e0);
            bundle.remove(NotificationCompat.f8164g0);
            bundle.remove(NotificationCompat.f8172k0);
            bundle.remove(NotificationCompat.f8166h0);
            bundle.remove(NotificationCompat.f8168i0);
            bundle.remove(NotificationCompat.f8170j0);
        }

        /* access modifiers changed from: protected */
        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public String t() {
            return f8333j;
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void y(@NonNull Bundle bundle) {
            super.y(bundle);
            this.f8335e.clear();
            this.f8337g = bundle.containsKey(NotificationCompat.f8162f0) ? u3.b(bundle.getBundle(NotificationCompat.f8162f0)) : new u3.c().f(bundle.getString(NotificationCompat.f8160e0)).a();
            CharSequence charSequence = bundle.getCharSequence(NotificationCompat.f8164g0);
            this.f8338h = charSequence;
            if (charSequence == null) {
                this.f8338h = bundle.getCharSequence(NotificationCompat.f8172k0);
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(NotificationCompat.f8166h0);
            if (parcelableArray != null) {
                this.f8335e.addAll(a.f(parcelableArray));
            }
            Parcelable[] parcelableArray2 = bundle.getParcelableArray(NotificationCompat.f8168i0);
            if (parcelableArray2 != null) {
                this.f8336f.addAll(a.f(parcelableArray2));
            }
            if (bundle.containsKey(NotificationCompat.f8170j0)) {
                this.f8339i = Boolean.valueOf(bundle.getBoolean(NotificationCompat.f8170j0));
            }
        }
    }

    public static abstract class k {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a  reason: collision with root package name */
        protected e f8354a;

        /* renamed from: b  reason: collision with root package name */
        CharSequence f8355b;

        /* renamed from: c  reason: collision with root package name */
        CharSequence f8356c;

        /* renamed from: d  reason: collision with root package name */
        boolean f8357d = false;

        private int f() {
            Resources resources = this.f8354a.f8275a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(a.c.notification_top_pad);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(a.c.notification_top_pad_large_text);
            float h10 = (h(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - h10) * ((float) dimensionPixelSize)) + (h10 * ((float) dimensionPixelSize2)));
        }

        private static float h(float f10, float f11, float f12) {
            return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
        }

        @Nullable
        static k i(@Nullable String str) {
            if (str == null) {
                return null;
            }
            char c10 = 65535;
            switch (str.hashCode()) {
                case -716705180:
                    if (str.equals("androidx.core.app.NotificationCompat$DecoratedCustomViewStyle")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -171946061:
                    if (str.equals("androidx.core.app.NotificationCompat$BigPictureStyle")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 912942987:
                    if (str.equals("androidx.core.app.NotificationCompat$InboxStyle")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 919595044:
                    if (str.equals("androidx.core.app.NotificationCompat$BigTextStyle")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 2090799565:
                    if (str.equals("androidx.core.app.NotificationCompat$MessagingStyle")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return new g();
                case 1:
                    return new b();
                case 2:
                    return new i();
                case 3:
                    return new c();
                case 4:
                    return new j();
                default:
                    return null;
            }
        }

        @Nullable
        private static k j(@Nullable String str) {
            if (str == null) {
                return null;
            }
            if (str.equals(Notification.BigPictureStyle.class.getName())) {
                return new b();
            }
            if (str.equals(Notification.BigTextStyle.class.getName())) {
                return new c();
            }
            if (str.equals(Notification.InboxStyle.class.getName())) {
                return new i();
            }
            if (str.equals(Notification.MessagingStyle.class.getName())) {
                return new j();
            }
            if (str.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
                return new g();
            }
            return null;
        }

        @Nullable
        static k k(@NonNull Bundle bundle) {
            k i10 = i(bundle.getString(NotificationCompat.Y));
            return i10 != null ? i10 : (bundle.containsKey(NotificationCompat.f8160e0) || bundle.containsKey(NotificationCompat.f8162f0)) ? new j() : (bundle.containsKey(NotificationCompat.S) || bundle.containsKey(NotificationCompat.T)) ? new b() : bundle.containsKey(NotificationCompat.H) ? new c() : bundle.containsKey(NotificationCompat.W) ? new i() : j(bundle.getString(NotificationCompat.X));
        }

        @Nullable
        static k l(@NonNull Bundle bundle) {
            k k10 = k(bundle);
            if (k10 == null) {
                return null;
            }
            try {
                k10.y(bundle);
                return k10;
            } catch (ClassCastException unused) {
                return null;
            }
        }

        private Bitmap n(int i10, int i11, int i12) {
            return p(IconCompat.v(this.f8354a.f8275a, i10), i11, i12);
        }

        private Bitmap p(@NonNull IconCompat iconCompat, int i10, int i11) {
            Drawable E = iconCompat.E(this.f8354a.f8275a);
            int intrinsicWidth = i11 == 0 ? E.getIntrinsicWidth() : i11;
            if (i11 == 0) {
                i11 = E.getIntrinsicHeight();
            }
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, i11, Bitmap.Config.ARGB_8888);
            E.setBounds(0, 0, intrinsicWidth, i11);
            if (i10 != 0) {
                E.mutate().setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
            }
            E.draw(new Canvas(createBitmap));
            return createBitmap;
        }

        private Bitmap q(int i10, int i11, int i12, int i13) {
            int i14 = a.d.notification_icon_background;
            if (i13 == 0) {
                i13 = 0;
            }
            Bitmap n10 = n(i14, i13, i11);
            Canvas canvas = new Canvas(n10);
            Drawable mutate = this.f8354a.f8275a.getResources().getDrawable(i10).mutate();
            mutate.setFilterBitmap(true);
            int i15 = (i11 - i12) / 2;
            int i16 = i12 + i15;
            mutate.setBounds(i15, i15, i16, i16);
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            mutate.draw(canvas);
            return n10;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public static k s(@NonNull Notification notification) {
            Bundle n10 = NotificationCompat.n(notification);
            if (n10 == null) {
                return null;
            }
            return l(n10);
        }

        private void u(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(a.e.title, 8);
            remoteViews.setViewVisibility(a.e.text2, 8);
            remoteViews.setViewVisibility(a.e.text, 8);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(@NonNull Bundle bundle) {
            if (this.f8357d) {
                bundle.putCharSequence(NotificationCompat.G, this.f8356c);
            }
            CharSequence charSequence = this.f8355b;
            if (charSequence != null) {
                bundle.putCharSequence(NotificationCompat.B, charSequence);
            }
            String t10 = t();
            if (t10 != null) {
                bundle.putString(NotificationCompat.Y, t10);
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void b(z zVar) {
        }

        /* JADX WARNING: Removed duplicated region for block: B:32:0x00f9  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x0116  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x013a  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x017a  */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x017f  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x0181  */
        /* JADX WARNING: Removed duplicated region for block: B:56:0x018a  */
        @androidx.annotation.NonNull
        @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public android.widget.RemoteViews c(boolean r12, int r13, boolean r14) {
            /*
                r11 = this;
                androidx.core.app.NotificationCompat$e r0 = r11.f8354a
                android.content.Context r0 = r0.f8275a
                android.content.res.Resources r0 = r0.getResources()
                android.widget.RemoteViews r7 = new android.widget.RemoteViews
                androidx.core.app.NotificationCompat$e r1 = r11.f8354a
                android.content.Context r1 = r1.f8275a
                java.lang.String r1 = r1.getPackageName()
                r7.<init>(r1, r13)
                androidx.core.app.NotificationCompat$e r13 = r11.f8354a
                r13.y()
                androidx.core.app.NotificationCompat$e r13 = r11.f8354a
                android.graphics.Bitmap r1 = r13.f8284j
                r8 = 0
                if (r1 == 0) goto L_0x005e
                int r13 = t.a.e.icon
                r7.setViewVisibility(r13, r8)
                androidx.core.app.NotificationCompat$e r1 = r11.f8354a
                android.graphics.Bitmap r1 = r1.f8284j
                r7.setImageViewBitmap(r13, r1)
                if (r12 == 0) goto L_0x008f
                androidx.core.app.NotificationCompat$e r12 = r11.f8354a
                android.app.Notification r12 = r12.U
                int r12 = r12.icon
                if (r12 == 0) goto L_0x008f
                int r12 = t.a.c.notification_right_icon_size
                int r12 = r0.getDimensionPixelSize(r12)
                int r13 = t.a.c.notification_small_icon_background_padding
                int r13 = r0.getDimensionPixelSize(r13)
                int r13 = r13 * 2
                int r13 = r12 - r13
                androidx.core.app.NotificationCompat$e r1 = r11.f8354a
                android.app.Notification r2 = r1.U
                int r2 = r2.icon
                int r1 = r1.r()
                android.graphics.Bitmap r12 = r11.q(r2, r12, r13, r1)
                int r13 = t.a.e.right_icon
                r7.setImageViewBitmap(r13, r12)
                r7.setViewVisibility(r13, r8)
                goto L_0x008f
            L_0x005e:
                if (r12 == 0) goto L_0x008f
                android.app.Notification r12 = r13.U
                int r12 = r12.icon
                if (r12 == 0) goto L_0x008f
                int r12 = t.a.e.icon
                r7.setViewVisibility(r12, r8)
                int r13 = t.a.c.notification_large_icon_width
                int r13 = r0.getDimensionPixelSize(r13)
                int r1 = t.a.c.notification_big_circle_margin
                int r1 = r0.getDimensionPixelSize(r1)
                int r13 = r13 - r1
                int r1 = t.a.c.notification_small_icon_size_as_large
                int r1 = r0.getDimensionPixelSize(r1)
                androidx.core.app.NotificationCompat$e r2 = r11.f8354a
                android.app.Notification r3 = r2.U
                int r3 = r3.icon
                int r2 = r2.r()
                android.graphics.Bitmap r13 = r11.q(r3, r13, r1, r2)
                r7.setImageViewBitmap(r12, r13)
            L_0x008f:
                androidx.core.app.NotificationCompat$e r12 = r11.f8354a
                java.lang.CharSequence r12 = r12.f8279e
                if (r12 == 0) goto L_0x009a
                int r13 = t.a.e.title
                r7.setTextViewText(r13, r12)
            L_0x009a:
                androidx.core.app.NotificationCompat$e r12 = r11.f8354a
                java.lang.CharSequence r12 = r12.f8280f
                r13 = 1
                if (r12 == 0) goto L_0x00a8
                int r1 = t.a.e.text
                r7.setTextViewText(r1, r12)
                r12 = r13
                goto L_0x00a9
            L_0x00a8:
                r12 = r8
            L_0x00a9:
                androidx.core.app.NotificationCompat$e r1 = r11.f8354a
                java.lang.CharSequence r2 = r1.f8285k
                r9 = 8
                if (r2 == 0) goto L_0x00bc
                int r12 = t.a.e.info
                r7.setTextViewText(r12, r2)
            L_0x00b6:
                r7.setViewVisibility(r12, r8)
                r12 = r13
                r10 = r12
                goto L_0x00f3
            L_0x00bc:
                int r1 = r1.f8286l
                if (r1 <= 0) goto L_0x00ed
                int r12 = t.a.f.status_bar_notification_info_maxnum
                int r12 = r0.getInteger(r12)
                androidx.core.app.NotificationCompat$e r1 = r11.f8354a
                int r1 = r1.f8286l
                if (r1 <= r12) goto L_0x00d8
                int r12 = t.a.e.info
                int r1 = t.a.h.status_bar_notification_info_overflow
                java.lang.String r1 = r0.getString(r1)
                r7.setTextViewText(r12, r1)
                goto L_0x00ea
            L_0x00d8:
                java.text.NumberFormat r12 = java.text.NumberFormat.getIntegerInstance()
                int r1 = t.a.e.info
                androidx.core.app.NotificationCompat$e r2 = r11.f8354a
                int r2 = r2.f8286l
                long r2 = (long) r2
                java.lang.String r12 = r12.format(r2)
                r7.setTextViewText(r1, r12)
            L_0x00ea:
                int r12 = t.a.e.info
                goto L_0x00b6
            L_0x00ed:
                int r1 = t.a.e.info
                r7.setViewVisibility(r1, r9)
                r10 = r8
            L_0x00f3:
                androidx.core.app.NotificationCompat$e r1 = r11.f8354a
                java.lang.CharSequence r1 = r1.f8292r
                if (r1 == 0) goto L_0x0113
                int r2 = t.a.e.text
                r7.setTextViewText(r2, r1)
                androidx.core.app.NotificationCompat$e r1 = r11.f8354a
                java.lang.CharSequence r1 = r1.f8280f
                if (r1 == 0) goto L_0x010e
                int r2 = t.a.e.text2
                r7.setTextViewText(r2, r1)
                r7.setViewVisibility(r2, r8)
                r1 = r13
                goto L_0x0114
            L_0x010e:
                int r1 = t.a.e.text2
                r7.setViewVisibility(r1, r9)
            L_0x0113:
                r1 = r8
            L_0x0114:
                if (r1 == 0) goto L_0x012e
                if (r14 == 0) goto L_0x0124
                int r14 = t.a.c.notification_subtext_size
                int r14 = r0.getDimensionPixelSize(r14)
                float r14 = (float) r14
                int r0 = t.a.e.text
                r7.setTextViewTextSize(r0, r8, r14)
            L_0x0124:
                int r2 = t.a.e.line1
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r1 = r7
                r1.setViewPadding(r2, r3, r4, r5, r6)
            L_0x012e:
                androidx.core.app.NotificationCompat$e r14 = r11.f8354a
                long r0 = r14.z()
                r2 = 0
                int r14 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r14 == 0) goto L_0x017a
                androidx.core.app.NotificationCompat$e r14 = r11.f8354a
                boolean r14 = r14.f8289o
                if (r14 == 0) goto L_0x0169
                int r14 = t.a.e.chronometer
                r7.setViewVisibility(r14, r8)
                androidx.core.app.NotificationCompat$e r0 = r11.f8354a
                long r0 = r0.z()
                long r2 = android.os.SystemClock.elapsedRealtime()
                long r4 = java.lang.System.currentTimeMillis()
                long r2 = r2 - r4
                long r0 = r0 + r2
                java.lang.String r2 = "setBase"
                r7.setLong(r14, r2, r0)
                java.lang.String r0 = "setStarted"
                r7.setBoolean(r14, r0, r13)
                androidx.core.app.NotificationCompat$e r0 = r11.f8354a
                boolean r0 = r0.f8290p
                if (r0 == 0) goto L_0x017b
                r7.setChronometerCountDown(r14, r0)
                goto L_0x017b
            L_0x0169:
                int r14 = t.a.e.time
                r7.setViewVisibility(r14, r8)
                androidx.core.app.NotificationCompat$e r0 = r11.f8354a
                long r0 = r0.z()
                java.lang.String r2 = "setTime"
                r7.setLong(r14, r2, r0)
                goto L_0x017b
            L_0x017a:
                r13 = r10
            L_0x017b:
                int r14 = t.a.e.right_side
                if (r13 == 0) goto L_0x0181
                r13 = r8
                goto L_0x0182
            L_0x0181:
                r13 = r9
            L_0x0182:
                r7.setViewVisibility(r14, r13)
                int r13 = t.a.e.line3
                if (r12 == 0) goto L_0x018a
                goto L_0x018b
            L_0x018a:
                r8 = r9
            L_0x018b:
                r7.setViewVisibility(r13, r8)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.k.c(boolean, int, boolean):android.widget.RemoteViews");
        }

        @Nullable
        public Notification d() {
            e eVar = this.f8354a;
            if (eVar != null) {
                return eVar.h();
            }
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void e(RemoteViews remoteViews, RemoteViews remoteViews2) {
            u(remoteViews);
            int i10 = a.e.notification_main_column;
            remoteViews.removeAllViews(i10);
            remoteViews.addView(i10, remoteViews2.clone());
            remoteViews.setViewVisibility(i10, 0);
            remoteViews.setViewPadding(a.e.notification_main_column_container, 0, f(), 0, 0);
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void g(@NonNull Bundle bundle) {
            bundle.remove(NotificationCompat.G);
            bundle.remove(NotificationCompat.B);
            bundle.remove(NotificationCompat.Y);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public Bitmap m(int i10, int i11) {
            return n(i10, i11, 0);
        }

        /* access modifiers changed from: package-private */
        public Bitmap o(@NonNull IconCompat iconCompat, int i10) {
            return p(iconCompat, i10, 0);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public boolean r() {
            return false;
        }

        /* access modifiers changed from: protected */
        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public String t() {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews v(z zVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews w(z zVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews x(z zVar) {
            return null;
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void y(@NonNull Bundle bundle) {
            if (bundle.containsKey(NotificationCompat.G)) {
                this.f8356c = bundle.getCharSequence(NotificationCompat.G);
                this.f8357d = true;
            }
            this.f8355b = bundle.getCharSequence(NotificationCompat.B);
        }

        public void z(@Nullable e eVar) {
            if (this.f8354a != eVar) {
                this.f8354a = eVar;
                if (eVar != null) {
                    eVar.z0(this);
                }
            }
        }
    }

    public static final class l implements h {
        private static final String A = "displayIntent";
        private static final String B = "pages";
        private static final String C = "background";
        private static final String D = "contentIcon";
        private static final String E = "contentIconGravity";
        private static final String F = "contentActionIndex";
        private static final String G = "customSizePreset";
        private static final String H = "customContentHeight";
        private static final String I = "gravity";
        private static final String J = "hintScreenTimeout";
        private static final String K = "dismissalId";
        private static final String L = "bridgeTag";
        private static final int M = 1;
        private static final int N = 2;
        private static final int O = 4;
        private static final int P = 8;
        private static final int Q = 16;
        private static final int R = 32;
        private static final int S = 64;
        private static final int T = 1;
        private static final int U = 8388613;
        private static final int V = 80;

        /* renamed from: o  reason: collision with root package name */
        public static final int f8358o = -1;
        @Deprecated

        /* renamed from: p  reason: collision with root package name */
        public static final int f8359p = 0;
        @Deprecated

        /* renamed from: q  reason: collision with root package name */
        public static final int f8360q = 1;
        @Deprecated

        /* renamed from: r  reason: collision with root package name */
        public static final int f8361r = 2;
        @Deprecated

        /* renamed from: s  reason: collision with root package name */
        public static final int f8362s = 3;
        @Deprecated

        /* renamed from: t  reason: collision with root package name */
        public static final int f8363t = 4;
        @Deprecated

        /* renamed from: u  reason: collision with root package name */
        public static final int f8364u = 5;
        @Deprecated

        /* renamed from: v  reason: collision with root package name */
        public static final int f8365v = 0;
        @Deprecated

        /* renamed from: w  reason: collision with root package name */
        public static final int f8366w = -1;

        /* renamed from: x  reason: collision with root package name */
        private static final String f8367x = "android.wearable.EXTENSIONS";

        /* renamed from: y  reason: collision with root package name */
        private static final String f8368y = "actions";

        /* renamed from: z  reason: collision with root package name */
        private static final String f8369z = "flags";

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<Action> f8370a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private int f8371b = 1;

        /* renamed from: c  reason: collision with root package name */
        private PendingIntent f8372c;

        /* renamed from: d  reason: collision with root package name */
        private ArrayList<Notification> f8373d = new ArrayList<>();

        /* renamed from: e  reason: collision with root package name */
        private Bitmap f8374e;

        /* renamed from: f  reason: collision with root package name */
        private int f8375f;

        /* renamed from: g  reason: collision with root package name */
        private int f8376g = 8388613;

        /* renamed from: h  reason: collision with root package name */
        private int f8377h = -1;

        /* renamed from: i  reason: collision with root package name */
        private int f8378i = 0;

        /* renamed from: j  reason: collision with root package name */
        private int f8379j;

        /* renamed from: k  reason: collision with root package name */
        private int f8380k = 80;

        /* renamed from: l  reason: collision with root package name */
        private int f8381l;

        /* renamed from: m  reason: collision with root package name */
        private String f8382m;

        /* renamed from: n  reason: collision with root package name */
        private String f8383n;

        public l() {
        }

        public l(@NonNull Notification notification) {
            Bundle n10 = NotificationCompat.n(notification);
            Bundle bundle = n10 != null ? n10.getBundle(f8367x) : null;
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(f8368y);
                if (parcelableArrayList != null) {
                    int size = parcelableArrayList.size();
                    Action[] actionArr = new Action[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        actionArr[i10] = NotificationCompat.b((Notification.Action) parcelableArrayList.get(i10));
                    }
                    Collections.addAll(this.f8370a, actionArr);
                }
                this.f8371b = bundle.getInt(f8369z, 1);
                this.f8372c = (PendingIntent) bundle.getParcelable(A);
                Notification[] u10 = NotificationCompat.u(bundle, B);
                if (u10 != null) {
                    Collections.addAll(this.f8373d, u10);
                }
                this.f8374e = (Bitmap) bundle.getParcelable("background");
                this.f8375f = bundle.getInt(D);
                this.f8376g = bundle.getInt(E, 8388613);
                this.f8377h = bundle.getInt(F, -1);
                this.f8378i = bundle.getInt(G, 0);
                this.f8379j = bundle.getInt(H);
                this.f8380k = bundle.getInt(I, 80);
                this.f8381l = bundle.getInt(J);
                this.f8382m = bundle.getString(K);
                this.f8383n = bundle.getString(L);
            }
        }

        private void N(int i10, boolean z10) {
            int i11;
            if (z10) {
                i11 = i10 | this.f8371b;
            } else {
                i11 = (~i10) & this.f8371b;
            }
            this.f8371b = i11;
        }

        @RequiresApi(20)
        private static Notification.Action i(Action action) {
            int i10 = Build.VERSION.SDK_INT;
            IconCompat f10 = action.f();
            Notification.Action.Builder builder = new Notification.Action.Builder(f10 == null ? null : f10.J(), action.j(), action.a());
            Bundle bundle = action.d() != null ? new Bundle(action.d()) : new Bundle();
            bundle.putBoolean("android.support.allowGeneratedReplies", action.b());
            builder.setAllowGeneratedReplies(action.b());
            if (i10 >= 31) {
                Notification.Action.Builder unused = builder.setAuthenticationRequired(action.k());
            }
            builder.addExtras(bundle);
            RemoteInput[] g10 = action.g();
            if (g10 != null) {
                for (RemoteInput addRemoteInput : RemoteInput.d(g10)) {
                    builder.addRemoteInput(addRemoteInput);
                }
            }
            return builder.build();
        }

        @Deprecated
        public boolean A() {
            return (this.f8371b & 4) != 0;
        }

        @NonNull
        @Deprecated
        public List<Notification> B() {
            return this.f8373d;
        }

        public boolean C() {
            return (this.f8371b & 8) != 0;
        }

        @NonNull
        @Deprecated
        public l D(@Nullable Bitmap bitmap) {
            this.f8374e = bitmap;
            return this;
        }

        @NonNull
        public l E(@Nullable String str) {
            this.f8383n = str;
            return this;
        }

        @NonNull
        public l F(int i10) {
            this.f8377h = i10;
            return this;
        }

        @NonNull
        @Deprecated
        public l G(int i10) {
            this.f8375f = i10;
            return this;
        }

        @NonNull
        @Deprecated
        public l H(int i10) {
            this.f8376g = i10;
            return this;
        }

        @NonNull
        public l I(boolean z10) {
            N(1, z10);
            return this;
        }

        @NonNull
        @Deprecated
        public l J(int i10) {
            this.f8379j = i10;
            return this;
        }

        @NonNull
        @Deprecated
        public l K(int i10) {
            this.f8378i = i10;
            return this;
        }

        @NonNull
        public l L(@Nullable String str) {
            this.f8382m = str;
            return this;
        }

        @NonNull
        @Deprecated
        public l M(@Nullable PendingIntent pendingIntent) {
            this.f8372c = pendingIntent;
            return this;
        }

        @NonNull
        @Deprecated
        public l O(int i10) {
            this.f8380k = i10;
            return this;
        }

        @NonNull
        @Deprecated
        public l P(boolean z10) {
            N(32, z10);
            return this;
        }

        @NonNull
        @Deprecated
        public l Q(boolean z10) {
            N(16, z10);
            return this;
        }

        @NonNull
        public l R(boolean z10) {
            N(64, z10);
            return this;
        }

        @NonNull
        @Deprecated
        public l S(boolean z10) {
            N(2, z10);
            return this;
        }

        @NonNull
        @Deprecated
        public l T(int i10) {
            this.f8381l = i10;
            return this;
        }

        @NonNull
        @Deprecated
        public l U(boolean z10) {
            N(4, z10);
            return this;
        }

        @NonNull
        public l V(boolean z10) {
            N(8, z10);
            return this;
        }

        @NonNull
        public e a(@NonNull e eVar) {
            Bundle bundle = new Bundle();
            if (!this.f8370a.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f8370a.size());
                Iterator<Action> it2 = this.f8370a.iterator();
                while (it2.hasNext()) {
                    arrayList.add(i(it2.next()));
                }
                bundle.putParcelableArrayList(f8368y, arrayList);
            }
            int i10 = this.f8371b;
            if (i10 != 1) {
                bundle.putInt(f8369z, i10);
            }
            PendingIntent pendingIntent = this.f8372c;
            if (pendingIntent != null) {
                bundle.putParcelable(A, pendingIntent);
            }
            if (!this.f8373d.isEmpty()) {
                ArrayList<Notification> arrayList2 = this.f8373d;
                bundle.putParcelableArray(B, (Parcelable[]) arrayList2.toArray(new Notification[arrayList2.size()]));
            }
            Bitmap bitmap = this.f8374e;
            if (bitmap != null) {
                bundle.putParcelable("background", bitmap);
            }
            int i11 = this.f8375f;
            if (i11 != 0) {
                bundle.putInt(D, i11);
            }
            int i12 = this.f8376g;
            if (i12 != 8388613) {
                bundle.putInt(E, i12);
            }
            int i13 = this.f8377h;
            if (i13 != -1) {
                bundle.putInt(F, i13);
            }
            int i14 = this.f8378i;
            if (i14 != 0) {
                bundle.putInt(G, i14);
            }
            int i15 = this.f8379j;
            if (i15 != 0) {
                bundle.putInt(H, i15);
            }
            int i16 = this.f8380k;
            if (i16 != 80) {
                bundle.putInt(I, i16);
            }
            int i17 = this.f8381l;
            if (i17 != 0) {
                bundle.putInt(J, i17);
            }
            String str = this.f8382m;
            if (str != null) {
                bundle.putString(K, str);
            }
            String str2 = this.f8383n;
            if (str2 != null) {
                bundle.putString(L, str2);
            }
            eVar.t().putBundle(f8367x, bundle);
            return eVar;
        }

        @NonNull
        public l b(@NonNull Action action) {
            this.f8370a.add(action);
            return this;
        }

        @NonNull
        public l c(@NonNull List<Action> list) {
            this.f8370a.addAll(list);
            return this;
        }

        @NonNull
        @Deprecated
        public l d(@NonNull Notification notification) {
            this.f8373d.add(notification);
            return this;
        }

        @NonNull
        @Deprecated
        public l e(@NonNull List<Notification> list) {
            this.f8373d.addAll(list);
            return this;
        }

        @NonNull
        public l f() {
            this.f8370a.clear();
            return this;
        }

        @NonNull
        @Deprecated
        public l g() {
            this.f8373d.clear();
            return this;
        }

        @NonNull
        /* renamed from: h */
        public l clone() {
            l lVar = new l();
            lVar.f8370a = new ArrayList<>(this.f8370a);
            lVar.f8371b = this.f8371b;
            lVar.f8372c = this.f8372c;
            lVar.f8373d = new ArrayList<>(this.f8373d);
            lVar.f8374e = this.f8374e;
            lVar.f8375f = this.f8375f;
            lVar.f8376g = this.f8376g;
            lVar.f8377h = this.f8377h;
            lVar.f8378i = this.f8378i;
            lVar.f8379j = this.f8379j;
            lVar.f8380k = this.f8380k;
            lVar.f8381l = this.f8381l;
            lVar.f8382m = this.f8382m;
            lVar.f8383n = this.f8383n;
            return lVar;
        }

        @NonNull
        public List<Action> j() {
            return this.f8370a;
        }

        @Deprecated
        @Nullable
        public Bitmap k() {
            return this.f8374e;
        }

        @Nullable
        public String l() {
            return this.f8383n;
        }

        public int m() {
            return this.f8377h;
        }

        @Deprecated
        public int n() {
            return this.f8375f;
        }

        @Deprecated
        public int o() {
            return this.f8376g;
        }

        public boolean p() {
            return (this.f8371b & 1) != 0;
        }

        @Deprecated
        public int q() {
            return this.f8379j;
        }

        @Deprecated
        public int r() {
            return this.f8378i;
        }

        @Nullable
        public String s() {
            return this.f8382m;
        }

        @Deprecated
        @Nullable
        public PendingIntent t() {
            return this.f8372c;
        }

        @Deprecated
        public int u() {
            return this.f8380k;
        }

        @Deprecated
        public boolean v() {
            return (this.f8371b & 32) != 0;
        }

        @Deprecated
        public boolean w() {
            return (this.f8371b & 16) != 0;
        }

        public boolean x() {
            return (this.f8371b & 64) != 0;
        }

        @Deprecated
        public boolean y() {
            return (this.f8371b & 2) != 0;
        }

        @Deprecated
        public int z() {
            return this.f8381l;
        }
    }

    @Nullable
    public static String A(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getShortcutId();
        }
        return null;
    }

    @RequiresApi(19)
    public static boolean B(@NonNull Notification notification) {
        return notification.extras.getBoolean(R);
    }

    @Nullable
    public static String C(@NonNull Notification notification) {
        return notification.getSortKey();
    }

    @RequiresApi(19)
    @Nullable
    public static CharSequence D(@NonNull Notification notification) {
        return notification.extras.getCharSequence(D);
    }

    public static long E(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getTimeoutAfter();
        }
        return 0;
    }

    @RequiresApi(19)
    public static boolean F(@NonNull Notification notification) {
        return notification.extras.getBoolean(O);
    }

    public static int G(@NonNull Notification notification) {
        return notification.visibility;
    }

    public static boolean H(@NonNull Notification notification) {
        return (notification.flags & 512) != 0;
    }

    @Nullable
    public static Action a(@NonNull Notification notification, int i10) {
        return b(notification.actions[i10]);
    }

    @RequiresApi(20)
    @NonNull
    static Action b(@NonNull Notification.Action action) {
        RemoteInput[] remoteInputArr;
        int i10;
        Notification.Action action2 = action;
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        IconCompat iconCompat = null;
        boolean z10 = false;
        if (remoteInputs == null) {
            remoteInputArr = null;
        } else {
            RemoteInput[] remoteInputArr2 = new RemoteInput[remoteInputs.length];
            for (int i11 = 0; i11 < remoteInputs.length; i11++) {
                RemoteInput remoteInput = remoteInputs[i11];
                remoteInputArr2[i11] = new RemoteInput(remoteInput.getResultKey(), remoteInput.getLabel(), remoteInput.getChoices(), remoteInput.getAllowFreeFormInput(), Build.VERSION.SDK_INT >= 29 ? remoteInput.getEditChoicesBeforeSending() : 0, remoteInput.getExtras(), (Set<String>) null);
            }
            remoteInputArr = remoteInputArr2;
        }
        int i12 = Build.VERSION.SDK_INT;
        boolean z11 = action.getExtras().getBoolean("android.support.allowGeneratedReplies") || action.getAllowGeneratedReplies();
        boolean z12 = action.getExtras().getBoolean("android.support.action.showsUserInterface", true);
        int a10 = i12 >= 28 ? action.getSemanticAction() : action.getExtras().getInt("android.support.action.semanticAction", 0);
        boolean a11 = i12 >= 29 ? action.isContextual() : false;
        if (i12 >= 31) {
            z10 = action.isAuthenticationRequired();
        }
        boolean z13 = z10;
        if (action.getIcon() == null && (i10 = action2.icon) != 0) {
            return new Action(i10, action2.title, action2.actionIntent, action.getExtras(), remoteInputArr, (RemoteInput[]) null, z11, a10, z12, a11, z13);
        }
        if (action.getIcon() != null) {
            iconCompat = IconCompat.m(action.getIcon());
        }
        return new Action(iconCompat, action2.title, action2.actionIntent, action.getExtras(), remoteInputArr, (RemoteInput[]) null, z11, a10, z12, a11, z13);
    }

    public static int c(@NonNull Notification notification) {
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr.length;
        }
        return 0;
    }

    public static boolean d(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return notification.getAllowSystemGeneratedContextualActions();
        }
        return false;
    }

    public static boolean e(@NonNull Notification notification) {
        return (notification.flags & 16) != 0;
    }

    public static int f(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getBadgeIconType();
        }
        return 0;
    }

    @Nullable
    public static d g(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.a(notification.getBubbleMetadata());
        }
        return null;
    }

    @Nullable
    public static String h(@NonNull Notification notification) {
        return notification.category;
    }

    @Nullable
    public static String i(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getChannelId();
        }
        return null;
    }

    public static int j(@NonNull Notification notification) {
        return notification.color;
    }

    @RequiresApi(19)
    @Nullable
    public static CharSequence k(@NonNull Notification notification) {
        return notification.extras.getCharSequence(F);
    }

    @RequiresApi(19)
    @Nullable
    public static CharSequence l(@NonNull Notification notification) {
        return notification.extras.getCharSequence(C);
    }

    @RequiresApi(19)
    @Nullable
    public static CharSequence m(@NonNull Notification notification) {
        return notification.extras.getCharSequence(A);
    }

    @Nullable
    public static Bundle n(@NonNull Notification notification) {
        return notification.extras;
    }

    @Nullable
    public static String o(@NonNull Notification notification) {
        return notification.getGroup();
    }

    public static int p(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getGroupAlertBehavior();
        }
        return 0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    static boolean q(@NonNull Notification notification) {
        return (notification.flags & 128) != 0;
    }

    @RequiresApi(21)
    @NonNull
    public static List<Action> r(@NonNull Notification notification) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (!(bundle2 == null || (bundle = bundle2.getBundle("invisible_actions")) == null)) {
            for (int i10 = 0; i10 < bundle.size(); i10++) {
                arrayList.add(g3.g(bundle.getBundle(Integer.toString(i10))));
            }
        }
        return arrayList;
    }

    public static boolean s(@NonNull Notification notification) {
        return (notification.flags & 256) != 0;
    }

    @Nullable
    public static i0 t(@NonNull Notification notification) {
        LocusId a10;
        if (Build.VERSION.SDK_INT < 29 || (a10 = notification.getLocusId()) == null) {
            return null;
        }
        return i0.d(a10);
    }

    @NonNull
    static Notification[] u(@NonNull Bundle bundle, @NonNull String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Notification[]) || parcelableArray == null) {
            return (Notification[]) parcelableArray;
        }
        Notification[] notificationArr = new Notification[parcelableArray.length];
        for (int i10 = 0; i10 < parcelableArray.length; i10++) {
            notificationArr[i10] = (Notification) parcelableArray[i10];
        }
        bundle.putParcelableArray(str, notificationArr);
        return notificationArr;
    }

    public static boolean v(@NonNull Notification notification) {
        return (notification.flags & 2) != 0;
    }

    public static boolean w(@NonNull Notification notification) {
        return (notification.flags & 8) != 0;
    }

    @NonNull
    public static List<u3> x(@NonNull Notification notification) {
        ArrayList arrayList = new ArrayList();
        int i10 = Build.VERSION.SDK_INT;
        Bundle bundle = notification.extras;
        if (i10 >= 28) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f8152a0);
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                Iterator it2 = parcelableArrayList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(u3.a((Person) it2.next()));
                }
            }
        } else {
            String[] stringArray = bundle.getStringArray(Z);
            if (!(stringArray == null || stringArray.length == 0)) {
                for (String g10 : stringArray) {
                    arrayList.add(new u3.c().g(g10).a());
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static Notification y(@NonNull Notification notification) {
        return notification.publicVersion;
    }

    @Nullable
    public static CharSequence z(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getSettingsText();
        }
        return null;
    }
}
