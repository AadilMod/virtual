package com.aadil.virtual.data.model;

import p000.e02;
import p000.li2;
import p000.mb1;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class VipInfo {
    private String amount;
    private DeviceInfo deviceData;
    private boolean deviceReset;
    private long end;
    private String plan;
    private boolean requestedReset;
    private long start;
    private String uniqueDeviceId;

    public /* synthetic */ VipInfo(long j, long j2, boolean z, boolean z2, String str, String str2, String str3, DeviceInfo deviceInfo, int i, q40 q40Var) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? "" : str, (i & 32) != 0 ? "" : str2, (i & 64) != 0 ? "" : str3, (i & 128) != 0 ? null : deviceInfo);
    }

    public static /* synthetic */ VipInfo copy$default(VipInfo vipInfo, long j, long j2, boolean z, boolean z2, String str, String str2, String str3, DeviceInfo deviceInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            j = vipInfo.start;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = vipInfo.end;
        }
        return vipInfo.copy(j3, j2, (i & 4) != 0 ? vipInfo.requestedReset : z, (i & 8) != 0 ? vipInfo.deviceReset : z2, (i & 16) != 0 ? vipInfo.uniqueDeviceId : str, (i & 32) != 0 ? vipInfo.plan : str2, (i & 64) != 0 ? vipInfo.amount : str3, (i & 128) != 0 ? vipInfo.deviceData : deviceInfo);
    }

    public final long component1() {
        return this.start;
    }

    public final long component2() {
        return this.end;
    }

    public final boolean component3() {
        return this.requestedReset;
    }

    public final boolean component4() {
        return this.deviceReset;
    }

    public final String component5() {
        return this.uniqueDeviceId;
    }

    public final String component6() {
        return this.plan;
    }

    public final String component7() {
        return this.amount;
    }

    public final DeviceInfo component8() {
        return this.deviceData;
    }

    public final VipInfo copy(long j, long j2, boolean z, boolean z2, String str, String str2, String str3, DeviceInfo deviceInfo) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new VipInfo(j, j2, z, z2, str, str2, str3, deviceInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VipInfo)) {
            return false;
        }
        VipInfo vipInfo = (VipInfo) obj;
        return this.start == vipInfo.start && this.end == vipInfo.end && this.requestedReset == vipInfo.requestedReset && this.deviceReset == vipInfo.deviceReset && mb1.m5298b(this.uniqueDeviceId, vipInfo.uniqueDeviceId) && mb1.m5298b(this.plan, vipInfo.plan) && mb1.m5298b(this.amount, vipInfo.amount) && mb1.m5298b(this.deviceData, vipInfo.deviceData);
    }

    public final String getAmount() {
        return this.amount;
    }

    @e02("DeviceData")
    public final DeviceInfo getDeviceData() {
        return this.deviceData;
    }

    public final boolean getDeviceReset() {
        return this.deviceReset;
    }

    public final long getEnd() {
        return this.end;
    }

    public final String getPlan() {
        return this.plan;
    }

    public final boolean getRequestedReset() {
        return this.requestedReset;
    }

    public final boolean getResetPending() {
        return this.deviceReset || this.requestedReset;
    }

    public final long getStart() {
        return this.start;
    }

    public final String getUniqueDeviceId() {
        return this.uniqueDeviceId;
    }

    public int hashCode() {
        int iM5063d = li2.m5063d(li2.m5063d(li2.m5063d((Boolean.hashCode(this.deviceReset) + ((Boolean.hashCode(this.requestedReset) + ((Long.hashCode(this.end) + (Long.hashCode(this.start) * 31)) * 31)) * 31)) * 31, 31, this.uniqueDeviceId), 31, this.plan), 31, this.amount);
        DeviceInfo deviceInfo = this.deviceData;
        return iM5063d + (deviceInfo == null ? 0 : deviceInfo.hashCode());
    }

    public final void setAmount(String str) {
        str.getClass();
        this.amount = str;
    }

    @e02("DeviceData")
    public final void setDeviceData(DeviceInfo deviceInfo) {
        this.deviceData = deviceInfo;
    }

    public final void setDeviceReset(boolean z) {
        this.deviceReset = z;
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final void setPlan(String str) {
        str.getClass();
        this.plan = str;
    }

    public final void setRequestedReset(boolean z) {
        this.requestedReset = z;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public final void setUniqueDeviceId(String str) {
        str.getClass();
        this.uniqueDeviceId = str;
    }

    public String toString() {
        return "VipInfo(start=" + this.start + ", end=" + this.end + ", requestedReset=" + this.requestedReset + ", deviceReset=" + this.deviceReset + ", uniqueDeviceId=" + this.uniqueDeviceId + ", plan=" + this.plan + ", amount=" + this.amount + ", deviceData=" + this.deviceData + ")";
    }

    public VipInfo(long j, long j2, boolean z, boolean z2, String str, String str2, String str3, DeviceInfo deviceInfo) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.start = j;
        this.end = j2;
        this.requestedReset = z;
        this.deviceReset = z2;
        this.uniqueDeviceId = str;
        this.plan = str2;
        this.amount = str3;
        this.deviceData = deviceInfo;
    }

    public VipInfo() {
        this(0L, 0L, false, false, null, null, null, null, 255, null);
    }
}
