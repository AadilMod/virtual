package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: renamed from: v5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0937v5 implements j82 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13161a;

    /* JADX INFO: renamed from: b */
    public final Object f13162b;

    public C0937v5(byte[] bArr) {
        this.f13161a = 1;
        f40.m2929f(bArr, "Argument must not be null");
        this.f13162b = bArr;
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: b */
    public final int mo3707b() {
        switch (this.f13161a) {
            case 0:
                return iw2.m4265o(Bitmap.Config.ARGB_8888) * ((AnimatedImageDrawable) this.f13162b).getIntrinsicHeight() * ((AnimatedImageDrawable) this.f13162b).getIntrinsicWidth() * 2;
            case 1:
                return ((byte[]) this.f13162b).length;
            case 2:
                return 1;
            default:
                return iw2.m4264n((Bitmap) this.f13162b);
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: c */
    public final Class mo3708c() {
        switch (this.f13161a) {
            case 0:
                return Drawable.class;
            case 1:
                return byte[].class;
            case 2:
                return ((File) this.f13162b).getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: e */
    public final void mo3710e() {
        switch (this.f13161a) {
            case 0:
                ((AnimatedImageDrawable) this.f13162b).stop();
                ((AnimatedImageDrawable) this.f13162b).clearAnimationCallbacks();
                break;
        }
    }

    @Override // p000.j82
    public final Object get() {
        switch (this.f13161a) {
            case 0:
                return (AnimatedImageDrawable) this.f13162b;
            case 1:
                return (byte[]) this.f13162b;
            case 2:
                return (File) this.f13162b;
            default:
                return (Bitmap) this.f13162b;
        }
    }

    public /* synthetic */ C0937v5(Object obj, int i) {
        this.f13161a = i;
        this.f13162b = obj;
    }

    public C0937v5(File file) {
        this.f13161a = 2;
        f40.m2929f(file, "Argument must not be null");
        this.f13162b = file;
    }

    /* JADX INFO: renamed from: a */
    private final void m7902a() {
    }

    /* JADX INFO: renamed from: d */
    private final void m7903d() {
    }

    /* JADX INFO: renamed from: f */
    private final void m7904f() {
    }
}
