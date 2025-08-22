package com.google.android.icing;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.icing.proto.PersistType;
import com.google.android.icing.proto.ScoringSpecProto;
import com.google.android.icing.proto.StatusProto;
import com.google.android.icing.proto.UsageReport;
import com.google.android.icing.proto.a;
import com.google.android.icing.proto.b0;
import com.google.android.icing.proto.b2;
import com.google.android.icing.proto.c;
import com.google.android.icing.proto.d0;
import com.google.android.icing.proto.d2;
import com.google.android.icing.proto.f0;
import com.google.android.icing.proto.f2;
import com.google.android.icing.proto.g;
import com.google.android.icing.proto.g1;
import com.google.android.icing.proto.h0;
import com.google.android.icing.proto.i;
import com.google.android.icing.proto.k1;
import com.google.android.icing.proto.m0;
import com.google.android.icing.proto.n1;
import com.google.android.icing.proto.o;
import com.google.android.icing.proto.p1;
import com.google.android.icing.proto.q2;
import com.google.android.icing.proto.s1;
import com.google.android.icing.proto.t0;
import com.google.android.icing.proto.v;
import com.google.android.icing.proto.x;
import com.google.android.icing.proto.y0;
import com.google.android.icing.proto.z;
import com.google.android.icing.protobuf.InvalidProtocolBufferException;
import com.google.android.icing.protobuf.o0;
import java.io.Closeable;

public class IcingSearchEngine implements Closeable {

    /* renamed from: b  reason: collision with root package name */
    private static final String f15496b = "IcingSearchEngine";

    /* renamed from: c  reason: collision with root package name */
    private static final o0 f15497c = o0.d();

    /* renamed from: a  reason: collision with root package name */
    private boolean f15498a = false;
    private long nativePointer;

    static {
        System.loadLibrary("icing");
    }

    public IcingSearchEngine(@NonNull h0 h0Var) {
        long nativeCreate = nativeCreate(h0Var.r());
        this.nativePointer = nativeCreate;
        if (nativeCreate == 0) {
            Log.e(f15496b, "Failed to create IcingSearchEngine.");
            throw new IllegalStateException("Failed to create IcingSearchEngine.");
        }
    }

    private void O() {
        if (this.f15498a) {
            throw new IllegalStateException("Trying to use a closed IcingSearchEngine instance.");
        }
    }

    private static native long nativeCreate(byte[] bArr);

    private static native byte[] nativeDelete(IcingSearchEngine icingSearchEngine, String str, String str2);

    private static native byte[] nativeDeleteByNamespace(IcingSearchEngine icingSearchEngine, String str);

    private static native byte[] nativeDeleteByQuery(IcingSearchEngine icingSearchEngine, byte[] bArr);

    private static native byte[] nativeDeleteBySchemaType(IcingSearchEngine icingSearchEngine, String str);

    private static native void nativeDestroy(IcingSearchEngine icingSearchEngine);

    private static native byte[] nativeGet(IcingSearchEngine icingSearchEngine, String str, String str2, byte[] bArr);

    private static native byte[] nativeGetAllNamespaces(IcingSearchEngine icingSearchEngine);

    private static native byte[] nativeGetNextPage(IcingSearchEngine icingSearchEngine, long j10);

    private static native byte[] nativeGetOptimizeInfo(IcingSearchEngine icingSearchEngine);

    private static native byte[] nativeGetSchema(IcingSearchEngine icingSearchEngine);

    private static native byte[] nativeGetSchemaType(IcingSearchEngine icingSearchEngine, String str);

    private static native byte[] nativeGetStorageInfo(IcingSearchEngine icingSearchEngine);

    private static native byte[] nativeInitialize(IcingSearchEngine icingSearchEngine);

    private static native void nativeInvalidateNextPageToken(IcingSearchEngine icingSearchEngine, long j10);

    private static native byte[] nativeOptimize(IcingSearchEngine icingSearchEngine);

    private static native byte[] nativePersistToDisk(IcingSearchEngine icingSearchEngine, int i10);

    private static native byte[] nativePut(IcingSearchEngine icingSearchEngine, byte[] bArr);

    private static native byte[] nativeReportUsage(IcingSearchEngine icingSearchEngine, byte[] bArr);

    private static native byte[] nativeReset(IcingSearchEngine icingSearchEngine);

