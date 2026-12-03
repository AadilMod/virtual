package p000;

/* JADX INFO: loaded from: classes.dex */
public final class kk1 implements InterfaceC0700ot, ra0, pk1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6825a;

    /* JADX INFO: renamed from: b */
    public final Object f6826b;

    /* JADX INFO: renamed from: c */
    public ra0 f6827c;

    public /* synthetic */ kk1(Object obj, int i) {
        this.f6825a = i;
        this.f6826b = obj;
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: a */
    public final void mo1327a() {
        int i = this.f6825a;
        ua0 ua0Var = ua0.f12714a;
        Object obj = this.f6826b;
        switch (i) {
            case 0:
                this.f6827c = ua0Var;
                ((pk1) obj).mo2746a();
                break;
            case 1:
                ((pk1) obj).onSuccess(Boolean.TRUE);
                break;
            default:
                this.f6827c = ua0Var;
                ((gh2) obj).onSuccess(Boolean.TRUE);
                break;
        }
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: b */
    public final void mo1328b(ra0 ra0Var) {
        int i = this.f6825a;
        Object obj = this.f6826b;
        switch (i) {
            case 0:
                if (ua0.m7669t(this.f6827c, ra0Var)) {
                    this.f6827c = ra0Var;
                    ((pk1) obj).mo2747b(this);
                }
                break;
            case 1:
                if (ua0.m7669t(this.f6827c, ra0Var)) {
                    this.f6827c = ra0Var;
                    ((pk1) obj).mo2747b(this);
                }
                break;
            default:
                if (ua0.m7669t(this.f6827c, ra0Var)) {
                    this.f6827c = ra0Var;
                    ((gh2) obj).mo2747b(this);
                }
                break;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        int i = this.f6825a;
        ua0 ua0Var = ua0.f12714a;
        switch (i) {
            case 0:
                this.f6827c.mo724c();
                this.f6827c = ua0Var;
                break;
            case 1:
                this.f6827c.mo724c();
                break;
            default:
                this.f6827c.mo724c();
                this.f6827c = ua0Var;
                break;
        }
    }

    @Override // p000.InterfaceC0700ot
    public final void onError(Throwable th) {
        int i = this.f6825a;
        ua0 ua0Var = ua0.f12714a;
        Object obj = this.f6826b;
        switch (i) {
            case 0:
                this.f6827c = ua0Var;
                ((pk1) obj).onError(th);
                break;
            case 1:
                ((pk1) obj).onError(th);
                break;
            default:
                this.f6827c = ua0Var;
                ((gh2) obj).onError(th);
                break;
        }
    }

    @Override // p000.pk1, p000.gh2
    public void onSuccess(Object obj) {
        int i = this.f6825a;
        Object obj2 = this.f6826b;
        switch (i) {
            case 1:
                ((pk1) obj2).onSuccess(Boolean.FALSE);
                break;
            default:
                this.f6827c = ua0.f12714a;
                ((gh2) obj2).onSuccess(Boolean.FALSE);
                break;
        }
    }
}
