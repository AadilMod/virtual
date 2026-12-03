package p000;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class po3 {

    /* JADX INFO: renamed from: a */
    public static final sa3 f10427a = sa3.m7230a(new byte[0]);

    /* JADX INFO: renamed from: a */
    public static final sa3 m6554a(int i) {
        return sa3.m7230a(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    /* JADX INFO: renamed from: b */
    public static final sa3 m6555b(int i) {
        return sa3.m7230a(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
