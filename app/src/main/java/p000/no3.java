package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class no3 {

    /* JADX INFO: renamed from: b */
    public static final no3 f8608b = new no3();

    /* JADX INFO: renamed from: a */
    public final AtomicReference f8609a = new AtomicReference(new ap3(new sy2(29)));

    /* JADX INFO: renamed from: a */
    public final Object m5662a(ye3 ye3Var, Class cls) throws GeneralSecurityException {
        ap3 ap3Var = (ap3) this.f8609a.get();
        ap3Var.getClass();
        zo3 zo3Var = new zo3(ye3Var.getClass(), cls);
        HashMap map = ap3Var.f924a;
        if (map.containsKey(zo3Var)) {
            return ((xo3) map.get(zo3Var)).f14532c.mo1127c(ye3Var);
        }
        throw new GeneralSecurityException(hl0.m3742g("No PrimitiveConstructor for ", zo3Var.toString(), " available, see https://developers.google.com/tink/faq/registration_errors"));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m5663b(xo3 xo3Var) {
        AtomicReference atomicReference = this.f8609a;
        sy2 sy2Var = new sy2((ap3) atomicReference.get());
        sy2Var.m7396x(xo3Var);
        atomicReference.set(new ap3(sy2Var));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m5664c(ei3 ei3Var) {
        Object obj;
        AtomicReference atomicReference = this.f8609a;
        sy2 sy2Var = new sy2((ap3) atomicReference.get());
        HashMap map = (HashMap) sy2Var.f12165c;
        switch (ei3Var.f3518a) {
            case 0:
                obj = ve3.class;
                break;
            case 1:
                obj = bf3.class;
                break;
            case 2:
                obj = cf3.class;
                break;
            case 3:
                obj = df3.class;
                break;
            case 4:
                obj = np3.class;
                break;
            default:
                obj = uf3.class;
                break;
        }
        if (map.containsKey(obj)) {
            ei3 ei3Var2 = (ei3) map.get(obj);
            if (!ei3Var2.equals(ei3Var) || !ei3Var.equals(ei3Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(obj.toString()));
            }
        } else {
            map.put(obj, ei3Var);
        }
        atomicReference.set(new ap3(sy2Var));
    }
}
