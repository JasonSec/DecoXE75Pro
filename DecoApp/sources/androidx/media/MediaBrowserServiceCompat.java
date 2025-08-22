package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.media.e;
import androidx.media.f;
import androidx.media.g;
import androidx.media.h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: f  reason: collision with root package name */
    static final String f12206f = "MBServiceCompat";

    /* renamed from: g  reason: collision with root package name */
    static final boolean f12207g = Log.isLoggable(f12206f, 3);

    /* renamed from: h  reason: collision with root package name */
    private static final float f12208h = 1.0E-5f;

    /* renamed from: i  reason: collision with root package name */
    public static final String f12209i = "android.media.browse.MediaBrowserService";
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: j  reason: collision with root package name */
    public static final String f12210j = "media_item";
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: k  reason: collision with root package name */
    public static final String f12211k = "search_results";

    /* renamed from: l  reason: collision with root package name */
    static final int f12212l = 1;

    /* renamed from: m  reason: collision with root package name */
    static final int f12213m = 2;

    /* renamed from: n  reason: collision with root package name */
    static final int f12214n = 4;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: o  reason: collision with root package name */
    public static final int f12215o = -1;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: p  reason: collision with root package name */
    public static final int f12216p = 0;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: q  reason: collision with root package name */
    public static final int f12217q = 1;

    /* renamed from: a  reason: collision with root package name */
    private g f12218a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.collection.a<IBinder, f> f12219b = new androidx.collection.a<>();

    /* renamed from: c  reason: collision with root package name */
    f f12220c;

    /* renamed from: d  reason: collision with root package name */
    final q f12221d = new q();

    /* renamed from: e  reason: collision with root package name */
    MediaSessionCompat.Token f12222e;

    class a extends m<List<MediaBrowserCompat.MediaItem>> {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ f f12223g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f12224h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ Bundle f12225i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ Bundle f12226j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Object obj, f fVar, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f12223g = fVar;
            this.f12224h = str;
            this.f12225i = bundle;
            this.f12226j = bundle2;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: l */
        public void g(List<MediaBrowserCompat.MediaItem> list) {
            if (MediaBrowserServiceCompat.this.f12219b.get(this.f12223g.f12245f.asBinder()) == this.f12223g) {
                if ((c() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.b(list, this.f12225i);
                }
                try {
                    this.f12223g.f12245f.a(this.f12224h, list, this.f12225i, this.f12226j);
                } catch (RemoteException unused) {
                    Log.w(MediaBrowserServiceCompat.f12206f, "Calling onLoadChildren() failed for id=" + this.f12224h + " package=" + this.f12223g.f12240a);
                }
            } else if (MediaBrowserServiceCompat.f12207g) {
                Log.d(MediaBrowserServiceCompat.f12206f, "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + this.f12223g.f12240a + " id=" + this.f12224h);
            }
        }
    }

    class b extends m<MediaBrowserCompat.MediaItem> {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ ResultReceiver f12228g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f12228g = resultReceiver;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: l */
        public void g(MediaBrowserCompat.MediaItem mediaItem) {
            if ((c() & 2) != 0) {
                this.f12228g.send(-1, (Bundle) null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable(MediaBrowserServiceCompat.f12210j, mediaItem);
            this.f12228g.send(0, bundle);
        }
    }

    class c extends m<List<MediaBrowserCompat.MediaItem>> {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ ResultReceiver f12230g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f12230g = resultReceiver;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: l */
        public void g(List<MediaBrowserCompat.MediaItem> list) {
            if ((c() & 4) != 0 || list == null) {
                this.f12230g.send(-1, (Bundle) null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray(MediaBrowserServiceCompat.f12211k, (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.f12230g.send(0, bundle);
        }
    }

    class d extends m<Bundle> {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ ResultReceiver f12232g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f12232g = resultReceiver;
        }

        /* access modifiers changed from: package-private */
        public void e(Bundle bundle) {
            this.f12232g.send(-1, bundle);
        }

        /* access modifiers changed from: package-private */
        public void f(Bundle bundle) {
            this.f12232g.send(1, bundle);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: l */
        public void g(Bundle bundle) {
            this.f12232g.send(0, bundle);
        }
    }

    public static final class e {

        /* renamed from: c  reason: collision with root package name */
        public static final String f12234c = "android.service.media.extra.RECENT";

        /* renamed from: d  reason: collision with root package name */
        public static final String f12235d = "android.service.media.extra.OFFLINE";

        /* renamed from: e  reason: collision with root package name */
        public static final String f12236e = "android.service.media.extra.SUGGESTED";
        @Deprecated

        /* renamed from: f  reason: collision with root package name */
        public static final String f12237f = "android.service.media.extra.SUGGESTION_KEYWORDS";

        /* renamed from: a  reason: collision with root package name */
        private final String f12238a;

        /* renamed from: b  reason: collision with root package name */
        private final Bundle f12239b;

        public e(@NonNull String str, @Nullable Bundle bundle) {
            if (str != null) {
                this.f12238a = str;
                this.f12239b = bundle;
                return;
            }
            throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead.");
        }

        public Bundle a() {
            return this.f12239b;
        }

        public String b() {
            return this.f12238a;
        }
    }

    private class f implements IBinder.DeathRecipient {

        /* renamed from: a  reason: collision with root package name */
        public final String f12240a;

        /* renamed from: b  reason: collision with root package name */
        public final int f12241b;

        /* renamed from: c  reason: collision with root package name */
        public final int f12242c;

        /* renamed from: d  reason: collision with root package name */
        public final h.b f12243d;

        /* renamed from: e  reason: collision with root package name */
        public final Bundle f12244e;

        /* renamed from: f  reason: collision with root package name */
        public final o f12245f;

        /* renamed from: g  reason: collision with root package name */
        public final HashMap<String, List<androidx.core.util.n<IBinder, Bundle>>> f12246g = new HashMap<>();

        /* renamed from: h  reason: collision with root package name */
        public e f12247h;

        class a implements Runnable {
            a() {
            }

            public void run() {
                f fVar = f.this;
                MediaBrowserServiceCompat.this.f12219b.remove(fVar.f12245f.asBinder());
            }
        }

        f(String str, int i10, int i11, Bundle bundle, o oVar) {
            this.f12240a = str;
            this.f12241b = i10;
            this.f12242c = i11;
            this.f12243d = new h.b(str, i10, i11);
            this.f12244e = bundle;
            this.f12245f = oVar;
        }

        public void binderDied() {
            MediaBrowserServiceCompat.this.f12221d.post(new a());
        }
    }

    interface g {
        void a();

        h.b c();

        void f(String str, Bundle bundle);

        void g(MediaSessionCompat.Token token);

        Bundle h();

        void i(h.b bVar, String str, Bundle bundle);

        IBinder k(Intent intent);
    }

    @RequiresApi(21)
    class h implements g, e.d {

        /* renamed from: a  reason: collision with root package name */
        final List<Bundle> f12250a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        Object f12251b;

        /* renamed from: c  reason: collision with root package name */
        Messenger f12252c;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ MediaSessionCompat.Token f12254a;

            a(MediaSessionCompat.Token token) {
                this.f12254a = token;
            }

            public void run() {
                if (!h.this.f12250a.isEmpty()) {
                    IMediaSession extraBinder = this.f12254a.getExtraBinder();
                    if (extraBinder != null) {
                        for (Bundle b10 : h.this.f12250a) {
                            androidx.core.app.p.b(b10, c.f12365s, extraBinder.asBinder());
                        }
                    }
                    h.this.f12250a.clear();
                }
                e.e(h.this.f12251b, this.f12254a.getToken());
            }
        }

        class b extends m<List<MediaBrowserCompat.MediaItem>> {

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ e.c f12256g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(Object obj, e.c cVar) {
                super(obj);
                this.f12256g = cVar;
            }

            public void b() {
                this.f12256g.a();
            }

            /* access modifiers changed from: package-private */
            /* renamed from: l */
            public void g(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem writeToParcel : list) {
                        Parcel obtain = Parcel.obtain();
                        writeToParcel.writeToParcel(obtain, 0);
                        arrayList.add(obtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f12256g.c(arrayList);
            }
        }

        class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f12258a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bundle f12259b;

            c(String str, Bundle bundle) {
                this.f12258a = str;
                this.f12259b = bundle;
            }

            public void run() {
                for (IBinder iBinder : MediaBrowserServiceCompat.this.f12219b.keySet()) {
                    androidx.collection.a<IBinder, f> aVar = MediaBrowserServiceCompat.this.f12219b;
                    h.this.n(aVar.get(iBinder), this.f12258a, this.f12259b);
                }
            }
        }

        class d implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h.b f12261a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12262b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Bundle f12263c;

            d(h.b bVar, String str, Bundle bundle) {
                this.f12261a = bVar;
                this.f12262b = str;
                this.f12263c = bundle;
            }

            public void run() {
                for (int i10 = 0; i10 < MediaBrowserServiceCompat.this.f12219b.size(); i10++) {
                    f p10 = MediaBrowserServiceCompat.this.f12219b.p(i10);
                    if (p10.f12243d.equals(this.f12261a)) {
                        h.this.n(p10, this.f12262b, this.f12263c);
                    }
                }
            }
        }

        h() {
        }

        public void a() {
            Object a10 = e.a(MediaBrowserServiceCompat.this, this);
            this.f12251b = a10;
            e.d(a10);
        }

        public h.b c() {
            f fVar = MediaBrowserServiceCompat.this.f12220c;
            if (fVar != null) {
                return fVar.f12243d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        public e.a e(String str, int i10, Bundle bundle) {
            Bundle bundle2;
            if (bundle == null || bundle.getInt(c.f12362p, 0) == 0) {
                bundle2 = null;
            } else {
                bundle.remove(c.f12362p);
                this.f12252c = new Messenger(MediaBrowserServiceCompat.this.f12221d);
                bundle2 = new Bundle();
                bundle2.putInt(c.f12363q, 2);
                androidx.core.app.p.b(bundle2, c.f12364r, this.f12252c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.f12222e;
                if (token != null) {
                    IMediaSession extraBinder = token.getExtraBinder();
                    androidx.core.app.p.b(bundle2, c.f12365s, extraBinder == null ? null : extraBinder.asBinder());
                } else {
                    this.f12250a.add(bundle2);
                }
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f12220c = new f(str, -1, i10, bundle, (o) null);
            e l10 = MediaBrowserServiceCompat.this.l(str, i10, bundle);
            MediaBrowserServiceCompat.this.f12220c = null;
            if (l10 == null) {
                return null;
            }
            if (bundle2 == null) {
                bundle2 = l10.a();
            } else if (l10.a() != null) {
                bundle2.putAll(l10.a());
            }
            return new e.a(l10.b(), bundle2);
        }

        public void f(String str, Bundle bundle) {
            o(str, bundle);
            m(str, bundle);
        }

        public void g(MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f12221d.a(new a(token));
        }

        public Bundle h() {
            if (this.f12252c == null) {
                return null;
            }
            f fVar = MediaBrowserServiceCompat.this.f12220c;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            } else if (fVar.f12244e == null) {
                return null;
            } else {
                return new Bundle(MediaBrowserServiceCompat.this.f12220c.f12244e);
            }
        }

        public void i(h.b bVar, String str, Bundle bundle) {
            l(bVar, str, bundle);
        }

        public void j(String str, e.c<List<Parcel>> cVar) {
            MediaBrowserServiceCompat.this.m(str, new b(str, cVar));
        }

        public IBinder k(Intent intent) {
            return e.c(this.f12251b, intent);
        }

        /* access modifiers changed from: package-private */
        public void l(h.b bVar, String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f12221d.post(new d(bVar, str, bundle));
        }

        /* access modifiers changed from: package-private */
        public void m(String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f12221d.post(new c(str, bundle));
        }

        /* access modifiers changed from: package-private */
        public void n(f fVar, String str, Bundle bundle) {
            List<androidx.core.util.n> list = fVar.f12246g.get(str);
            if (list != null) {
                for (androidx.core.util.n nVar : list) {
                    if (b.b(bundle, (Bundle) nVar.f9453b)) {
                        MediaBrowserServiceCompat.this.t(str, fVar, (Bundle) nVar.f9453b, bundle);
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void o(String str, Bundle bundle) {
            e.b(this.f12251b, str);
        }
    }

    @RequiresApi(23)
    class i extends h implements f.b {

        class a extends m<MediaBrowserCompat.MediaItem> {

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ e.c f12266g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Object obj, e.c cVar) {
                super(obj);
                this.f12266g = cVar;
            }

            public void b() {
                this.f12266g.a();
            }

            /* access modifiers changed from: package-private */
            /* renamed from: l */
            public void g(MediaBrowserCompat.MediaItem mediaItem) {
                e.c cVar;
                Parcel parcel;
                if (mediaItem == null) {
                    cVar = this.f12266g;
                    parcel = null;
                } else {
                    parcel = Parcel.obtain();
                    mediaItem.writeToParcel(parcel, 0);
                    cVar = this.f12266g;
                }
                cVar.c(parcel);
            }
        }

        i() {
            super();
        }

        public void a() {
            Object a10 = f.a(MediaBrowserServiceCompat.this, this);
            this.f12251b = a10;
            e.d(a10);
        }

        public void b(String str, e.c<Parcel> cVar) {
            MediaBrowserServiceCompat.this.o(str, new a(str, cVar));
        }
    }

    @RequiresApi(26)
    class j extends i implements g.c {

        class a extends m<List<MediaBrowserCompat.MediaItem>> {

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ g.b f12269g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Object obj, g.b bVar) {
                super(obj);
                this.f12269g = bVar;
            }

            public void b() {
                this.f12269g.a();
            }

            /* access modifiers changed from: package-private */
            /* renamed from: l */
            public void g(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem writeToParcel : list) {
                        Parcel obtain = Parcel.obtain();
                        writeToParcel.writeToParcel(obtain, 0);
                        arrayList.add(obtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f12269g.c(arrayList, c());
            }
        }

        j() {
            super();
        }

        public void a() {
            Object a10 = g.a(MediaBrowserServiceCompat.this, this);
            this.f12251b = a10;
            e.d(a10);
        }

        public void d(String str, g.b bVar, Bundle bundle) {
            MediaBrowserServiceCompat.this.n(str, new a(str, bVar), bundle);
        }

        public Bundle h() {
            f fVar = MediaBrowserServiceCompat.this.f12220c;
            if (fVar == null) {
                return g.b(this.f12251b);
            }
            if (fVar.f12244e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.f12220c.f12244e);
        }

        /* access modifiers changed from: package-private */
        public void o(String str, Bundle bundle) {
            if (bundle != null) {
                g.c(this.f12251b, str, bundle);
            } else {
                super.o(str, bundle);
            }
        }
    }

    @RequiresApi(28)
    class k extends j {
        k() {
            super();
        }

        public h.b c() {
            f fVar = MediaBrowserServiceCompat.this.f12220c;
            return fVar != null ? fVar.f12243d : new h.b(((MediaBrowserService) this.f12251b).getCurrentBrowserInfo());
        }
    }

    class l implements g {

        /* renamed from: a  reason: collision with root package name */
        private Messenger f12272a;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ MediaSessionCompat.Token f12274a;

            a(MediaSessionCompat.Token token) {
                this.f12274a = token;
            }

            public void run() {
                Iterator<f> it2 = MediaBrowserServiceCompat.this.f12219b.values().iterator();
                while (it2.hasNext()) {
                    f next = it2.next();
                    try {
                        next.f12245f.c(next.f12247h.b(), this.f12274a, next.f12247h.a());
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.f12206f, "Connection for " + next.f12240a + " is no longer valid.");
                        it2.remove();
                    }
                }
            }
        }

        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f12276a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bundle f12277b;

            b(String str, Bundle bundle) {
                this.f12276a = str;
                this.f12277b = bundle;
            }

            public void run() {
                for (IBinder iBinder : MediaBrowserServiceCompat.this.f12219b.keySet()) {
                    androidx.collection.a<IBinder, f> aVar = MediaBrowserServiceCompat.this.f12219b;
                    l.this.b(aVar.get(iBinder), this.f12276a, this.f12277b);
                }
            }
        }

        class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h.b f12279a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12280b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Bundle f12281c;

            c(h.b bVar, String str, Bundle bundle) {
                this.f12279a = bVar;
                this.f12280b = str;
                this.f12281c = bundle;
            }

            public void run() {
                for (int i10 = 0; i10 < MediaBrowserServiceCompat.this.f12219b.size(); i10++) {
                    f p10 = MediaBrowserServiceCompat.this.f12219b.p(i10);
                    if (p10.f12243d.equals(this.f12279a)) {
                        l.this.b(p10, this.f12280b, this.f12281c);
                        return;
                    }
                }
            }
        }

        l() {
        }

        public void a() {
            this.f12272a = new Messenger(MediaBrowserServiceCompat.this.f12221d);
        }

        /* access modifiers changed from: package-private */
        public void b(f fVar, String str, Bundle bundle) {
            List<androidx.core.util.n> list = fVar.f12246g.get(str);
            if (list != null) {
                for (androidx.core.util.n nVar : list) {
                    if (b.b(bundle, (Bundle) nVar.f9453b)) {
                        MediaBrowserServiceCompat.this.t(str, fVar, (Bundle) nVar.f9453b, bundle);
                    }
                }
            }
        }

        public h.b c() {
            f fVar = MediaBrowserServiceCompat.this.f12220c;
            if (fVar != null) {
                return fVar.f12243d;
            }
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        public void f(@NonNull String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f12221d.post(new b(str, bundle));
        }

        public void g(MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f12221d.post(new a(token));
        }

        public Bundle h() {
            f fVar = MediaBrowserServiceCompat.this.f12220c;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            } else if (fVar.f12244e == null) {
                return null;
            } else {
                return new Bundle(MediaBrowserServiceCompat.this.f12220c.f12244e);
            }
        }

        public void i(@NonNull h.b bVar, @NonNull String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f12221d.post(new c(bVar, str, bundle));
        }

        public IBinder k(Intent intent) {
            if (MediaBrowserServiceCompat.f12209i.equals(intent.getAction())) {
                return this.f12272a.getBinder();
            }
            return null;
        }
    }

    public static class m<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Object f12283a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f12284b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f12285c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f12286d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f12287e;

        /* renamed from: f  reason: collision with root package name */
        private int f12288f;

        m(Object obj) {
            this.f12283a = obj;
        }

        private void a(Bundle bundle) {
            if (bundle != null && bundle.containsKey(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS)) {
                float f10 = bundle.getFloat(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS);
                if (f10 < -1.0E-5f || f10 > 1.00001f) {
                    throw new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0].");
                }
            }
        }

        public void b() {
            if (this.f12284b) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.f12283a);
            } else if (this.f12285c) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.f12283a);
            } else if (!this.f12287e) {
                this.f12284b = true;
            } else {
                throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.f12283a);
            }
        }

        /* access modifiers changed from: package-private */
        public int c() {
            return this.f12288f;
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return this.f12284b || this.f12285c || this.f12287e;
        }

        /* access modifiers changed from: package-private */
        public void e(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f12283a);
        }

        /* access modifiers changed from: package-private */
        public void f(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an interim update for " + this.f12283a);
        }

        /* access modifiers changed from: package-private */
        public void g(T t10) {
        }

        public void h(Bundle bundle) {
            if (this.f12285c || this.f12287e) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f12283a);
            }
            this.f12287e = true;
            e(bundle);
        }

        public void i(Bundle bundle) {
            if (this.f12285c || this.f12287e) {
                throw new IllegalStateException("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: " + this.f12283a);
            }
            a(bundle);
            this.f12286d = true;
            f(bundle);
        }

        public void j(T t10) {
            if (this.f12285c || this.f12287e) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f12283a);
            }
            this.f12285c = true;
            g(t10);
        }

        /* access modifiers changed from: package-private */
        public void k(int i10) {
            this.f12288f = i10;
        }
    }

    private class n {

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12290a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12291b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ int f12292c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f12293d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bundle f12294e;

            a(o oVar, String str, int i10, int i11, Bundle bundle) {
                this.f12290a = oVar;
                this.f12291b = str;
                this.f12292c = i10;
                this.f12293d = i11;
                this.f12294e = bundle;
            }

            public void run() {
                IBinder asBinder = this.f12290a.asBinder();
                MediaBrowserServiceCompat.this.f12219b.remove(asBinder);
                f fVar = new f(this.f12291b, this.f12292c, this.f12293d, this.f12294e, this.f12290a);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.f12220c = fVar;
                e l10 = mediaBrowserServiceCompat.l(this.f12291b, this.f12293d, this.f12294e);
                fVar.f12247h = l10;
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat2.f12220c = null;
                if (l10 == null) {
                    Log.i(MediaBrowserServiceCompat.f12206f, "No root for client " + this.f12291b + " from service " + getClass().getName());
                    try {
                        this.f12290a.b();
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.f12206f, "Calling onConnectFailed() failed. Ignoring. pkg=" + this.f12291b);
                    }
                } else {
                    try {
                        mediaBrowserServiceCompat2.f12219b.put(asBinder, fVar);
                        asBinder.linkToDeath(fVar, 0);
                        if (MediaBrowserServiceCompat.this.f12222e != null) {
                            this.f12290a.c(fVar.f12247h.b(), MediaBrowserServiceCompat.this.f12222e, fVar.f12247h.a());
                        }
                    } catch (RemoteException unused2) {
                        Log.w(MediaBrowserServiceCompat.f12206f, "Calling onConnect() failed. Dropping client. pkg=" + this.f12291b);
                        MediaBrowserServiceCompat.this.f12219b.remove(asBinder);
                    }
                }
            }
        }

        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12296a;

            b(o oVar) {
                this.f12296a = oVar;
            }

            public void run() {
                f remove = MediaBrowserServiceCompat.this.f12219b.remove(this.f12296a.asBinder());
                if (remove != null) {
                    remove.f12245f.asBinder().unlinkToDeath(remove, 0);
                }
            }
        }

        class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12298a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12299b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ IBinder f12300c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ Bundle f12301d;

            c(o oVar, String str, IBinder iBinder, Bundle bundle) {
                this.f12298a = oVar;
                this.f12299b = str;
                this.f12300c = iBinder;
                this.f12301d = bundle;
            }

            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f12219b.get(this.f12298a.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.f12206f, "addSubscription for callback that isn't registered id=" + this.f12299b);
                    return;
                }
                MediaBrowserServiceCompat.this.a(this.f12299b, fVar, this.f12300c, this.f12301d);
            }
        }

        class d implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12303a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12304b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ IBinder f12305c;

            d(o oVar, String str, IBinder iBinder) {
                this.f12303a = oVar;
                this.f12304b = str;
                this.f12305c = iBinder;
            }

            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f12219b.get(this.f12303a.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.f12206f, "removeSubscription for callback that isn't registered id=" + this.f12304b);
                } else if (!MediaBrowserServiceCompat.this.w(this.f12304b, fVar, this.f12305c)) {
                    Log.w(MediaBrowserServiceCompat.f12206f, "removeSubscription called for " + this.f12304b + " which is not subscribed");
                }
            }
        }

        class e implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12307a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12308b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ ResultReceiver f12309c;

            e(o oVar, String str, ResultReceiver resultReceiver) {
                this.f12307a = oVar;
                this.f12308b = str;
                this.f12309c = resultReceiver;
            }

            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f12219b.get(this.f12307a.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.f12206f, "getMediaItem for callback that isn't registered id=" + this.f12308b);
                    return;
                }
                MediaBrowserServiceCompat.this.u(this.f12308b, fVar, this.f12309c);
            }
        }

        class f implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12311a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12312b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ int f12313c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f12314d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bundle f12315e;

            f(o oVar, String str, int i10, int i11, Bundle bundle) {
                this.f12311a = oVar;
                this.f12312b = str;
                this.f12313c = i10;
                this.f12314d = i11;
                this.f12315e = bundle;
            }

            public void run() {
                IBinder asBinder = this.f12311a.asBinder();
                MediaBrowserServiceCompat.this.f12219b.remove(asBinder);
                f fVar = new f(this.f12312b, this.f12313c, this.f12314d, this.f12315e, this.f12311a);
                MediaBrowserServiceCompat.this.f12219b.put(asBinder, fVar);
                try {
                    asBinder.linkToDeath(fVar, 0);
                } catch (RemoteException unused) {
                    Log.w(MediaBrowserServiceCompat.f12206f, "IBinder is already dead.");
                }
            }
        }

        class g implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12317a;

            g(o oVar) {
                this.f12317a = oVar;
            }

            public void run() {
                IBinder asBinder = this.f12317a.asBinder();
                f remove = MediaBrowserServiceCompat.this.f12219b.remove(asBinder);
                if (remove != null) {
                    asBinder.unlinkToDeath(remove, 0);
                }
            }
        }

        class h implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12319a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12320b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Bundle f12321c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ ResultReceiver f12322d;

            h(o oVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f12319a = oVar;
                this.f12320b = str;
                this.f12321c = bundle;
                this.f12322d = resultReceiver;
            }

            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f12219b.get(this.f12319a.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.f12206f, "search for callback that isn't registered query=" + this.f12320b);
                    return;
                }
                MediaBrowserServiceCompat.this.v(this.f12320b, this.f12321c, fVar, this.f12322d);
            }
        }

        class i implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f12324a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f12325b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Bundle f12326c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ ResultReceiver f12327d;

            i(o oVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f12324a = oVar;
                this.f12325b = str;
                this.f12326c = bundle;
                this.f12327d = resultReceiver;
            }

            public void run() {
                f fVar = MediaBrowserServiceCompat.this.f12219b.get(this.f12324a.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.f12206f, "sendCustomAction for callback that isn't registered action=" + this.f12325b + ", extras=" + this.f12326c);
                    return;
                }
                MediaBrowserServiceCompat.this.s(this.f12325b, this.f12326c, fVar, this.f12327d);
            }
        }

        n() {
        }

        public void a(String str, IBinder iBinder, Bundle bundle, o oVar) {
            MediaBrowserServiceCompat.this.f12221d.a(new c(oVar, str, iBinder, bundle));
        }

        public void b(String str, int i10, int i11, Bundle bundle, o oVar) {
            if (MediaBrowserServiceCompat.this.g(str, i11)) {
                MediaBrowserServiceCompat.this.f12221d.a(new a(oVar, str, i10, i11, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i11 + " package=" + str);
        }

        public void c(o oVar) {
            MediaBrowserServiceCompat.this.f12221d.a(new b(oVar));
        }

        public void d(String str, ResultReceiver resultReceiver, o oVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f12221d.a(new e(oVar, str, resultReceiver));
            }
        }

        public void e(o oVar, String str, int i10, int i11, Bundle bundle) {
            MediaBrowserServiceCompat.this.f12221d.a(new f(oVar, str, i10, i11, bundle));
        }

        public void f(String str, IBinder iBinder, o oVar) {
            MediaBrowserServiceCompat.this.f12221d.a(new d(oVar, str, iBinder));
        }

        public void g(String str, Bundle bundle, ResultReceiver resultReceiver, o oVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f12221d.a(new h(oVar, str, bundle, resultReceiver));
            }
        }

        public void h(String str, Bundle bundle, ResultReceiver resultReceiver, o oVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f12221d.a(new i(oVar, str, bundle, resultReceiver));
            }
        }

        public void i(o oVar) {
            MediaBrowserServiceCompat.this.f12221d.a(new g(oVar));
        }
    }

    private interface o {
        void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        IBinder asBinder();

        void b() throws RemoteException;

        void c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;
    }

    private static class p implements o {

        /* renamed from: a  reason: collision with root package name */
        final Messenger f12329a;

        p(Messenger messenger) {
            this.f12329a = messenger;
        }

        private void d(int i10, Bundle bundle) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i10;
            obtain.arg1 = 2;
            obtain.setData(bundle);
            this.f12329a.send(obtain);
        }

        public void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString(c.f12350d, str);
            bundle3.putBundle(c.f12353g, bundle);
            bundle3.putBundle(c.f12354h, bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList(c.f12351e, list instanceof ArrayList ? (ArrayList) list : new ArrayList(list));
            }
            d(3, bundle3);
        }

        public IBinder asBinder() {
            return this.f12329a.getBinder();
        }

        public void b() throws RemoteException {
            d(2, (Bundle) null);
        }

        public void c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt(c.f12363q, 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString(c.f12350d, str);
            bundle2.putParcelable(c.f12352f, token);
            bundle2.putBundle(c.f12357k, bundle);
            d(1, bundle2);
        }
    }

    private final class q extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final n f12330a;

        q() {
            this.f12330a = new n();
        }

        public void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle(c.f12357k);
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.f12330a.b(data.getString(c.f12355i), data.getInt(c.f12349c), data.getInt(c.f12348b), bundle, new p(message.replyTo));
                    return;
                case 2:
                    this.f12330a.c(new p(message.replyTo));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle(c.f12353g);
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.f12330a.a(data.getString(c.f12350d), androidx.core.app.p.a(data, c.f12347a), bundle2, new p(message.replyTo));
                    return;
                case 4:
                    this.f12330a.f(data.getString(c.f12350d), androidx.core.app.p.a(data, c.f12347a), new p(message.replyTo));
                    return;
                case 5:
                    this.f12330a.d(data.getString(c.f12350d), (ResultReceiver) data.getParcelable(c.f12356j), new p(message.replyTo));
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle(c.f12357k);
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    n nVar = this.f12330a;
                    p pVar = new p(message.replyTo);
                    nVar.e(pVar, data.getString(c.f12355i), data.getInt(c.f12349c), data.getInt(c.f12348b), bundle3);
                    return;
                case 7:
                    this.f12330a.i(new p(message.replyTo));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle(c.f12358l);
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.f12330a.g(data.getString(c.f12359m), bundle4, (ResultReceiver) data.getParcelable(c.f12356j), new p(message.replyTo));
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle(c.f12361o);
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.f12330a.h(data.getString(c.f12360n), bundle5, (ResultReceiver) data.getParcelable(c.f12356j), new p(message.replyTo));
                    return;
                default:
                    Log.w(MediaBrowserServiceCompat.f12206f, "Unhandled message: " + message + "\n  Service version: " + 2 + "\n  Client version: " + message.arg1);
                    return;
            }
        }

        public boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt(c.f12348b, Binder.getCallingUid());
            data.putInt(c.f12349c, Binder.getCallingPid());
            return super.sendMessageAtTime(message, j10);
        }
    }

    /* access modifiers changed from: package-private */
    public void a(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<androidx.core.util.n> list = fVar.f12246g.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        for (androidx.core.util.n nVar : list) {
            if (iBinder == nVar.f9452a && b.a(bundle, (Bundle) nVar.f9453b)) {
                return;
            }
        }
        list.add(new androidx.core.util.n(iBinder, bundle));
        fVar.f12246g.put(str, list);
        t(str, fVar, bundle, (Bundle) null);
        this.f12220c = fVar;
        q(str, bundle);
        this.f12220c = null;
    }

    /* access modifiers changed from: package-private */
    public List<MediaBrowserCompat.MediaItem> b(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i10 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        int i11 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        if (i10 == -1 && i11 == -1) {
            return list;
        }
        int i12 = i11 * i10;
        int i13 = i12 + i11;
        if (i10 < 0 || i11 < 1 || i12 >= list.size()) {
            return Collections.emptyList();
        }
        if (i13 > list.size()) {
            i13 = list.size();
        }
        return list.subList(i12, i13);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void c(Context context) {
        attachBaseContext(context);
    }

    public final Bundle d() {
        return this.f12218a.h();
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @NonNull
    public final h.b e() {
        return this.f12218a.c();
    }

    @Nullable
    public MediaSessionCompat.Token f() {
        return this.f12222e;
    }

    /* access modifiers changed from: package-private */
    public boolean g(String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String equals : getPackageManager().getPackagesForUid(i10)) {
            if (equals.equals(str)) {
                return true;
            }
        }
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void h(@NonNull h.b bVar, @NonNull String str, @NonNull Bundle bundle) {
        if (bVar == null) {
            throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
        } else if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        } else if (bundle != null) {
            this.f12218a.i(bVar, str, bundle);
        } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
    }

    public void i(@NonNull String str) {
        if (str != null) {
            this.f12218a.f(str, (Bundle) null);
            return;
        }
        throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
    }

    public void j(@NonNull String str, @NonNull Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        } else if (bundle != null) {
            this.f12218a.f(str, bundle);
        } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
    }

    public void k(@NonNull String str, Bundle bundle, @NonNull m<Bundle> mVar) {
        mVar.h((Bundle) null);
    }

    @Nullable
    public abstract e l(@NonNull String str, int i10, @Nullable Bundle bundle);

    public abstract void m(@NonNull String str, @NonNull m<List<MediaBrowserCompat.MediaItem>> mVar);

    public void n(@NonNull String str, @NonNull m<List<MediaBrowserCompat.MediaItem>> mVar, @NonNull Bundle bundle) {
        mVar.k(1);
        m(str, mVar);
    }

    public void o(String str, @NonNull m<MediaBrowserCompat.MediaItem> mVar) {
        mVar.k(2);
        mVar.j(null);
    }

    public IBinder onBind(Intent intent) {
        return this.f12218a.k(intent);
    }

    public void onCreate() {
        super.onCreate();
        int i10 = Build.VERSION.SDK_INT;
        this.f12218a = i10 >= 28 ? new k() : i10 >= 26 ? new j() : new i();
        this.f12218a.a();
    }

    public void p(@NonNull String str, Bundle bundle, @NonNull m<List<MediaBrowserCompat.MediaItem>> mVar) {
        mVar.k(4);
        mVar.j(null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void q(String str, Bundle bundle) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void r(String str) {
    }

    /* access modifiers changed from: package-private */
    public void s(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        d dVar = new d(str, resultReceiver);
        this.f12220c = fVar;
        k(str, bundle, dVar);
        this.f12220c = null;
        if (!dVar.d()) {
            throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
        }
    }

    /* access modifiers changed from: package-private */
    public void t(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        this.f12220c = fVar;
        if (bundle == null) {
            m(str, aVar);
        } else {
            n(str, aVar, bundle);
        }
        this.f12220c = null;
        if (!aVar.d()) {
            throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + fVar.f12240a + " id=" + str);
        }
    }

    /* access modifiers changed from: package-private */
    public void u(String str, f fVar, ResultReceiver resultReceiver) {
        b bVar = new b(str, resultReceiver);
        this.f12220c = fVar;
        o(str, bVar);
        this.f12220c = null;
        if (!bVar.d()) {
            throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
        }
    }

    /* access modifiers changed from: package-private */
    public void v(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        c cVar = new c(str, resultReceiver);
        this.f12220c = fVar;
        p(str, bundle, cVar);
        this.f12220c = null;
        if (!cVar.d()) {
            throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean w(String str, f fVar, IBinder iBinder) {
        boolean z10 = true;
        boolean z11 = false;
        if (iBinder == null) {
            try {
                if (fVar.f12246g.remove(str) == null) {
                    z10 = false;
                }
                return z10;
            } finally {
                this.f12220c = fVar;
                r(str);
                this.f12220c = null;
            }
        } else {
            List list = fVar.f12246g.get(str);
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (iBinder == ((androidx.core.util.n) it2.next()).f9452a) {
                        it2.remove();
                        z11 = true;
                    }
                }
                if (list.size() == 0) {
                    fVar.f12246g.remove(str);
                }
            }
            this.f12220c = fVar;
            r(str);
            this.f12220c = null;
            return z11;
        }
    }

    public void x(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null.");
        } else if (this.f12222e == null) {
            this.f12222e = token;
            this.f12218a.g(token);
        } else {
            throw new IllegalStateException("The session token has already been set.");
        }
    }
}
