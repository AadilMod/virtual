package p000;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class zg1 {

    /* JADX INFO: renamed from: a */
    public static final g11 f15489a;

    static {
        String property;
        int i = oo2.f9889a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new C0594m5()).iterator();
            it.getClass();
            Iterator it2 = se2.m7266Y(new C0401gw(new C0417hb(it, 4))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    ((C0594m5) next).getClass();
                    do {
                        ((C0594m5) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            }
            if (((C0594m5) next) == null) {
                C0933v1.m7860g("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                f15489a = new g11(h11.m3590a(mainLooper), false);
            } else {
                C0933v1.m7860g("The main looper is not available");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
