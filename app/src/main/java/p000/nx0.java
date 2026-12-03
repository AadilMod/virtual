package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class nx0 extends m10 {

    /* JADX INFO: renamed from: d */
    public final Handler f8717d;

    /* JADX INFO: renamed from: e */
    public final int f8718e;

    /* JADX INFO: renamed from: f */
    public final long f8719f;

    /* JADX INFO: renamed from: m */
    public Bitmap f8720m;

    public nx0(Handler handler, int i, long j) {
        this.f8717d = handler;
        this.f8718e = i;
        this.f8719f = j;
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: h */
    public final void mo1113h(Drawable drawable) {
        this.f8720m = null;
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: i */
    public final void mo1114i(Object obj) {
        this.f8720m = (Bitmap) obj;
        Handler handler = this.f8717d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f8719f);
    }
}
