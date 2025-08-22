package com.tplink.apps.design.view.flow;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.d;
import java.util.List;

public interface b<T, R extends d> {
    R a();

    List<R> b();

    c<T, R> c(Activity activity, c<T, R> cVar, @Nullable FlowControlState flowControlState);

    c<T, R> d(Activity activity, c<T, R> cVar, @Nullable FlowControlState flowControlState);

    c<T, R> e(Activity activity, c<T, R> cVar, @Nullable FlowControlState flowControlState);

    boolean f(c<T, R> cVar);
}
