package com.example.productlisttask.data.core.interceptor.header

interface DeviceHeaderProvider {
    fun getDeviceUniqueId(): String
    fun getDeviceName(): String
    fun getDeviceModel(): String
    fun getDeviceType(): String
}
