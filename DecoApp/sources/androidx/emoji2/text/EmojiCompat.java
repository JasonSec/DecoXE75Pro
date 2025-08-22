package androidx.emoji2.text;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.AnyThread;
import androidx.annotation.CheckResult;
import androidx.annotation.ColorInt;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import androidx.emoji2.text.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@AnyThread
public class EmojiCompat {
    public static final int A = 2;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    static final int B = Integer.MAX_VALUE;
    private static final Object C = new Object();
    private static final Object D = new Object();
    @GuardedBy("INSTANCE_LOCK")
    @Nullable
    private static volatile EmojiCompat E = null;
    @GuardedBy("CONFIG_LOCK")
    private static volatile boolean F = false;
    private static final String G = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.";

    /* renamed from: n  reason: collision with root package name */
    public static final String f11137n = "android.support.text.emoji.emojiCompat_metadataVersion";

    /* renamed from: o  reason: collision with root package name */
    public static final String f11138o = "android.support.text.emoji.emojiCompat_replaceAll";

    /* renamed from: p  reason: collision with root package name */
    public static final int f11139p = 3;

    /* renamed from: q  reason: collision with root package name */
    public static final int f11140q = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final int f11141r = 1;

    /* renamed from: s  reason: collision with root package name */
    public static final int f11142s = 2;

    /* renamed from: t  reason: collision with root package name */
    public static final int f11143t = 0;

    /* renamed from: u  reason: collision with root package name */
    public static final int f11144u = 1;

    /* renamed from: v  reason: collision with root package name */
    public static final int f11145v = 2;

    /* renamed from: w  reason: collision with root package name */
    public static final int f11146w = 0;

    /* renamed from: x  reason: collision with root package name */
    public static final int f11147x = 1;

    /* renamed from: y  reason: collision with root package name */
    public static final int f11148y = 0;

    /* renamed from: z  reason: collision with root package name */
    public static final int f11149z = 1;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ReadWriteLock f11150a = new ReentrantReadWriteLock();
    @GuardedBy("mInitLock")
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Set<e> f11151b;
    @GuardedBy("mInitLock")

    /* renamed from: c  reason: collision with root package name */
    private volatile int f11152c = 3;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Handler f11153d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final b f11154e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    final g f11155f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f11156g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f11157h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    final int[] f11158i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f11159j;

    /* renamed from: k  reason: collision with root package name */
    private final int f11160k;

