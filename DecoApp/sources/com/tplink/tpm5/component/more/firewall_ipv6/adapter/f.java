package com.tplink.tpm5.component.more.firewall_ipv6.adapter;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import gk.cf;
import java.util.Objects;
import sb.d;

public class f extends RecyclerView.Adapter<b> {

    /* renamed from: f  reason: collision with root package name */
    private static sb.c f62777f;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f62778a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f62779b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f62780c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f62781d = false;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final c f62782e;

    class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f62783a;

        a(b bVar) {
            this.f62783a = bVar;
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(this.f62783a.I.f81046d.getError())) {
                this.f62783a.I.f81046d.setError((CharSequence) null);
            }
            f.this.f62782e.a(true);
            String unused = f.this.f62778a = editable.toString();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    static class b extends RecyclerView.a0 {
        cf I;

        b(cf cfVar) {
            super(cfVar.getRoot());
            this.I = cfVar;
        }
    }

    public interface c {
        void a(boolean z10);

        void b();
    }

    public f(c cVar) {
        this.f62782e = cVar;
    }

    private void j(@NonNull b bVar) {
        boolean z10;
        if (bVar.I.f81046d.getText().length() != 0 && !n(bVar.I.f81046d.getText())) {
            bVar.I.f81046d.setError((CharSequence) bVar.f13134a.getContext().getString(R.string.advanced_ip_invalid));
            z10 = false;
        } else if (bVar.I.f81046d.getText().length() == 0) {
            bVar.I.f81046d.setError((CharSequence) null);
            z10 = !bVar.I.f81047e.I();
        } else {
            bVar.I.f81046d.setError((CharSequence) null);
            this.f62781d = true;
            this.f62782e.a(this.f62781d);
        }
        this.f62781d = z10;
        this.f62782e.a(this.f62781d);
    }

    private boolean n(String str) {
        return !TextUtils.isEmpty(str) && vd.b.l(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void o(b bVar, View view) {
        if (f62777f == null) {
            f62777f = new sb.c();
        }
        if (!f62777f.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/adapter/FirewallCustomInternalIPAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            bVar.I.f81047e.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(b bVar, CompoundButton compoundButton, boolean z10, boolean z11) {
        this.f62779b = z10;
        bVar.I.f81046d.setVisibility(z10 ? 0 : 8);
        bVar.I.f81047e.K(z10);
        if (bVar.I.f81046d.getVisibility() == 0) {
            bVar.I.f81046d.requestFocus();
        }
        if (z10) {
            this.f62782e.b();
            this.f62782e.a(n(bVar.I.f81046d.getText()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean q(b bVar, TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        j(bVar);
        return false;
    }

    public int getItemCount() {
        return 1;
    }

    public String k() {
        String str = this.f62778a;
        return str == null ? "" : str;
    }

    public boolean l() {
        return this.f62781d;
    }

    public boolean m() {
        return this.f62779b;
    }

    /* renamed from: r */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        bVar.I.f81047e.setActionChecked(this.f62779b);
        String str = this.f62778a;
        if (str != null) {
            bVar.I.f81046d.setText(str);
        }
        if (bVar.I.f81046d.getEditText() != null && !bVar.I.f81046d.getEditText().getText().toString().isEmpty()) {
            bVar.I.f81046d.getEditText().setSelection(bVar.I.f81046d.getText().length());
        }
        int i11 = 8;
        bVar.I.f81044b.setVisibility(this.f62780c ? 8 : 0);
        TPTextField tPTextField = bVar.I.f81046d;
        if (this.f62779b) {
            i11 = 0;
        }
        tPTextField.setVisibility(i11);
        bVar.I.f81047e.setOnClickListener(new c(bVar));
        bVar.I.f81047e.setActionCheckedChangeListener(new d(this, bVar));
        if (this.f62779b) {
            j(bVar);
        }
        bVar.I.f81046d.addTextChangedListener(new a(bVar));
        EditText editText = bVar.I.f81046d.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeOptions(6);
        EditText editText2 = bVar.I.f81046d.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeActionLabel(bVar.f13134a.getContext().getString(R.string.common_save), 6);
        EditText editText3 = bVar.I.f81046d.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new e(this, bVar));
    }

    @NonNull
    /* renamed from: s */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        cf d10 = cf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        d10.f81047e.getActionRadio().setClickable(false);
        return new b(d10);
    }

    public void t(boolean z10) {
        this.f62780c = z10;
        notifyDataSetChanged();
    }

    public void u(boolean z10) {
        this.f62779b = z10;
        notifyDataSetChanged();
    }

    public void v(String str) {
        this.f62778a = str;
        this.f62779b = true;
        notifyDataSetChanged();
    }
}
