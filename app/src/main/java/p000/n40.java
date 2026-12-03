package p000;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n40 {

    /* JADX INFO: renamed from: c */
    public static final mg3 f8200c = new mg3(String.valueOf(','), 8);

    /* JADX INFO: renamed from: d */
    public static final n40 f8201d = new n40(po2.f10419b, false, new n40(new w11(13), true, new n40()));

    /* JADX INFO: renamed from: a */
    public final Map f8202a;

    /* JADX INFO: renamed from: b */
    public final byte[] f8203b;

    public n40(InterfaceC0959vr interfaceC0959vr, boolean z, n40 n40Var) {
        String strMo6549o = interfaceC0959vr.mo6549o();
        wx0.m8383g("Comma is currently not allowed in message encoding", !strMo6549o.contains(","));
        int size = n40Var.f8202a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(n40Var.f8202a.containsKey(interfaceC0959vr.mo6549o()) ? size : size + 1);
        for (m40 m40Var : n40Var.f8202a.values()) {
            String strMo6549o2 = m40Var.f7616a.mo6549o();
            if (!strMo6549o2.equals(strMo6549o)) {
                linkedHashMap.put(strMo6549o2, new m40(m40Var.f7616a, m40Var.f7617b));
            }
        }
        linkedHashMap.put(strMo6549o, new m40(interfaceC0959vr, z));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.f8202a = mapUnmodifiableMap;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((m40) entry.getValue()).f7617b) {
                hashSet.add((String) entry.getKey());
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        mg3 mg3Var = f8200c;
        mg3Var.getClass();
        Iterator it = setUnmodifiableSet.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) mg3Var.f7790b);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            this.f8203b = sb.toString().getBytes(Charset.forName("US-ASCII"));
        } catch (IOException e) {
            C0933v1.m7857d(e);
            throw null;
        }
    }

    public n40() {
        this.f8202a = new LinkedHashMap(0);
        this.f8203b = new byte[0];
    }
}
