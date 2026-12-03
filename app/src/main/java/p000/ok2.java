package p000;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ok2 implements m82 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f9113a;

    /* JADX INFO: renamed from: b */
    public final C0498jk f9114b;

    /* JADX INFO: renamed from: c */
    public final cw1 f9115c;

    public ok2(ArrayList arrayList, C0498jk c0498jk, cw1 cw1Var) {
        this.f9113a = arrayList;
        this.f9114b = c0498jk;
        this.f9115c = cw1Var;
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) {
        byte[] byteArray;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
            }
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.f9114b.mo3083a(ByteBuffer.wrap(byteArray), i, i2, xu1Var);
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final boolean mo3084b(Object obj, xu1 xu1Var) {
        return !((Boolean) xu1Var.m8648c(sx0.f12152b)).booleanValue() && e20.m2568x(this.f9113a, (InputStream) obj, this.f9115c) == ImageHeaderParser$ImageType.GIF;
    }
}
