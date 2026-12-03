package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ue1 {

    /* JADX INFO: renamed from: a */
    public static final up1 f12760a = new up1(new vg3(28));

    /* JADX INFO: renamed from: a */
    public abstract String mo1027a();

    /* JADX INFO: renamed from: b */
    public abstract v41 mo1028b(f40 f40Var);

    /* JADX INFO: renamed from: c */
    public up1 mo1029c(Map map) {
        return f12760a;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(mo1027a(), "policy");
        y90VarM8980u.m8763h("priority", String.valueOf(5));
        y90VarM8980u.m8762g("available", true);
        return y90VarM8980u.toString();
    }
}
