package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.location.Location;
import android.media.AudioRecord;
import android.media.CamcorderProfile;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.w1;
import androidx.camera.core.internal.i;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@Deprecated
public final class VideoCapture extends UseCase {
    public static final int T = 0;
    public static final int U = 1;
    public static final int V = 2;
    public static final int W = 3;
    public static final int X = 4;
    public static final int Y = 5;
    public static final int Z = 6;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a0  reason: collision with root package name */
    public static final e f3815a0 = new e();

    /* renamed from: b0  reason: collision with root package name */
    private static final String f3816b0 = "VideoCapture";

    /* renamed from: c0  reason: collision with root package name */
    private static final int f3817c0 = 10000;

    /* renamed from: d0  reason: collision with root package name */
    private static final String f3818d0 = "video/avc";

    /* renamed from: e0  reason: collision with root package name */
    private static final String f3819e0 = "audio/mp4a-latm";

    /* renamed from: f0  reason: collision with root package name */
    private static final int[] f3820f0 = {8, 6, 5, 4};
    @Nullable
    private e3.a<Void> A = null;
    @NonNull
    private SessionConfig.b B = new SessionConfig.b();
    @GuardedBy("mMuxerLock")
    private MediaMuxer C;
    private final AtomicBoolean D = new AtomicBoolean(false);
    @GuardedBy("mMuxerLock")
    private int E;
    @GuardedBy("mMuxerLock")
    private int F;
    Surface G;
    @Nullable
    private volatile AudioRecord H;
    private volatile int I;
    private volatile boolean J = false;
    private int K;
    private int L;
    private int M;
    private DeferrableSurface N;
    volatile Uri O;
    private volatile ParcelFileDescriptor P;
    private final AtomicBoolean Q = new AtomicBoolean(true);
    private VideoEncoderInitStatus R = VideoEncoderInitStatus.VIDEO_ENCODER_INIT_STATUS_UNINITIALIZED;
    @Nullable
    private Throwable S;

    /* renamed from: m  reason: collision with root package name */
    private final MediaCodec.BufferInfo f3821m = new MediaCodec.BufferInfo();

    /* renamed from: n  reason: collision with root package name */
    private final Object f3822n = new Object();

    /* renamed from: o  reason: collision with root package name */
    private final AtomicBoolean f3823o = new AtomicBoolean(true);

    /* renamed from: p  reason: collision with root package name */
    private final AtomicBoolean f3824p = new AtomicBoolean(true);

    /* renamed from: q  reason: collision with root package name */
    private final AtomicBoolean f3825q = new AtomicBoolean(true);

    /* renamed from: r  reason: collision with root package name */
    private final MediaCodec.BufferInfo f3826r = new MediaCodec.BufferInfo();
    @VisibleForTesting(otherwise = 2)

    /* renamed from: s  reason: collision with root package name */
    public final AtomicBoolean f3827s = new AtomicBoolean(false);
    @VisibleForTesting(otherwise = 2)

    /* renamed from: t  reason: collision with root package name */
    public final AtomicBoolean f3828t = new AtomicBoolean(false);

    /* renamed from: u  reason: collision with root package name */
    private HandlerThread f3829u;

    /* renamed from: v  reason: collision with root package name */
    private Handler f3830v;

    /* renamed from: w  reason: collision with root package name */
    private HandlerThread f3831w;

    /* renamed from: x  reason: collision with root package name */
    private Handler f3832x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    MediaCodec f3833y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    private MediaCodec f3834z;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface VideoCaptureError {
    }

    enum VideoEncoderInitStatus {
        VIDEO_ENCODER_INIT_STATUS_UNINITIALIZED,
        VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED,
        VIDEO_ENCODER_INIT_STATUS_INSUFFICIENT_RESOURCE,
        VIDEO_ENCODER_INIT_STATUS_RESOURCE_RECLAIMED
    }

    class a implements SessionConfig.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f3835a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Size f3836b;

        a(String str, Size size) {
            this.f3835a = str;
            this.f3836b = size;
        }

