package p000;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: w5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0974w5 implements m82 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13712a;

    /* JADX INFO: renamed from: b */
    public final C0097c8 f13713b;

    public /* synthetic */ C0974w5(C0097c8 c0097c8, int i) {
        this.f13712a = i;
        this.f13713b = c0097c8;
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) {
        switch (this.f13712a) {
            case 0:
                return C0097c8.m1321h(ImageDecoder.createSource((ByteBuffer) obj), i, i2, xu1Var);
            default:
                return C0097c8.m1321h(ImageDecoder.createSource(AbstractC0646nk.m5637b((InputStream) obj, false)), i, i2, xu1Var);
        }
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final boolean mo3084b(Object obj, xu1 xu1Var) throws IOException {
        int i = this.f13712a;
        C0097c8 c0097c8 = this.f13713b;
        switch (i) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeM2569y = e20.m2569y((ArrayList) c0097c8.f1599b, (ByteBuffer) obj);
                if (imageHeaderParser$ImageTypeM2569y != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeM2569y == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
            default:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeM2568x = e20.m2568x((ArrayList) c0097c8.f1599b, (InputStream) obj, (cw1) c0097c8.f1600c);
                if (imageHeaderParser$ImageTypeM2568x != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeM2568x == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
        }
    }
}
