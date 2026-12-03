package p000;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class qc2 {

    /* JADX INFO: renamed from: a */
    public final rc2 f10847a;

    /* JADX INFO: renamed from: b */
    public final C0331f f10848b;

    /* JADX INFO: renamed from: e */
    public boolean f10851e;

    /* JADX INFO: renamed from: f */
    public Bundle f10852f;

    /* JADX INFO: renamed from: g */
    public boolean f10853g;

    /* JADX INFO: renamed from: c */
    public final di1 f10849c = new di1(11);

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f10850d = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    public boolean f10854h = true;

    public qc2(rc2 rc2Var, C0331f c0331f) {
        this.f10847a = rc2Var;
        this.f10848b = c0331f;
    }

    /* JADX INFO: renamed from: a */
    public final void m6724a() {
        rc2 rc2Var = this.f10847a;
        if (rc2Var.mo3682i().f6123c != wb1.f13809b) {
            C0933v1.m7860g("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.f10851e) {
                C0933v1.m7860g("SavedStateRegistry was already attached.");
                return;
            }
            this.f10848b.invoke();
            rc2Var.mo3682i().m4445a(new C0362fu(this, 2));
            this.f10851e = true;
        }
    }
}
