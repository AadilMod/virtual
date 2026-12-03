package p000;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ec1 implements xb1, gc1 {

    /* JADX INFO: renamed from: a */
    public final HashSet f3409a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final jc1 f3410b;

    public ec1(jc1 jc1Var) {
        this.f3410b = jc1Var;
        jc1Var.m4445a(this);
    }

    @Override // p000.xb1
    /* JADX INFO: renamed from: e */
    public final void mo2642e(fc1 fc1Var) {
        this.f3409a.remove(fc1Var);
    }

    @pu1(vb1.ON_DESTROY)
    public void onDestroy(hc1 hc1Var) {
        ArrayList arrayListM4269t = iw2.m4269t(this.f3409a);
        int size = arrayListM4269t.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM4269t.get(i);
            i++;
            ((fc1) obj).mo3037k();
        }
        hc1Var.mo3682i().m4450f(this);
    }

    @pu1(vb1.ON_START)
    public void onStart(hc1 hc1Var) {
        ArrayList arrayListM4269t = iw2.m4269t(this.f3409a);
        int size = arrayListM4269t.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM4269t.get(i);
            i++;
            ((fc1) obj).mo3036j();
        }
    }

    @pu1(vb1.ON_STOP)
    public void onStop(hc1 hc1Var) {
        ArrayList arrayListM4269t = iw2.m4269t(this.f3409a);
        int size = arrayListM4269t.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM4269t.get(i);
            i++;
            ((fc1) obj).mo3035c();
        }
    }

    @Override // p000.xb1
    /* JADX INFO: renamed from: p */
    public final void mo2643p(fc1 fc1Var) {
        this.f3409a.add(fc1Var);
        wb1 wb1Var = this.f3410b.f6123c;
        if (wb1Var == wb1.f13808a) {
            fc1Var.mo3037k();
        } else if (wb1Var.compareTo(wb1.f13811d) >= 0) {
            fc1Var.mo3036j();
        } else {
            fc1Var.mo3035c();
        }
    }
}
