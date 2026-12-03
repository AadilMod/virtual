package p000;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: ii */
/* JADX INFO: loaded from: classes.dex */
public final class C0460ii implements m82 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5575a;

    /* JADX INFO: renamed from: b */
    public final Object f5576b;

    public C0460ii(int i) {
        this.f5575a = i;
        switch (i) {
            case 1:
                this.f5576b = new C0460ii(0);
                break;
            default:
                this.f5576b = new vg3(9);
                break;
        }
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) {
        int i3 = this.f5575a;
        Object obj2 = this.f5576b;
        switch (i3) {
            case 0:
                return m4106c(AbstractC0258d.m2121f(obj), i, i2, xu1Var);
            case 1:
                return ((C0460ii) obj2).m4106c(ImageDecoder.createSource((ByteBuffer) obj), i, i2, xu1Var);
            default:
                return C0570li.m5055d((InterfaceC0533ki) obj2, ((lj2) obj).m5088b());
        }
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ boolean mo3084b(Object obj, xu1 xu1Var) {
        switch (this.f5575a) {
            case 0:
                AbstractC0258d.m2138w(obj);
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public C0570li m4106c(ImageDecoder.Source source, int i, int i2, xu1 xu1Var) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new n50(i, i2, xu1Var));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new C0570li((vg3) this.f5576b, bitmapDecodeBitmap);
    }

    public C0460ii(InterfaceC0533ki interfaceC0533ki) {
        this.f5575a = 2;
        this.f5576b = interfaceC0533ki;
    }
}
