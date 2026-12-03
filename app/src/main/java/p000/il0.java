package p000;

import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class il0 extends ya1 implements vt0 {

    /* JADX INFO: renamed from: b */
    public static final il0 f5651b;

    /* JADX INFO: renamed from: c */
    public static final il0 f5652c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5653a;

    static {
        int i = 1;
        f5651b = new il0(i, 0);
        f5652c = new il0(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il0(int i, int i2) {
        super(i);
        this.f5653a = i2;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        switch (this.f5653a) {
            case 0:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new kh2(absolutePath);
            default:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                return "  " + ((zy1) entry.getKey()).f15782a + " = " + (value instanceof byte[] ? AbstractC0380gb.m3318b0((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
        }
    }
}
