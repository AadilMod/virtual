package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: bu */
/* JADX INFO: loaded from: classes.dex */
public final class C0083bu {

    /* JADX INFO: renamed from: a */
    public final String f1447a;

    /* JADX INFO: renamed from: b */
    public final Set f1448b;

    /* JADX INFO: renamed from: c */
    public final Set f1449c;

    /* JADX INFO: renamed from: d */
    public final int f1450d;

    /* JADX INFO: renamed from: e */
    public final int f1451e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC0813ru f1452f;

    /* JADX INFO: renamed from: g */
    public final Set f1453g;

    public C0083bu(String str, Set set, Set set2, int i, int i2, InterfaceC0813ru interfaceC0813ru, Set set3) {
        this.f1447a = str;
        this.f1448b = Collections.unmodifiableSet(set);
        this.f1449c = Collections.unmodifiableSet(set2);
        this.f1450d = i;
        this.f1451e = i2;
        this.f1452f = interfaceC0813ru;
        this.f1453g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: renamed from: a */
    public static C0046au m1198a(d22 d22Var) {
        return new C0046au(d22Var, new d22[0]);
    }

    /* JADX INFO: renamed from: b */
    public static C0046au m1199b(Class cls) {
        return new C0046au(cls, new Class[0]);
    }

    /* JADX INFO: renamed from: c */
    public static C0083bu m1200c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(d22.m2178a(cls));
        for (Class cls2 : clsArr) {
            xx0.m8675c(cls2, "Null interface");
            hashSet.add(d22.m2178a(cls2));
        }
        return new C0083bu(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C1109zt(obj, 1), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f1448b.toArray()) + ">{" + this.f1450d + ", type=" + this.f1451e + ", deps=" + Arrays.toString(this.f1449c.toArray()) + "}";
    }
}
