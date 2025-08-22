package cf;

import com.google.gson.Gson;
import com.tplink.tls.session.c;
import com.tplink.tmp.transport.tls.scp.ScpChannelLayerException;
import com.tplink.tmp.transport.tls.scp.bo.ScpControlParams;
import com.tplink.tmp.transport.tls.scp.bo.ScpControlRequest;
import com.tplink.tmp.transport.tls.scp.bo.ScpControlResponse;
import com.tplink.tmp.transport.tls.scp.bo.ScpControlResult;
import com.tplink.tmp.transport.tls.scp.bo.ScpFileOptionBean;
import com.tplink.tmp.transport.tls.scp.bo.ScpFileStatusBean;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.util.encoders.h;
import rd.b;

public class a {

    /* renamed from: d  reason: collision with root package name */
    private static final Gson f53706d = b.a();

    /* renamed from: e  reason: collision with root package name */
    private static final int f53707e = 10000;

    /* renamed from: f  reason: collision with root package name */
    private static final int f53708f = 100;

    /* renamed from: g  reason: collision with root package name */
    private static final int f53709g = 32;

    /* renamed from: h  reason: collision with root package name */
    private static final int f53710h = 65536;

    /* renamed from: a  reason: collision with root package name */
    private final c f53711a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f53712b = new AtomicInteger(1);

    /* renamed from: c  reason: collision with root package name */
    private final ConcurrentHashMap<Integer, BlockingQueue<b>> f53713c = new ConcurrentHashMap<>();

    public a(c cVar) {
        this.f53711a = cVar;
    }

