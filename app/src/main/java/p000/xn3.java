package p000;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class xn3 {

    /* JADX INFO: renamed from: c */
    public static final Logger f14523c = Logger.getLogger(xn3.class.getName());

    /* JADX INFO: renamed from: d */
    public static final xn3 f14524d = new xn3();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f14525a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f14526b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final do3 m8617a(Class cls, String str) throws GeneralSecurityException {
        do3 do3VarM8620d = m8620d(str);
        if (do3VarM8620d.f3102b.equals(cls)) {
            return do3VarM8620d;
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(do3VarM8620d.getClass());
        String string = do3VarM8620d.f3102b.toString();
        StringBuilder sbM5074o = li2.m5074o("Primitive type ", name, " not supported by key manager of type ", strValueOf, ", which only supports: ");
        sbM5074o.append(string);
        throw new GeneralSecurityException(sbM5074o.toString());
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8618b(do3 do3Var, boolean z) {
        m8619c(do3Var, 1, z);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m8619c(do3 do3Var, int i, boolean z) {
        if (!xk1.m8579O(i)) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        m8621e(do3Var, z);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized do3 m8620d(String str) {
        ConcurrentHashMap concurrentHashMap;
        concurrentHashMap = this.f14525a;
        if (!concurrentHashMap.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (do3) concurrentHashMap.get(str);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m8621e(do3 do3Var, boolean z) {
        try {
            String str = do3Var.f3101a;
            if (z) {
                ConcurrentHashMap concurrentHashMap = this.f14526b;
                if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
                }
            }
            ConcurrentHashMap concurrentHashMap2 = this.f14525a;
            do3 do3Var2 = (do3) concurrentHashMap2.get(str);
            if (do3Var2 != null && !do3Var2.getClass().equals(do3Var.getClass())) {
                f14523c.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(str));
                throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + do3Var2.getClass().getName() + ", cannot be re-registered with " + do3Var.getClass().getName());
            }
            concurrentHashMap2.putIfAbsent(str, do3Var);
            this.f14526b.put(str, Boolean.valueOf(z));
        } catch (Throwable th) {
            throw th;
        }
    }
}
