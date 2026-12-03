package p000;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* JADX INFO: renamed from: hc */
/* JADX INFO: loaded from: classes.dex */
public final class C0418hc {

    /* JADX INFO: renamed from: c */
    public static final Logger f4913c = Logger.getLogger(C0418hc.class.getName());

    /* JADX INFO: renamed from: a */
    public final String f4914a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f4915b;

    public C0418hc(long j) {
        AtomicLong atomicLong = new AtomicLong();
        this.f4915b = atomicLong;
        wx0.m8383g("value must be positive", j > 0);
        this.f4914a = "keepalive time nanos";
        atomicLong.set(j);
    }
}