    private static native byte[] nativeSearch(IcingSearchEngine icingSearchEngine, byte[] bArr, byte[] bArr2, byte[] bArr3);

    private static native byte[] nativeSetSchema(IcingSearchEngine icingSearchEngine, byte[] bArr, boolean z10);

    @NonNull
    public t0 A() {
        O();
        byte[] nativeOptimize = nativeOptimize(this);
        if (nativeOptimize == null) {
            Log.e(f15496b, "Received null OptimizeResultProto from native.");
        } else {
            try {
                return t0.W9(nativeOptimize, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing OptimizeResultProto.", e10);
            }
        }
        return (t0) t0.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public y0 B(@NonNull PersistType.Code code) {
        O();
        byte[] nativePersistToDisk = nativePersistToDisk(this, code.getNumber());
        if (nativePersistToDisk == null) {
            Log.e(f15496b, "Received null PersistToDiskResultProto from native.");
        } else {
            try {
                return y0.Q9(nativePersistToDisk, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing PersistToDiskResultProto.", e10);
            }
        }
        return (y0) y0.D9().e9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public g1 C(@NonNull o oVar) {
        O();
        byte[] nativePut = nativePut(this, oVar.r());
        if (nativePut == null) {
            Log.e(f15496b, "Received null PutResultProto from native.");
        } else {
            try {
                return g1.W9(nativePut, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing PutResultProto.", e10);
            }
        }
        return (g1) g1.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public k1 D(@NonNull UsageReport usageReport) {
        O();
        byte[] nativeReportUsage = nativeReportUsage(this, usageReport.r());
        if (nativeReportUsage == null) {
            Log.e(f15496b, "Received null ReportUsageResultProto from native.");
        } else {
            try {
                return k1.Q9(nativeReportUsage, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing ReportUsageResultProto.", e10);
            }
        }
        return (k1) k1.D9().e9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public n1 F() {
        O();
        byte[] nativeReset = nativeReset(this);
        if (nativeReset == null) {
            Log.e(f15496b, "Received null ResetResultProto from native.");
        } else {
            try {
                return n1.Q9(nativeReset, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing ResetResultProto.", e10);
            }
        }
        return (n1) n1.D9().e9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public b2 I(@NonNull d2 d2Var, @NonNull ScoringSpecProto scoringSpecProto, @NonNull p1 p1Var) {
        O();
        byte[] nativeSearch = nativeSearch(this, d2Var.r(), scoringSpecProto.r(), p1Var.r());
        if (nativeSearch == null) {
            Log.e(f15496b, "Received null SearchResultProto from native.");
        } else {
            try {
                return b2.xa(nativeSearch, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing SearchResultProto.", e10);
            }
        }
        return (b2) b2.ka().x9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public f2 M(@NonNull s1 s1Var) {
        return N(s1Var, false);
    }

    @NonNull
    public f2 N(@NonNull s1 s1Var, boolean z10) {
        O();
        byte[] nativeSetSchema = nativeSetSchema(this, s1Var.r(), z10);
        if (nativeSetSchema == null) {
            Log.e(f15496b, "Received null SetSchemaResultProto from native.");
        } else {
            try {
                return f2.Ra(nativeSetSchema, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing SetSchemaResultProto.", e10);
            }
        }
        return (f2) f2.Ea().F9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public i a(@NonNull String str, @NonNull String str2) {
        O();
        byte[] nativeDelete = nativeDelete(this, str, str2);
        if (nativeDelete == null) {
            Log.e(f15496b, "Received null DeleteResultProto from native.");
        } else {
            try {
                return i.W9(nativeDelete, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing DeleteResultProto.", e10);
            }
        }
        return (i) i.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public a c(@NonNull String str) {
        O();
        byte[] nativeDeleteByNamespace = nativeDeleteByNamespace(this, str);
        if (nativeDeleteByNamespace == null) {
            Log.e(f15496b, "Received null DeleteByNamespaceResultProto from native.");
        } else {
            try {
                return a.W9(nativeDeleteByNamespace, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing DeleteByNamespaceResultProto.", e10);
            }
        }
        return (a) a.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    public void close() {
        if (!this.f15498a) {
            if (this.nativePointer != 0) {
                nativeDestroy(this);
            }
            this.nativePointer = 0;
            this.f15498a = true;
        }
    }

    @NonNull
    public c e(@NonNull d2 d2Var) {
        O();
        byte[] nativeDeleteByQuery = nativeDeleteByQuery(this, d2Var.r());
        if (nativeDeleteByQuery == null) {
            Log.e(f15496b, "Received null DeleteResultProto from native.");
        } else {
            try {
                return c.W9(nativeDeleteByQuery, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing DeleteResultProto.", e10);
            }
        }
        return (c) c.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    @NonNull
    public g g(@NonNull String str) {
        O();
        byte[] nativeDeleteBySchemaType = nativeDeleteBySchemaType(this, str);
        if (nativeDeleteBySchemaType == null) {
            Log.e(f15496b, "Received null DeleteBySchemaTypeResultProto from native.");
        } else {
            try {
                return g.W9(nativeDeleteBySchemaType, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing DeleteBySchemaTypeResultProto.", e10);
            }
        }
        return (g) g.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public z h(@NonNull String str, @NonNull String str2, @NonNull b0 b0Var) {
        O();
        byte[] nativeGet = nativeGet(this, str, str2, b0Var.r());
        if (nativeGet == null) {
            Log.e(f15496b, "Received null GetResultProto from native.");
        } else {
            try {
                return z.W9(nativeGet, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing GetResultProto.", e10);
            }
        }
        return (z) z.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public v j() {
        O();
        byte[] nativeGetAllNamespaces = nativeGetAllNamespaces(this);
        if (nativeGetAllNamespaces == null) {
            Log.e(f15496b, "Received null GetAllNamespacesResultProto from native.");
        } else {
            try {
                return v.aa(nativeGetAllNamespaces, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing GetAllNamespacesResultProto.", e10);
            }
        }
        return (v) v.N9().j9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public b2 l(long j10) {
        O();
        byte[] nativeGetNextPage = nativeGetNextPage(this, j10);
        if (nativeGetNextPage == null) {
            Log.e(f15496b, "Received null SearchResultProto from native.");
        } else {
            try {
                return b2.xa(nativeGetNextPage, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing SearchResultProto.", e10);
            }
        }
        return (b2) b2.ka().x9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public x m() {
        O();
        byte[] nativeGetOptimizeInfo = nativeGetOptimizeInfo(this);
        if (nativeGetOptimizeInfo == null) {
            Log.e(f15496b, "Received null GetOptimizeInfoResultProto from native.");
        } else {
            try {
                return x.Z9(nativeGetOptimizeInfo, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing GetOptimizeInfoResultProto.", e10);
            }
        }
        return (x) x.M9().j9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public d0 q() {
        O();
        byte[] nativeGetSchema = nativeGetSchema(this);
        if (nativeGetSchema == null) {
            Log.e(f15496b, "Received null GetSchemaResultProto from native.");
        } else {
            try {
                return d0.W9(nativeGetSchema, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing GetSchemaResultProto.", e10);
            }
        }
        return (d0) d0.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public f0 r(@NonNull String str) {
        O();
        byte[] nativeGetSchemaType = nativeGetSchemaType(this, str);
        if (nativeGetSchemaType == null) {
            Log.e(f15496b, "Received null GetSchemaTypeResultProto from native.");
        } else {
            try {
                return f0.W9(nativeGetSchemaType, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing GetSchemaTypeResultProto.", e10);
            }
        }
        return (f0) f0.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public q2 x() {
        O();
        byte[] nativeGetStorageInfo = nativeGetStorageInfo(this);
        if (nativeGetStorageInfo == null) {
            Log.e(f15496b, "Received null StorageInfoResultProto from native.");
        } else {
            try {
                return q2.W9(nativeGetStorageInfo, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing GetOptimizeInfoResultProto.", e10);
            }
        }
        return (q2) q2.J9().g9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public m0 y() {
        O();
        byte[] nativeInitialize = nativeInitialize(this);
        if (nativeInitialize == null) {
            Log.e(f15496b, "Received null InitializeResult from native.");
        } else {
            try {
                return m0.W9(nativeInitialize, f15497c);
            } catch (InvalidProtocolBufferException e10) {
                Log.e(f15496b, "Error parsing InitializeResultProto.", e10);
            }
        }
        return (m0) m0.J9().i9(StatusProto.E9().e9(StatusProto.Code.INTERNAL)).c();
    }

    @NonNull
    public void z(long j10) {
        O();
        nativeInvalidateNextPageToken(this, j10);
    }
}
