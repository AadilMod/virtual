package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class zk0 implements m82 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15590a;

    public /* synthetic */ zk0(int i) {
        this.f15590a = i;
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) {
        switch (this.f15590a) {
            case 0:
                return new C0937v5((File) obj);
            case 1:
                return new C0937v5((Bitmap) obj, 3);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new kx0(drawable, 1);
                }
                return null;
        }
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ boolean mo3084b(Object obj, xu1 xu1Var) {
        switch (this.f15590a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }
}
