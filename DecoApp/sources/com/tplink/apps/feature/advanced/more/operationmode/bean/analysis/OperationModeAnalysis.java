package com.tplink.apps.feature.advanced.more.operationmode.bean.analysis;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/operationmode/bean/analysis/OperationModeAnalysis;", "", "()V", "ACTION_ENTRY", "", "ACTION_SAVE", "CATEGORY_OPERATION_MODE", "LABEL_FAILED", "LABEL_SUCCESS", "more_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OperationModeAnalysis {
    @NotNull
    public static final String ACTION_ENTRY = "Entry";
    @NotNull
    public static final String ACTION_SAVE = "Save";
    @NotNull
    public static final String CATEGORY_OPERATION_MODE = "OperationMode";
    @NotNull
    public static final OperationModeAnalysis INSTANCE = new OperationModeAnalysis();
    @NotNull
    public static final String LABEL_FAILED = "failed";
    @NotNull
    public static final String LABEL_SUCCESS = "success";

    private OperationModeAnalysis() {
    }
}
