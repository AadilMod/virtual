package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class t62 implements Map, Serializable {

    /* JADX INFO: renamed from: m */
    public static final t62 f12265m = new t62(null, new Object[0], 0);

    /* JADX INFO: renamed from: a */
    public transient q62 f12266a;

    /* JADX INFO: renamed from: b */
    public transient r62 f12267b;

    /* JADX INFO: renamed from: c */
    public transient s62 f12268c;

    /* JADX INFO: renamed from: d */
    public final transient Object f12269d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f12270e;

    /* JADX INFO: renamed from: f */
    public final transient int f12271f;

    public t62(Object obj, Object[] objArr, int i) {
        this.f12269d = obj;
        this.f12270e = objArr;
        this.f12271f = i;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r5v4 ??, r5v9 ??, r5v5 ??, r5v13 ??, r5v6 ??, r5v7 ??, r5v8 ??, r5v16 ??, r5v10 ??, r5v12 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:818)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        */
    /* JADX INFO: renamed from: b */
    public static p000.t62 m7423b(java.util.HashMap r18) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.t62.m7423b(java.util.HashMap):t62");
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final a41 entrySet() {
        q62 q62Var = this.f12266a;
        if (q62Var != null) {
            return q62Var;
        }
        q62 q62Var2 = new q62(this, this.f12270e, this.f12271f);
        this.f12266a = q62Var2;
        return q62Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        s62 s62Var = this.f12268c;
        if (s62Var == null) {
            s62Var = new s62(1, this.f12271f, this.f12270e);
            this.f12268c = s62Var;
        }
        return s62Var.contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.f12270e;
            if (this.f12271f == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f12269d;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iM5154J = lt2.m5154J(obj.hashCode());
                    while (true) {
                        int i = iM5154J & length;
                        int i2 = bArr[i] & 255;
                        if (i2 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i2])) {
                            obj2 = objArr[i2 ^ 1];
                        } else {
                            iM5154J = i + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iM5154J2 = lt2.m5154J(obj.hashCode());
                    while (true) {
                        int i3 = iM5154J2 & length2;
                        int i4 = sArr[i3] & 65535;
                        if (i4 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i4])) {
                            obj2 = objArr[i4 ^ 1];
                        } else {
                            iM5154J2 = i3 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iM5154J3 = lt2.m5154J(obj.hashCode());
                    while (true) {
                        int i5 = iM5154J3 & length3;
                        int i6 = iArr[i5];
                        if (i6 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i6])) {
                            obj2 = objArr[i6 ^ 1];
                        } else {
                            iM5154J3 = i5 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        r62 r62Var = this.f12267b;
        if (r62Var != null) {
            return r62Var;
        }
        r62 r62Var2 = new r62(this, new s62(0, this.f12271f, this.f12270e));
        this.f12267b = r62Var2;
        return r62Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f12271f;
    }

    public final String toString() {
        int i = this.f12271f;
        iw2.m4257g(i, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
        sb.append('{');
        AbstractC0878tk it = ((q62) entrySet()).iterator();
        boolean z = true;
        while (true) {
            AbstractC0515k0 abstractC0515k0 = (AbstractC0515k0) it;
            if (!abstractC0515k0.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) abstractC0515k0.next();
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        s62 s62Var = this.f12268c;
        if (s62Var != null) {
            return s62Var;
        }
        s62 s62Var2 = new s62(1, this.f12271f, this.f12270e);
        this.f12268c = s62Var2;
        return s62Var2;
    }
}
