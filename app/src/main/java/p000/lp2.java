package p000;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class lp2 {

    /* JADX INFO: renamed from: a */
    public int f7399a = 0;

    /* JADX INFO: renamed from: b */
    public final HashMap f7400b = new HashMap();

    /* JADX INFO: renamed from: c */
    public boolean f7401c = true;

    /* JADX INFO: renamed from: d */
    public AbstractC0074bl f7402d = AbstractC0074bl.f1327b;

    /* JADX INFO: renamed from: e */
    public boolean f7403e = false;

    /* JADX INFO: renamed from: a */
    public final hp2 m5123a() {
        d41 d41Var = jb0.f6105c;
        d41 d41VarM2183a = d41Var;
        d41 d41VarM2183a2 = d41VarM2183a;
        d41 d41VarM2183a3 = d41VarM2183a2;
        for (Map.Entry entry : this.f7400b.entrySet()) {
            jb0 jb0Var = (jb0) entry.getKey();
            vb0 vb0Var = (vb0) entry.getValue();
            int iOrdinal = vb0Var.ordinal();
            if (iOrdinal == 0) {
                d41VarM2183a3 = d41VarM2183a3.m2183a(jb0Var);
            } else if (iOrdinal == 1) {
                d41VarM2183a = d41VarM2183a.m2183a(jb0Var);
            } else {
                if (iOrdinal != 2) {
                    iw2.m4262l("Encountered invalid change type: %s", vb0Var);
                    throw null;
                }
                d41VarM2183a2 = d41VarM2183a2.m2183a(jb0Var);
            }
        }
        return new hp2(this.f7402d, this.f7403e, d41VarM2183a, d41VarM2183a2, d41VarM2183a3);
    }
}
