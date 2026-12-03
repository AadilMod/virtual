package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jb2 {

    /* JADX INFO: renamed from: a */
    public final ob2 f6110a;

    /* JADX INFO: renamed from: b */
    public C0326ev f6111b;

    /* JADX INFO: renamed from: c */
    public long f6112c = -1;

    /* JADX INFO: renamed from: d */
    public final w73 f6113d;

    /* JADX INFO: renamed from: e */
    public ev1 f6114e;

    public jb2(ob2 ob2Var, sg1 sg1Var) {
        this.f6110a = ob2Var;
        w73 w73Var = new w73();
        w73Var.f13766a = this;
        this.f6113d = w73Var;
    }

    /* JADX INFO: renamed from: a */
    public final long m4442a() {
        iw2.m4271v(this.f6112c != -1, "Attempting to get a sequence number outside of a transaction", new Object[0]);
        return this.f6112c;
    }

    /* JADX INFO: renamed from: b */
    public final void m4443b(jb0 jb0Var) {
        m4444c(jb0Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m4444c(jb0 jb0Var) {
        this.f6110a.m5835b("INSERT OR REPLACE INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)", mb1.m5304h(jb0Var.f6106a), Long.valueOf(m4442a()));
    }
}
