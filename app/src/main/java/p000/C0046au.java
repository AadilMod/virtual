package p000;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: renamed from: au */
/* JADX INFO: loaded from: classes.dex */
public final class C0046au {

    /* JADX INFO: renamed from: a */
    public String f1009a = null;

    /* JADX INFO: renamed from: b */
    public final HashSet f1010b;

    /* JADX INFO: renamed from: c */
    public final HashSet f1011c;

    /* JADX INFO: renamed from: d */
    public int f1012d;

    /* JADX INFO: renamed from: e */
    public int f1013e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0813ru f1014f;

    /* JADX INFO: renamed from: g */
    public final HashSet f1015g;

    public C0046au(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.f1010b = hashSet;
        this.f1011c = new HashSet();
        this.f1012d = 0;
        this.f1013e = 0;
        this.f1015g = new HashSet();
        hashSet.add(d22.m2178a(cls));
        for (Class cls2 : clsArr) {
            xx0.m8675c(cls2, "Null interface");
            this.f1010b.add(d22.m2178a(cls2));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m726a(g70 g70Var) {
        if (this.f1010b.contains(g70Var.f4381a)) {
            pt1.m6581o("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.f1011c.add(g70Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0083bu m727b() {
        if (this.f1014f != null) {
            return new C0083bu(this.f1009a, new HashSet(this.f1010b), new HashSet(this.f1011c), this.f1012d, this.f1013e, this.f1014f, this.f1015g);
        }
        C0933v1.m7860g("Missing required property: factory.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m728c(int i) {
        if (this.f1012d == 0) {
            this.f1012d = i;
        } else {
            C0933v1.m7860g("Instantiation type has already been set.");
        }
    }

    public C0046au(d22 d22Var, d22[] d22VarArr) {
        HashSet hashSet = new HashSet();
        this.f1010b = hashSet;
        this.f1011c = new HashSet();
        this.f1012d = 0;
        this.f1013e = 0;
        this.f1015g = new HashSet();
        hashSet.add(d22Var);
        for (d22 d22Var2 : d22VarArr) {
            xx0.m8675c(d22Var2, "Null interface");
        }
        Collections.addAll(this.f1010b, d22VarArr);
    }
}
