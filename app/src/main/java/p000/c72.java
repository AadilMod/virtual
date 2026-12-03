package p000;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c72 implements mk2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ na0 f1591a;

    public c72(na0 na0Var) {
        this.f1591a = na0Var;
    }

    @Override // p000.mk2
    /* JADX INFO: renamed from: a */
    public final void mo1316a() {
        na0 na0Var = this.f1591a;
        Iterator it = ((HashMap) na0Var.f8323e).values().iterator();
        while (it.hasNext()) {
            na0Var.m5595l((ip2) it.next());
        }
    }

    @Override // p000.mk2
    /* JADX INFO: renamed from: b */
    public final void mo1317b(ak2 ak2Var) {
        boolean zM240f = ak2Var.m240f();
        na0 na0Var = this.f1591a;
        if (zM240f) {
            iw2.m4271v(!na0Var.m5596m(), "Watch stream was stopped gracefully while still needed.", new Object[0]);
        }
        na0Var.f8327i = null;
        boolean zM5596m = na0Var.m5596m();
        ru1 ru1Var = (ru1) na0Var.f8324f;
        if (!zM5596m) {
            ru1Var.m7091c(1);
            return;
        }
        if (ru1Var.f11678a == 2) {
            ru1Var.m7090b(1);
            iw2.m4271v(ru1Var.f11679b == 0, "watchStreamFailures must be 0", new Object[0]);
            iw2.m4271v(ru1Var.f11680c == null, "onlineStateTimer must be null", new Object[0]);
        } else {
            int i = ru1Var.f11679b + 1;
            ru1Var.f11679b = i;
            if (i >= 1) {
                o51 o51Var = ru1Var.f11680c;
                if (o51Var != null) {
                    o51Var.m5795q();
                    ru1Var.f11680c = null;
                }
                Locale locale = Locale.ENGLISH;
                ru1Var.m7089a("Connection failed 1 times. Most recent error: " + ak2Var);
                ru1Var.m7090b(3);
            }
        }
        na0Var.m5598o();
    }
}
