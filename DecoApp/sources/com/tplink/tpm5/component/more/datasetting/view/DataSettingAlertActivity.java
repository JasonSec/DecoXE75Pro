package com.tplink.tpm5.component.more.datasetting.view;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import com.tplink.tpm5.component.more.sms.viewmodel.q;
import gk.y1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Objects;
import java.util.regex.Pattern;
import sb.c;
import sb.d;

public class DataSettingAlertActivity extends BaseActivity {
    private static final String O2 = "\\+?\\d+";
    public static final String V1 = "sms";

    /* renamed from: b2  reason: collision with root package name */
    public static final String f62331b2 = "phone";

    /* renamed from: i2  reason: collision with root package name */
    public static final String f62332i2 = "threshold";

    /* renamed from: v2  reason: collision with root package name */
    public static final String f62333v2 = "item_check";

    /* renamed from: w2  reason: collision with root package name */
    public static final String f62334w2 = "phone_number";

    /* renamed from: x2  reason: collision with root package name */
    public static final String f62335x2 = "percentage_number";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f62336y1 = "notification";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f62337y2 = "is_sms_support";
    private String Q;
    private q S;
    /* access modifiers changed from: private */
    public y1 W;
    private CountDownTimer X;
    private MenuItem Y;
    private String Z;

    /* renamed from: b1  reason: collision with root package name */
    private int f62338b1;

    /* renamed from: i1  reason: collision with root package name */
    private String f62339i1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f62340v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    private c f62341x1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface NotificationWay {
        public static final String OFF = "off";
        public static final String PUSH_NOTIFICATIONS = "push_notifications";
        public static final String PUSH_SMS_NOTIFICATIONS = "push_sms_notifications";
        public static final String SMS_NOTIFICATIONS = "sms_notifications";
    }

