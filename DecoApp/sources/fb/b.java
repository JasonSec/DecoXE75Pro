package fb;

import com.tplink.base.lib.model.SpeedTestError;
import com.tplink.base.lib.model.UploadStorageType;
import eb.c;
import fr.bmartel.protocol.http.states.HttpStates;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static SecureRandom f47097a = new SecureRandom();

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReference<byte[]> f47098b = new AtomicReference<>();

    public static void a(boolean z10, List<eb.b> list, jl.b bVar) {
        if (bVar.n() <= 0 && !z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                list.get(i10).b(SpeedTestError.INVALID_HTTP_RESPONSE, "Error content length is inconsistent");
            }
        }
    }

    public static void b(boolean z10, List<eb.b> list, HttpStates httpStates) {
        if (httpStates != HttpStates.HTTP_FRAME_OK && !z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                list.get(i10).b(SpeedTestError.INVALID_HTTP_RESPONSE, "Error occurred while parsing http frame");
            }
        }
    }

    public static void c(boolean z10, List<eb.b> list, HttpStates httpStates) {
        if (httpStates != HttpStates.HTTP_FRAME_OK && !z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                list.get(i10).b(SpeedTestError.INVALID_HTTP_RESPONSE, "Error occurred while parsing http headers");
            }
        }
    }

    public static void d() {
        f47098b.set((Object) null);
    }

    public static void e(c cVar, boolean z10, List<eb.b> list, SpeedTestError speedTestError, String str) {
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                list.get(i10).b(speedTestError, str);
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            list.get(i10).a(cVar.o());
            i10++;
        }
    }

    public static void f(c cVar, boolean z10, List<eb.b> list, String str) {
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                list.get(i10).b(SpeedTestError.CONNECTION_ERROR, str);
                i10++;
            }
            return;
        }
        while (i10 < list.size()) {
            list.get(i10).a(cVar.o());
            i10++;
        }
    }

    public static void g(boolean z10, List<eb.b> list, String str) {
        if (!z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                list.get(i10).b(SpeedTestError.SOCKET_TIMEOUT, str);
            }
        }
    }

    public static String h() {
        return new BigInteger(130, f47097a).toString(32);
    }

    public static byte[] i(UploadStorageType uploadStorageType, byte[] bArr, RandomAccessFile randomAccessFile, int i10, int i11) throws IOException {
        if (uploadStorageType == UploadStorageType.RAM_STORAGE) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
        AtomicReference<byte[]> atomicReference = f47098b;
        byte[] bArr2 = atomicReference.get();
        if (bArr2 == null || bArr2.length != i11) {
            bArr2 = new byte[i11];
            atomicReference.set(bArr2);
        }
        byte[] bArr3 = bArr2;
        randomAccessFile.seek((long) i10);
        randomAccessFile.read(bArr3);
        return bArr3;
    }
}
