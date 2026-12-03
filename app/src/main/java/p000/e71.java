package p000;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class e71 {

    /* JADX INFO: renamed from: d */
    public static final Logger f3367d = Logger.getLogger(e71.class.getName());

    /* JADX INFO: renamed from: e */
    public static final e71 f3368e = new e71();

    /* JADX INFO: renamed from: a */
    public final ConcurrentSkipListMap f3369a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f3370b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f3371c;

    public e71() {
        new ConcurrentSkipListMap();
        this.f3369a = new ConcurrentSkipListMap();
        this.f3370b = new ConcurrentHashMap();
        this.f3371c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }
}
