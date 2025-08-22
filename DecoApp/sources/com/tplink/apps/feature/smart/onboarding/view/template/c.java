package com.tplink.apps.feature.smart.onboarding.view.template;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.apps.design.view.flow.template.b;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;
import y8.m1;

public class c extends b<IoTPageTipViewModel> {

    /* renamed from: b  reason: collision with root package name */
    private m1 f41797b;

    public c(View view) {
        super(view);
        b(view);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String g(List list, int i10, Context context, int i11) {
        String charSequence = ((TextView) list.get(i10)).getText().toString();
        if (charSequence.startsWith("icon")) {
            charSequence = charSequence.replaceFirst("icon", "");
        }
        return context.getString(b.o.tpds_steptext_index_content_point, new Object[]{Integer.valueOf(i10 + 1), Integer.valueOf(i11)}) + ", " + charSequence;
    }

    private void h(IoTPageTipViewModel ioTPageTipViewModel) {
        if (this.f41797b != null) {
            if (ioTPageTipViewModel.m() > 0) {
                this.f41797b.f53071h.setText(ioTPageTipViewModel.m());
                this.f41797b.f53071h.setVisibility(0);
            } else {
                this.f41797b.f53071h.setVisibility(8);
            }
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(ioTPageTipViewModel.d())) {
                this.f41797b.f53065b.setText(ioTPageTipViewModel.d());
                this.f41797b.f53065b.setVisibility(0);
                arrayList.add(this.f41797b.f53065b);
            } else {
                this.f41797b.f53065b.setVisibility(8);
            }
            if (ioTPageTipViewModel.c() > 0 || !TextUtils.isEmpty(ioTPageTipViewModel.b())) {
                if (!TextUtils.isEmpty(ioTPageTipViewModel.b())) {
                    this.f41797b.f53066c.setText(ioTPageTipViewModel.b());
                    arrayList.add(this.f41797b.f53066c);
                } else {
                    this.f41797b.f53066c.setText(ioTPageTipViewModel.c());
                }
                this.f41797b.f53066c.setVisibility(0);
            } else {
                this.f41797b.f53066c.setVisibility(8);
            }
            if (!TextUtils.isEmpty(ioTPageTipViewModel.k())) {
                this.f41797b.f53067d.setText(ioTPageTipViewModel.k());
                this.f41797b.f53067d.setVisibility(0);
                arrayList.add(this.f41797b.f53067d);
            } else {
                this.f41797b.f53067d.setVisibility(8);
            }
            if (ioTPageTipViewModel.i() > 0 || !TextUtils.isEmpty(ioTPageTipViewModel.f())) {
                if (!TextUtils.isEmpty(ioTPageTipViewModel.f())) {
                    this.f41797b.f53068e.setText(ioTPageTipViewModel.f());
                    arrayList.add(this.f41797b.f53068e);
                } else {
                    this.f41797b.f53068e.setText(ioTPageTipViewModel.i());
                }
                this.f41797b.f53068e.setVisibility(0);
            } else {
                this.f41797b.f53068e.setVisibility(8);
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                Context context = this.f41797b.getRoot().getContext();
                for (int i10 = 0; i10 < size; i10++) {
                    g.g((View) arrayList.get(i10)).r(new b(arrayList, i10, context, size));
                }
            }
        }
    }

    public void b(View view) {
        this.f41797b = m1.a(view);
    }

    /* renamed from: e */
    public void c(@NotNull @NonNull IoTPageTipViewModel ioTPageTipViewModel) {
        h(ioTPageTipViewModel);
    }

    public m1 f() {
        return this.f41797b;
    }
}
