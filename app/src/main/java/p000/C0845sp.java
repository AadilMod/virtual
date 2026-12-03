package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: sp */
/* JADX INFO: loaded from: classes.dex */
public final class C0845sp implements InterfaceC0808rp, ea1, ca1 {

    /* JADX INFO: renamed from: b */
    public static final Map f12081b;

    /* JADX INFO: renamed from: a */
    public final Class f12082a;

    static {
        List listM5682E = AbstractC0654ns.m5682E(tt0.class, vt0.class, ju0.class, lu0.class, nu0.class, ou0.class, pu0.class, qu0.class, ru0.class, su0.class, ut0.class, wt0.class, xt0.class, yt0.class, zt0.class, au0.class, bu0.class, cu0.class, du0.class, eu0.class, gu0.class, hu0.class, iu0.class);
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM5682E, 10));
        int i = 0;
        for (Object obj : listM5682E) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC0654ns.m5684G();
                throw null;
            }
            arrayList.add(new wv1((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        f12081b = ui1.m7724U(arrayList);
    }

    public C0845sp(Class cls) {
        cls.getClass();
        this.f12082a = cls;
    }

    @Override // p000.InterfaceC0808rp
    /* JADX INFO: renamed from: a */
    public final Class mo7072a() {
        return this.f12082a;
    }

    /* JADX INFO: renamed from: b */
    public final String m7339b() {
        String strM6908s;
        Class cls = this.f12082a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strM6908s2 = r43.m6908s(cls.getName());
                return strM6908s2 == null ? cls.getSimpleName() : strM6908s2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strM6908s = r43.m6908s(componentType.getName())) != null) {
                strConcat = strM6908s.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return al2.m271Z(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int iM257L = al2.m257L(simpleName, '$', 0, 6);
            return iM257L == -1 ? simpleName : simpleName.substring(iM257L + 1, simpleName.length());
        }
        return al2.m271Z(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0845sp) && dy0.m2459j(this).equals(dy0.m2459j((C0845sp) obj));
    }

    public final int hashCode() {
        return dy0.m2459j(this).hashCode();
    }

    public final String toString() {
        return this.f12082a.toString() + " (Kotlin reflection is not available)";
    }
}
