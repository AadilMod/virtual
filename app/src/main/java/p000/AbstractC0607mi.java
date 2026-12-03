package p000;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C0115a;

/* JADX INFO: renamed from: mi */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0607mi implements hs2 {
    @Override // p000.hs2
    /* JADX INFO: renamed from: a */
    public final j82 mo3121a(Context context, j82 j82Var, int i, int i2) {
        if (!iw2.m4229A(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        InterfaceC0533ki interfaceC0533ki = ComponentCallbacks2C0115a.m1489a(context).f1832a;
        Bitmap bitmap = (Bitmap) j82Var.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapMo2786c = mo2786c(interfaceC0533ki, bitmap, i, i2);
        return bitmap.equals(bitmapMo2786c) ? j82Var : C0570li.m5055d(interfaceC0533ki, bitmapMo2786c);
    }

    /* JADX INFO: renamed from: c */
    public abstract Bitmap mo2786c(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap, int i, int i2);
}
