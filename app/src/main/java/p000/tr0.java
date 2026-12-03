package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class tr0 implements InterfaceC0889tv {
    @Override // p000.bi1
    /* JADX INFO: renamed from: a */
    public void mo1057a(ak2 ak2Var) {
        mo3416f().mo1057a(ak2Var);
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: b */
    public final Runnable mo1058b(ai1 ai1Var) {
        return mo3416f().mo1058b(ai1Var);
    }

    @Override // p000.h71
    /* JADX INFO: renamed from: c */
    public final j71 mo3090c() {
        return mo3416f().mo3090c();
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: d */
    public void mo1059d(ak2 ak2Var) {
        mo3416f().mo1059d(ak2Var);
    }

    /* JADX INFO: renamed from: f */
    public abstract InterfaceC0889tv mo3416f();

    @Override // p000.InterfaceC0889tv
    public final C0490jc getAttributes() {
        return mo3416f().getAttributes();
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(mo3416f(), "delegate");
        return y90VarM8980u.toString();
    }
}
