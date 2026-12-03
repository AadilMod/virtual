package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class gw0 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final kw0 f4709a;

    /* JADX INFO: renamed from: b */
    public kw0 f4710b;

    public gw0(kw0 kw0Var) {
        this.f4709a = kw0Var;
        if (kw0Var.m4887l()) {
            pt1.m6581o("Default instance must be immutable.");
            throw null;
        }
        this.f4710b = kw0Var.m4889n();
    }

    /* JADX INFO: renamed from: f */
    public static void m3523f(kw0 kw0Var, kw0 kw0Var2) {
        u02 u02Var = u02.f12596c;
        u02Var.getClass();
        u02Var.m7612a(kw0Var.getClass()).mo4520a(kw0Var, kw0Var2);
    }

    /* JADX INFO: renamed from: g */
    public static void m3524g(int i, List list) {
        String str = "Element at index " + (list.size() - i) + " is null.";
        for (int size = list.size() - 1; size >= i; size--) {
            list.remove(size);
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: b */
    public final kw0 m3525b() {
        kw0 kw0VarM3526c = m3526c();
        kw0VarM3526c.getClass();
        if (kw0.m4880k(kw0VarM3526c, true)) {
            return kw0VarM3526c;
        }
        throw new du2();
    }

    /* JADX INFO: renamed from: c */
    public final kw0 m3526c() {
        boolean zM4887l = this.f4710b.m4887l();
        kw0 kw0Var = this.f4710b;
        if (!zM4887l) {
            return kw0Var;
        }
        kw0Var.getClass();
        u02 u02Var = u02.f12596c;
        u02Var.getClass();
        u02Var.m7612a(kw0Var.getClass()).mo4521b(kw0Var);
        kw0Var.m4888m();
        return this.f4710b;
    }

    public final Object clone() {
        gw0 gw0Var = (gw0) this.f4709a.mo5h(5);
        gw0Var.f4710b = m3526c();
        return gw0Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m3527d() {
        if (this.f4710b.m4887l()) {
            return;
        }
        kw0 kw0VarM4889n = this.f4709a.m4889n();
        m3523f(kw0VarM4889n, this.f4710b);
        this.f4710b = kw0VarM4889n;
    }

    /* JADX INFO: renamed from: e */
    public final void m3528e(kw0 kw0Var) {
        kw0 kw0Var2 = this.f4709a;
        if (kw0Var != null && !kw0Var2.getClass().isInstance(kw0Var)) {
            pt1.m6581o("mergeFrom(MessageLite) can only merge messages of the same type.");
        } else {
            if (kw0Var2.equals(kw0Var)) {
                return;
            }
            m3527d();
            m3523f(this.f4710b, kw0Var);
        }
    }
}
