package com.tplink.tpm5.component.more.wireless.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.params.CaptivePortalParams;
import io.reactivex.a;
import io.reactivex.z;
import java.util.Objects;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class i extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f70998c = "captivePortalRepository";

    /* renamed from: d  reason: collision with root package name */
    private static final String f70999d = "mCaptivePortalBean";

    /* renamed from: a  reason: collision with root package name */
    private CaptivePortalBean f71000a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<CaptivePortalBean>> f71001b = new f0<>();

    protected i(c cVar) {
        super(cVar);
        loadFromDatabase(f70999d, CaptivePortalBean.class).F(new CaptivePortalBean()).p1(new g(this));
    }

    private CaptivePortalParams h() {
        CaptivePortalParams captivePortalParams = new CaptivePortalParams();
        captivePortalParams.setImageDownloadMethod(((c) this.networkContext).N() || ((c) this.networkContext).O() ? "https" : "tmp");
        CaptivePortalBean captivePortalBean = this.f71000a;
        if (captivePortalBean != null) {
            if (captivePortalBean.getLogoCustomImage() != null) {
                captivePortalParams.setLogoImageMd5(this.f71000a.getLogoCustomImage().getImageMd5());
            }
            if (this.f71000a.getBackgroundCustomImage() != null) {
                captivePortalParams.setBackgroundImageMd5(this.f71000a.getBackgroundCustomImage().getImageMd5());
            }
        }
        return captivePortalParams;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CaptivePortalBean k(CaptivePortalBean captivePortalBean) throws Exception {
        CaptivePortalBean q10 = q(captivePortalBean);
        this.f71000a = q10;
        return q10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(CaptivePortalBean captivePortalBean) throws Exception {
        this.f71000a = captivePortalBean;
        this.f71001b.n(k.m(captivePortalBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CaptivePortalBean m(CaptivePortalBean captivePortalBean, Boolean bool) throws Exception {
        p(captivePortalBean);
        return this.f71000a;
    }

    private void o(CaptivePortalBean.AuthenticationBean authenticationBean) {
        if (this.f71000a.getAuthentication() != null) {
            if (authenticationBean.getEncryptionType() != null) {
                this.f71000a.getAuthentication().setEncryptionType(authenticationBean.getEncryptionType());
            }
            if (authenticationBean.getPassword() != null) {
                this.f71000a.getAuthentication().setPassword(authenticationBean.getPassword());
                return;
            }
            return;
        }
        this.f71000a.setAuthentication(authenticationBean);
    }

    private void p(CaptivePortalBean captivePortalBean) {
        if (captivePortalBean != null) {
            if (this.f71000a == null) {
                this.f71000a = new CaptivePortalBean();
            }
            if (captivePortalBean.getEnable() != null) {
                this.f71000a.setEnable(captivePortalBean.getEnable());
            }
            if (captivePortalBean.getAuthentication() != null) {
                o(captivePortalBean.getAuthentication());
            }
            if (captivePortalBean.getTimeLimit() != null) {
                this.f71000a.setTimeLimit(captivePortalBean.getTimeLimit());
            }
            if (captivePortalBean.getRedirectUrl() != null) {
                w(captivePortalBean.getRedirectUrl());
            }
            if (captivePortalBean.getLoginPage() != null) {
                t(captivePortalBean.getLoginPage());
            }
        }
    }

    private CaptivePortalBean q(CaptivePortalBean captivePortalBean) {
        if (!(captivePortalBean == null || this.f71000a == null)) {
            if (captivePortalBean.getLogoCustomImage() == null && this.f71000a.getLogoCustomImage() != null) {
                captivePortalBean.setLogoCustomImage(this.f71000a.getLogoCustomImage());
            } else if (!(captivePortalBean.getLogoCustomImage() == null || this.f71000a.getLogoCustomImage() == null || captivePortalBean.getLogoCustomImage().getImage() != null || this.f71000a.getLogoCustomImage().getImage() == null || !Objects.equals(captivePortalBean.getLogoCustomImage().getImageMd5(), this.f71000a.getLogoCustomImage().getImageMd5()))) {
                captivePortalBean.getLogoCustomImage().setImage(this.f71000a.getLogoCustomImage().getImage());
            }
            if (captivePortalBean.getBackgroundCustomImage() == null && this.f71000a.getBackgroundCustomImage() != null) {
                captivePortalBean.setBackgroundCustomImage(this.f71000a.getBackgroundCustomImage());
            } else if (!(captivePortalBean.getBackgroundCustomImage() == null || this.f71000a.getBackgroundCustomImage() == null || captivePortalBean.getBackgroundCustomImage().getImage() != null || this.f71000a.getBackgroundCustomImage().getImage() == null || !Objects.equals(captivePortalBean.getBackgroundCustomImage().getImageMd5(), this.f71000a.getBackgroundCustomImage().getImageMd5()))) {
                captivePortalBean.getBackgroundCustomImage().setImage(this.f71000a.getBackgroundCustomImage().getImage());
            }
        }
        return captivePortalBean;
    }

    private void r(CaptivePortalBean.BackgroundBean backgroundBean) {
        if (this.f71000a.getLoginPage().getBackground() != null) {
            if (backgroundBean.getSupportImage() != null) {
                this.f71000a.getLoginPage().getBackground().setSupportImage(backgroundBean.getSupportImage());
            }
            if (backgroundBean.getType() != null) {
                this.f71000a.getLoginPage().getBackground().setType(backgroundBean.getType());
            }
            if (backgroundBean.getBgColor() != null) {
                this.f71000a.getLoginPage().getBackground().setBgColor(backgroundBean.getBgColor());
            }
            if (backgroundBean.getCustomImage() != null) {
                s(backgroundBean.getCustomImage());
                return;
            }
            return;
        }
        this.f71000a.getLoginPage().setBackground(backgroundBean);
    }

    private void s(CaptivePortalBean.CustomImageBean customImageBean) {
        if (this.f71000a.getBackgroundCustomImage() != null) {
            if (customImageBean.getImage() != null) {
                this.f71000a.getBackgroundCustomImage().setImage(customImageBean.getImage());
            }
            if (customImageBean.getImageMd5() != null) {
                this.f71000a.getBackgroundCustomImage().setImageMd5(customImageBean.getImageMd5());
            }
            if (customImageBean.getImageUrl() != null) {
                this.f71000a.getBackgroundCustomImage().setImageUrl(customImageBean.getImageUrl());
            }
            if (customImageBean.getPort() != null) {
                this.f71000a.getBackgroundCustomImage().setPort(customImageBean.getPort());
                return;
            }
            return;
        }
        this.f71000a.setBackgroundCustomImage(customImageBean);
    }

    private void t(CaptivePortalBean.LoginPageBean loginPageBean) {
        if (this.f71000a.getLoginPage() == null) {
            this.f71000a.setLoginPage(loginPageBean);
            return;
        }
        if (loginPageBean.getLogo() != null) {
            u(loginPageBean.getLogo());
        }
        if (loginPageBean.getTitle() != null) {
            CaptivePortalBean.TitleBean title = loginPageBean.getTitle();
            if (this.f71000a.getLoginPage().getTitle() != null) {
                if (title.getColor() != null) {
                    this.f71000a.getLoginPage().getTitle().setColor(title.getColor());
                }
                if (title.getText() != null) {
                    this.f71000a.getLoginPage().getTitle().setText(title.getText());
                }
            } else {
                this.f71000a.getLoginPage().setTitle(title);
            }
        }
        if (loginPageBean.getButton() != null) {
            CaptivePortalBean.ButtonBean button = loginPageBean.getButton();
            if (this.f71000a.getLoginPage().getButton() != null) {
                if (button.getBgColor() != null) {
                    this.f71000a.getLoginPage().getButton().setBgColor(button.getBgColor());
                }
                if (button.getText() != null) {
                    this.f71000a.getLoginPage().getButton().setText(button.getText());
                }
            } else {
                this.f71000a.getLoginPage().setButton(button);
            }
        }
        if (loginPageBean.getTerms() != null) {
            CaptivePortalBean.TermsBean terms = loginPageBean.getTerms();
            if (this.f71000a.getLoginPage().getTerms() != null) {
                if (terms.getEnable() != null) {
                    this.f71000a.getLoginPage().getTerms().setEnable(terms.getEnable());
                }
                if (terms.getPopContents() != null) {
                    this.f71000a.getLoginPage().getTerms().setPopContents(terms.getPopContents());
                }
            } else {
                this.f71000a.getLoginPage().setTerms(terms);
            }
        }
        if (loginPageBean.getBackground() != null) {
            r(loginPageBean.getBackground());
        }
    }

    private void u(CaptivePortalBean.LogoBean logoBean) {
        if (this.f71000a.getLoginPage().getLogo() != null) {
            if (logoBean.getSupported() != null) {
                this.f71000a.getLoginPage().getLogo().setSupported(logoBean.getSupported());
            }
            if (logoBean.getType() != null) {
                this.f71000a.getLoginPage().getLogo().setType(logoBean.getType());
            }
            if (logoBean.getCustomImage() != null) {
                v(logoBean.getCustomImage());
                return;
            }
            return;
        }
        this.f71000a.getLoginPage().setLogo(logoBean);
    }

    private void v(CaptivePortalBean.CustomImageBean customImageBean) {
        if (this.f71000a.getLogoCustomImage() != null) {
            if (customImageBean.getImage() != null) {
                this.f71000a.getLogoCustomImage().setImage(customImageBean.getImage());
            }
            if (customImageBean.getImageMd5() != null) {
                this.f71000a.getLogoCustomImage().setImageMd5(customImageBean.getImageMd5());
            }
            if (customImageBean.getImageUrl() != null) {
                this.f71000a.getLogoCustomImage().setImageUrl(customImageBean.getImageUrl());
            }
            if (customImageBean.getPort() != null) {
                this.f71000a.getLogoCustomImage().setPort(customImageBean.getPort());
                return;
            }
            return;
        }
        this.f71000a.setLogoCustomImage(customImageBean);
    }

    private void w(CaptivePortalBean.RedirectUrlBean redirectUrlBean) {
        if (this.f71000a.getRedirectUrl() != null) {
            if (redirectUrlBean.getEnable() != null) {
                this.f71000a.getRedirectUrl().setEnable(redirectUrlBean.getEnable());
            }
            if (redirectUrlBean.getUrl() != null) {
                this.f71000a.getRedirectUrl().setUrl(redirectUrlBean.getUrl());
                return;
            }
            return;
        }
        this.f71000a.setRedirectUrl(redirectUrlBean);
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f70998c;
    }

    public LiveData<k<CaptivePortalBean>> i() {
        return this.f71001b;
    }

    public z<CaptivePortalBean> j() {
        return postRequestForGet(r.U7, h(), CaptivePortalBean.class, new h(this), (g<Throwable>) null, f70999d, this.f71001b).N1();
    }

    public a n(CaptivePortalBean captivePortalBean) {
        return postRequestForSet(r.V7, captivePortalBean, Boolean.class, CaptivePortalBean.class, Boolean.TRUE, (Callable) null, new f(this, captivePortalBean), (o) null, f70999d, this.f71001b).t0();
    }
}