    /* renamed from: l  reason: collision with root package name */
    private final int f11161l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final d f11162m;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface CodepointSequenceMatchResult {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadStrategy {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReplaceStrategy {
    }

    @RequiresApi(19)
    private static final class a extends b {

        /* renamed from: b  reason: collision with root package name */
        private volatile h f11163b;

        /* renamed from: c  reason: collision with root package name */
        private volatile n f11164c;

        /* renamed from: androidx.emoji2.text.EmojiCompat$a$a  reason: collision with other inner class name */
        class C0097a extends h {
            C0097a() {
            }

            public void a(@Nullable Throwable th2) {
                a.this.f11166a.s(th2);
            }

            public void b(@NonNull n nVar) {
                a.this.h(nVar);
            }
        }

        a(EmojiCompat emojiCompat) {
            super(emojiCompat);
        }

        /* access modifiers changed from: package-private */
        public String a() {
            String N = this.f11164c.g().N();
            return N == null ? "" : N;
        }

        public int b(CharSequence charSequence, int i10) {
            return this.f11163b.d(charSequence, i10);
        }

        /* access modifiers changed from: package-private */
        public boolean c(@NonNull CharSequence charSequence) {
            return this.f11163b.c(charSequence) == 1;
        }

        /* access modifiers changed from: package-private */
        public boolean d(@NonNull CharSequence charSequence, int i10) {
            return this.f11163b.d(charSequence, i10) == 1;
        }

        /* access modifiers changed from: package-private */
        public void e() {
            try {
                this.f11166a.f11155f.a(new C0097a());
            } catch (Throwable th2) {
                this.f11166a.s(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public CharSequence f(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f11163b.j(charSequence, i10, i11, i12, z10);
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull EditorInfo editorInfo) {
            editorInfo.extras.putInt(EmojiCompat.f11137n, this.f11164c.h());
            editorInfo.extras.putBoolean(EmojiCompat.f11138o, this.f11166a.f11156g);
        }

        /* access modifiers changed from: package-private */
        public void h(@NonNull n nVar) {
            if (nVar == null) {
                this.f11166a.s(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f11164c = nVar;
            n nVar2 = this.f11164c;
            i iVar = new i();
            d a10 = this.f11166a.f11162m;
            EmojiCompat emojiCompat = this.f11166a;
            this.f11163b = new h(nVar2, iVar, a10, emojiCompat.f11157h, emojiCompat.f11158i);
            this.f11166a.t();
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        final EmojiCompat f11166a;

        b(EmojiCompat emojiCompat) {
            this.f11166a = emojiCompat;
        }

        /* access modifiers changed from: package-private */
        public String a() {
            return "";
        }

        public int b(CharSequence charSequence, int i10) {
            return 0;
        }

        /* access modifiers changed from: package-private */
        public boolean c(@NonNull CharSequence charSequence) {
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean d(@NonNull CharSequence charSequence, int i10) {
            return false;
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f11166a.t();
        }

        /* access modifiers changed from: package-private */
        public CharSequence f(@NonNull CharSequence charSequence, @IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12, boolean z10) {
            return charSequence;
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull EditorInfo editorInfo) {
        }
    }

    public static abstract class c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final g f11167a;

        /* renamed from: b  reason: collision with root package name */
        boolean f11168b;

        /* renamed from: c  reason: collision with root package name */
        boolean f11169c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        int[] f11170d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        Set<e> f11171e;

        /* renamed from: f  reason: collision with root package name */
        boolean f11172f;

        /* renamed from: g  reason: collision with root package name */
        int f11173g = -16711936;

        /* renamed from: h  reason: collision with root package name */
        int f11174h = 0;
        @NonNull

        /* renamed from: i  reason: collision with root package name */
        d f11175i = new e();

        protected c(@NonNull g gVar) {
            r.m(gVar, "metadataLoader cannot be null.");
            this.f11167a = gVar;
        }

        /* access modifiers changed from: protected */
        @NonNull
        public final g a() {
            return this.f11167a;
        }

        @NonNull
        public c b(@NonNull e eVar) {
            r.m(eVar, "initCallback cannot be null");
            if (this.f11171e == null) {
                this.f11171e = new androidx.collection.c();
            }
            this.f11171e.add(eVar);
            return this;
        }

        @NonNull
        public c c(@ColorInt int i10) {
            this.f11173g = i10;
            return this;
        }

        @NonNull
        public c d(boolean z10) {
            this.f11172f = z10;
            return this;
        }

        @NonNull
        public c e(@NonNull d dVar) {
            r.m(dVar, "GlyphChecker cannot be null");
            this.f11175i = dVar;
            return this;
        }

        @NonNull
        public c f(int i10) {
            this.f11174h = i10;
            return this;
        }

        @NonNull
        public c g(boolean z10) {
            this.f11168b = z10;
            return this;
        }

        @NonNull
        public c h(boolean z10) {
            return i(z10, (List<Integer>) null);
        }

        @NonNull
        public c i(boolean z10, @Nullable List<Integer> list) {
            this.f11169c = z10;
            if (!z10 || list == null) {
                this.f11170d = null;
            } else {
                this.f11170d = new int[list.size()];
                int i10 = 0;
                for (Integer intValue : list) {
                    this.f11170d[i10] = intValue.intValue();
                    i10++;
                }
                Arrays.sort(this.f11170d);
            }
            return this;
        }

        @NonNull
        public c j(@NonNull e eVar) {
            r.m(eVar, "initCallback cannot be null");
            Set<e> set = this.f11171e;
            if (set != null) {
                set.remove(eVar);
            }
            return this;
        }
    }

    public interface d {
        boolean a(@NonNull CharSequence charSequence, @IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12);
    }

    public static abstract class e {
        public void a(@Nullable Throwable th2) {
        }

        public void b() {
        }
    }

    private static class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final List<e> f11176a;

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f11177b;

        /* renamed from: c  reason: collision with root package name */
        private final int f11178c;

        f(@NonNull e eVar, int i10) {
            this(Arrays.asList(new e[]{(e) r.m(eVar, "initCallback cannot be null")}), i10, (Throwable) null);
        }

        f(@NonNull Collection<e> collection, int i10) {
            this(collection, i10, (Throwable) null);
        }

        f(@NonNull Collection<e> collection, int i10, @Nullable Throwable th2) {
            r.m(collection, "initCallbacks cannot be null");
            this.f11176a = new ArrayList(collection);
            this.f11178c = i10;
            this.f11177b = th2;
        }

        public void run() {
            int size = this.f11176a.size();
            int i10 = 0;
            if (this.f11178c != 1) {
                while (i10 < size) {
                    this.f11176a.get(i10).a(this.f11177b);
                    i10++;
                }
                return;
            }
            while (i10 < size) {
                this.f11176a.get(i10).b();
                i10++;
            }
        }
    }

    public interface g {
        void a(@NonNull h hVar);
    }

    public static abstract class h {
        public abstract void a(@Nullable Throwable th2);

        public abstract void b(@NonNull n nVar);
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    static class i {
        i() {
        }

        /* access modifiers changed from: package-private */
        public i a(@NonNull EmojiMetadata emojiMetadata) {
            return new p(emojiMetadata);
        }
    }

    private EmojiCompat(@NonNull c cVar) {
        this.f11156g = cVar.f11168b;
        this.f11157h = cVar.f11169c;
        this.f11158i = cVar.f11170d;
        this.f11159j = cVar.f11172f;
        this.f11160k = cVar.f11173g;
        this.f11155f = cVar.f11167a;
        this.f11161l = cVar.f11174h;
        this.f11162m = cVar.f11175i;
        this.f11153d = new Handler(Looper.getMainLooper());
        androidx.collection.c cVar2 = new androidx.collection.c();
        this.f11151b = cVar2;
        Set<e> set = cVar.f11171e;
        if (set != null && !set.isEmpty()) {
            cVar2.addAll(cVar.f11171e);
        }
        this.f11154e = new a(this);
        r();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    public static EmojiCompat A(@Nullable EmojiCompat emojiCompat) {
        EmojiCompat emojiCompat2;
        synchronized (C) {
            E = emojiCompat;
            emojiCompat2 = E;
        }
        return emojiCompat2;
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public static void B(boolean z10) {
        synchronized (D) {
            F = z10;
        }
    }

    @NonNull
    public static EmojiCompat b() {
        EmojiCompat emojiCompat;
        synchronized (C) {
            emojiCompat = E;
            r.o(emojiCompat != null, G);
        }
        return emojiCompat;
    }

    public static boolean g(@NonNull InputConnection inputConnection, @NonNull Editable editable, @IntRange(from = 0) int i10, @IntRange(from = 0) int i11, boolean z10) {
        return h.e(inputConnection, editable, i10, i11, z10);
    }

    public static boolean h(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
        return h.f(editable, i10, keyEvent);
    }

    @Nullable
    public static EmojiCompat k(@NonNull Context context) {
        return l(context, (d.a) null);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static EmojiCompat l(@NonNull Context context, @Nullable d.a aVar) {
        EmojiCompat emojiCompat;
        if (F) {
            return E;
        }
        if (aVar == null) {
            aVar = new d.a((d.b) null);
        }
        c c10 = aVar.c(context);
        synchronized (D) {
            if (!F) {
                if (c10 != null) {
                    m(c10);
                }
                F = true;
            }
            emojiCompat = E;
        }
        return emojiCompat;
    }

    @NonNull
    public static EmojiCompat m(@NonNull c cVar) {
        EmojiCompat emojiCompat = E;
        if (emojiCompat == null) {
            synchronized (C) {
                emojiCompat = E;
                if (emojiCompat == null) {
                    emojiCompat = new EmojiCompat(cVar);
                    E = emojiCompat;
                }
            }
        }
        return emojiCompat;
    }

    public static boolean n() {
        return E != null;
    }

    private boolean p() {
        return f() == 1;
    }

    /* JADX INFO: finally extract failed */
    private void r() {
        this.f11150a.writeLock().lock();
        try {
            if (this.f11161l == 0) {
                this.f11152c = 0;
            }
            this.f11150a.writeLock().unlock();
            if (f() == 0) {
                this.f11154e.e();
            }
        } catch (Throwable th2) {
            this.f11150a.writeLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static EmojiCompat z(@NonNull c cVar) {
        EmojiCompat emojiCompat;
        synchronized (C) {
            emojiCompat = new EmojiCompat(cVar);
            E = emojiCompat;
        }
        return emojiCompat;
    }

    public void C(@NonNull e eVar) {
        r.m(eVar, "initCallback cannot be null");
        this.f11150a.writeLock().lock();
        try {
            this.f11151b.remove(eVar);
        } finally {
            this.f11150a.writeLock().unlock();
        }
    }

    public void D(@NonNull EditorInfo editorInfo) {
        if (p() && editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            this.f11154e.g(editorInfo);
        }
    }

    @NonNull
    public String c() {
        r.o(p(), "Not initialized yet");
        return this.f11154e.a();
    }

    public int d(@NonNull CharSequence charSequence, @IntRange(from = 0) int i10) {
        r.o(p(), "Not initialized yet");
        r.m(charSequence, "sequence cannot be null");
        return this.f11154e.b(charSequence, i10);
    }

    @ColorInt
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int e() {
        return this.f11160k;
    }

    public int f() {
        this.f11150a.readLock().lock();
        try {
            return this.f11152c;
        } finally {
            this.f11150a.readLock().unlock();
        }
    }

    @Deprecated
    public boolean i(@NonNull CharSequence charSequence) {
        r.o(p(), "Not initialized yet");
        r.m(charSequence, "sequence cannot be null");
        return this.f11154e.c(charSequence);
    }

    @Deprecated
    public boolean j(@NonNull CharSequence charSequence, @IntRange(from = 0) int i10) {
        r.o(p(), "Not initialized yet");
        r.m(charSequence, "sequence cannot be null");
        return this.f11154e.d(charSequence, i10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean o() {
        return this.f11159j;
    }

    public void q() {
        boolean z10 = true;
        if (this.f11161l != 1) {
            z10 = false;
        }
        r.o(z10, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (!p()) {
            this.f11150a.writeLock().lock();
            try {
                if (this.f11152c != 0) {
                    this.f11152c = 0;
                    this.f11150a.writeLock().unlock();
                    this.f11154e.e();
                }
            } finally {
                this.f11150a.writeLock().unlock();
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void s(@Nullable Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f11150a.writeLock().lock();
        try {
            this.f11152c = 2;
            arrayList.addAll(this.f11151b);
            this.f11151b.clear();
            this.f11150a.writeLock().unlock();
            this.f11153d.post(new f(arrayList, this.f11152c, th2));
        } catch (Throwable th3) {
            this.f11150a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void t() {
        ArrayList arrayList = new ArrayList();
        this.f11150a.writeLock().lock();
        try {
            this.f11152c = 1;
            arrayList.addAll(this.f11151b);
            this.f11151b.clear();
            this.f11150a.writeLock().unlock();
            this.f11153d.post(new f((Collection<e>) arrayList, this.f11152c));
        } catch (Throwable th2) {
            this.f11150a.writeLock().unlock();
            throw th2;
        }
    }

    @CheckResult
    @Nullable
    public CharSequence u(@Nullable CharSequence charSequence) {
        return v(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    @CheckResult
    @Nullable
    public CharSequence v(@Nullable CharSequence charSequence, @IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        return w(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    @CheckResult
    @Nullable
    public CharSequence w(@Nullable CharSequence charSequence, @IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12) {
        return x(charSequence, i10, i11, i12, 0);
    }

    @CheckResult
    @Nullable
    public CharSequence x(@Nullable CharSequence charSequence, @IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12, int i13) {
        boolean z10;
        r.o(p(), "Not initialized yet");
        r.j(i10, "start cannot be negative");
        r.j(i11, "end cannot be negative");
        r.j(i12, "maxEmojiCount cannot be negative");
        boolean z11 = false;
        r.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        r.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        r.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            if (i13 != 2) {
                z11 = this.f11156g;
            }
            z10 = z11;
        } else {
            z10 = true;
        }
        return this.f11154e.f(charSequence, i10, i11, i12, z10);
    }

    public void y(@NonNull e eVar) {
        r.m(eVar, "initCallback cannot be null");
        this.f11150a.writeLock().lock();
        try {
            if (this.f11152c != 1) {
                if (this.f11152c != 2) {
                    this.f11151b.add(eVar);
                }
            }
            this.f11153d.post(new f(eVar, this.f11152c));
        } finally {
            this.f11150a.writeLock().unlock();
        }
    }
}
