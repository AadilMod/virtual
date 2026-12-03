package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mc2 implements pc2 {

    /* JADX INFO: renamed from: a */
    public final ev1 f7721a;

    /* JADX INFO: renamed from: b */
    public boolean f7722b;

    /* JADX INFO: renamed from: c */
    public Bundle f7723c;

    /* JADX INFO: renamed from: d */
    public final io2 f7724d;

    public mc2(ev1 ev1Var, tz2 tz2Var) {
        ev1Var.getClass();
        this.f7721a = ev1Var;
        this.f7724d = new io2(new C0331f(tz2Var, 12));
    }

    @Override // p000.pc2
    /* JADX INFO: renamed from: a */
    public final Bundle mo3519a() {
        Bundle bundleM9288a = zx0.m9288a((wv1[]) Arrays.copyOf(new wv1[0], 0));
        Bundle bundle = this.f7723c;
        if (bundle != null) {
            bundleM9288a.putAll(bundle);
        }
        for (Map.Entry entry : ((nc2) this.f7724d.m4182a()).f8365b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo3519a = ((ts0) ((jc2) entry.getValue()).f6130a.f11746f).mo3519a();
            if (!bundleMo3519a.isEmpty()) {
                str.getClass();
                bundleM9288a.putBundle(str, bundleMo3519a);
            }
        }
        this.f7722b = false;
        return bundleM9288a;
    }

    /* JADX INFO: renamed from: b */
    public final void m5324b() {
        if (this.f7722b) {
            return;
        }
        Bundle bundleM2839l = this.f7721a.m2839l("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleM9288a = zx0.m9288a((wv1[]) Arrays.copyOf(new wv1[0], 0));
        Bundle bundle = this.f7723c;
        if (bundle != null) {
            bundleM9288a.putAll(bundle);
        }
        if (bundleM2839l != null) {
            bundleM9288a.putAll(bundleM2839l);
        }
        this.f7723c = bundleM9288a;
        this.f7722b = true;
    }
}
