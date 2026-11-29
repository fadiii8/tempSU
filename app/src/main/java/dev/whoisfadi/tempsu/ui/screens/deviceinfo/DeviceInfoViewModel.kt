package dev.whoisfadi.tempsu.ui.screens.deviceinfo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import dev.whoisfadi.tempsu.data.model.DeviceInfo
import dev.whoisfadi.tempsu.data.repository.DeviceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DeviceInfoViewModel(
    private val deviceRepository: DeviceRepository
) : ViewModel() {

    private val _deviceInfo = MutableStateFlow(deviceRepository.getDeviceInfo())
    val deviceInfo: StateFlow<DeviceInfo> = _deviceInfo.asStateFlow()

    fun refresh() {
        _deviceInfo.value = deviceRepository.getDeviceInfo()
    }

    class Factory(
        private val deviceRepository: DeviceRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DeviceInfoViewModel(deviceRepository) as T
        }
    }
}
