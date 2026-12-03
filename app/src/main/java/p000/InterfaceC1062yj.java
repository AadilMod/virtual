package p000;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: yj */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1062yj extends rh2, WritableByteChannel {
    /* JADX INFO: renamed from: c */
    InterfaceC1062yj mo4955c(long j);

    @Override // p000.rh2, java.io.Flushable
    void flush();

    /* JADX INFO: renamed from: p */
    InterfaceC1062yj mo4957p(C0110cl c0110cl);

    /* JADX INFO: renamed from: r */
    InterfaceC1062yj mo4958r(String str);

    InterfaceC1062yj write(byte[] bArr);

    InterfaceC1062yj writeByte(int i);

    InterfaceC1062yj writeInt(int i);

    InterfaceC1062yj writeShort(int i);
}
