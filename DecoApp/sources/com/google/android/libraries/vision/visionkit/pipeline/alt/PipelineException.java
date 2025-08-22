package com.google.android.libraries.vision.visionkit.pipeline.alt;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.UsedByNative;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkq;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw;
import com.google.android.libraries.vision.visionkit.pipeline.e;
import com.google.android.libraries.vision.visionkit.pipeline.u3;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

@UsedByNative("pipeline_jni.cc")
@Keep
public class PipelineException extends Exception {
    private static final String ROOT_CAUSE_DELIMITER = "#vk ";
    private final zbd statusCode;
    private final String statusMessage;
    @Nullable
    private final u3 visionkitStatus;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PipelineException(int r3, @androidx.annotation.NonNull java.lang.String r4) {
        /*
            r2 = this;
            com.google.android.libraries.vision.visionkit.pipeline.alt.zbd[] r0 = com.google.android.libraries.vision.visionkit.pipeline.alt.zbd.values()
            r0 = r0[r3]
            java.lang.String r0 = r0.zba()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            r2.<init>(r0)
            com.google.android.libraries.vision.visionkit.pipeline.alt.zbd[] r0 = com.google.android.libraries.vision.visionkit.pipeline.alt.zbd.values()
            r3 = r0[r3]
            r2.statusCode = r3
            r2.statusMessage = r4
            r3 = 0
            r2.visionkitStatus = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.vision.visionkit.pipeline.alt.PipelineException.<init>(int, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private PipelineException(com.google.android.libraries.vision.visionkit.pipeline.u3 r4) {
        /*
            r3 = this;
            com.google.android.libraries.vision.visionkit.pipeline.alt.zbd[] r0 = com.google.android.libraries.vision.visionkit.pipeline.alt.zbd.values()
            int r1 = r4.a()
            r0 = r0[r1]
            java.lang.String r0 = r0.zba()
            java.lang.String r1 = r4.d()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = ": "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            r3.<init>(r0)
            com.google.android.libraries.vision.visionkit.pipeline.alt.zbd[] r0 = com.google.android.libraries.vision.visionkit.pipeline.alt.zbd.values()
            int r1 = r4.a()
            r0 = r0[r1]
            r3.statusCode = r0
            java.lang.String r0 = r4.d()
            r3.statusMessage = r0
            r3.visionkitStatus = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.vision.visionkit.pipeline.alt.PipelineException.<init>(com.google.android.libraries.vision.visionkit.pipeline.u3):void");
    }

    @UsedByNative("pipeline_jni.cc")
    @Keep
    PipelineException(byte[] bArr) throws zbuw {
        this(u3.c(bArr, zbtu.zba()));
    }

    @NonNull
    public List<e> getComponentStatuses() {
        u3 u3Var = this.visionkitStatus;
        return u3Var != null ? u3Var.zbf() : zbkz.zbh();
    }

    public zbkk<String> getRootCauseMessage() {
        Object obj;
        Object next;
        if (!this.statusMessage.contains(ROOT_CAUSE_DELIMITER)) {
            return zbkk.zbd();
        }
        List zbc = zbkq.zbb(ROOT_CAUSE_DELIMITER).zbc(this.statusMessage);
        if (!(zbc instanceof List)) {
            Iterator it2 = zbc.iterator();
            do {
                next = it2.next();
            } while (it2.hasNext());
            obj = next;
        } else if (!zbc.isEmpty()) {
            obj = zbc.get(zbc.size() - 1);
        } else {
            throw new NoSuchElementException();
        }
        return zbkk.zbe((String) obj);
    }

    public zbd getStatusCode() {
        return this.statusCode;
    }

    @NonNull
    public String getStatusMessage() {
        return this.statusMessage;
    }
}
