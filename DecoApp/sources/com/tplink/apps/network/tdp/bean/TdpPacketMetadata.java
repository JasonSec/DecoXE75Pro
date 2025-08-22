package com.tplink.apps.network.tdp.bean;

import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.tdp.codec.b;
import com.tplink.tdp.codec.c;
import com.tplink.tdp.codec.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import pe.g;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\r\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0014\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0005\u001a\u00020\u0004H$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0015\u0010\u000ej\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata;", "", "", "ip", "", "broadcast", "Lpe/g;", "buildConfig", "Lcom/tplink/tdp/codec/c;", "buildPayloadCodec", "", "version", "B", "getVersion", "()B", "", "operationCode", "S", "getOperationCode", "()S", "result", "getResult", "<init>", "(Ljava/lang/String;IBSB)V", "MESH_CONFIG", "IOT_CONFIG", "ISP_CONFIG", "ARCHER_CONFIG", "tmp_release"}, k = 1, mv = {1, 7, 1})
public enum TdpPacketMetadata {
    ;
    
    private final short operationCode;
    private final byte result;
    private final byte version;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0001\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata$ARCHER_CONFIG;", "Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata;", "", "broadcast", "Lcom/tplink/tdp/codec/c;", "buildPayloadCodec", "tmp_release"}, k = 1, mv = {1, 7, 1})
    static final class ARCHER_CONFIG extends TdpPacketMetadata {
        ARCHER_CONFIG(String str, int i10) {
            super(str, i10, (byte) 1, 2, (byte) 0, (u) null);
        }

        /* access modifiers changed from: protected */
        @NotNull
        public c<?> buildPayloadCodec(boolean z10) {
            return new e(TDPArcherDevice.class, (String) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0001\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata$IOT_CONFIG;", "Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata;", "", "broadcast", "Lcom/tplink/tdp/codec/c;", "buildPayloadCodec", "tmp_release"}, k = 1, mv = {1, 7, 1})
    static final class IOT_CONFIG extends TdpPacketMetadata {
        IOT_CONFIG(String str, int i10) {
            super(str, i10, (byte) 0, 0, (byte) 0, 7, (u) null);
        }

        /* access modifiers changed from: protected */
        @NotNull
        public c<?> buildPayloadCodec(boolean z10) {
            return new a(TDPIoTDevice.class, (String) null, z10, TDPNetworkService.f44820a);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0001\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata$ISP_CONFIG;", "Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata;", "", "broadcast", "Lcom/tplink/tdp/codec/c;", "buildPayloadCodec", "tmp_release"}, k = 1, mv = {1, 7, 1})
    static final class ISP_CONFIG extends TdpPacketMetadata {
        ISP_CONFIG(String str, int i10) {
            super(str, i10, (byte) 1, 2, (byte) 0, (u) null);
        }

        /* access modifiers changed from: protected */
        @NotNull
        public c<?> buildPayloadCodec(boolean z10) {
            return new e(TDPIspDevice.class, (String) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0001\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata$MESH_CONFIG;", "Lcom/tplink/apps/network/tdp/bean/TdpPacketMetadata;", "", "broadcast", "Lcom/tplink/tdp/codec/c;", "buildPayloadCodec", "tmp_release"}, k = 1, mv = {1, 7, 1})
    static final class MESH_CONFIG extends TdpPacketMetadata {
        MESH_CONFIG(String str, int i10) {
            super(str, i10, (byte) 0, 0, (byte) 0, 7, (u) null);
        }

        /* access modifiers changed from: protected */
        @NotNull
        public c<?> buildPayloadCodec(boolean z10) {
            return new b(TDPMeshDevice.class, (String) null);
        }
    }

    private TdpPacketMetadata(byte b10, short s10, byte b11) {
        this.version = b10;
        this.operationCode = s10;
        this.result = b11;
    }

    @NotNull
    public final g<?> buildConfig(@NotNull String str, boolean z10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return new g(this.version, this.operationCode, this.result, str, buildPayloadCodec(z10));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract c<?> buildPayloadCodec(boolean z10);

    public final short getOperationCode() {
        return this.operationCode;
    }

    public final byte getResult() {
        return this.result;
    }

    public final byte getVersion() {
        return this.version;
    }
}
