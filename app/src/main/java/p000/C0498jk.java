package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: jk */
/* JADX INFO: loaded from: classes.dex */
public final class C0498jk implements m82 {

    /* JADX INFO: renamed from: f */
    public static final vg3 f6228f = new vg3(11);

    /* JADX INFO: renamed from: g */
    public static final C0462ik f6229g = new C0462ik(0);

    /* JADX INFO: renamed from: a */
    public final Context f6230a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f6231b;

    /* JADX INFO: renamed from: e */
    public final te0 f6234e;

    /* JADX INFO: renamed from: d */
    public final vg3 f6233d = f6228f;

    /* JADX INFO: renamed from: c */
    public final C0462ik f6232c = f6229g;

    public C0498jk(Context context, ArrayList arrayList, InterfaceC0533ki interfaceC0533ki, cw1 cw1Var) {
        this.f6230a = context.getApplicationContext();
        this.f6231b = arrayList;
        this.f6234e = new te0(9, interfaceC0533ki, cw1Var);
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) {
        rx0 rx0Var;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        C0462ik c0462ik = this.f6232c;
        synchronized (c0462ik) {
            try {
                rx0 rx0Var2 = (rx0) c0462ik.f5629a.poll();
                if (rx0Var2 == null) {
                    rx0Var2 = new rx0();
                }
                rx0Var = rx0Var2;
                rx0Var.f11710b = null;
                Arrays.fill(rx0Var.f11709a, (byte) 0);
                rx0Var.f11711c = new qx0();
                rx0Var.f11712d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                rx0Var.f11710b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                rx0Var.f11710b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return m4490c(byteBuffer, i, i2, rx0Var, xu1Var);
        } finally {
            this.f6232c.m4129a(rx0Var);
        }
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final boolean mo3084b(Object obj, xu1 xu1Var) {
        return !((Boolean) xu1Var.m8648c(sx0.f12152b)).booleanValue() && e20.m2569y(this.f6231b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    /* JADX INFO: renamed from: c */
    public final kx0 m4490c(ByteBuffer byteBuffer, int i, int i2, rx0 rx0Var, xu1 xu1Var) {
        boolean zIsLoggable;
        int i3 = sf1.f11944a;
        SystemClock.elapsedRealtimeNanos();
        try {
            qx0 qx0VarM7099b = rx0Var.m7099b();
            if (qx0VarM7099b.f11260c > 0 && qx0VarM7099b.f11259b == 0) {
                Bitmap.Config config = xu1Var.m8648c(sx0.f12151a) == h40.f4825b ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iMin = Math.min(qx0VarM7099b.f11264g / i2, qx0VarM7099b.f11263f / i);
                int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
                Log.isLoggable("BufferGifDecoder", 2);
                vg3 vg3Var = this.f6233d;
                te0 te0Var = this.f6234e;
                vg3Var.getClass();
                lj2 lj2Var = new lj2(te0Var, qx0VarM7099b, byteBuffer, iMax);
                lj2Var.m5089c(config);
                lj2Var.f7299k = (lj2Var.f7299k + 1) % lj2Var.f7300l.f11260c;
                Bitmap bitmapM5088b = lj2Var.m5088b();
                if (bitmapM5088b != null) {
                    return new kx0(new jx0(new C1085z5(new px0(ComponentCallbacks2C0115a.m1489a(this.f6230a), lj2Var, i, i2, bitmapM5088b), 1)), 0);
                }
                if (zIsLoggable) {
                    return null;
                }
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}
