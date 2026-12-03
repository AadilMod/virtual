package p000;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: hk */
/* JADX INFO: loaded from: classes.dex */
public final class C0426hk implements h20 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5014a;

    /* JADX INFO: renamed from: b */
    public final Object f5015b;

    public /* synthetic */ C0426hk(Object obj, int i) {
        this.f5014a = i;
        this.f5015b = obj;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: a */
    public final Class mo249a() {
        switch (this.f5014a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f5015b.getClass();
        }
    }

    @Override // p000.h20
    public final void cancel() {
        int i = this.f5014a;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        int i = this.f5014a;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) {
        int i = this.f5014a;
        Object obj = this.f5015b;
        switch (i) {
            case 0:
                try {
                    g20Var.mo878f(AbstractC0646nk.m5636a((File) obj));
                } catch (IOException e) {
                    Log.isLoggable("ByteBufferFileLoader", 3);
                    g20Var.mo877c(e);
                    return;
                }
                break;
            default:
                g20Var.mo878f(obj);
                break;
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        switch (this.f5014a) {
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    private final void m3728b() {
    }

    /* JADX INFO: renamed from: c */
    private final void m3729c() {
    }

    /* JADX INFO: renamed from: f */
    private final void m3730f() {
    }

    /* JADX INFO: renamed from: h */
    private final void m3731h() {
    }
}
