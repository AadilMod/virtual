package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: tp */
/* JADX INFO: loaded from: classes.dex */
public final class C0883tp {

    /* JADX INFO: renamed from: a */
    public final HashMap f12472a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f12473b;

    public C0883tp(HashMap map) {
        this.f12473b = map;
        for (Map.Entry entry : map.entrySet()) {
            vb1 vb1Var = (vb1) entry.getValue();
            List arrayList = (List) this.f12472a.get(vb1Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f12472a.put(vb1Var, arrayList);
            }
            arrayList.add((C0920up) entry.getKey());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7577a(List list, hc1 hc1Var, vb1 vb1Var, gc1 gc1Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0920up c0920up = (C0920up) list.get(size);
                Method method = c0920up.f12908b;
                try {
                    int i = c0920up.f12907a;
                    if (i == 0) {
                        method.invoke(gc1Var, null);
                    } else if (i == 1) {
                        method.invoke(gc1Var, hc1Var);
                    } else if (i == 2) {
                        method.invoke(gc1Var, hc1Var, vb1Var);
                    }
                } catch (IllegalAccessException e) {
                    qm0.m6797h(e);
                    return;
                } catch (InvocationTargetException e2) {
                    C0933v1.m7863j("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
