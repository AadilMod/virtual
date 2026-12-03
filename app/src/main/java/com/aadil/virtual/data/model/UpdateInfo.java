package com.aadil.virtual.data.model;

import p000.li2;
import p000.mb1;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class UpdateInfo {
    private String button;
    private boolean canClose;
    private String message;
    private String url;

    public /* synthetic */ UpdateInfo(String str, boolean z, String str2, String str3, int i, q40 q40Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3);
    }

    public static /* synthetic */ UpdateInfo copy$default(UpdateInfo updateInfo, String str, boolean z, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateInfo.button;
        }
        if ((i & 2) != 0) {
            z = updateInfo.canClose;
        }
        if ((i & 4) != 0) {
            str2 = updateInfo.message;
        }
        if ((i & 8) != 0) {
            str3 = updateInfo.url;
        }
        return updateInfo.copy(str, z, str2, str3);
    }

    public final String component1() {
        return this.button;
    }

    public final boolean component2() {
        return this.canClose;
    }

    public final String component3() {
        return this.message;
    }

    public final String component4() {
        return this.url;
    }

    public final UpdateInfo copy(String str, boolean z, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new UpdateInfo(str, z, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateInfo)) {
            return false;
        }
        UpdateInfo updateInfo = (UpdateInfo) obj;
        return mb1.m5298b(this.button, updateInfo.button) && this.canClose == updateInfo.canClose && mb1.m5298b(this.message, updateInfo.message) && mb1.m5298b(this.url, updateInfo.url);
    }

    public final String getButton() {
        return this.button;
    }

    public final boolean getCanClose() {
        return this.canClose;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode() + li2.m5063d((Boolean.hashCode(this.canClose) + (this.button.hashCode() * 31)) * 31, 31, this.message);
    }

    public final void setButton(String str) {
        str.getClass();
        this.button = str;
    }

    public final void setCanClose(boolean z) {
        this.canClose = z;
    }

    public final void setMessage(String str) {
        str.getClass();
        this.message = str;
    }

    public final void setUrl(String str) {
        str.getClass();
        this.url = str;
    }

    public String toString() {
        return "UpdateInfo(button=" + this.button + ", canClose=" + this.canClose + ", message=" + this.message + ", url=" + this.url + ")";
    }

    public UpdateInfo(String str, boolean z, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.button = str;
        this.canClose = z;
        this.message = str2;
        this.url = str3;
    }

    public UpdateInfo() {
        this(null, false, null, null, 15, null);
    }
}
