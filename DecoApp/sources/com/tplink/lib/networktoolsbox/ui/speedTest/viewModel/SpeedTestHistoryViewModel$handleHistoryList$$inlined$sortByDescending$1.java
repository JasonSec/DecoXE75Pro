package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$d", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class SpeedTestHistoryViewModel$handleHistoryList$$inlined$sortByDescending$1<T> implements Comparator {
    public final int compare(T t10, T t11) {
        return b.g(Long.valueOf(((SpeedTestRecord) ((ArrayList) t11).get(0)).getTimeStamp()), Long.valueOf(((SpeedTestRecord) ((ArrayList) t10).get(0)).getTimeStamp()));
    }
}
