package com.tplink.tpm5.component.account.guide.view;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import java.util.Collections;
import java.util.List;
import t1.c;

public abstract class BaseLoginGuideFragment<T extends c> extends BaseMvvmFragment<T> {

    /* renamed from: j  reason: collision with root package name */
    protected a f58489j;

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        s1();
        r1();
    }

    /* access modifiers changed from: protected */
    public List<String> o1() {
        a aVar = this.f58489j;
        return aVar != null ? aVar.b() : Collections.emptyList();
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof a) {
            this.f58489j = (a) context;
        }
    }

    /* access modifiers changed from: protected */
    public void p0() {
        q1();
    }

    /* access modifiers changed from: protected */
    public String p1() {
        a aVar = this.f58489j;
        if (aVar != null) {
            return aVar.K();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract void q1();

    /* access modifiers changed from: protected */
    public abstract void r1();

    /* access modifiers changed from: protected */
    public abstract void s1();

    /* access modifiers changed from: protected */
    public void t1() {
        a aVar = this.f58489j;
        if (aVar != null) {
            aVar.g0();
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        a aVar = this.f58489j;
        if (aVar != null) {
            aVar.X();
        }
    }

    /* access modifiers changed from: protected */
    public void v1(@NonNull TPModalBottomSheet tPModalBottomSheet, String str) {
        a aVar = this.f58489j;
        if (aVar != null) {
            aVar.i(tPModalBottomSheet, str);
        }
    }
}
