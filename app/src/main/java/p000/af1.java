package p000;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class af1 {

    /* JADX INFO: renamed from: a */
    public final int f231a;

    /* JADX INFO: renamed from: b */
    public final b41 f232b;

    public af1(int i, b41 b41Var) {
        this.f231a = i;
        this.f232b = b41Var;
    }

    /* JADX INFO: renamed from: a */
    public static af1 m181a(int i, HashMap map) {
        b41 b41VarMo915w = fb0.f3858a;
        for (Map.Entry entry : map.entrySet()) {
            b41VarMo915w = b41VarMo915w.mo915w((jb0) entry.getKey(), ((rv1) entry.getValue()).f11688a);
        }
        return new af1(i, b41VarMo915w);
    }
}