    class a implements TextWatcher {
        a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x007a, code lost:
            if (r5.toString().trim().length() == 1) goto L_0x007c;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(android.text.Editable r5) {
            /*
                r4 = this;
                java.lang.String r0 = r5.toString()
                java.lang.String r0 = r0.trim()
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                r1 = 0
                if (r0 != 0) goto L_0x007c
                java.lang.String r0 = r5.toString()
                java.lang.String r0 = r0.trim()
                int r0 = r0.length()
                r2 = 21
                r3 = 2131953136(0x7f1305f0, float:1.9542734E38)
                if (r0 <= r2) goto L_0x0034
            L_0x0022:
                com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity r5 = com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity.this
                gk.y1 r5 = r5.W
                com.tplink.design.text.TPTextField r5 = r5.f86560e
                com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity r0 = com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity.this
                java.lang.String r0 = r0.getString(r3)
            L_0x0030:
                r5.setError((java.lang.CharSequence) r0)
                goto L_0x0087
            L_0x0034:
                com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity r0 = com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity.this
                java.lang.String r2 = r5.toString()
                java.lang.String r2 = r2.trim()
                boolean r0 = r0.w2(r2)
                if (r0 != 0) goto L_0x007c
                java.lang.String r0 = r5.toString()
                java.lang.String r0 = r0.trim()
                r2 = 0
                char r0 = r0.charAt(r2)
                r2 = 43
                if (r0 == r2) goto L_0x006d
                boolean r0 = java.lang.Character.isDigit(r0)
                if (r0 != 0) goto L_0x006d
                com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity r5 = com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity.this
                gk.y1 r5 = r5.W
                com.tplink.design.text.TPTextField r5 = r5.f86560e
                com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity r0 = com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity.this
                r1 = 2131953217(0x7f130641, float:1.9542899E38)
                java.lang.String r0 = r0.getString(r1)
                goto L_0x0030
            L_0x006d:
                java.lang.String r5 = r5.toString()
                java.lang.String r5 = r5.trim()
                int r5 = r5.length()
                r0 = 1
                if (r5 != r0) goto L_0x0022
            L_0x007c:
                com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity r5 = com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity.this
                gk.y1 r5 = r5.W
                com.tplink.design.text.TPTextField r5 = r5.f86560e
                r5.setError((java.lang.CharSequence) r1)
            L_0x0087:
                com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity r5 = com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity.this
                r5.x2()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity.a.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b extends CountDownTimer {
        b(long j10, long j11) {
            super(j10, j11);
        }

        public void onFinish() {
            DataSettingAlertActivity.this.W.f86562g.setEnabled(true);
            DataSettingAlertActivity.this.W.f86562g.getTitle().setText(DataSettingAlertActivity.this.getString(R.string.advanced_data_setting_usage_sms_send_test));
        }

        public void onTick(long j10) {
            DataSettingAlertActivity.this.W.f86562g.setEnabled(false);
            DataSettingAlertActivity.this.W.f86562g.getTitle().setText(DataSettingAlertActivity.this.getString(R.string.advanced_data_setting_usage_sms_send_timer, new Object[]{Integer.valueOf((int) (j10 / 1000))}));
        }
    }

    private void A2() {
        int i10;
        TextView textView;
        l2(R.string.advanced_data_setting_usage_alert);
        ArrayList arrayList = new ArrayList();
        arrayList.add("off");
        arrayList.add(NotificationWay.PUSH_NOTIFICATIONS);
        if (this.f62340v1) {
            arrayList.add(NotificationWay.SMS_NOTIFICATIONS);
            arrayList.add(NotificationWay.PUSH_SMS_NOTIFICATIONS);
            textView = this.W.f86564i;
            i10 = R.string.advanced_data_setting_usage_alert_new_tips;
        } else {
            textView = this.W.f86564i;
            i10 = R.string.advanced_data_setting_usage_alert_no_sms_tips;
        }
        textView.setText(i10);
        tg.b bVar = new tg.b(arrayList);
        this.W.f86563h.setAdapter(bVar);
        bVar.k(this.Q);
        bVar.l(new q(this));
        this.W.f86558c.setOnClickListener(new s(this, registerForActivityResult(new b.n(), new r(this))));
        this.W.f86562g.getActionRadio().setStateLoading(true);
        this.W.f86562g.getActionRadio().setVisibility(8);
        this.W.f86562g.setOnClickListener(new t(this));
        this.W.f86560e.addTextChangedListener(new a());
        EditText editText = this.W.f86560e.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeOptions(6);
        EditText editText2 = this.W.f86560e.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText3 = this.W.f86560e.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new u(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f62341x1 == null) {
            this.f62341x1 = new c();
        }
        if (!this.f62341x1.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataSettingAlertActivity", "lambda$initView$0", new Object[]{view}))) {
            String str = (String) view.getTag();
            this.Q = str;
            H2(str);
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            this.W.f86558c.setContentText(activityResult.b().getStringExtra(DataSettingPercentageActivity.X));
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(g gVar, View view) {
        if (this.f62341x1 == null) {
            this.f62341x1 = new c();
        }
        if (!this.f62341x1.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataSettingAlertActivity", "lambda$initView$2", new Object[]{view}))) {
            Intent intent = new Intent(this, DataSettingPercentageActivity.class);
            intent.putExtra(DataSettingPercentageActivity.X, this.W.f86558c.getContent().getText());
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f62341x1 == null) {
            this.f62341x1 = new c();
        }
        if (!this.f62341x1.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataSettingAlertActivity", "lambda$initView$3", new Object[]{view}))) {
            String trim = this.W.f86560e.getText().trim();
            SmsSendParams smsSendParams = new SmsSendParams(getString(R.string.data_setting_sms_test_content), trim, System.currentTimeMillis() / 1000);
            if (w2(trim)) {
                this.S.L(smsSendParams);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean F2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.W.f86560e.clearFocus();
        return false;
    }

    private boolean G2() {
        return (!NotificationWay.SMS_NOTIFICATIONS.equals(this.Q) && !NotificationWay.PUSH_SMS_NOTIFICATIONS.equals(this.Q)) || (!TextUtils.isEmpty(this.W.f86560e.getText().trim()) && w2(this.W.f86560e.getText().trim()));
    }

    private void H2(String str) {
        int i10 = 8;
        this.W.f86558c.setVisibility("off".equals(str) ? 8 : 0);
        boolean z10 = NotificationWay.SMS_NOTIFICATIONS.equals(str) || NotificationWay.PUSH_SMS_NOTIFICATIONS.equals(str);
        this.W.f86558c.K(z10);
        this.W.f86560e.setVisibility(z10 ? 0 : 8);
        this.W.f86561f.setVisibility(z10 ? 0 : 8);
        TPSingleLineItemView tPSingleLineItemView = this.W.f86562g;
        if (z10) {
            i10 = 0;
        }
        tPSingleLineItemView.setVisibility(i10);
    }

    private void I2() {
        b bVar = new b(60000, 1000);
        this.X = bVar;
        bVar.start();
    }

    private int J2(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            td.a.A("stringToInt NumberFormatException");
            return -1;
        }
    }

    private void K2() {
        this.S.t().j(this, new p(this));
    }

    /* access modifiers changed from: private */
    public boolean w2(String str) {
        return Pattern.compile(O2).matcher(str).matches();
    }

    /* access modifiers changed from: private */
    public void x2() {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            boolean z10 = true;
            if ((this.f62339i1.equals(this.Q) && this.Z.equals(this.W.f86560e.getText().trim()) && this.f62338b1 == J2(this.W.f86558c.getContent().getText().toString().substring(0, this.W.f86558c.getContent().getText().toString().length() - 1))) || !G2()) {
                z10 = false;
            }
            menuItem.setEnabled(z10);
        }
        this.W.f86562g.setEnabled(G2());
    }

