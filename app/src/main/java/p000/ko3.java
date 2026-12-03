package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ko3 {

    /* JADX INFO: renamed from: b */
    public static final ko3 f6873b;

    /* JADX INFO: renamed from: a */
    public final HashMap f6874a = new HashMap();

    static {
        eh3 eh3Var = new eh3(21);
        ko3 ko3Var = new ko3();
        try {
            ko3Var.m4844b(go3.class, eh3Var);
            f6873b = ko3Var;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final ye3 m4843a(hg3 hg3Var, Integer num) {
        ye3 ye3VarM2728a;
        synchronized (this) {
            eh3 eh3Var = (eh3) this.f6874a.get(hg3Var.getClass());
            if (eh3Var == null) {
                throw new GeneralSecurityException("Cannot create a new key for parameters " + hg3Var.toString() + ": no key creator for this class was registered.");
            }
            ye3VarM2728a = eh3Var.m2728a(hg3Var, num);
        }
        return ye3VarM2728a;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m4844b(Class cls, eh3 eh3Var) {
        try {
            HashMap map = this.f6874a;
            eh3 eh3Var2 = (eh3) map.get(cls);
            if (eh3Var2 != null && !eh3Var2.equals(eh3Var)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + cls.toString() + " already inserted");
            }
            map.put(cls, eh3Var);
        } catch (Throwable th) {
            throw th;
        }
    }
}
