package p000;

import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u11 extends zr0 {

    /* JADX INFO: renamed from: o */
    public final do0 f12603o;

    /* JADX INFO: renamed from: p */
    public final te1 f12604p;

    public u11(do0 do0Var, te1 te1Var) {
        wx0.m8388l(do0Var, "delegate");
        this.f12603o = do0Var;
        wx0.m8388l(te1Var, "healthListener");
        this.f12604p = te1Var;
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: E */
    public final void mo2321E(te1 te1Var) {
        this.f12603o.mo2321E(new t11(0, this, te1Var));
    }

    @Override // p000.zr0
    /* JADX INFO: renamed from: M */
    public final do0 mo6351M() {
        return this.f12603o;
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: u */
    public final C0490jc mo2325u() {
        C0490jc c0490jcMo2325u = this.f12603o.mo2325u();
        c0490jcMo2325u.getClass();
        ii3 ii3Var = v41.f13144g;
        Boolean bool = Boolean.TRUE;
        IdentityHashMap identityHashMap = c0490jcMo2325u.f6118a;
        IdentityHashMap identityHashMap2 = new IdentityHashMap(identityHashMap.size() + 1);
        identityHashMap2.putAll(identityHashMap);
        identityHashMap2.put(ii3Var, bool);
        return new C0490jc(identityHashMap2);
    }
}