    private Map<ScpControlRequest<?>, byte[]> a(int i10, File file) throws IOException {
        Throwable th2;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length = file.length();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long j10 = 0;
            while (length > 0) {
                ScpControlRequest scpControlRequest = new ScpControlRequest(i10, (String) null, null, Long.valueOf(j10));
                int min = (int) Math.min(length, 65532 - ((long) ((Math.ceil(((double) f53706d.z(scpControlRequest).getBytes(StandardCharsets.UTF_8).length) / 4.0d) + 1.0d) * 4.0d)));
                byte[] bArr = new byte[min];
                randomAccessFile.read(bArr, 0, min);
                linkedHashMap.put(scpControlRequest, bArr);
                long j11 = (long) min;
                j10 += j11;
                length -= j11;
            }
            randomAccessFile.close();
            return linkedHashMap;
        } catch (Throwable th3) {
            th2.addSuppressed(th3);
        }
        throw th2;
    }

    private int b() {
        return this.f53712b.getAndIncrement() % 10000;
    }

    private ScpControlResponse<ScpControlResult> e(BlockingQueue<b> blockingQueue) throws InterruptedException {
        if (blockingQueue != null) {
            ScpControlResponse<ScpControlResult> c10 = blockingQueue.take().c();
            if (c10 != null) {
                j(c10);
                return c10;
            }
            throw new ScpChannelLayerException(ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_CONTROL_PARSE_FAILED);
        }
        throw new ScpChannelLayerException(ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_CONTROL_PARSE_FAILED);
    }

    private void h(ScpControlRequest<ScpControlParams> scpControlRequest) {
        this.f53713c.putIfAbsent(Integer.valueOf(scpControlRequest.getId()), new LinkedBlockingQueue());
        k(scpControlRequest, (byte[]) null, (Integer) null);
    }

    private int i(int i10) {
        if (i10 == 49) {
            return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_FILE_DAMAGED;
        }
        if (i10 == 50) {
            return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_FILE_CHECKSUM_INVALID;
        }
        switch (i10) {
            case 16:
                return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_CONTROL_PARSE_FAILED;
            case 17:
                return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_CONTROL_PARAMS;
            case 18:
                return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_CONTROL_ID_NOT_EXIST;
            case 19:
                return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_CONTROL_FIELD_INVALID;
            default:
                switch (i10) {
                    case 32:
                        return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_PERMISSION_LACKED;
                    case 33:
                        return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_FILE_NOT_FOUND;
                    case 34:
                        return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_FILE_OCCUPIED;
                    case 35:
                        return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_FILE_SIZE_EXCEEDS;
                    default:
                        return ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_UNAVAILABLE;
                }
        }
    }

    private void j(ScpControlResponse<ScpControlResult> scpControlResponse) {
        if (scpControlResponse.getErrorCode() != 0 && scpControlResponse.getErrorCode() != 48) {
            throw new ScpChannelLayerException(i(scpControlResponse.getErrorCode()), scpControlResponse.getMsg());
        }
    }

    private void k(Object obj, byte[] bArr, Integer num) {
        df.a aVar = new df.a(f53706d.z(obj).getBytes(StandardCharsets.UTF_8), bArr);
        c cVar = this.f53711a;
        if (num == null) {
            cVar.e("SCP", aVar.a());
        } else {
            cVar.d("SCP", aVar.a(), num.intValue());
        }
    }

    public void c(int i10, df.a aVar) {
        b bVar;
        if (aVar.d() == null) {
            bVar = new b((ScpControlRequest<ScpControlParams>) null, (ScpControlResponse) f53706d.o(new String(aVar.b()), new rd.a(ScpControlResponse.class, new Type[]{ScpControlResult.class}, (Type) null)), (byte[]) null, i10);
        } else {
            bVar = new b((ScpControlRequest) f53706d.o(new String(aVar.b()), new rd.a(ScpControlRequest.class, new Type[]{ScpControlParams.class}, (Type) null)), (ScpControlResponse<ScpControlResult>) null, aVar.d(), i10);
        }
        BlockingQueue blockingQueue = this.f53713c.get(Integer.valueOf(bVar.e()));
        if (blockingQueue != null) {
            blockingQueue.offer(bVar);
        }
    }

    public void d(String str, String str2) throws InterruptedException, IOException {
        RandomAccessFile randomAccessFile;
        ScpControlRequest buildControlRead = ScpControlRequest.buildControlRead(b(), new ScpControlParams(str, new ScpFileOptionBean(1, (Long) null, (Integer) null), (ScpFileStatusBean) null));
        h(buildControlRead);
        try {
            randomAccessFile = new RandomAccessFile(str2, "rw");
            BlockingQueue blockingQueue = this.f53713c.get(Integer.valueOf(buildControlRead.getId()));
            ScpFileStatusBean fileStatus = e(blockingQueue).getResult().getFileStatus();
            e0 e0Var = new e0();
            while (true) {
                b bVar = (b) blockingQueue.take();
                if (bVar != null) {
                    ScpControlRequest<ScpControlParams> b10 = bVar.b();
                    if (b10 != null) {
                        if (bVar.a() != null) {
                            long longValue = b10.getDataOffset() == null ? b10.getDataOffset().longValue() : 0;
                            randomAccessFile.write(bVar.a(), (int) longValue, bVar.a().length);
                            e0Var.update(bVar.a(), 0, bVar.a().length);
                            if (fileStatus.getSize() == longValue + ((long) bVar.a().length)) {
                                byte[] bArr = new byte[32];
                                e0Var.doFinal(bArr, 0);
                                ScpControlResponse scpControlResponse = new ScpControlResponse();
                                scpControlResponse.setId(buildControlRead.getId());
                                scpControlResponse.setErrorCode(h.j(bArr).equalsIgnoreCase(fileStatus.getChecksum()) ? 48 : 50);
                                k(scpControlResponse, (byte[]) null, Integer.valueOf(bVar.d()));
                            }
                        }
                    }
                }
            }
            randomAccessFile.close();
            this.f53713c.remove(Integer.valueOf(buildControlRead.getId()));
            return;
        } catch (Throwable th2) {
            this.f53713c.remove(Integer.valueOf(buildControlRead.getId()));
            throw th2;
        }
        throw th;
    }

    public void f() {
        this.f53713c.clear();
    }

    public void g(String str, String str2) throws InterruptedException, IOException {
        File file = new File(str2);
        if (!file.exists() || !file.isFile()) {
            throw new ScpChannelLayerException(ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_FILE_NOT_FOUND);
        }
        ScpControlRequest buildControlWrite = ScpControlRequest.buildControlWrite(b(), new ScpControlParams(str, (ScpFileOptionBean) null, new ScpFileStatusBean(file)));
        h(buildControlWrite);
        try {
            BlockingQueue blockingQueue = this.f53713c.get(Integer.valueOf(buildControlWrite.getId()));
            for (Map.Entry next : a(e(blockingQueue).getId(), file).entrySet()) {
                k(next.getKey(), (byte[]) next.getValue(), (Integer) null);
            }
            while (true) {
                b bVar = (b) blockingQueue.take();
                if (bVar != null) {
                    if (bVar.c() != null) {
                        j(bVar.c());
                        break;
                    }
                } else {
                    break;
                }
            }
        } finally {
            this.f53713c.remove(Integer.valueOf(buildControlWrite.getId()));
        }
    }
}
