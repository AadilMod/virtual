package p000;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ai0 implements q31 {
    @Override // p000.q31
    /* JADX INFO: renamed from: a */
    public final ImageHeaderParser$ImageType mo223a(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: b */
    public final boolean mo224b(InputStream inputStream, cw1 cw1Var) {
        return false;
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: c */
    public final ImageHeaderParser$ImageType mo225c(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: d */
    public final boolean mo226d(ByteBuffer byteBuffer, cw1 cw1Var) {
        return false;
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: e */
    public final int mo227e(InputStream inputStream, cw1 cw1Var) throws Throwable {
        int iM7992e;
        zh0 zh0Var = new zh0(inputStream);
        vh0 vh0VarM9192c = zh0Var.m9192c("Orientation");
        if (vh0VarM9192c == null) {
            iM7992e = 1;
        } else {
            try {
                iM7992e = vh0VarM9192c.m7992e(zh0Var.f15533f);
            } catch (NumberFormatException unused) {
                iM7992e = 1;
            }
        }
        if (iM7992e == 0) {
            return -1;
        }
        return iM7992e;
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: f */
    public final int mo228f(ByteBuffer byteBuffer, cw1 cw1Var) {
        AtomicReference atomicReference = AbstractC0646nk.f8511a;
        return mo227e(new C0572lk(byteBuffer), cw1Var);
    }
}
