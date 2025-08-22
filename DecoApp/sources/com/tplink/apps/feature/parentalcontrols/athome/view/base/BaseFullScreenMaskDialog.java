package com.tplink.apps.feature.parentalcontrols.athome.view.base;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import t1.c;

public abstract class BaseFullScreenMaskDialog<VB extends c> extends DialogFragment {

    /* renamed from: a  reason: collision with root package name */
    protected VB f36483a = null;

    /* renamed from: b  reason: collision with root package name */
    private DialogInterface.OnDismissListener f36484b;

    public boolean isShowing() {
        Dialog dialog = getDialog();
        return dialog != null && dialog.isShowing();
    }

    /* access modifiers changed from: protected */
    public abstract VB o0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (isAdded() && isVisible() && isShowing()) {
            q0();
        }
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        if (getContext() == null) {
            return onCreateDialog;
        }
        Window window = onCreateDialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.getDecorView().setPadding(0, 0, 0, 0);
        attributes.width = -1;
        attributes.height = -1;
        attributes.horizontalMargin = 0.0f;
        window.setAttributes(attributes);
        window.getDecorView().setMinimumWidth(getResources().getDisplayMetrics().widthPixels);
        window.getDecorView().setMinimumHeight(getResources().getDisplayMetrics().heightPixels);
        window.getDecorView().setBackgroundResource(c.C0330c.shape_blur_background);
        return onCreateDialog;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f36483a = o0(layoutInflater, viewGroup, bundle);
        s0(bundle);
        return this.f36483a.getRoot();
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f36484b;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        p0();
        q0();
    }

    /* access modifiers changed from: protected */
    public void p0() {
    }

    /* access modifiers changed from: protected */
    public abstract void q0();

    public void r0(DialogInterface.OnDismissListener onDismissListener) {
        this.f36484b = onDismissListener;
    }

    /* access modifiers changed from: protected */
    public void s0(Bundle bundle) {
    }
}
