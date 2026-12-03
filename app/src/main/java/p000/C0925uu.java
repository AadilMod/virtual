package p000;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: uu */
/* JADX INFO: loaded from: classes.dex */
public final class C0925uu implements InterfaceC0656nu {

    /* JADX INFO: renamed from: n */
    public static final C0850su f12993n = new C0850su(0);

    /* JADX INFO: renamed from: a */
    public Object f12994a;

    /* JADX INFO: renamed from: b */
    public Object f12995b = "";

    /* JADX INFO: renamed from: c */
    public Object f12996c;

    /* JADX INFO: renamed from: d */
    public Object f12997d;

    /* JADX INFO: renamed from: e */
    public Object f12998e;

    /* JADX INFO: renamed from: f */
    public Object f12999f;

    /* JADX INFO: renamed from: m */
    public Object f13000m;

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: b */
    public synchronized d12 mo5688b(d22 d22Var) {
        kb1 kb1Var = (kb1) ((HashMap) this.f12996c).get(d22Var);
        if (kb1Var != null) {
            return kb1Var;
        }
        return f12993n;
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: e */
    public vu1 mo5691e(d22 d22Var) {
        d12 d12VarMo5692f = mo5692f(d22Var);
        if (d12VarMo5692f == null) {
            return new vu1(vu1.f13549c, vu1.f13550d);
        }
        return d12VarMo5692f instanceof vu1 ? (vu1) d12VarMo5692f : new vu1(null, d12VarMo5692f);
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: f */
    public synchronized d12 mo5692f(d22 d22Var) {
        xx0.m8675c(d22Var, "Null interface requested.");
        return (d12) ((HashMap) this.f12995b).get(d22Var);
    }

    /* JADX INFO: renamed from: i */
    public ov2 m7805i() {
        wx0.m8393q("Missing required scheme.", ((String) this.f12994a) != null);
        if (((String) this.f12999f) == null) {
            wx0.m8393q("Cannot set port without host.", ((String) this.f13000m) == null);
            wx0.m8393q("Cannot set userInfo without host.", ((String) this.f12998e) == null);
        }
        return new ov2(this);
    }

    /* JADX INFO: renamed from: j */
    public void m7806j(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            C0083bu c0083bu = (C0083bu) entry.getKey();
            d12 d12Var = (d12) entry.getValue();
            int i = c0083bu.f1450d;
            if (i == 1 || (i == 2 && z)) {
                d12Var.get();
            }
        }
        wg0 wg0Var = (wg0) this.f12998e;
        synchronized (wg0Var) {
            try {
                arrayDeque = wg0Var.f13872b;
                if (arrayDeque != null) {
                    wg0Var.f13872b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw hl0.m3739d(it);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m7807k() {
        HashMap map = (HashMap) this.f12995b;
        HashMap map2 = (HashMap) this.f12996c;
        for (C0083bu c0083bu : ((HashMap) this.f12994a).keySet()) {
            for (g70 g70Var : c0083bu.f1449c) {
                boolean z = g70Var.f4382b == 2;
                d22 d22Var = g70Var.f4381a;
                if (z && !map2.containsKey(d22Var)) {
                    Set set = Collections.EMPTY_SET;
                    kb1 kb1Var = new kb1();
                    kb1Var.f6718b = null;
                    kb1Var.f6717a = Collections.newSetFromMap(new ConcurrentHashMap());
                    kb1Var.f6717a.addAll(set);
                    map2.put(d22Var, kb1Var);
                } else if (map.containsKey(d22Var)) {
                    continue;
                } else {
                    int i = g70Var.f4382b;
                    if (i == 1) {
                        throw new i70("Unsatisfied dependency for component " + c0083bu + ": " + d22Var, 2);
                    }
                    if (i != 2) {
                        map.put(d22Var, new vu1(vu1.f13549c, vu1.f13550d));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public ArrayList m7808l(ArrayList arrayList) {
        HashMap map = (HashMap) this.f12995b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0083bu c0083bu = (C0083bu) obj;
            if (c0083bu.f1451e == 0) {
                d12 d12Var = (d12) ((HashMap) this.f12994a).get(c0083bu);
                for (d22 d22Var : c0083bu.f1448b) {
                    if (map.containsKey(d22Var)) {
                        arrayList2.add(new RunnableC0553l1(11, (vu1) ((d12) map.get(d22Var)), d12Var));
                    } else {
                        map.put(d22Var, d12Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: m */
    public ArrayList m7809m() {
        HashMap map = (HashMap) this.f12996c;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.f12994a).entrySet()) {
            C0083bu c0083bu = (C0083bu) entry.getKey();
            if (c0083bu.f1451e != 0) {
                d12 d12Var = (d12) entry.getValue();
                for (d22 d22Var : c0083bu.f1448b) {
                    if (!map2.containsKey(d22Var)) {
                        map2.put(d22Var, new HashSet());
                    }
                    ((Set) map2.get(d22Var)).add(d12Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                kb1 kb1Var = (kb1) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new RunnableC0553l1(12, kb1Var, (d12) it.next()));
                }
            } else {
                d22 d22Var2 = (d22) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                kb1 kb1Var2 = new kb1();
                kb1Var2.f6718b = null;
                kb1Var2.f6717a = Collections.newSetFromMap(new ConcurrentHashMap());
                kb1Var2.f6717a.addAll(set);
                map.put(d22Var2, kb1Var2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public void m7810n(String str) {
        int i;
        String strSubstring;
        int iIndexOf;
        if (str.startsWith("[") && str.endsWith("]") && (iIndexOf = str.indexOf(37)) > 0) {
            ov2.m6356e(str.substring(iIndexOf, str.length() - 1), "scope", ov2.f9980k, null);
        }
        C1029xn c1029xn = l51.f7078a;
        if (str.startsWith("[") && str.endsWith("]")) {
            strSubstring = str.substring(1, str.length() - 1);
            i = 16;
        } else {
            i = 4;
            strSubstring = str;
        }
        byte[] bArrM4960b = l51.m4960b(strSubstring, null);
        if (((bArrM4960b == null || bArrM4960b.length != i) ? null : l51.m4959a(null, bArrM4960b)) == null) {
            ov2.m6356e(str, "host", ov2.f9981l, null);
        }
        this.f12999f = str;
    }

    /* JADX INFO: renamed from: o */
    public void m7811o(String str) {
        if (!str.isEmpty()) {
            if (ov2.f9978i.get(str.charAt(0))) {
                for (int i = 0; i < str.length(); i++) {
                    if (!ov2.f9979j.get(str.charAt(i))) {
                        pt1.m6581o(hl0.m3740e(i, "Invalid character in scheme at index "));
                        return;
                    }
                }
                this.f12994a = str;
                return;
            }
        }
        pt1.m6581o("Scheme must start with an alphabetic char");
    }

    /* JADX INFO: renamed from: p */
    public ya3 m7812p() {
        if (((ya3) this.f13000m) == null) {
            hm0 hm0Var = (hm0) this.f12998e;
            String str = "X" + Integer.toString(((dv1) this.f12997d).f3199b);
            hm0Var.m3763b();
            this.f13000m = new ya3(hm0Var.f5066a, hm0Var, str);
        }
        return (ya3) this.f13000m;
    }
}
