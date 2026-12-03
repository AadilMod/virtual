package p000;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ln3 extends EncodedKeySpec {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7365a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ln3(byte[] bArr, int i) {
        super(bArr);
        this.f7365a = i;
    }

    @Override // java.security.spec.EncodedKeySpec
    public final String getFormat() {
        switch (this.f7365a) {
        }
        return "raw";
    }
}