    /* access modifiers changed from: private */
    public void y2(Integer num) {
        boolean z10 = false;
        if (num == null) {
            this.W.f86562g.getActionRadio().setVisibility(0);
            return;
        }
        this.W.f86562g.getActionRadio().setVisibility(8);
        int intValue = num.intValue();
        if (intValue != 0) {
            nk.b.D(getString(intValue != 6 ? R.string.common_failed : R.string.sim_card_not_ready), this.W.getRoot());
        } else {
            com.tplink.design.dialog.b.u(this, Integer.valueOf(R.string.common_succeeded), (CharSequence) null);
            I2();
        }
        p t10 = p.t();
        if (num.intValue() == 0) {
            z10 = true;
        }
        t10.K3(z10);
    }

    private void z2() {
        if (getIntent() != null) {
            this.f62340v1 = getIntent().getBooleanExtra(f62337y2, false);
            boolean booleanExtra = getIntent().getBooleanExtra("notification", false);
            boolean booleanExtra2 = getIntent().getBooleanExtra("sms", false);
            this.Z = getIntent().getStringExtra("phone");
            this.f62338b1 = getIntent().getIntExtra(f62332i2, 0);
            this.W.f86560e.setText(this.Z);
            EditText editText = this.W.f86560e.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(this.W.f86560e.getText().length());
            this.W.f86560e.setInputType(3);
            this.W.f86558c.setContentText(getString(R.string.common_percent_format, new Object[]{Integer.valueOf(this.f62338b1)}));
            this.Q = booleanExtra ? booleanExtra2 ? NotificationWay.PUSH_SMS_NOTIFICATIONS : NotificationWay.PUSH_NOTIFICATIONS : booleanExtra2 ? NotificationWay.SMS_NOTIFICATIONS : "off";
            String str = this.Q;
            this.f62339i1 = str;
            H2(str);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        K2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Y = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            Intent intent = new Intent();
            String trim = this.W.f86560e.getText().trim();
            String substring = this.W.f86558c.getContent().getText().toString().substring(0, this.W.f86558c.getContent().getText().toString().length() - 1);
            intent.putExtra(f62333v2, this.Q);
            intent.putExtra(f62334w2, trim);
            intent.putExtra(f62335x2, J2(substring));
            setResult(-1, intent);
            this.f62339i1 = this.Q;
            this.Z = trim;
            this.f62338b1 = J2(substring);
            x2();
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        y1 c10 = y1.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
        z2();
        A2();
    }
}