        @RequiresPermission("android.permission.RECORD_AUDIO")
        public void a(@NonNull SessionConfig sessionConfig, @NonNull SessionConfig.SessionError sessionError) {
            if (VideoCapture.this.s(this.f3835a)) {
                VideoCapture.this.r0(this.f3835a, this.f3836b);
                VideoCapture.this.w();
            }
        }
    }

    @RequiresApi(23)
    private static class b {
        private b() {
        }

        @DoNotInline
        static int a(MediaCodec.CodecException codecException) {
            return codecException.getErrorCode();
        }
    }

    @RequiresApi(26)
    private static class c {
        private c() {
        }

        @DoNotInline
        @NonNull
        static MediaMuxer a(@NonNull FileDescriptor fileDescriptor, int i10) throws IOException {
            return new MediaMuxer(fileDescriptor, i10);
        }
    }

    public static final class d implements o2.a<VideoCapture, p2, d>, ImageOutputConfig.a<d>, i.a<d> {

        /* renamed from: a  reason: collision with root package name */
        private final r1 f3838a;

        public d() {
            this(r1.k0());
        }

        private d(@NonNull r1 r1Var) {
            this.f3838a = r1Var;
            Class cls = (Class) r1Var.i(androidx.camera.core.internal.h.B, null);
            Class<VideoCapture> cls2 = VideoCapture.class;
            if (cls == null || cls.equals(cls2)) {
                m(cls2);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + kl.a.f87086c + cls);
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        static d v(@NonNull Config config) {
            return new d(r1.l0(config));
        }

        @NonNull
        public static d w(@NonNull p2 p2Var) {
            return new d(r1.l0(p2Var));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public d A(int i10) {
            e().t(p2.L, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public d B(int i10) {
            e().t(p2.J, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: C */
        public d h(@NonNull Executor executor) {
            e().t(androidx.camera.core.internal.i.C, executor);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public d D(int i10) {
            e().t(p2.G, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* renamed from: E */
        public d b(@NonNull CameraSelector cameraSelector) {
            e().t(o2.f4326w, cameraSelector);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: F */
        public d f(@NonNull j0.b bVar) {
            e().t(o2.f4324u, bVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: G */
        public d s(@NonNull j0 j0Var) {
            e().t(o2.f4322s, j0Var);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: H */
        public d j(@NonNull Size size) {
            e().t(ImageOutputConfig.f4155o, size);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: I */
        public d k(@NonNull SessionConfig sessionConfig) {
            e().t(o2.f4321r, sessionConfig);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public d J(int i10) {
            e().t(p2.H, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: K */
        public d l(@NonNull Size size) {
            e().t(ImageOutputConfig.f4156p, size);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: L */
        public d q(@NonNull SessionConfig.d dVar) {
            e().t(o2.f4323t, dVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: M */
        public d r(@NonNull List<Pair<Integer, Size[]>> list) {
            e().t(ImageOutputConfig.f4157q, list);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: N */
        public d t(int i10) {
            e().t(o2.f4325v, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: O */
        public d o(int i10) {
            e().t(ImageOutputConfig.f4151k, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: P */
        public d m(@NonNull Class<VideoCapture> cls) {
            e().t(androidx.camera.core.internal.h.B, cls);
            if (e().i(androidx.camera.core.internal.h.A, null) == null) {
                i(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        /* renamed from: Q */
        public d i(@NonNull String str) {
            e().t(androidx.camera.core.internal.h.A, str);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: R */
        public d n(@NonNull Size size) {
            e().t(ImageOutputConfig.f4154n, size);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: S */
        public d g(int i10) {
            e().t(ImageOutputConfig.f4152l, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: T */
        public d d(@NonNull UseCase.b bVar) {
            e().t(androidx.camera.core.internal.j.D, bVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public d U(int i10) {
            e().t(p2.F, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: V */
        public d a(boolean z10) {
            e().t(o2.f4328y, Boolean.valueOf(z10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public q1 e() {
            return this.f3838a;
        }

        @NonNull
        /* renamed from: u */
        public VideoCapture c() {
            if (e().i(ImageOutputConfig.f4151k, null) == null || e().i(ImageOutputConfig.f4154n, null) == null) {
                return new VideoCapture(p());
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: x */
        public p2 p() {
            return new p2(w1.i0(this.f3838a));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public d y(int i10) {
            e().t(p2.I, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public d z(int i10) {
            e().t(p2.K, Integer.valueOf(i10));
            return this;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class e implements m0<p2> {

        /* renamed from: a  reason: collision with root package name */
        private static final int f3839a = 30;

        /* renamed from: b  reason: collision with root package name */
        private static final int f3840b = 8388608;

        /* renamed from: c  reason: collision with root package name */
        private static final int f3841c = 1;

        /* renamed from: d  reason: collision with root package name */
        private static final int f3842d = 64000;

        /* renamed from: e  reason: collision with root package name */
        private static final int f3843e = 8000;

        /* renamed from: f  reason: collision with root package name */
        private static final int f3844f = 1;

        /* renamed from: g  reason: collision with root package name */
        private static final int f3845g = 1024;

        /* renamed from: h  reason: collision with root package name */
        private static final Size f3846h;

        /* renamed from: i  reason: collision with root package name */
        private static final int f3847i = 3;

        /* renamed from: j  reason: collision with root package name */
        private static final int f3848j = 1;

        /* renamed from: k  reason: collision with root package name */
        private static final p2 f3849k;

        static {
            Size size = new Size(1920, 1080);
            f3846h = size;
            f3849k = new d().U(30).D(8388608).J(1).y(64000).B(f3843e).z(1).A(1024).l(size).t(3).o(1).p();
        }

        @NonNull
        /* renamed from: a */
        public p2 b() {
            return f3849k;
        }
    }

    public static final class f {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public Location f3850a;
    }

    public interface g {
        void a(int i10, @NonNull String str, @Nullable Throwable th2);

        void b(@NonNull i iVar);
    }

    public static final class h {

        /* renamed from: g  reason: collision with root package name */
        private static final f f3851g = new f();
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final File f3852a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final FileDescriptor f3853b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final ContentResolver f3854c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final Uri f3855d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final ContentValues f3856e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private final f f3857f;

        public static final class a {
            @Nullable

            /* renamed from: a  reason: collision with root package name */
            private File f3858a;
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private FileDescriptor f3859b;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private ContentResolver f3860c;
            @Nullable

            /* renamed from: d  reason: collision with root package name */
            private Uri f3861d;
            @Nullable

            /* renamed from: e  reason: collision with root package name */
            private ContentValues f3862e;
            @Nullable

            /* renamed from: f  reason: collision with root package name */
            private f f3863f;

            public a(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull ContentValues contentValues) {
                this.f3860c = contentResolver;
                this.f3861d = uri;
                this.f3862e = contentValues;
            }

            public a(@NonNull File file) {
                this.f3858a = file;
            }

            public a(@NonNull FileDescriptor fileDescriptor) {
                r.b(Build.VERSION.SDK_INT >= 26, "Using a FileDescriptor to record a video is only supported for Android 8.0 or above.");
                this.f3859b = fileDescriptor;
            }

            @NonNull
            public h a() {
                return new h(this.f3858a, this.f3859b, this.f3860c, this.f3861d, this.f3862e, this.f3863f);
            }

            @NonNull
            public a b(@NonNull f fVar) {
                this.f3863f = fVar;
                return this;
            }
        }

        h(@Nullable File file, @Nullable FileDescriptor fileDescriptor, @Nullable ContentResolver contentResolver, @Nullable Uri uri, @Nullable ContentValues contentValues, @Nullable f fVar) {
            this.f3852a = file;
            this.f3853b = fileDescriptor;
            this.f3854c = contentResolver;
            this.f3855d = uri;
            this.f3856e = contentValues;
            this.f3857f = fVar == null ? f3851g : fVar;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public ContentResolver a() {
            return this.f3854c;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public ContentValues b() {
            return this.f3856e;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public File c() {
            return this.f3852a;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public FileDescriptor d() {
            return this.f3853b;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public f e() {
            return this.f3857f;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public Uri f() {
            return this.f3855d;
        }

        /* access modifiers changed from: package-private */
        public boolean g() {
            return c() != null;
        }

        /* access modifiers changed from: package-private */
        public boolean h() {
            return d() != null;
        }

        /* access modifiers changed from: package-private */
        public boolean i() {
            return (f() == null || a() == null || b() == null) ? false : true;
        }
    }

    public static class i {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Uri f3864a;

        i(@Nullable Uri uri) {
            this.f3864a = uri;
        }

        @Nullable
        public Uri a() {
            return this.f3864a;
        }
    }

    private static final class j implements g {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        Executor f3865a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        g f3866b;

        j(@NonNull Executor executor, @NonNull g gVar) {
            this.f3865a = executor;
            this.f3866b = gVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(int i10, String str, Throwable th2) {
            this.f3866b.a(i10, str, th2);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(i iVar) {
            this.f3866b.b(iVar);
        }

        public void a(int i10, @NonNull String str, @Nullable Throwable th2) {
            try {
                this.f3865a.execute(new w3(this, i10, str, th2));
            } catch (RejectedExecutionException unused) {
                y1.c(VideoCapture.f3816b0, "Unable to post to the supplied executor.");
            }
        }

        public void b(@NonNull i iVar) {
            try {
                this.f3865a.execute(new v3(this, iVar));
            } catch (RejectedExecutionException unused) {
                y1.c(VideoCapture.f3816b0, "Unable to post to the supplied executor.");
            }
        }
    }

    VideoCapture(@NonNull p2 p2Var) {
        super(p2Var);
    }

    @RequiresPermission("android.permission.RECORD_AUDIO")
    private AudioRecord X(p2 p2Var) {
        int i10 = this.K == 1 ? 16 : 12;
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(this.L, i10, 2);
            if (minBufferSize <= 0) {
                minBufferSize = p2Var.k0();
            }
            int i11 = minBufferSize;
            AudioRecord audioRecord = new AudioRecord(5, this.L, i10, 2, i11 * 2);
            if (audioRecord.getState() != 1) {
                return null;
            }
            this.I = i11;
            y1.f(f3816b0, "source: 5 audioSampleRate: " + this.L + " channelConfig: " + i10 + " audioFormat: " + 2 + " bufferSize: " + i11);
            return audioRecord;
        } catch (Exception e10) {
            y1.d(f3816b0, "Exception, keep trying.", e10);
            return null;
        }
    }

    private MediaFormat Y() {
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat(f3819e0, this.L, this.K);
        createAudioFormat.setInteger("aac-profile", 2);
        createAudioFormat.setInteger("bitrate", this.M);
        return createAudioFormat;
    }

    private static MediaFormat Z(p2 p2Var, Size size) {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(f3818d0, size.getWidth(), size.getHeight());
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", p2Var.o0());
        createVideoFormat.setInteger("frame-rate", p2Var.s0());
        createVideoFormat.setInteger("i-frame-interval", p2Var.q0());
        return createVideoFormat;
    }

    private ByteBuffer a0(MediaCodec mediaCodec, int i10) {
        return mediaCodec.getInputBuffer(i10);
    }

    private ByteBuffer b0(MediaCodec mediaCodec, int i10) {
        return mediaCodec.getOutputBuffer(i10);
    }

    @NonNull
    private MediaMuxer c0(@NonNull h hVar) throws IOException {
        if (hVar.g()) {
            File c10 = hVar.c();
            this.O = Uri.fromFile(hVar.c());
            return new MediaMuxer(c10.getAbsolutePath(), 0);
        } else if (hVar.h()) {
            if (Build.VERSION.SDK_INT >= 26) {
                return c.a(hVar.d(), 0);
            }
            throw new IllegalArgumentException("Using a FileDescriptor to record a video is only supported for Android 8.0 or above.");
        } else if (hVar.i()) {
            this.O = hVar.a().insert(hVar.f(), hVar.b() != null ? new ContentValues(hVar.b()) : new ContentValues());
            if (this.O != null) {
                try {
                    if (Build.VERSION.SDK_INT < 26) {
                        String a10 = androidx.camera.core.internal.utils.e.a(hVar.a(), this.O);
                        y1.f(f3816b0, "Saved Location Path: " + a10);
                        return new MediaMuxer(a10, 0);
                    }
                    this.P = hVar.a().openFileDescriptor(this.O, "rw");
                    return c.a(this.P.getFileDescriptor(), 0);
                } catch (IOException e10) {
                    this.O = null;
                    throw e10;
                }
            } else {
                throw new IOException("Invalid Uri!");
            }
        } else {
            throw new IllegalArgumentException("The OutputFileOptions should assign before recording");
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e0(boolean z10, MediaCodec mediaCodec) {
        if (z10 && mediaCodec != null) {
            mediaCodec.release();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0() {
        this.A = null;
        if (d() != null) {
            r0(f(), c());
            w();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(g gVar, String str, Size size, h hVar, CallbackToFutureAdapter.a aVar) {
        if (!u0(gVar, str, size, hVar)) {
            gVar.b(new i(this.O));
            this.O = null;
        }
        aVar.c(null);
    }

    private void l0() {
        this.f3831w.quitSafely();
        MediaCodec mediaCodec = this.f3834z;
        if (mediaCodec != null) {
            mediaCodec.release();
            this.f3834z = null;
        }
        if (this.H != null) {
            this.H.release();
            this.H = null;
        }
    }

    @UiThread
    private void m0(boolean z10) {
        DeferrableSurface deferrableSurface = this.N;
        if (deferrableSurface != null) {
            MediaCodec mediaCodec = this.f3833y;
            deferrableSurface.c();
            this.N.i().addListener(new s3(z10, mediaCodec), androidx.camera.core.impl.utils.executor.a.e());
            if (z10) {
                this.f3833y = null;
            }
            this.G = null;
            this.N = null;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: n0 */
    public void d0() {
        this.f3829u.quitSafely();
        l0();
        if (this.G != null) {
            m0(true);
        }
    }

    private boolean o0(@NonNull h hVar) {
        boolean z10;
        y1.f(f3816b0, "check Recording Result First Video Key Frame Write: " + this.f3827s.get());
        if (!this.f3827s.get()) {
            y1.f(f3816b0, "The recording result has no key frame.");
            z10 = false;
        } else {
            z10 = true;
        }
        if (hVar.g()) {
            File c10 = hVar.c();
            if (!z10) {
                y1.f(f3816b0, "Delete file.");
                c10.delete();
            }
        } else if (hVar.i() && !z10) {
            y1.f(f3816b0, "Delete file.");
            if (this.O != null) {
                hVar.a().delete(this.O, (String) null, (String[]) null);
            }
        }
        return z10;
    }

    private void p0(Size size, String str) {
        boolean z10 = false;
        try {
            int[] iArr = f3820f0;
            int length = iArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                int i11 = iArr[i10];
                if (CamcorderProfile.hasProfile(Integer.parseInt(str), i11)) {
                    CamcorderProfile camcorderProfile = CamcorderProfile.get(Integer.parseInt(str), i11);
                    if (size.getWidth() == camcorderProfile.videoFrameWidth && size.getHeight() == camcorderProfile.videoFrameHeight) {
                        this.K = camcorderProfile.audioChannels;
                        this.L = camcorderProfile.audioSampleRate;
                        this.M = camcorderProfile.audioBitRate;
                        z10 = true;
                        break;
                    }
                }
                i10++;
            }
        } catch (NumberFormatException unused) {
            y1.f(f3816b0, "The camera Id is not an integer because the camera may be a removable device. Use the default values for the audio related settings.");
        }
        if (!z10) {
            p2 p2Var = (p2) g();
            this.K = p2Var.i0();
            this.L = p2Var.m0();
            this.M = p2Var.g0();
        }
    }

    private boolean v0(int i10) {
        ByteBuffer b02 = b0(this.f3834z, i10);
        b02.position(this.f3826r.offset);
        if (this.D.get()) {
            try {
                MediaCodec.BufferInfo bufferInfo = this.f3826r;
                if (bufferInfo.size <= 0 || bufferInfo.presentationTimeUs <= 0) {
                    y1.f(f3816b0, "mAudioBufferInfo size: " + this.f3826r.size + " presentationTimeUs: " + this.f3826r.presentationTimeUs);
                } else {
                    synchronized (this.f3822n) {
                        if (!this.f3828t.get()) {
                            y1.f(f3816b0, "First audio sample written.");
                            this.f3828t.set(true);
                        }
                        this.C.writeSampleData(this.F, b02, this.f3826r);
                    }
                }
            } catch (Exception e10) {
                y1.c(f3816b0, "audio error:size=" + this.f3826r.size + "/offset=" + this.f3826r.offset + "/timeUs=" + this.f3826r.presentationTimeUs);
                e10.printStackTrace();
            }
        }
        this.f3834z.releaseOutputBuffer(i10, false);
        return (this.f3826r.flags & 4) != 0;
    }

    private boolean w0(int i10) {
        if (i10 < 0) {
            y1.c(f3816b0, "Output buffer should not have negative index: " + i10);
            return false;
        }
        ByteBuffer outputBuffer = this.f3833y.getOutputBuffer(i10);
        if (outputBuffer == null) {
            y1.a(f3816b0, "OutputBuffer was null.");
            return false;
        }
        if (this.D.get()) {
            MediaCodec.BufferInfo bufferInfo = this.f3821m;
            if (bufferInfo.size > 0) {
                outputBuffer.position(bufferInfo.offset);
                MediaCodec.BufferInfo bufferInfo2 = this.f3821m;
                outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                this.f3821m.presentationTimeUs = System.nanoTime() / 1000;
                synchronized (this.f3822n) {
                    if (!this.f3827s.get()) {
                        if ((this.f3821m.flags & 1) != 0) {
                            y1.f(f3816b0, "First video key frame written.");
                            this.f3827s.set(true);
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putInt("request-sync", 0);
                            this.f3833y.setParameters(bundle);
                        }
                    }
                    this.C.writeSampleData(this.E, outputBuffer, this.f3821m);
                }
            } else {
                y1.f(f3816b0, "mVideoBufferInfo.size <= 0, index " + i10);
            }
        }
        this.f3833y.releaseOutputBuffer(i10, false);
        return (this.f3821m.flags & 4) != 0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void A() {
        this.f3829u = new HandlerThread("CameraX-video encoding thread");
        this.f3831w = new HandlerThread("CameraX-audio encoding thread");
        this.f3829u.start();
        this.f3830v = new Handler(this.f3829u.getLooper());
        this.f3831w.start();
        this.f3832x = new Handler(this.f3831w.getLooper());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void D() {
        k0();
        e3.a<Void> aVar = this.A;
        if (aVar != null) {
            aVar.addListener(new t3(this), androidx.camera.core.impl.utils.executor.a.e());
        } else {
            d0();
        }
    }

    @UiThread
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void G() {
        k0();
    }

    /* access modifiers changed from: protected */
    @RequiresPermission("android.permission.RECORD_AUDIO")
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Size H(@NonNull Size size) {
        if (this.G != null) {
            this.f3833y.stop();
            this.f3833y.release();
            this.f3834z.stop();
            this.f3834z.release();
            m0(false);
        }
        try {
            this.f3833y = MediaCodec.createEncoderByType(f3818d0);
            this.f3834z = MediaCodec.createEncoderByType(f3819e0);
            r0(f(), size);
            u();
            return size;
        } catch (IOException e10) {
            throw new IllegalStateException("Unable to create MediaCodec due to: " + e10.getCause());
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f5 A[LOOP:1: B:27:0x0083->B:45:0x00f5, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0009 A[EDGE_INSN: B:66:0x0009->B:61:0x0009 ?: BREAK  , SYNTHETIC] */
    /* renamed from: W */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean i0(androidx.camera.core.VideoCapture.g r20) {
        /*
            r19 = this;
            r1 = r19
            r2 = r20
            r3 = 0
            r4 = 0
            r6 = r3
            r7 = r4
        L_0x0009:
            r9 = 1
            if (r6 != 0) goto L_0x00fc
            boolean r0 = r1.J
            if (r0 == 0) goto L_0x00fc
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f3824p
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x001f
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f3824p
            r0.set(r3)
            r1.J = r3
        L_0x001f:
            android.media.MediaCodec r0 = r1.f3834z
            if (r0 == 0) goto L_0x0009
            android.media.AudioRecord r0 = r1.H
            if (r0 == 0) goto L_0x0009
            android.media.MediaCodec r0 = r1.f3834z     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            r10 = -1
            int r13 = r0.dequeueInputBuffer(r10)     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            if (r13 < 0) goto L_0x0083
            android.media.MediaCodec r0 = r1.f3834z     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            java.nio.ByteBuffer r0 = r1.a0(r0, r13)     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            r0.clear()     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            android.media.AudioRecord r10 = r1.H     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            int r11 = r1.I     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            int r15 = r10.read(r0, r11)     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            if (r15 <= 0) goto L_0x0083
            android.media.MediaCodec r12 = r1.f3834z     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            r14 = 0
            long r10 = java.lang.System.nanoTime()     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            r16 = 1000(0x3e8, double:4.94E-321)
            long r16 = r10 / r16
            boolean r0 = r1.J     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            if (r0 == 0) goto L_0x0056
            r18 = r3
            goto L_0x0059
        L_0x0056:
            r0 = 4
            r18 = r0
        L_0x0059:
            r12.queueInputBuffer(r13, r14, r15, r16, r18)     // Catch:{ CodecException -> 0x0068, IllegalStateException -> 0x005d }
            goto L_0x0083
        L_0x005d:
            r0 = move-exception
            java.lang.String r10 = "VideoCapture"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "audio dequeueInputBuffer IllegalStateException "
            goto L_0x0072
        L_0x0068:
            r0 = move-exception
            java.lang.String r10 = "VideoCapture"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "audio dequeueInputBuffer CodecException "
        L_0x0072:
            r11.append(r12)
            java.lang.String r0 = r0.getMessage()
            r11.append(r0)
            java.lang.String r0 = r11.toString()
            androidx.camera.core.y1.f(r10, r0)
        L_0x0083:
            android.media.MediaCodec r0 = r1.f3834z
            android.media.MediaCodec$BufferInfo r10 = r1.f3826r
            int r0 = r0.dequeueOutputBuffer(r10, r4)
            r10 = -2
            if (r0 == r10) goto L_0x00ca
            r10 = -1
            if (r0 == r10) goto L_0x00f3
            android.media.MediaCodec$BufferInfo r10 = r1.f3826r
            long r10 = r10.presentationTimeUs
            int r10 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r10 <= 0) goto L_0x00a2
            boolean r6 = r1.v0(r0)
            android.media.MediaCodec$BufferInfo r7 = r1.f3826r
            long r7 = r7.presentationTimeUs
            goto L_0x00f3
        L_0x00a2:
            java.lang.String r10 = "VideoCapture"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "Drops frame, current frame's timestamp "
            r11.append(r12)
            android.media.MediaCodec$BufferInfo r12 = r1.f3826r
            long r12 = r12.presentationTimeUs
            r11.append(r12)
            java.lang.String r12 = " is earlier that last frame "
            r11.append(r12)
            r11.append(r7)
            java.lang.String r11 = r11.toString()
            androidx.camera.core.y1.p(r10, r11)
            android.media.MediaCodec r10 = r1.f3834z
            r10.releaseOutputBuffer(r0, r3)
            goto L_0x00f3
        L_0x00ca:
            java.lang.Object r10 = r1.f3822n
            monitor-enter(r10)
            android.media.MediaMuxer r11 = r1.C     // Catch:{ all -> 0x00f9 }
            android.media.MediaCodec r12 = r1.f3834z     // Catch:{ all -> 0x00f9 }
            android.media.MediaFormat r12 = r12.getOutputFormat()     // Catch:{ all -> 0x00f9 }
            int r11 = r11.addTrack(r12)     // Catch:{ all -> 0x00f9 }
            r1.F = r11     // Catch:{ all -> 0x00f9 }
            if (r11 < 0) goto L_0x00f2
            int r11 = r1.E     // Catch:{ all -> 0x00f9 }
            if (r11 < 0) goto L_0x00f2
            java.lang.String r11 = "VideoCapture"
            java.lang.String r12 = "MediaMuxer start on audio encoder thread."
            androidx.camera.core.y1.f(r11, r12)     // Catch:{ all -> 0x00f9 }
            android.media.MediaMuxer r11 = r1.C     // Catch:{ all -> 0x00f9 }
            r11.start()     // Catch:{ all -> 0x00f9 }
            java.util.concurrent.atomic.AtomicBoolean r11 = r1.D     // Catch:{ all -> 0x00f9 }
            r11.set(r9)     // Catch:{ all -> 0x00f9 }
        L_0x00f2:
            monitor-exit(r10)     // Catch:{ all -> 0x00f9 }
        L_0x00f3:
            if (r0 < 0) goto L_0x0009
            if (r6 == 0) goto L_0x0083
            goto L_0x0009
        L_0x00f9:
            r0 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x00f9 }
            throw r0
        L_0x00fc:
            java.lang.String r0 = "VideoCapture"
            java.lang.String r4 = "audioRecorder stop"
            androidx.camera.core.y1.f(r0, r4)     // Catch:{ IllegalStateException -> 0x0109 }
            android.media.AudioRecord r0 = r1.H     // Catch:{ IllegalStateException -> 0x0109 }
            r0.stop()     // Catch:{ IllegalStateException -> 0x0109 }
            goto L_0x010f
        L_0x0109:
            r0 = move-exception
            java.lang.String r4 = "Audio recorder stop failed!"
            r2.a(r9, r4, r0)
        L_0x010f:
            android.media.MediaCodec r0 = r1.f3834z     // Catch:{ IllegalStateException -> 0x0115 }
            r0.stop()     // Catch:{ IllegalStateException -> 0x0115 }
            goto L_0x011b
        L_0x0115:
            r0 = move-exception
            java.lang.String r4 = "Audio encoder stop failed!"
            r2.a(r9, r4, r0)
        L_0x011b:
            java.lang.String r0 = "VideoCapture"
            java.lang.String r2 = "Audio encode thread end"
            androidx.camera.core.y1.f(r0, r2)
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f3823o
            r0.set(r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.VideoCapture.i0(androidx.camera.core.VideoCapture$g):boolean");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2<?> h(boolean z10, @NonNull UseCaseConfigFactory useCaseConfigFactory) {
        Config a10 = useCaseConfigFactory.a(UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE, 1);
        if (z10) {
            a10 = Config.W(a10, f3815a0.b());
        }
        if (a10 == null) {
            return null;
        }
        return q(a10).p();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2.a<?, ?, ?> q(@NonNull Config config) {
        return d.v(config);
    }

    public void q0(int i10) {
        K(i10);
    }

    /* access modifiers changed from: package-private */
    @RequiresPermission("android.permission.RECORD_AUDIO")
    @UiThread
    public void r0(@NonNull String str, @NonNull Size size) {
        VideoEncoderInitStatus videoEncoderInitStatus;
        p2 p2Var = (p2) g();
        this.f3833y.reset();
        this.R = VideoEncoderInitStatus.VIDEO_ENCODER_INIT_STATUS_UNINITIALIZED;
        try {
            this.f3833y.configure(Z(p2Var, size), (Surface) null, (MediaCrypto) null, 1);
            if (this.G != null) {
                m0(false);
            }
            Surface createInputSurface = this.f3833y.createInputSurface();
            this.G = createInputSurface;
            this.B = SessionConfig.b.q(p2Var);
            DeferrableSurface deferrableSurface = this.N;
            if (deferrableSurface != null) {
                deferrableSurface.c();
            }
            g1 g1Var = new g1(this.G, size, i());
            this.N = g1Var;
            e3.a<Void> i10 = g1Var.i();
            Objects.requireNonNull(createInputSurface);
            i10.addListener(new u3(createInputSurface), androidx.camera.core.impl.utils.executor.a.e());
            this.B.i(this.N);
            this.B.g(new a(str, size));
            M(this.B.o());
            this.Q.set(true);
            p0(size, str);
            this.f3834z.reset();
            this.f3834z.configure(Y(), (Surface) null, (MediaCrypto) null, 1);
            if (this.H != null) {
                this.H.release();
            }
            this.H = X(p2Var);
            if (this.H == null) {
                y1.c(f3816b0, "AudioRecord object cannot initialized correctly!");
                this.Q.set(false);
            }
            synchronized (this.f3822n) {
                this.E = -1;
                this.F = -1;
            }
            this.J = false;
        } catch (MediaCodec.CodecException e10) {
            int a10 = b.a(e10);
            String diagnosticInfo = e10.getDiagnosticInfo();
            if (a10 == 1100) {
                y1.f(f3816b0, "CodecException: code: " + a10 + " diagnostic: " + diagnosticInfo);
                videoEncoderInitStatus = VideoEncoderInitStatus.VIDEO_ENCODER_INIT_STATUS_INSUFFICIENT_RESOURCE;
            } else {
                if (a10 == 1101) {
                    y1.f(f3816b0, "CodecException: code: " + a10 + " diagnostic: " + diagnosticInfo);
                    videoEncoderInitStatus = VideoEncoderInitStatus.VIDEO_ENCODER_INIT_STATUS_RESOURCE_RECLAIMED;
                }
                this.S = e10;
            }
            this.R = videoEncoderInitStatus;
            this.S = e10;
        } catch (IllegalArgumentException | IllegalStateException e11) {
            this.R = VideoEncoderInitStatus.VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED;
            this.S = e11;
        }
    }

    @RequiresPermission("android.permission.RECORD_AUDIO")
    /* renamed from: s0 */
    public void f0(@NonNull h hVar, @NonNull Executor executor, @NonNull g gVar) {
        Location location;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.core.impl.utils.executor.a.e().execute(new m3(this, hVar, executor, gVar));
            return;
        }
        y1.f(f3816b0, "startRecording");
        this.f3827s.set(false);
        this.f3828t.set(false);
        j jVar = new j(executor, gVar);
        CameraInternal d10 = d();
        if (d10 == null) {
            jVar.a(5, "Not bound to a Camera [" + this + "]", (Throwable) null);
            return;
        }
        VideoEncoderInitStatus videoEncoderInitStatus = this.R;
        if (videoEncoderInitStatus == VideoEncoderInitStatus.VIDEO_ENCODER_INIT_STATUS_INSUFFICIENT_RESOURCE || videoEncoderInitStatus == VideoEncoderInitStatus.VIDEO_ENCODER_INIT_STATUS_INITIALIZED_FAILED || videoEncoderInitStatus == VideoEncoderInitStatus.VIDEO_ENCODER_INIT_STATUS_RESOURCE_RECLAIMED) {
            jVar.a(1, "Video encoder initialization failed before start recording ", this.S);
        } else if (!this.f3825q.get()) {
            jVar.a(3, "It is still in video recording!", (Throwable) null);
        } else {
            if (this.Q.get()) {
                try {
                    if (this.H.getState() == 1) {
                        this.H.startRecording();
                    }
                } catch (IllegalStateException e10) {
                    y1.f(f3816b0, "AudioRecorder cannot start recording, disable audio." + e10.getMessage());
                    this.Q.set(false);
                    l0();
                }
                if (this.H.getRecordingState() != 3) {
                    y1.f(f3816b0, "AudioRecorder startRecording failed - incorrect state: " + this.H.getRecordingState());
                    this.Q.set(false);
                    l0();
                }
            }
            AtomicReference atomicReference = new AtomicReference();
            this.A = CallbackToFutureAdapter.a(new n3(atomicReference));
            CallbackToFutureAdapter.a aVar = (CallbackToFutureAdapter.a) r.l((CallbackToFutureAdapter.a) atomicReference.get());
            this.A.addListener(new o3(this), androidx.camera.core.impl.utils.executor.a.e());
            try {
                y1.f(f3816b0, "videoEncoder start");
                this.f3833y.start();
                if (this.Q.get()) {
                    y1.f(f3816b0, "audioEncoder start");
                    this.f3834z.start();
                }
                try {
                    synchronized (this.f3822n) {
                        MediaMuxer c02 = c0(hVar);
                        this.C = c02;
                        r.l(c02);
                        this.C.setOrientationHint(k(d10));
                        f e11 = hVar.e();
                        if (!(e11 == null || (location = e11.f3850a) == null)) {
                            this.C.setLocation((float) location.getLatitude(), (float) e11.f3850a.getLongitude());
                        }
                    }
                    this.f3823o.set(false);
                    this.f3824p.set(false);
                    this.f3825q.set(false);
                    this.J = true;
                    this.B.p();
                    this.B.m(this.N);
                    M(this.B.o());
                    y();
                    if (this.Q.get()) {
                        this.f3832x.post(new p3(this, jVar));
                    }
                    this.f3830v.post(new q3(this, jVar, f(), c(), hVar, aVar));
                } catch (IOException e12) {
                    aVar.c(null);
                    jVar.a(2, "MediaMuxer creation failed!", e12);
                }
            } catch (IllegalStateException e13) {
                aVar.c(null);
                jVar.a(1, "Audio/Video encoder start fail", e13);
            }
        }
    }

    /* renamed from: t0 */
    public void k0() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.core.impl.utils.executor.a.e().execute(new r3(this));
            return;
        }
        y1.f(f3816b0, "stopRecording");
        this.B.p();
        this.B.i(this.N);
        M(this.B.o());
        y();
        if (this.J) {
            (this.Q.get() ? this.f3824p : this.f3823o).set(true);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean u0(@NonNull g gVar, @NonNull String str, @NonNull Size size, @NonNull h hVar) {
        boolean z10 = false;
        boolean z11 = false;
        while (!z10 && !z11) {
            if (this.f3823o.get()) {
                this.f3833y.signalEndOfInputStream();
                this.f3823o.set(false);
            }
            int dequeueOutputBuffer = this.f3833y.dequeueOutputBuffer(this.f3821m, 10000);
            if (dequeueOutputBuffer == -2) {
                if (this.D.get()) {
                    gVar.a(1, "Unexpected change in video encoding format.", (Throwable) null);
                    z11 = true;
                }
                synchronized (this.f3822n) {
                    this.E = this.C.addTrack(this.f3833y.getOutputFormat());
                    if ((this.Q.get() && this.F >= 0 && this.E >= 0) || (!this.Q.get() && this.E >= 0)) {
                        y1.f(f3816b0, "MediaMuxer started on video encode thread and audio enabled: " + this.Q);
                        this.C.start();
                        this.D.set(true);
                    }
                }
            } else if (dequeueOutputBuffer != -1) {
                z10 = w0(dequeueOutputBuffer);
            }
        }
        try {
            y1.f(f3816b0, "videoEncoder stop");
            this.f3833y.stop();
        } catch (IllegalStateException e10) {
            gVar.a(1, "Video encoder stop failed!", e10);
            z11 = true;
        }
        try {
            synchronized (this.f3822n) {
                if (this.C != null) {
                    if (this.D.get()) {
                        y1.f(f3816b0, "Muxer already started");
                        this.C.stop();
                    }
                    this.C.release();
                    this.C = null;
                }
            }
            if (!o0(hVar)) {
                gVar.a(6, "The file has no video key frame.", (Throwable) null);
                z11 = true;
            }
        } catch (IllegalStateException e11) {
            y1.f(f3816b0, "muxer stop IllegalStateException: " + System.currentTimeMillis());
            y1.f(f3816b0, "muxer stop exception, mIsFirstVideoKeyFrameWrite: " + this.f3827s.get());
            if (this.f3827s.get()) {
                gVar.a(2, "Muxer stop failed!", e11);
            } else {
                gVar.a(6, "The file has no video key frame.", (Throwable) null);
            }
        }
        if (this.P != null) {
            try {
                this.P.close();
                this.P = null;
            } catch (IOException e12) {
                gVar.a(2, "File descriptor close failed!", e12);
                z11 = true;
            }
        }
        this.D.set(false);
        this.f3825q.set(true);
        this.f3827s.set(false);
        y1.f(f3816b0, "Video encode thread end.");
        return z11;
    }
}
