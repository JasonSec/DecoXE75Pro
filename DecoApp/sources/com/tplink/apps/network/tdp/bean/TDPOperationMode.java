package com.tplink.apps.network.tdp.bean;

import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\t\u0010\u000bR*\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u000f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPOperationMode;", "Ljava/io/Serializable;", "()V", "currentMeshMode", "", "getCurrentMeshMode", "()Ljava/lang/String;", "currentOperationMode", "getCurrentOperationMode", "isNotSupportApModeOfQuickSetup", "", "()Ljava/lang/Byte;", "Ljava/lang/Byte;", "supportOperationModeTypeList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getSupportOperationModeTypeList", "()Ljava/util/ArrayList;", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@TLVStructure
public final class TDPOperationMode implements Serializable {
    @Nullable
    @TLVType(3)
    private final String currentMeshMode;
    @Nullable
    @TLVType(2)
    private final String currentOperationMode;
    @Nullable
    @TLVType(4)
    private final Byte isNotSupportApModeOfQuickSetup;
    @Nullable
    @TLVType(1)
    private final ArrayList<String> supportOperationModeTypeList;

    @Nullable
    public final String getCurrentMeshMode() {
        return this.currentMeshMode;
    }

    @Nullable
    public final String getCurrentOperationMode() {
        return this.currentOperationMode;
    }

    @Nullable
    public final ArrayList<String> getSupportOperationModeTypeList() {
        return this.supportOperationModeTypeList;
    }

    @Nullable
    public final Byte isNotSupportApModeOfQuickSetup() {
        return this.isNotSupportApModeOfQuickSetup;
    }
}
