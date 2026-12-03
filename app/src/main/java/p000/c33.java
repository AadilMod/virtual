package p000;

/* JADX INFO: loaded from: classes.dex */
public final class c33 extends b33 {
    @Override // p000.b33, p000.gf2
    /* JADX INFO: renamed from: B */
    public final void mo53B(boolean z) {
        this.f1136q.setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // p000.b33, p000.gf2
    /* JADX INFO: renamed from: C */
    public final void mo888C(boolean z) {
        this.f1136q.setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // p000.b33, p000.gf2
    /* JADX INFO: renamed from: s */
    public final boolean mo891s() {
        return (this.f1136q.getSystemBarsAppearance() & 8) != 0;
    }
}
