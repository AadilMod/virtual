package p000;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class l82 implements na1 {

    /* JADX INFO: renamed from: j */
    public static final pg1 f7123j = new pg1(50);

    /* JADX INFO: renamed from: b */
    public final cw1 f7124b;

    /* JADX INFO: renamed from: c */
    public final na1 f7125c;

    /* JADX INFO: renamed from: d */
    public final na1 f7126d;

    /* JADX INFO: renamed from: e */
    public final int f7127e;

    /* JADX INFO: renamed from: f */
    public final int f7128f;

    /* JADX INFO: renamed from: g */
    public final Class f7129g;

    /* JADX INFO: renamed from: h */
    public final xu1 f7130h;

    /* JADX INFO: renamed from: i */
    public final hs2 f7131i;

    public l82(cw1 cw1Var, na1 na1Var, na1 na1Var2, int i, int i2, hs2 hs2Var, Class cls, xu1 xu1Var) {
        this.f7124b = cw1Var;
        this.f7125c = na1Var;
        this.f7126d = na1Var2;
        this.f7127e = i;
        this.f7128f = i2;
        this.f7131i = hs2Var;
        this.f7129g = cls;
        this.f7130h = xu1Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        Object objM2042i;
        cw1 cw1Var = this.f7124b;
        synchronized (cw1Var) {
            mg1 mg1Var = (mg1) cw1Var.f2741e;
            ly1 ly1VarM5338j0 = (ly1) ((ArrayDeque) mg1Var.f8967a).poll();
            if (ly1VarM5338j0 == null) {
                ly1VarM5338j0 = mg1Var.m5338j0();
            }
            lg1 lg1Var = (lg1) ly1VarM5338j0;
            lg1Var.f7231b = 8;
            lg1Var.f7232c = byte[].class;
            objM2042i = cw1Var.m2042i(lg1Var, byte[].class);
        }
        byte[] bArr = (byte[]) objM2042i;
        ByteBuffer.wrap(bArr).putInt(this.f7127e).putInt(this.f7128f).array();
        this.f7126d.mo1286b(messageDigest);
        this.f7125c.mo1286b(messageDigest);
        messageDigest.update(bArr);
        hs2 hs2Var = this.f7131i;
        if (hs2Var != null) {
            hs2Var.mo1286b(messageDigest);
        }
        this.f7130h.mo1286b(messageDigest);
        pg1 pg1Var = f7123j;
        Class cls = this.f7129g;
        byte[] bytes = (byte[]) pg1Var.m6476a(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(na1.f8329a);
            pg1Var.m6478d(cls, bytes);
        }
        messageDigest.update(bytes);
        this.f7124b.m2053y(bArr);
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof l82) {
            l82 l82Var = (l82) obj;
            if (this.f7128f == l82Var.f7128f && this.f7127e == l82Var.f7127e && iw2.m4255d(this.f7131i, l82Var.f7131i) && this.f7129g.equals(l82Var.f7129g) && this.f7125c.equals(l82Var.f7125c) && this.f7126d.equals(l82Var.f7126d) && this.f7130h.equals(l82Var.f7130h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        int iHashCode = ((((this.f7126d.hashCode() + (this.f7125c.hashCode() * 31)) * 31) + this.f7127e) * 31) + this.f7128f;
        hs2 hs2Var = this.f7131i;
        if (hs2Var != null) {
            iHashCode = (iHashCode * 31) + hs2Var.hashCode();
        }
        int iHashCode2 = this.f7129g.hashCode();
        return this.f7130h.f14589b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f7125c + ", signature=" + this.f7126d + ", width=" + this.f7127e + ", height=" + this.f7128f + ", decodedResourceClass=" + this.f7129g + ", transformation='" + this.f7131i + "', options=" + this.f7130h + '}';
    }
}
