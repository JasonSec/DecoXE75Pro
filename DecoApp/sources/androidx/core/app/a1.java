package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;

public class a1 {

    /* renamed from: s  reason: collision with root package name */
    public static final String f8418s = "miscellaneous";

    /* renamed from: t  reason: collision with root package name */
    private static final boolean f8419t = true;

    /* renamed from: u  reason: collision with root package name */
    private static final int f8420u = 0;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final String f8421a;

    /* renamed from: b  reason: collision with root package name */
    CharSequence f8422b;

    /* renamed from: c  reason: collision with root package name */
    int f8423c;

    /* renamed from: d  reason: collision with root package name */
    String f8424d;

    /* renamed from: e  reason: collision with root package name */
    String f8425e;

    /* renamed from: f  reason: collision with root package name */
    boolean f8426f;

    /* renamed from: g  reason: collision with root package name */
    Uri f8427g;

    /* renamed from: h  reason: collision with root package name */
    AudioAttributes f8428h;

    /* renamed from: i  reason: collision with root package name */
    boolean f8429i;

    /* renamed from: j  reason: collision with root package name */
    int f8430j;

    /* renamed from: k  reason: collision with root package name */
    boolean f8431k;

    /* renamed from: l  reason: collision with root package name */
    long[] f8432l;

    /* renamed from: m  reason: collision with root package name */
    String f8433m;

    /* renamed from: n  reason: collision with root package name */
    String f8434n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f8435o;

    /* renamed from: p  reason: collision with root package name */
    private int f8436p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f8437q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f8438r;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final a1 f8439a;

        public a(@NonNull String str, int i10) {
            this.f8439a = new a1(str, i10);
        }

        @NonNull
        public a1 a() {
            return this.f8439a;
        }

        @NonNull
        public a b(@NonNull String str, @NonNull String str2) {
            if (Build.VERSION.SDK_INT >= 30) {
                a1 a1Var = this.f8439a;
                a1Var.f8433m = str;
                a1Var.f8434n = str2;
            }
            return this;
        }

        @NonNull
        public a c(@Nullable String str) {
            this.f8439a.f8424d = str;
            return this;
        }

        @NonNull
        public a d(@Nullable String str) {
            this.f8439a.f8425e = str;
            return this;
        }

        @NonNull
        public a e(int i10) {
            this.f8439a.f8423c = i10;
            return this;
        }

        @NonNull
        public a f(int i10) {
            this.f8439a.f8430j = i10;
            return this;
        }

        @NonNull
        public a g(boolean z10) {
            this.f8439a.f8429i = z10;
            return this;
        }

        @NonNull
        public a h(@Nullable CharSequence charSequence) {
            this.f8439a.f8422b = charSequence;
            return this;
        }

        @NonNull
        public a i(boolean z10) {
            this.f8439a.f8426f = z10;
            return this;
        }

        @NonNull
        public a j(@Nullable Uri uri, @Nullable AudioAttributes audioAttributes) {
            a1 a1Var = this.f8439a;
            a1Var.f8427g = uri;
            a1Var.f8428h = audioAttributes;
            return this;
        }

        @NonNull
        public a k(boolean z10) {
            this.f8439a.f8431k = z10;
            return this;
        }

        @NonNull
        public a l(@Nullable long[] jArr) {
            a1 a1Var = this.f8439a;
            a1Var.f8431k = jArr != null && jArr.length > 0;
            a1Var.f8432l = jArr;
            return this;
        }
    }

    @RequiresApi(26)
    a1(@NonNull NotificationChannel notificationChannel) {
        this(notificationChannel.getId(), notificationChannel.getImportance());
        this.f8422b = notificationChannel.getName();
        this.f8424d = notificationChannel.getDescription();
        this.f8425e = notificationChannel.getGroup();
        this.f8426f = notificationChannel.canShowBadge();
        this.f8427g = notificationChannel.getSound();
        this.f8428h = notificationChannel.getAudioAttributes();
        this.f8429i = notificationChannel.shouldShowLights();
        this.f8430j = notificationChannel.getLightColor();
        this.f8431k = notificationChannel.shouldVibrate();
        this.f8432l = notificationChannel.getVibrationPattern();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f8433m = notificationChannel.getParentChannelId();
            this.f8434n = notificationChannel.getConversationId();
        }
        this.f8435o = notificationChannel.canBypassDnd();
        this.f8436p = notificationChannel.getLockscreenVisibility();
        if (i10 >= 29) {
            this.f8437q = notificationChannel.canBubble();
        }
        if (i10 >= 30) {
            this.f8438r = notificationChannel.isImportantConversation();
        }
    }

    a1(@NonNull String str, int i10) {
        this.f8426f = true;
        this.f8427g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f8430j = 0;
        this.f8421a = (String) r.l(str);
        this.f8423c = i10;
        this.f8428h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    public boolean a() {
        return this.f8437q;
    }

    public boolean b() {
        return this.f8435o;
    }

    public boolean c() {
        return this.f8426f;
    }

    @Nullable
    public AudioAttributes d() {
        return this.f8428h;
    }

    @Nullable
    public String e() {
        return this.f8434n;
    }

    @Nullable
    public String f() {
        return this.f8424d;
    }

    @Nullable
    public String g() {
        return this.f8425e;
    }

    @NonNull
    public String h() {
        return this.f8421a;
    }

    public int i() {
        return this.f8423c;
    }

    public int j() {
        return this.f8430j;
    }

    public int k() {
        return this.f8436p;
    }

    @Nullable
    public CharSequence l() {
        return this.f8422b;
    }

    /* access modifiers changed from: package-private */
    public NotificationChannel m() {
        String str;
        String str2;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            return null;
        }
        NotificationChannel notificationChannel = new NotificationChannel(this.f8421a, this.f8422b, this.f8423c);
        notificationChannel.setDescription(this.f8424d);
        notificationChannel.setGroup(this.f8425e);
        notificationChannel.setShowBadge(this.f8426f);
        notificationChannel.setSound(this.f8427g, this.f8428h);
        notificationChannel.enableLights(this.f8429i);
        notificationChannel.setLightColor(this.f8430j);
        notificationChannel.setVibrationPattern(this.f8432l);
        notificationChannel.enableVibration(this.f8431k);
        if (!(i10 < 30 || (str = this.f8433m) == null || (str2 = this.f8434n) == null)) {
            notificationChannel.setConversationId(str, str2);
        }
        return notificationChannel;
    }

    @Nullable
    public String n() {
        return this.f8433m;
    }

    @Nullable
    public Uri o() {
        return this.f8427g;
    }

    @Nullable
    public long[] p() {
        return this.f8432l;
    }

    public boolean q() {
        return this.f8438r;
    }

    public boolean r() {
        return this.f8429i;
    }

    public boolean s() {
        return this.f8431k;
    }

    @NonNull
    public a t() {
        return new a(this.f8421a, this.f8423c).h(this.f8422b).c(this.f8424d).d(this.f8425e).i(this.f8426f).j(this.f8427g, this.f8428h).g(this.f8429i).f(this.f8430j).k(this.f8431k).l(this.f8432l).b(this.f8433m, this.f8434n);
    }
}
