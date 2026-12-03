package p000;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ve0 {

    /* JADX INFO: renamed from: a */
    public int f13335a = 1;

    /* JADX INFO: renamed from: b */
    public final ln1 f13336b;

    /* JADX INFO: renamed from: c */
    public ln1 f13337c;

    /* JADX INFO: renamed from: d */
    public ln1 f13338d;

    /* JADX INFO: renamed from: e */
    public int f13339e;

    /* JADX INFO: renamed from: f */
    public int f13340f;

    public ve0(ln1 ln1Var) {
        this.f13336b = ln1Var;
        this.f13337c = ln1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m7979a() {
        this.f13335a = 1;
        this.f13337c = this.f13336b;
        this.f13340f = 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7980b() {
        jn1 jn1VarM7594b = this.f13337c.f7364b.m7594b();
        int iM627b = jn1VarM7594b.m627b(6);
        return !(iM627b == 0 || ((ByteBuffer) jn1VarM7594b.f949d).get(iM627b + jn1VarM7594b.f946a) == 0) || this.f13339e == 65039;
    }
}
