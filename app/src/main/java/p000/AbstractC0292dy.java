package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: renamed from: dy */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0292dy {

    /* JADX INFO: renamed from: a */
    public static final List f3231a;

    static {
        try {
            Iterator it = Arrays.asList(new C0631n5()).iterator();
            it.getClass();
            f3231a = se2.m7266Y(new C0401gw(new C0417hb(it, 4)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
