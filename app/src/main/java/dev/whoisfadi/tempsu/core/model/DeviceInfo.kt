package dev.whoisfadi.tempsu.core.model

data class DeviceInfo(
    val manufacturer: String,
    val brand: String,
    val model: String,
    val device: String,
    val hardware: String,
    val board: String,
    val androidVersion: String,
    val sdkInt: Int,
    val securityPatch: String,
    val buildId: String,
    val kernelVersion: String,
    val kernelFullString: String,
    val primaryAbi: String,
    val supportedAbis: List<String>,
    val is64Bit: Boolean
)
