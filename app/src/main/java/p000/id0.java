package p000;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class id0 extends e20 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f5480j;

    public /* synthetic */ id0(int i) {
        this.f5480j = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.e20
    /* JADX INFO: renamed from: T */
    public final void mo2570T(Drawable drawable, float f) {
        switch (this.f5480j) {
            case 0:
                ((View) drawable).setAlpha(f);
                break;
            case 1:
                ((View) drawable).setScaleX(f);
                break;
            case 2:
                ((View) drawable).setScaleY(f);
                break;
            case 3:
                ((View) drawable).setRotation(f);
                break;
            case 4:
                ((View) drawable).setRotationX(f);
                break;
            default:
                ((View) drawable).setRotationY(f);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.e20
    /* JADX INFO: renamed from: z */
    public final float mo2571z(Drawable drawable) {
        switch (this.f5480j) {
            case 0:
                return ((View) drawable).getAlpha();
            case 1:
                return ((View) drawable).getScaleX();
            case 2:
                return ((View) drawable).getScaleY();
            case 3:
                return ((View) drawable).getRotation();
            case 4:
                return ((View) drawable).getRotationX();
            default:
                return ((View) drawable).getRotationY();
        }
    }
}
