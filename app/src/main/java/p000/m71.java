package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class m71 {

    /* JADX INFO: renamed from: a */
    public static final m71 f7649a = new m71();

    /* JADX INFO: renamed from: a */
    public static void m5268a(ju0 ju0Var) {
        AbstractC0878tk abstractC0878tkMo59z = t62.f12265m.entrySet().iterator();
        abstractC0878tkMo59z.getClass();
        while (abstractC0878tkMo59z.hasNext()) {
            Object next = abstractC0878tkMo59z.next();
            next.getClass();
            Map.Entry entry = (Map.Entry) next;
            Object key = entry.getKey();
            key.getClass();
            Object value = entry.getValue();
            value.getClass();
            ju0Var.invoke(key, value);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m71)) {
            return false;
        }
        t62 t62Var = t62.f12265m;
        return t62Var.equals(t62Var);
    }

    public final int hashCode() {
        return t62.f12265m.hashCode();
    }
}
