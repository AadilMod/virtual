package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class h02 extends AbstractC0573ll implements ha1 {

    /* JADX INFO: renamed from: a */
    public final boolean f4772a;

    public h02(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.f4772a = false;
    }

    @Override // p000.AbstractC0573ll
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ha1 getReflected() {
        if (this.f4772a) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        da1 da1VarCompute = compute();
        if (da1VarCompute != this) {
            return (ha1) da1VarCompute;
        }
        throw new C0586ly("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // p000.AbstractC0573ll
    public final da1 compute() {
        return this.f4772a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h02) {
            h02 h02Var = (h02) obj;
            return getOwner().equals(h02Var.getOwner()) && getName().equals(h02Var.getName()) && getSignature().equals(h02Var.getSignature()) && mb1.m5298b(getBoundReceiver(), h02Var.getBoundReceiver());
        }
        if (obj instanceof ha1) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        da1 da1VarCompute = compute();
        if (da1VarCompute != this) {
            return da1VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
