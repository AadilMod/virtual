package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class xu0 extends AbstractC0573ll implements uu0, fa1 {
    private final int arity;

    public xu0(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
    }

    @Override // p000.AbstractC0573ll
    public da1 computeReflected() {
        y52.f14739a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xu0) {
            xu0 xu0Var = (xu0) obj;
            return getName().equals(xu0Var.getName()) && getSignature().equals(xu0Var.getSignature()) && mb1.m5298b(getBoundReceiver(), xu0Var.getBoundReceiver()) && mb1.m5298b(getOwner(), xu0Var.getOwner());
        }
        if (obj instanceof fa1) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p000.uu0
    public int getArity() {
        return this.arity;
    }

    @Override // p000.AbstractC0573ll
    public fa1 getReflected() {
        da1 da1VarCompute = compute();
        if (da1VarCompute != this) {
            return (fa1) da1VarCompute;
        }
        throw new C0586ly("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p000.fa1
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p000.fa1
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p000.fa1
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p000.fa1
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p000.fa1
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        da1 da1VarCompute = compute();
        if (da1VarCompute != this) {
            return da1VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
