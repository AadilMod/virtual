package p000;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: zj */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1099zj extends oi2, ReadableByteChannel {
    /* JADX INFO: renamed from: d */
    boolean mo5216d(long j);

    /* JADX INFO: renamed from: e */
    C0110cl mo5217e(long j);

    /* JADX INFO: renamed from: h */
    String mo5220h();

    /* JADX INFO: renamed from: i */
    C0802rj mo5221i();

    /* JADX INFO: renamed from: j */
    boolean mo5222j();

    /* JADX INFO: renamed from: k */
    byte[] mo5223k(long j);

    /* JADX INFO: renamed from: l */
    int mo5224l(wu1 wu1Var);

    /* JADX INFO: renamed from: n */
    String mo5225n(long j);

    /* JADX INFO: renamed from: q */
    void mo5226q(long j);

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j);

    /* JADX INFO: renamed from: t */
    long mo5227t();

    /* JADX INFO: renamed from: u */
    String mo5228u(Charset charset);

    /* JADX INFO: renamed from: v */
    InputStream mo5229v();
}
