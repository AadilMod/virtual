package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class oo3 {

    /* JADX INFO: renamed from: b */
    public static final oo3 f9890b;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f9891a = new AtomicReference(new ip3(new ya3(9)));

    static {
        try {
            oo3 oo3Var = new oo3();
            oo3Var.m6277c(new ao3(fo3.class, new tk3(13)));
            oo3Var.m6279e(new so3(go3.class, new uk3(13)));
            f9890b = oo3Var;
        } catch (Exception e) {
            xv2.m8667j(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final hg3 m6275a(za3 za3Var) {
        return ((ip3) this.f9891a.get()).mo1793i(za3Var);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m6276b(yn3 yn3Var) {
        AtomicReference atomicReference = this.f9891a;
        ya3 ya3Var = new ya3((ip3) atomicReference.get());
        HashMap map = (HashMap) ya3Var.f14816b;
        String str = yn3Var.f15058a;
        if (map.containsKey(str)) {
            yn3 yn3Var2 = (yn3) map.get(str);
            if (!yn3Var2.equals(yn3Var) || yn3Var != yn3Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(str));
            }
        } else {
            map.put(str, yn3Var);
        }
        atomicReference.set(new ip3(ya3Var));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m6277c(ao3 ao3Var) {
        AtomicReference atomicReference = this.f9891a;
        ya3 ya3Var = new ya3((ip3) atomicReference.get());
        HashMap map = (HashMap) ya3Var.f14817c;
        boolean zContainsKey = map.containsKey(ao3Var.f903a);
        Class cls = ao3Var.f903a;
        if (zContainsKey) {
            ao3 ao3Var2 = (ao3) map.get(cls);
            if (!ao3Var2.equals(ao3Var) || ao3Var != ao3Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(cls.toString()));
            }
        } else {
            map.put(cls, ao3Var);
        }
        atomicReference.set(new ip3(ya3Var));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m6278d(qo3 qo3Var) {
        AtomicReference atomicReference = this.f9891a;
        ya3 ya3Var = new ya3((ip3) atomicReference.get());
        HashMap map = (HashMap) ya3Var.f14819e;
        String str = qo3Var.f11088a;
        if (map.containsKey(str)) {
            qo3 qo3Var2 = (qo3) map.get(str);
            if (!qo3Var2.equals(qo3Var) || qo3Var != qo3Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(str));
            }
        } else {
            map.put(str, qo3Var);
        }
        atomicReference.set(new ip3(ya3Var));
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m6279e(so3 so3Var) {
        AtomicReference atomicReference = this.f9891a;
        ya3 ya3Var = new ya3((ip3) atomicReference.get());
        HashMap map = (HashMap) ya3Var.f14818d;
        boolean zContainsKey = map.containsKey(so3Var.f12079a);
        Class cls = so3Var.f12079a;
        if (zContainsKey) {
            so3 so3Var2 = (so3) map.get(cls);
            if (!so3Var2.equals(so3Var) || so3Var != so3Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(cls.toString()));
            }
        } else {
            map.put(cls, so3Var);
        }
        atomicReference.set(new ip3(ya3Var));
    }
}
