package p000;

import android.os.Bundle;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o42 implements cc1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8841a;

    /* JADX INFO: renamed from: b */
    public final Object f8842b;

    public /* synthetic */ o42(Object obj, int i) {
        this.f8841a = i;
        this.f8842b = obj;
    }

    @Override // p000.cc1
    /* JADX INFO: renamed from: f */
    public final void mo1375f(hc1 hc1Var, vb1 vb1Var) {
        View view;
        int i = this.f8841a;
        Object obj = this.f8842b;
        switch (i) {
            case 0:
                rc2 rc2Var = (rc2) obj;
                if (vb1Var != vb1.ON_CREATE) {
                    C0933v1.m7857d("Next event must be ON_CREATE");
                    return;
                }
                hc1Var.mo3682i().m4450f(this);
                Bundle bundleM2839l = rc2Var.mo3846b().m2839l("androidx.savedstate.Restarter");
                if (bundleM2839l == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleM2839l.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    C0933v1.m7860g("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = stringArrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    String str = stringArrayList.get(i2);
                    i2++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, o42.class.getClassLoader()).asSubclass(oc2.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                if (!(rc2Var instanceof tz2)) {
                                    pt1.m6574f(rc2Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                    return;
                                }
                                sz2 sz2VarMo3848g = ((tz2) rc2Var).mo3848g();
                                ev1 ev1VarMo3846b = rc2Var.mo3846b();
                                sz2VarMo3848g.getClass();
                                LinkedHashMap linkedHashMap = sz2VarMo3848g.f12166a;
                                for (String str3 : new HashSet(linkedHashMap.keySet())) {
                                    str3.getClass();
                                    oz2 oz2Var = (oz2) linkedHashMap.get(str3);
                                    if (oz2Var != null) {
                                        lt2.m5161f(oz2Var, ev1VarMo3846b, rc2Var.mo3682i());
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    ev1VarMo3846b.m2827K();
                                }
                            } catch (Exception e) {
                                C0933v1.m7863j(li2.m5067h("Failed to instantiate ", str2), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        C0933v1.m7863j(hl0.m3742g("Class ", str2, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                ks0 ks0Var = (ks0) obj;
                if (ks0Var.f8039e == null) {
                    C0471iu c0471iu = (C0471iu) ks0Var.getLastNonConfigurationInstance();
                    if (c0471iu != null) {
                        ks0Var.f8039e = c0471iu.f5816a;
                    }
                    if (ks0Var.f8039e == null) {
                        ks0Var.f8039e = new sz2();
                    }
                }
                ks0Var.f7459a.m4450f(this);
                return;
            case 2:
                new HashMap();
                ew0[] ew0VarArr = (ew0[]) obj;
                if (ew0VarArr.length > 0) {
                    ew0 ew0Var = ew0VarArr[0];
                    throw null;
                }
                if (ew0VarArr.length <= 0) {
                    return;
                }
                ew0 ew0Var2 = ew0VarArr[0];
                throw null;
            case 3:
                if (vb1Var != vb1.ON_STOP || (view = ((hs0) obj).f5168N) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            default:
                if (vb1Var != vb1.ON_CREATE) {
                    pt1.m6574f(vb1Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    hc1Var.mo3682i().m4450f(this);
                    ((mc2) obj).m5324b();
                    return;
                }
        }
    }
}
