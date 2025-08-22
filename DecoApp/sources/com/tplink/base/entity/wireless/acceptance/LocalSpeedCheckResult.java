package com.tplink.base.entity.wireless.acceptance;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public class LocalSpeedCheckResult {
    private List<TwoHeadText> results;

    public LocalSpeedCheckResult(Context context, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        this.results = arrayList;
        arrayList.add(new TwoHeadText("", str));
        this.results.add(new TwoHeadText("", str2));
        this.results.add(new TwoHeadText("", str3));
    }

    public List<TwoHeadText> getResults() {
        return this.results;
    }
}
