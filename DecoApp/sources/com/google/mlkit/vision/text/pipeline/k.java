package com.google.mlkit.vision.text.pipeline;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbaca;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbb;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbbe;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiv;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbiy;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkw;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zble;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbog;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboi;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbok;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboq;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpd;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbph;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpi;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbpm;
import com.google.android.libraries.vision.visionkit.pipeline.AndroidAssetUtil;
import com.google.android.libraries.vision.visionkit.pipeline.a2;
import com.google.android.libraries.vision.visionkit.pipeline.alt.PipelineException;
import com.google.android.libraries.vision.visionkit.pipeline.b1;
import com.google.android.libraries.vision.visionkit.pipeline.d1;
import com.google.android.libraries.vision.visionkit.pipeline.e4;
import com.google.android.libraries.vision.visionkit.pipeline.g0;
import com.google.android.libraries.vision.visionkit.pipeline.g4;
import com.google.android.libraries.vision.visionkit.pipeline.n2;
import com.google.android.libraries.vision.visionkit.pipeline.q2;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.internal.d;
import com.google.mlkit.vision.common.internal.e;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@WorkerThread
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final Context f26808a;

    /* renamed from: b  reason: collision with root package name */
    private final b f26809b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    j f26810c;

    /* renamed from: d  reason: collision with root package name */
    boolean f26811d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f26812e = true;

    private k(Context context, b bVar) {
        this.f26808a = context;
        this.f26809b = bVar;
    }

    public static k a(Context context, b bVar) {
        return new k(context, bVar);
    }

    public final p b(IObjectWrapper iObjectWrapper, zbnz zbnz, boolean z10) {
        q c10;
        zbkk zbkk;
        zbkw zbkw;
        zbkw zbkw2;
        zbkw zbkw3;
        j jVar;
        g0 a10;
        zbnz zbnz2 = zbnz;
        q c11 = c();
        if (!c11.e()) {
            return p.e(c11);
        }
        try {
            int i10 = 3;
            int i11 = 1;
            if (zbnz.zbb() == -1) {
                Bitmap bitmap = (Bitmap) Preconditions.checkNotNull((Bitmap) ObjectWrapper.unwrap(iObjectWrapper));
                if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                    String valueOf = String.valueOf(bitmap.getConfig());
                    Log.d("PipelineManager", "Input bitmap is not ARGB_8888 config. Converting it to ARGB_8888 from " + valueOf);
                    bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
                }
                zbkk = ((j) Preconditions.checkNotNull(this.f26810c)).g(SystemClock.elapsedRealtime() * 1000, bitmap, l.b(zbnz.zbc()));
            } else if (zbnz.zbb() == 35) {
                Image.Plane[] planes = ((Image) Preconditions.checkNotNull(ObjectWrapper.unwrap(iObjectWrapper))).getPlanes();
                zbkk = ((j) Preconditions.checkNotNull(this.f26810c)).h(SystemClock.elapsedRealtime() * 1000, ((Image.Plane) Preconditions.checkNotNull(planes[0])).getBuffer(), ((Image.Plane) Preconditions.checkNotNull(planes[1])).getBuffer(), ((Image.Plane) Preconditions.checkNotNull(planes[2])).getBuffer(), zbnz.zbd(), zbnz.zba(), ((Image.Plane) Preconditions.checkNotNull(planes[0])).getRowStride(), ((Image.Plane) Preconditions.checkNotNull(planes[1])).getRowStride(), ((Image.Plane) Preconditions.checkNotNull(planes[1])).getPixelStride(), l.b(zbnz.zbc()));
            } else {
                if (zbnz.zbb() == 17) {
                    ByteBuffer a11 = d.a((ByteBuffer) Preconditions.checkNotNull((ByteBuffer) ObjectWrapper.unwrap(iObjectWrapper)));
                    jVar = (j) Preconditions.checkNotNull(this.f26810c);
                    a10 = l.a(a11, zbnz2);
                } else if (zbnz.zbb() == 842094169) {
                    ByteBuffer l10 = d.l((ByteBuffer) Preconditions.checkNotNull(ObjectWrapper.unwrap(iObjectWrapper)), true);
                    jVar = (j) Preconditions.checkNotNull(this.f26810c);
                    a10 = l.a(l10, zbnz2);
                } else {
                    int zbb = zbnz.zbb();
                    throw new MlKitException("Unsupported image format: " + zbb, 3);
                }
                zbkk = jVar.c(a10);
            }
            if (!zbkk.zbc()) {
                c10 = q.c(3, new RemoteException("VisionKit pipeline returns empty result."));
                return p.e(c10);
            }
            Object zba = zbkk.zba();
            Matrix e10 = e.b().e(zbnz.zbd(), zbnz.zba(), zbnz.zbc());
            boolean z11 = this.f26812e;
            q d10 = q.d();
            List<zbaca> zbg = ((a2) zba).zbe().zbg();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            for (zbaca zbaca : zbg) {
                if (zbaca.zbI() == 6) {
                    zbpd b10 = h.b(zbaca.zbg());
                    List c12 = h.c(b10);
                    zboq zboq = new zboq(zbaca.zbH(), h.a(c12, e10), c12, zbaca.zbc(), b10.zba());
                    Integer valueOf2 = Integer.valueOf(zbaca.zbe());
                    if (hashMap2.containsKey(valueOf2)) {
                        zbkw3 = (zbkw) hashMap2.get(valueOf2);
                    } else {
                        zbkw zbkw4 = new zbkw();
                        hashMap2.put(valueOf2, zbkw4);
                        zbkw3 = zbkw4;
                    }
                    ((zbkw) Preconditions.checkNotNull(zbkw3)).zba(zboq);
                }
            }
            int i12 = 0;
            while (i12 < zbg.size()) {
                zbaca zbaca2 = (zbaca) zbg.get(i12);
                if (zbaca2.zbI() == i11) {
                    zbpd b11 = h.b(zbaca2.zbg());
                    List c13 = h.c(b11);
                    Integer valueOf3 = Integer.valueOf(i12);
                    zboi zboi = new zboi(zbaca2.zbH(), h.a(c13, e10), c13, i.a(zbaca2.zbh().zbf()), zbaca2.zbc(), b11.zba(), (List) Preconditions.checkNotNull(hashMap2.containsKey(valueOf3) ? ((zbkw) Preconditions.checkNotNull((zbkw) hashMap2.get(valueOf3))).zbb() : zbkz.zbh()));
                    Integer valueOf4 = Integer.valueOf(zbaca2.zbe());
                    if (hashMap.containsKey(valueOf4)) {
                        zbkw2 = (zbkw) hashMap.get(valueOf4);
                    } else {
                        zbkw zbkw5 = new zbkw();
                        hashMap.put(valueOf4, zbkw5);
                        zbkw2 = zbkw5;
                    }
                    ((zbkw) Preconditions.checkNotNull(zbkw2)).zba(zboi);
                }
                i12++;
                i11 = 1;
            }
            int i13 = 0;
            while (i13 < zbg.size()) {
                zbaca zbaca3 = (zbaca) zbg.get(i13);
                if (zbaca3.zbI() == i10) {
                    zbpd b12 = h.b(zbaca3.zbg());
                    List c14 = h.c(b12);
                    Integer valueOf5 = Integer.valueOf(i13);
                    zbok zbok = r12;
                    zbok zbok2 = new zbok(zbaca3.zbH(), h.a(c14, e10), c14, i.a(zbaca3.zbh().zbf()), (List) Preconditions.checkNotNull(hashMap.containsKey(valueOf5) ? ((zbkw) Preconditions.checkNotNull((zbkw) hashMap.get(valueOf5))).zbb() : zbkz.zbh()), zbaca3.zbc(), b12.zba());
                    Integer valueOf6 = Integer.valueOf(zbaca3.zbe());
                    if (hashMap3.containsKey(valueOf6)) {
                        zbkw = (zbkw) hashMap3.get(valueOf6);
                    } else {
                        zbkw zbkw6 = new zbkw();
                        hashMap3.put(Integer.valueOf(zbaca3.zbe()), zbkw6);
                        zbkw = zbkw6;
                    }
                    ((zbkw) Preconditions.checkNotNull(zbkw)).zba(zbok);
                }
                i13++;
                i10 = 3;
            }
            zbkw zbkw7 = new zbkw();
            for (int i14 = 0; i14 < zbg.size(); i14++) {
                zbaca zbaca4 = (zbaca) zbg.get(i14);
                if (zbaca4.zbI() == 4) {
                    List c15 = h.c(h.b(zbaca4.zbg()));
                    zbkz zbh = zbkz.zbh();
                    Integer valueOf7 = Integer.valueOf(i14);
                    if (hashMap3.containsKey(valueOf7)) {
                        zbh = ((zbkw) Preconditions.checkNotNull((zbkw) hashMap3.get(valueOf7))).zbb();
                        hashMap3.remove(valueOf7);
                    }
                    zbkw7.zba(new zbog(o.f26815a.zbb(zble.zba(zbh, m.f26813a)), h.a(c15, e10), c15, i.a(zbaca4.zbh().zbf()), (List) Preconditions.checkNotNull(zbh)));
                }
            }
            Iterator it2 = hashMap3.values().iterator();
            while (it2.hasNext()) {
                zbkz zbb2 = ((zbkw) it2.next()).zbb();
                int size = zbb2.size();
                int i15 = 0;
                while (i15 < size) {
                    zbok zbok3 = (zbok) zbb2.get(i15);
                    Iterator it3 = it2;
                    zbog zbog = r10;
                    zbog zbog2 = new zbog(zbok3.zbc(), zbok3.zba(), zbok3.zbd(), zbok3.zbb(), zbkz.zbi(zbok3));
                    zbkw7.zba(zbog);
                    i15++;
                    it2 = it3;
                }
            }
            zbkz zbb3 = zbkw7.zbb();
            c cVar = new c(d10, new zbom(o.f26815a.zbb(zble.zba(zbb3, n.f26814a)), zbb3), zbkz.zbh(), z11);
            this.f26812e = false;
            return cVar;
        } catch (MlKitException e11) {
            c10 = q.c(2, new RemoteException("Failed to process input image.".concat(String.valueOf(e11.getMessage()))));
        }
    }

    public final q c() {
        if (this.f26811d) {
            return q.d();
        }
        if (this.f26810c == null) {
            if (!AndroidAssetUtil.a(this.f26808a)) {
                Log.d("PipelineManager", "Failed to initiate native asset manager.");
            }
            b bVar = this.f26809b;
            String b10 = bVar.b();
            String d10 = bVar.d();
            String c10 = bVar.c();
            b1 b11 = d1.b();
            n2 a10 = q2.a();
            zbbb zba = zbbe.zba();
            zba.zbd(d10);
            zba.zba(b10);
            zba.zbe(true);
            zba.zbb(true);
            if (!c10.isEmpty()) {
                zbph zba2 = zbpi.zba();
                zbpk zba3 = zbpm.zba();
                zba3.zba(c10);
                zba2.zba(zba3);
                zba.zbc(zba2);
            }
            a10.b(zba);
            zbiv zba4 = zbiy.zba();
            zba4.zba("PassThroughCoarseClassifier");
            a10.a(zba4);
            b11.a(a10);
            e4 a11 = g4.a();
            a11.a(2);
            b11.b(a11);
            this.f26810c = new j((d1) b11.zbk(), this.f26809b.b(), "mlkit_google_ocr_pipeline");
        }
        try {
            ((j) Preconditions.checkNotNull(this.f26810c)).e();
            this.f26811d = true;
            return q.d();
        } catch (PipelineException e10) {
            return q.c(1, new RemoteException("Failed to initialize detector. ".concat((String) e10.getRootCauseMessage().zbb(""))));
        }
    }

    public final void d() {
        j jVar = this.f26810c;
        if (jVar != null) {
            if (this.f26811d) {
                jVar.f();
            }
            this.f26810c.d();
            this.f26810c = null;
        }
        this.f26811d = false;
        this.f26812e = true;
    }
}
