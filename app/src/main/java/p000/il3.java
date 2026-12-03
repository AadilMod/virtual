package p000;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class il3 {

    /* JADX INFO: renamed from: a */
    public static final Logger f5656a = Logger.getLogger(il3.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f5657b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static boolean m4154a() {
        return f5657b.get();
    }
}
