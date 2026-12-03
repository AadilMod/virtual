package p000;

import java.io.File;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class ba1 extends ol0 {
    @Override // p000.ol0
    /* JADX INFO: renamed from: f */
    public final aa1 mo1003f(hw1 hw1Var) {
        return new aa1(new RandomAccessFile(new File(hw1Var.f5263a.m1432G()), "r"));
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
