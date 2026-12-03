package p000;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.C0116a;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: kk */
/* JADX INFO: loaded from: classes.dex */
public final class C0535kk implements o20 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6812a;

    public /* synthetic */ C0535kk(int i) {
        this.f6812a = i;
    }

    @Override // p000.o20
    /* JADX INFO: renamed from: a */
    public final Class mo4796a() {
        switch (this.f6812a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // p000.o20
    /* JADX INFO: renamed from: b */
    public final p20 mo4797b(Object obj) {
        switch (this.f6812a) {
            case 0:
                return new ja2((ByteBuffer) obj, 11);
            case 1:
                return new q20(obj);
            default:
                return new C0116a((ParcelFileDescriptor) obj);
        }
    }
}
