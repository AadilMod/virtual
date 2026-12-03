package p000;

/* JADX INFO: loaded from: classes.dex */
public final class h51 {

    /* JADX INFO: renamed from: a */
    public final ug1 f4838a;

    /* JADX INFO: renamed from: b */
    public final g51 f4839b;

    /* JADX INFO: renamed from: c */
    public final g51 f4840c;

    public h51() {
        ug1 ug1Var = new ug1((char) 0, 1);
        ug1Var.f12785b = 0;
        ug1Var.f12786c = new byte[1024];
        this.f4838a = ug1Var;
        this.f4839b = new g51(this, 0);
        this.f4840c = new g51(this, 1);
    }

    /* JADX INFO: renamed from: a */
    public final f40 m3613a(int i) {
        return li2.m5061b(i, 2) ? this.f4840c : this.f4839b;
    }
}
