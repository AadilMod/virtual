package p000;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: hg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0422hg implements InterfaceC0659nx, InterfaceC0512jy, Serializable {
    private final InterfaceC0659nx completion;

    public AbstractC0422hg(InterfaceC0659nx interfaceC0659nx) {
        this.completion = interfaceC0659nx;
    }

    public InterfaceC0659nx create(InterfaceC0659nx interfaceC0659nx) {
        interfaceC0659nx.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // p000.InterfaceC0512jy
    public InterfaceC0512jy getCallerFrame() {
        InterfaceC0659nx interfaceC0659nx = this.completion;
        if (interfaceC0659nx instanceof InterfaceC0512jy) {
            return (InterfaceC0512jy) interfaceC0659nx;
        }
        return null;
    }

    public final InterfaceC0659nx getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strM2583c;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        e40 e40Var = (e40) getClass().getAnnotation(e40.class);
        String str = null;
        if (e40Var == null || e40Var.m2587v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? e40Var.m2585l()[iIntValue] : -1;
        s31 s31Var = lt2.f7450b;
        s31 s31Var2 = lt2.f7451c;
        if (s31Var2 == null) {
            try {
                s31 s31Var3 = new s31(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), 12);
                lt2.f7451c = s31Var3;
                s31Var2 = s31Var3;
            } catch (Exception unused2) {
                lt2.f7451c = s31Var;
                s31Var2 = s31Var;
            }
        }
        if (s31Var2 != s31Var && (method = (Method) s31Var2.f11801b) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) s31Var2.f11802c) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) s31Var2.f11803d;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strM2583c = e40Var.m2583c();
        } else {
            strM2583c = str + '/' + e40Var.m2583c();
        }
        return new StackTraceElement(strM2583c, e40Var.m2586m(), e40Var.m2584f(), i);
    }

    public abstract Object invokeSuspend(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p000.InterfaceC0659nx
    public final void resumeWith(Object obj) {
        ?? r2 = this;
        while (true) {
            AbstractC0422hg abstractC0422hg = (AbstractC0422hg) r2;
            InterfaceC0659nx interfaceC0659nx = abstractC0422hg.completion;
            interfaceC0659nx.getClass();
            try {
                obj = abstractC0422hg.invokeSuspend(obj);
                if (obj == EnumC0475iy.f5865a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new e92(th);
            }
            abstractC0422hg.releaseIntercepted();
            if (!(interfaceC0659nx instanceof AbstractC0422hg)) {
                interfaceC0659nx.resumeWith(obj);
                return;
            }
            r2 = interfaceC0659nx;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        interfaceC0659nx.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
