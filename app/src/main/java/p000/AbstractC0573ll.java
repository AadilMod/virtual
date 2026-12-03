package p000;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: ll */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0573ll implements da1, Serializable {
    public static final Object NO_RECEIVER = C0536kl.f6833a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient da1 reflected;
    private final String signature;

    public AbstractC0573ll(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // p000.da1
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p000.da1
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public da1 compute() {
        da1 da1Var = this.reflected;
        if (da1Var != null) {
            return da1Var;
        }
        da1 da1VarComputeReflected = computeReflected();
        this.reflected = da1VarComputeReflected;
        return da1VarComputeReflected;
    }

    public abstract da1 computeReflected();

    public GenericDeclaration findJavaDeclaration() {
        ea1 owner = getOwner();
        String signature = getSignature();
        signature.getClass();
        if (!(owner instanceof InterfaceC0808rp)) {
            return null;
        }
        String strM272a0 = al2.m272a0(signature, '(');
        if (strM272a0.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + owner + '/' + signature);
        }
        Method[] declaredMethods = ((InterfaceC0808rp) owner).mo7072a().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (mb1.m5298b(method.getName(), strM272a0)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    mb1.m5297a(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                mb1.m5297a(sb, returnType);
                if (sb.toString().equals(signature)) {
                    return method;
                }
            }
        }
        return null;
    }

    @Override // p000.ca1
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // p000.da1
    public String getName() {
        return this.name;
    }

    public ea1 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return y52.m8739a(cls);
        }
        y52.f14739a.getClass();
        return new tv1(cls);
    }

    @Override // p000.da1
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract da1 getReflected();

    @Override // p000.da1
    public ia1 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p000.da1
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p000.da1
    public ja1 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p000.da1
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p000.da1
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p000.da1
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
