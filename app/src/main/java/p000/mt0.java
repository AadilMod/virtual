package p000;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class mt0 implements m11, rc2, tz2 {

    /* JADX INFO: renamed from: a */
    public final hs0 f8014a;

    /* JADX INFO: renamed from: b */
    public final sz2 f8015b;

    /* JADX INFO: renamed from: c */
    public final RunnableC0590m1 f8016c;

    /* JADX INFO: renamed from: d */
    public jc1 f8017d = null;

    /* JADX INFO: renamed from: e */
    public ev1 f8018e = null;

    public mt0(hs0 hs0Var, sz2 sz2Var, RunnableC0590m1 runnableC0590m1) {
        this.f8014a = hs0Var;
        this.f8015b = sz2Var;
        this.f8016c = runnableC0590m1;
    }

    /* JADX INFO: renamed from: a */
    public final void m5458a(vb1 vb1Var) {
        this.f8017d.m4448d(vb1Var);
    }

    @Override // p000.rc2
    /* JADX INFO: renamed from: b */
    public final ev1 mo3846b() {
        m5459c();
        return (ev1) this.f8018e.f3683c;
    }

    /* JADX INFO: renamed from: c */
    public final void m5459c() {
        if (this.f8017d == null) {
            this.f8017d = new jc1(this);
            qc2 qc2Var = new qc2(this, new C0331f(this, 13));
            this.f8018e = new ev1(qc2Var, 19);
            qc2Var.m6724a();
            this.f8016c.run();
        }
    }

    @Override // p000.m11
    /* JADX INFO: renamed from: f */
    public final jp1 mo3847f() {
        Application application;
        hs0 hs0Var = this.f8014a;
        Context applicationContext = hs0Var.m3841R().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        jp1 jp1Var = new jp1(0);
        LinkedHashMap linkedHashMap = jp1Var.f3a;
        if (application != null) {
            linkedHashMap.put(qz2.f11300f, application);
        }
        linkedHashMap.put(yx0.f15145c, hs0Var);
        linkedHashMap.put(yx0.f15146d, this);
        Bundle bundle = hs0Var.f5190m;
        if (bundle != null) {
            linkedHashMap.put(yx0.f15147e, bundle);
        }
        return jp1Var;
    }

    @Override // p000.tz2
    /* JADX INFO: renamed from: g */
    public final sz2 mo3848g() {
        m5459c();
        return this.f8015b;
    }

    @Override // p000.hc1
    /* JADX INFO: renamed from: i */
    public final jc1 mo3682i() {
        m5459c();
        return this.f8017d;
    }
}
