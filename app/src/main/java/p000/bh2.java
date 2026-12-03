package p000;

/* JADX INFO: loaded from: classes.dex */
public enum bh2 implements r90 {
    SUBCHANNEL_SHUTDOWN("subchannel shutdown"),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTION_RESET("connection reset"),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTION_TIMED_OUT("connection timed out"),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECTION_ABORTED("connection aborted"),
    /* JADX INFO: Fake field, exist only in values array */
    SOCKET_ERROR("socket error"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN("unknown");


    /* JADX INFO: renamed from: a */
    public final String f1293a;

    bh2(String str) {
        this.f1293a = str;
    }

    @Override // p000.r90
    /* JADX INFO: renamed from: a */
    public final String mo1046a() {
        return this.f1293a;
    }
}
