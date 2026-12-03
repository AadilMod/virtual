package p000;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sc2 implements rz2 {

    /* JADX INFO: renamed from: a */
    public final Application f11916a;

    /* JADX INFO: renamed from: b */
    public final qz2 f11917b;

    /* JADX INFO: renamed from: c */
    public final Bundle f11918c;

    /* JADX INFO: renamed from: d */
    public final jc1 f11919d;

    /* JADX INFO: renamed from: e */
    public final ev1 f11920e;

    public sc2(Application application, rc2 rc2Var, Bundle bundle) {
        qz2 qz2Var;
        this.f11920e = rc2Var.mo3846b();
        this.f11919d = rc2Var.mo3682i();
        this.f11918c = bundle;
        this.f11916a = application;
        if (application != null) {
            if (qz2.f11299e == null) {
                qz2.f11299e = new qz2(application);
            }
            qz2Var = qz2.f11299e;
            qz2Var.getClass();
        } else {
            qz2Var = new qz2(null);
        }
        this.f11917b = qz2Var;
    }

    @Override // p000.rz2
    /* JADX INFO: renamed from: a */
    public final oz2 mo1891a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m7234c(cls, canonicalName);
        }
        pt1.m6581o("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // p000.rz2
    /* JADX INFO: renamed from: b */
    public final oz2 mo2253b(Class cls, jp1 jp1Var) {
        sg1 sg1Var = my0.f8102d;
        LinkedHashMap linkedHashMap = jp1Var.f3a;
        String str = (String) linkedHashMap.get(sg1Var);
        if (str == null) {
            C0933v1.m7860g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(yx0.f15145c) == null || linkedHashMap.get(yx0.f15146d) == null) {
            if (this.f11919d != null) {
                return m7234c(cls, str);
            }
            C0933v1.m7860g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(qz2.f11300f);
        boolean zIsAssignableFrom = AbstractC0825s5.class.isAssignableFrom(cls);
        Constructor constructorM7495a = (!zIsAssignableFrom || application == null) ? tc2.m7495a(cls, tc2.f12342b) : tc2.m7495a(cls, tc2.f12341a);
        if (constructorM7495a == null) {
            return this.f11917b.mo2253b(cls, jp1Var);
        }
        return (!zIsAssignableFrom || application == null) ? tc2.m7496b(cls, constructorM7495a, yx0.m8966g(jp1Var)) : tc2.m7496b(cls, constructorM7495a, application, yx0.m8966g(jp1Var));
    }

    /* JADX INFO: renamed from: c */
    public final oz2 m7234c(Class cls, String str) {
        AutoCloseable autoCloseable;
        Application application;
        jc1 jc1Var = this.f11919d;
        if (jc1Var == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0825s5.class.isAssignableFrom(cls);
        Constructor constructorM7495a = (!zIsAssignableFrom || this.f11916a == null) ? tc2.m7495a(cls, tc2.f12342b) : tc2.m7495a(cls, tc2.f12341a);
        if (constructorM7495a == null) {
            if (this.f11916a != null) {
                return this.f11917b.mo1891a(cls);
            }
            if (di1.f3009b == null) {
                di1.f3009b = new di1(15);
            }
            di1.f3009b.getClass();
            return v41.m7888h(cls);
        }
        ev1 ev1Var = this.f11920e;
        ev1Var.getClass();
        jc2 jc2VarM8395s = wx0.m8395s(ev1Var.m2839l(str), this.f11918c);
        kc2 kc2Var = new kc2(str, jc2VarM8395s);
        kc2Var.m4708g(ev1Var, jc1Var);
        wb1 wb1Var = jc1Var.f6123c;
        if (wb1Var == wb1.f13809b || wb1Var.compareTo(wb1.f13811d) >= 0) {
            ev1Var.m2827K();
        } else {
            jc1Var.m4445a(new l50(1, jc1Var, ev1Var));
        }
        oz2 oz2VarM7496b = (!zIsAssignableFrom || (application = this.f11916a) == null) ? tc2.m7496b(cls, constructorM7495a, jc2VarM8395s) : tc2.m7496b(cls, constructorM7495a, application, jc2VarM8395s);
        oz2VarM7496b.getClass();
        pz2 pz2Var = oz2VarM7496b.f10037a;
        if (pz2Var == null) {
            return oz2VarM7496b;
        }
        if (pz2Var.f10606d) {
            pz2.m6615a(kc2Var);
            return oz2VarM7496b;
        }
        synchronized (pz2Var.f10603a) {
            autoCloseable = (AutoCloseable) pz2Var.f10604b.put("androidx.lifecycle.savedstate.vm.tag", kc2Var);
        }
        pz2.m6615a(autoCloseable);
        return oz2VarM7496b;
    }

    @Override // p000.rz2
    /* JADX INFO: renamed from: e */
    public final oz2 mo2255e(C0845sp c0845sp, jp1 jp1Var) {
        return mo2253b(dy0.m2458i(c0845sp), jp1Var);
    }
}
